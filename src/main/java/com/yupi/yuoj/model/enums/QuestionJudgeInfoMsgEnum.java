package com.yupi.yuoj.model.enums;

import org.apache.commons.lang3.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 判题信息消息枚举类
 */
public enum QuestionJudgeInfoMsgEnum {
    Accepted("accepted", "成功"),
    WrongAnswer("wrongAnswer", "答案错误"),
    CompileError("compileError", "编译错误"),
    MemoryLimit("memoryLimit", "内存溢出"),
    TimeLimit("timeLimit", "超时"),
    PresentationError("presentationError", "展示错误"),
    OutputLimitExceeded("outputLimitExceeded", "输出溢出"),
    Waiting("waiting", "等待中"),
    DangerousOperation("dangerousOperation", "危险操作"),
    RuntimeError("runtimeError", "运行错误"),
    SystemError("systemError", "系统错误"),
    ;

    private final String message;
    private final String displayName;

    QuestionJudgeInfoMsgEnum( String message, String displayName) {
        this.message = message;
        this.displayName = displayName;
    }

    /**
     * 获取值列表
     *
     * @return
     */
    public static List<String> getValues() {
        return Arrays.stream(values()).map(item -> item.message).collect(Collectors.toList());
    }

    public String getDisplayName() {
        return displayName;
    }
}
