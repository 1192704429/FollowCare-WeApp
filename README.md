# 基于 SpringBoot 与 AI 大模型的医患随访互动小程序的设计与实现

> 本文围绕医患随访场景，基于 SpringBoot 后端、Vue+ElementUI 管理后台、小程序前端及 AI 大模型技术，设计并实现了一款集成 AI 问答与定时推送的医患随访互动小程序。

## 一、项目背景

- 传统医患随访依赖人工电话或短信，效率低且难以追踪患者康复进度
- 患者术后或治疗后的关键节点（如术后第 1 天、第 3 天）需定时推送健康指导，人工难以精准执行
- 患者日常康复中产生的医疗问题缺少即时智能答复渠道，依赖医生逐一回复，响应慢
- 医生管理患者随访数据、回访记录及知识库缺乏统一平台，数据分散

## 二、功能模块介绍

系统分为三个端：管理后台、医生端（管理后台子模块）、患者端（小程序）。

| 角色 | 所属端 |
|------|--------|
| 管理员 | 管理后台 |
| 医生 | 管理后台 |
| 患者 | 小程序 |


![功能模块图](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/azhou_promotion/img/module_structure/func_module_cbe2e5d023dd479a8e311cbca0354b23.png)


## 三、技术栈说明

前端：Vue + ElementUI（管理后台）、小程序原生（患者端）

后端：SpringBoot

数据库与中间件：MySQL、AI大模型接口

**技术必须来源于输入内容，不允许虚构**

## 四、核心模块介绍

###### 管理后台

###### 管理员

| 功能点 | 描述 |
|--------|------|
| 管理员登录 | 管理员通过账号密码登录系统 |
| 医生管理 | 管理员为系统的医生分配账号 |
| 推送模版管理 | 管理系统中所有推送模版，审批医生提交的模版 |
| 就诊知识管理 | 管理系统中所有的就诊知识 |
| 患者管理 | 查看系统中所有患者 |
| 个人中心 | 管理员个人信息修改、密码修改 |

##### 界面展示

登录页：管理员输入信息登录医患通管理后台

![登录页：管理员输入信息登录医患通管理后台](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/7268cde5-9d8a-48ad-8a54-2dc5a3cb8375.png)

首页：展示系统各类业务数据的统计信息

![首页：展示系统各类业务数据的统计信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/4b48e51b-9db0-49cd-8a2a-760e4b9e8bdf.png)

医生管理页：查看并管理系统内的医生账号信息

![医生管理页：查看并管理系统内的医生账号信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/3ee398c3-d6cb-4300-8fc5-1222de83455c.png)

医生管理页：修改系统医生的账号及个人信息

![医生管理页：修改系统医生的账号及个人信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/2b246179-512d-44a7-8417-1c30a4aa53c8.png)

推送模版管理页：查看推送模板列表，审核医生提交的模板

![推送模版管理页：查看推送模板列表，审核医生提交的模板](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/c57f16a3-54b5-494f-83cb-249bcc2af2ba.png)

就诊知识管理页：管理员查看管理系统内的所有就诊知识

![就诊知识管理页：管理员查看管理系统内的所有就诊知识](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/264f7515-451c-4255-819f-480526e23bbc.png)

咨询问答管理页：查看系统中所有患者发起的咨询问答

![咨询问答管理页：查看系统中所有患者发起的咨询问答](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/d56524c4-4c09-489f-8b92-63a84832571a.png)

患者回访列表页：管理员查看系统中所有患者的回访记录

![患者回访列表页：管理员查看系统中所有患者的回访记录](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/dc8343d1-d5be-48e7-846f-d53f16bc91a3.png)


###### 医生

| 功能点 | 描述 |
|--------|------|
| 医生登录 | 医生通过管理员分配的账号登录 |
| 就诊管理 | 绑定患者、录入医嘱、给患者绑定推送模版（指定日期，偏移天数自动计算） |
| 患者列表 | 查看绑定自己的患者，查看推送记录，添加回访记录（医生主动发消息，患者可回复图片文本） |
| 推送模版管理 | 管理不同的信息推送模版 |
| 就诊知识管理 | 录入就诊知识（标题、答案），用于 AI 智能回复的客服层 |
| 资料库知识管理 | 医生填充自己专业的医疗知识 |
| 咨询问答管理 | 患者咨询未命中就诊知识时，医生手动回复 |
| 个人中心 | 个人信息修改、密码修改 |

