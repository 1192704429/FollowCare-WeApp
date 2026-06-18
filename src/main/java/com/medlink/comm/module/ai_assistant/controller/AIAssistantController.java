package com.medlink.comm.module.ai_assistant.controller;

import com.medlink.comm.common.Result;
import com.medlink.comm.util.DeepSeekUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuming
 * @description: AI助手Controller
 */
@RestController
@RequestMapping("/ai_assistant")
public class AIAssistantController {

    @Autowired
    private DeepSeekUtil deepSeekUtil;

    /**
     * AI聊天接口（普通返回）
     * @param message 用户消息
     * @return AI回复内容
     */
    @PostMapping("/chat")
    public Result chat(@RequestParam("message") String message) {
        if (message == null || message.trim().isEmpty()) {
            return Result.error("消息不能为空");
        }

        try {
            // 构建消息列表
            List<DeepSeekUtil.Message> messages = new ArrayList<>();

            // 构建带有占位符的提示模板，并将 {question} 替换为用户问题
            String template = "你是一名专业、严谨、表达清晰的医疗健康助手。\n\n"
                    + "请针对以下用户问题进行解答：\n\n"
                    + "【用户问题】\n"
                    + "{question}\n\n"
                    + "回答要求：\n"
                    + "1. 直接回答问题，不要重复问题\n"
                    + "2. 使用通俗易懂的语言进行解释\n"
                    + "3. 如涉及疾病，请说明常见原因、症状和处理建议\n"
                    + "4. 如情况可能较严重，建议及时就医\n"
                    + "5. 不要输出与问题无关的内容\n"
                    + "6. 返回正常文本，不使用Markdown格式\n\n"
                    + "请开始回答。";

            String finalPrompt = template.replace("{question}", message.trim());

            // 添加系统提示（包含用户问题与回答要求）
            messages.add(new DeepSeekUtil.Message("system", finalPrompt));
            
            // 打印请求日志
            System.out.println("========== AI助手请求开始 ==========");
            System.out.println("用户问题: " + message);
            
            // 调用DeepSeek API普通接口（非流式）
            DeepSeekUtil.DeepSeekResponse response = deepSeekUtil.chat("deepseek-chat", messages, false);
            
            // 提取AI回复内容
            String aiReply = null;
            if (response != null && response.getChoices() != null && !response.getChoices().isEmpty()) {
                DeepSeekUtil.Choice choice = response.getChoices().get(0);
                if (choice != null && choice.getMessage() != null) {
                    aiReply = choice.getMessage().getContent();
                }
            }
            
            System.out.println("========== AI助手请求完成 ==========");
            System.out.println("AI回复: " + aiReply);
            
            if (aiReply == null || aiReply.trim().isEmpty()) {
                return Result.error("AI服务返回空内容");
            }
            
            return Result.success(aiReply);
            
        } catch (Exception e) {
            System.err.println("AI服务异常: " + e.getMessage());
            e.printStackTrace();
            return Result.error("AI服务异常: " + e.getMessage());
        }
    }
}
