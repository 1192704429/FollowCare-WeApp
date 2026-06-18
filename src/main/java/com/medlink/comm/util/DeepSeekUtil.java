package com.medlink.comm.util;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * @author wuming
 * @description: DeepSeek API工具类
 */
@Component
public class DeepSeekUtil {

    private static final String API_URL = "https://api.deepseek.com/chat/completions";

    @Value("${deepseek.api-key:}")
    private String apiKey;

    /**
     * 发送聊天请求
     *
     * @param messages 消息列表
     * @param stream  是否流式返回
     * @return 响应结果
     */
    public DeepSeekResponse chat(List<Message> messages, boolean stream) {
        return chat("deepseek-chat", messages, stream);
    }

    /**
     * 发送聊天请求（非流式）
     *
     * @param model    模型名称
     * @param messages 消息列表
     * @param stream   是否流式返回
     * @return 响应结果
     */
    public DeepSeekResponse chat(String model, List<Message> messages, boolean stream) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new RuntimeException("DeepSeek API Key 未配置，请在 application.yml 中设置 deepseek.api-key");
        }

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", model);
        requestBody.put("messages", messages);
        requestBody.put("stream", stream);

        try {
            HttpResponse response = HttpRequest.post(API_URL)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .body(JSON.toJSONString(requestBody))
                    .timeout(30000) // 30秒超时
                    .execute();

            if (response.getStatus() != 200) {
                throw new RuntimeException("DeepSeek API 请求失败: " + response.body());
            }

            String responseBody = response.body();
            return JSON.parseObject(responseBody, DeepSeekResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("调用 DeepSeek API 异常: " + e.getMessage(), e);
        }
    }

    /**
     * 流式聊天请求
     *
     * @param model    模型名称
     * @param messages 消息列表
     * @param onChunk  接收到数据块时的回调函数
     */
    public void chatStream(String model, List<Message> messages, Consumer<String> onChunk) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new RuntimeException("DeepSeek API Key 未配置，请在 application.yml 中设置 deepseek.api-key");
        }

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", model);
        requestBody.put("messages", messages);
        requestBody.put("stream", true);

        try {
            HttpResponse response = HttpRequest.post(API_URL)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .body(JSON.toJSONString(requestBody))
                    .timeout(60000) // 60秒超时
                    .execute();

            if (response.getStatus() != 200) {
                throw new RuntimeException("DeepSeek API 请求失败: " + response.body());
            }

            // 读取流式响应
            System.out.println("开始读取DeepSeek流式响应...");
            InputStream inputStream = response.bodyStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            String line;
            int chunkCount = 0;
            
            while ((line = reader.readLine()) != null) {
                if (StrUtil.isBlank(line)) {
                    continue;
                }
                
                // SSE 格式: data: {...}
                if (line.startsWith("data: ")) {
                    String data = line.substring(6).trim();
                    if ("[DONE]".equals(data)) {
                        System.out.println("收到结束标记 [DONE]");
                        break;
                    }
                    
                    try {
                        // 解析 JSON 数据
                        @SuppressWarnings("unchecked")
                        Map<String, Object> jsonData = JSON.parseObject(data, Map.class);
                        if (jsonData != null && jsonData.containsKey("choices")) {
                            @SuppressWarnings("unchecked")
                            List<Map<String, Object>> choices = (List<Map<String, Object>>) jsonData.get("choices");
                            if (choices != null && !choices.isEmpty()) {
                                Map<String, Object> choice = choices.get(0);
                                @SuppressWarnings("unchecked")
                                Map<String, Object> delta = (Map<String, Object>) choice.get("delta");
                                if (delta != null && delta.containsKey("content")) {
                                    String content = (String) delta.get("content");
                                    if (content != null) {
                                        chunkCount++;
                                        System.out.println("DeepSeek数据块 #" + chunkCount + ": " + content);
                                        onChunk.accept(content);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        // 忽略解析错误，继续处理下一行
                        System.err.println("解析流式数据失败: " + e.getMessage() + ", 原始数据: " + line);
                    }
                } else {
                    // 打印非data行（用于调试）
                    System.out.println("收到非data行: " + line);
                }
            }
            
            System.out.println("DeepSeek流式响应读取完成，共接收 " + chunkCount + " 个数据块");
        } catch (Exception e) {
            throw new RuntimeException("调用 DeepSeek API 异常: " + e.getMessage(), e);
        }
    }

    /**
     * 简单对话（单条消息）
     *
     * @param userMessage 用户消息
     * @return AI回复内容
     */
    public String simpleChat(String userMessage) {
        List<Message> messages = new ArrayList<>();
        messages.add(new Message("user", userMessage));
        DeepSeekResponse response = chat(messages, false);
        if (response != null && response.getChoices() != null && !response.getChoices().isEmpty()) {
            return response.getChoices().get(0).getMessage().getContent();
        }
        return null;
    }

    /**
     * 带系统提示的对话
     *
     * @param systemPrompt 系统提示
     * @param userMessage  用户消息
     * @return AI回复内容
     */
    public String chatWithSystem(String systemPrompt, String userMessage) {
        List<Message> messages = new ArrayList<>();
        messages.add(new Message("system", systemPrompt));
        messages.add(new Message("user", userMessage));
        DeepSeekResponse response = chat(messages, false);
        if (response != null && response.getChoices() != null && !response.getChoices().isEmpty()) {
            return response.getChoices().get(0).getMessage().getContent();
        }
        return null;
    }

    /**
     * 消息对象
     */
    @Data
    public static class Message {
        private String role;
        private String content;

        public Message() {
        }

        public Message(String role, String content) {
            this.role = role;
            this.content = content;
        }
    }

    /**
     * DeepSeek响应对象
     */
    @Data
    public static class DeepSeekResponse {
        private String id;
        private String object;
        private Long created;
        private String model;
        private List<Choice> choices;
        private Usage usage;
    }

    /**
     * 选择项
     */
    @Data
    public static class Choice {
        private Integer index;
        private Message message;
        private String finishReason;
    }

    /**
     * 使用情况
     */
    @Data
    public static class Usage {
        private Integer promptTokens;
        private Integer completionTokens;
        private Integer totalTokens;
    }
}