##### 界面展示

首页：展示核心业务数据，提供快捷操作入口

![首页：展示核心业务数据，提供快捷操作入口](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/7d76a317-7db0-4a4c-815e-8f7c285a436d.png)

就诊管理页：查看并管理医生本人的就诊患者信息

![就诊管理页：查看并管理医生本人的就诊患者信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/49680f7c-9d63-46ea-801a-63c3bf71fb29.png)

就诊管理页：填写就诊信息，新增一条患者就诊记录

![就诊管理页：填写就诊信息，新增一条患者就诊记录](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/b3f87082-8f2d-4c6b-8414-0c868bdd7b24.png)

就诊详情页：查看患者周先生的就诊信息与绑定推送模板

![就诊详情页：查看患者周先生的就诊信息与绑定推送模板](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/cc2ba426-941c-4e41-8ef2-959187f25d57.png)

推送模版列表页：查看管理自己创建的推送随访模版

![推送模版列表页：查看管理自己创建的推送随访模版](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/a8e62cae-4047-410a-88b1-d70e633b9322.png)

推送模版管理：查看胃癌术后随访模版的推送阶段信息

![推送模版管理：查看胃癌术后随访模版的推送阶段信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/eaf8d1d0-690b-4d50-8315-60db9978b546.png)

推送记录列表页：查看患者周先生的消息推送记录及阅读状态

![推送记录列表页：查看患者周先生的消息推送记录及阅读状态](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/4b80e983-765b-4156-8a0a-a1a48c6f72a5.png)

患者回访列表页：展示患者回访记录，可再次向患者发起回访

![患者回访列表页：展示患者回访记录，可再次向患者发起回访](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/a8d7db74-3358-4dc4-800c-bc14bcb7f5a2.png)

就诊知识管理：管理个人创建的就诊知识，支持查询与编辑

![就诊知识管理：管理个人创建的就诊知识，支持查询与编辑](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/3d97bb58-f3cf-497c-8329-2696135f8926.png)

咨询问答管理页：查看患者咨询，处理待回复的患者问题

![咨询问答管理页：查看患者咨询，处理待回复的患者问题](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/0968e988-fef5-4f94-8c4e-dfd0c1d5190d.png)


###### 小程序

###### 患者

| 功能点 | 描述 |
|--------|------|
| 患者注册 | 患者自行注册 |
| 患者登录 | 患者通过账号密码登录小程序 |
| 就诊列表 | 查看就诊记录（含医嘱），可对医生发起咨询，优先匹配 AI 智能回答，未命中则转医生 |
| 回访记录 | 查看医生发送的回访消息，进行图片文本回复 |
| 知识库 | 搜索医疗知识 |
| AI 智能小助手 | 向 AI 咨询医疗知识 |
| 消息中心 | 查看医生绑定的推送模版推送的所有消息 |
| 个人中心 | 个人信息修改、密码修改 |

##### 界面展示

注册页：填写注册信息，完成患者账号注册

![注册页：填写注册信息，完成患者账号注册](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/90f5f4f2-d0b0-429b-88c7-c448cb6f7c55.png)

登录页：患者输入账号密码，登录医患通小程序

![登录页：患者输入账号密码，登录医患通小程序](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/1e6645fc-78f2-414d-8bd2-bff7928525b4.png)

密码重置页：通过手机验证码重置个人账号登录密码

![密码重置页：通过手机验证码重置个人账号登录密码](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/8b49bed7-0198-4339-8378-bf57554b17ff.png)

首页：展示患者个人信息与各功能入口

![首页：展示患者个人信息与各功能入口](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/4962216a-7b0e-40d9-8836-64e3b751d8a1.png)

就诊列表页：查看个人就诊记录，可向对应医生发起咨询

![就诊列表页：查看个人就诊记录，可向对应医生发起咨询](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/9cceb245-ad00-4865-8802-f0196cd8e4e4.png)

就诊详情页：查看个人就诊的医生信息与诊断结果

![就诊详情页：查看个人就诊的医生信息与诊断结果](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/a719c415-ff63-4411-8cb5-9be796b604b8.png)

就诊详情页：查看本次就诊的诊断结果与医嘱内容

