package com.yupi.yuoj.judge.strategy;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class QuestionJudgeStrategyFactory {

    private final Map<String,JudgeStrategy> strategyMap;

    public QuestionJudgeStrategyFactory(Map<String, JudgeStrategy> strategyMap) {
        this.strategyMap = strategyMap;
    }

    public JudgeStrategy getStrategy(String strategyType) {
        JudgeStrategy judgeStrategy = strategyMap.get(strategyType);
        if (judgeStrategy == null) {
            throw new IllegalArgumentException("不支持的判题语言类型: " + strategyType);
        }
        return judgeStrategy;
    }
}
