package com.yupi.yuoj.model.dto.questionsubmit;


import lombok.Data;

import java.io.Serializable;

/**
 * 判题信息
 */
@Data
public class JudgeInfo implements Serializable {

    /**
     *  程序执行信息
     */
    private String message;

    /**
     * 消耗时间
     */
    private Long time;

    /**
     * 消耗内存
     */
    private Long memory;
}
