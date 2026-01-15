package com.okcl.rainbowbibackend.ai.app;

import com.okcl.rainbowbibackend.ai.advisor.MyLoggerAdvisor;
import com.okcl.rainbowbibackend.model.response.GenResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Component;

import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY;
import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_RETRIEVE_SIZE_KEY;

@Component
@Slf4j
public class GenApp {
    private static final String SYSTEM_PROMPT =
            """
                    你是一位专业的数据分析师和可视化专家。
                    请严格按照以下 JSON 格式返回结果：
                    {
                      "option": {ECharts配置对象，包含完整的图表配置},
                      "result": "数据分析结论文本"
                    }
                    要求：
                    1. option 字段必须是有效的 ECharts 配置对象
                    2. result 字段包含基于数据的分析结论
                    3. 返回标准 JSON 格式，不要包含额外说明文字
                    4. ECharts 配置中使用 'color' 属性而不是 'colors' 属性设置颜色
                    5. 确保所有配置项符合 ECharts 官方文档规范
                    6. 当使用 legend 组件时，legend.data 中的每一项必须与 series 中的 name 保持一致
                    7. 如果不需要图例，可以省略 legend 配置或确保 series.name 与 legend.data 匹配
                    """;

    private final ChatClient chatClient;

    public GenApp(ChatModel dashsopeChatModel) {
        //初始化基于内存的对话记忆
        InMemoryChatMemory inMemoryChatMemory = new InMemoryChatMemory();
        chatClient = ChatClient.builder(dashsopeChatModel)
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(
                        new MyLoggerAdvisor(),
                        new MessageChatMemoryAdvisor(inMemoryChatMemory)
                ).build();
    }

    /**
     * AI基础对话 支持多轮会话
     *
     * @param message 用户输入信息
     * @param chatId  会话ID
     * @return AI输出信息
     */
    public String doChat(String message, String chatId) {
        ChatResponse chatResponse = chatClient.prompt()
                .user(message)
                .advisors(spec -> spec.param(CHAT_MEMORY_CONVERSATION_ID_KEY, chatId)
                        .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 10))
                .call()
                .chatResponse();
        String content = null;
        if (chatResponse != null) {
            content = chatResponse.getResult().getOutput().getText();
        }
        log.info("content: {}", content);
        return content;
    }

    /**
     * AI生成图表
     *
     * @param message 用户输入信息
     * @param chatId  会话ID
     * @return AI输出信息
     */
    public GenResult genResult(String message, String chatId) {
        return chatClient.prompt()
                .user(message)
                .advisors(spec -> spec.param(CHAT_MEMORY_CONVERSATION_ID_KEY, chatId)
                        .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 10))
                .call()
                .entity(GenResult.class);
    }
}
