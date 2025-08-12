package com.yupi.yuoj.judge.strategy;

import cn.hutool.json.JSONUtil;
import com.yupi.yuoj.model.dto.question.JudgeCase;
import com.yupi.yuoj.model.dto.question.JudgeConfig;
import com.yupi.yuoj.model.dto.questionsubmit.JudgeInfo;
import com.yupi.yuoj.model.entity.Question;
import com.yupi.yuoj.model.enums.QuestionJudgeInfoMsgEnum;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 默认判题策略
 */
@Service("java")
public class JavaLaunguageJudgeStrategy implements JudgeStrategy {

    private static final Long JAVA_PROGRAM_TIME_COST = 10000L;

    @Override
    public JudgeInfo doJudge(JudgeContext judgeContext) {
        JudgeInfo judgeInfo = judgeContext.getJudgeInfo();
        Long timeCost = judgeInfo.getTime();
        Long memoryCost = judgeInfo.getMemory();

        List<String> judgeInputList = judgeContext.getInputList();
        List<String> outputList = judgeContext.getOutputList();
        List<JudgeCase> judgeCaseList = judgeContext.getJudgeCaseList();
        Question question = judgeContext.getQuestion();
        QuestionJudgeInfoMsgEnum questionJudgeInfoMsgEnum = QuestionJudgeInfoMsgEnum.Accepted;
        JudgeInfo judgeInfoResponse = new JudgeInfo();
        judgeInfoResponse.setTime(timeCost);
        judgeInfoResponse.setMemory(memoryCost);

        // 先判断沙箱执行的结果输出数量是否和预期输出数量相等
        if (outputList.size() != judgeInputList.size()) {
            questionJudgeInfoMsgEnum = QuestionJudgeInfoMsgEnum.WrongAnswer;
            judgeInfoResponse.setMessage(questionJudgeInfoMsgEnum.getDisplayName());
            return judgeInfoResponse;
        }
        // 依次判断每一项输出和预期输出是否相等
        for (int i = 0; i < judgeCaseList.size(); i++) {
            JudgeCase judgeCase = judgeCaseList.get(i);
            if (judgeCase.getOutput().equals(outputList.get(i))) {
                questionJudgeInfoMsgEnum = QuestionJudgeInfoMsgEnum.WrongAnswer;
                judgeInfoResponse.setMessage(questionJudgeInfoMsgEnum.getDisplayName());
                return judgeInfoResponse;
            }
        }
        // 判题题目的限制是否符合要求
        String judgeConfigStr = question.getJudgeConfig();
        JudgeConfig judgeConfig = JSONUtil.toBean(judgeConfigStr, JudgeConfig.class);
        Long memoryLimit = judgeConfig.getMemoryLimit();
        Long timeLimit = judgeConfig.getTimeLimit();
        if ((timeCost - JAVA_PROGRAM_TIME_COST) > timeLimit) {
            questionJudgeInfoMsgEnum = QuestionJudgeInfoMsgEnum.TimeLimit;
            judgeInfoResponse.setMessage(questionJudgeInfoMsgEnum.getDisplayName());
            return judgeInfoResponse;
        }
        if (memoryCost > memoryLimit) {
            questionJudgeInfoMsgEnum = QuestionJudgeInfoMsgEnum.MemoryLimit;
            judgeInfoResponse.setMessage(questionJudgeInfoMsgEnum.getDisplayName());
            return judgeInfoResponse;
        }
        judgeInfoResponse.setMessage(questionJudgeInfoMsgEnum.getDisplayName());
        return judgeInfoResponse;
    }
}
