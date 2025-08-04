package com.yupi.yuoj.model.enums;

import org.apache.commons.lang3.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 题目提交状态枚举类
 */
public enum QuestionSubmitStatus {
//    判题状态（0 - 待判题、1 - 判题中、2 - 成功、3 - 失败）
    WAITING("待判题",0),
    RUNNING("判题中",1),
    SUCCEED("成功",2),
    FAILED("失败",3),
    ;



    private final String displayName;
    private final Integer statusCode;

    QuestionSubmitStatus(String displayName, int statusCode) {
        this.displayName = displayName;
        this.statusCode = statusCode;
    }

    public static List<Integer> getValues() {
        return Arrays.stream(values()).map(item -> item.statusCode).collect(Collectors.toList());
    }

    public static QuestionSubmitStatus getEnumByValue(Integer value) {
        if (ObjectUtils.isEmpty(value)) {
            return null;
        }
        for (QuestionSubmitStatus anEnum : QuestionSubmitStatus.values()) {
            if (anEnum.statusCode.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }

    public Integer getStatusCode() {
        return statusCode;
    }
    public String getDisplayName() {
        return displayName;
    }
}