![就诊详情页：查看本次就诊的诊断结果与医嘱内容](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/d408d84c-c4af-41fa-80b8-a111c7b362e3.png)

咨询对话页：患者向医生咨询消化系统和甲亢相关健康问题

![咨询对话页：患者向医生咨询消化系统和甲亢相关健康问题](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/df7aac5a-a3cf-4730-8531-7d52bf30a06f.png)

AI咨询页：向AI医疗助手提问，获取智能自动回复

![AI咨询页：向AI医疗助手提问，获取智能自动回复](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/d45476d6-1722-4e54-85a2-525807f6ba79.png)

AI问答页：咨询胃癌术后饮食问题，AI助手给出解答

![AI问答页：咨询胃癌术后饮食问题，AI助手给出解答](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/3d721356-6a0e-43d0-8b28-9a074ef37933.png)

AI智能小助手页：咨询感冒用药问题，查看AI给出的医疗解答

![AI智能小助手页：咨询感冒用药问题，查看AI给出的医疗解答](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/28ed9188-eee2-4c22-89c7-04b879620afc.png)

知识库列表页：搜索并浏览平台提供的各类医疗知识

![知识库列表页：搜索并浏览平台提供的各类医疗知识](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/18da43f1-9a21-48ca-83dd-b53810f7884b.png)

知识详情页：展示慢阻肺稳定期综合管理的医疗知识

![知识详情页：展示慢阻肺稳定期综合管理的医疗知识](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/579eeffe-0cad-490c-819b-edbff0692afe.png)

回访记录列表页：查看医生回访记录，可回复医生回访消息

![回访记录列表页：查看医生回访记录，可回复医生回访消息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/c61c495c-bbd2-4f4b-8f5d-ed1e485c5d9d.png)

回访详情页：查看医生回访内容，回复医生回访

![回访详情页：查看医生回访内容，回复医生回访](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/30e7de19-8b97-4411-8860-3a899c2193f8.png)

回访回复页：填写回复内容与图片，回复医生的回访消息

![回访回复页：填写回复内容与图片，回复医生的回访消息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/4918c118-18a4-4aa0-8838-9267ef0bce12.png)

消息中心页：查看医生推送的术后随访消息

![消息中心页：查看医生推送的术后随访消息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/17918403-a880-4201-82ab-9120625953ef.png)

消息详情页：查看胃癌术后第1天的随访推送消息

![消息详情页：查看胃癌术后第1天的随访推送消息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/2b142e76-4b61-4d88-8548-14a2da823741.png)

个人信息编辑页：编辑个人信息及病史，修改后保存

![个人信息编辑页：编辑个人信息及病史，修改后保存](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-06-15/a9b8b572-92bd-4924-8135-2a435d537a8a.png)


## 五、主要业务流程

1. 管理员在后台添加医生账号，医生通过账号密码登录管理后台
2. 医生给患者就诊，录入医嘱，选择推送模版并绑定患者，指定节点日期（系统自动根据偏移天数计算推送时间）
3. 系统根据绑定关系自动向患者小程序推送消息（如术后第 1 天、第 3 天）
4. 医生可添加就诊知识（标题+答案），作为患者咨询时的 AI 智能回复层
5. 患者在小程序就诊列表中对医生发起咨询，系统优先匹配就诊知识进行 AI 回复
6. 若未命中就诊知识，则转为医生在后台的咨询问答管理中手动回复
7. 医生可对绑定患者发起回访，患者在小程序中进行图片或文本回复
8. 医生提交推送模版后，管理员审核，审核通过后所有医生均可使用该模版

## 六、项目拓展性

- 支持接入更多 AI 大模型，提升智能问答准确率与多轮对话能力
- 增加数据分析模块，统计各节点推送触达率、患者回复率、医生响应时效
- 支持多院区多科室扩展，增加科室管理与权限隔离
- 对接医院 HIS 系统，自动同步患者就诊记录与处方数据
- 增加语音识别与语音回复功能，方便老年患者使用

## 代码说明 
本仓库为项目的 **后端核心代码部分** 主要用于展示系统的业务设计思路与后端实现方式 出于学习展示与版权保护考虑 前端实现、完整数据库脚本及部署配置未在本仓库中公开 

##  项目交流 
本项目用于学习展示 如需项目完整功能演示、答辩说明或技术交流 请前往作者 GitHub 主页查看联系方式