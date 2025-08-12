package com.yupi.yuoj.judge.codesandbox.model;

import lombok.Builder;

import java.util.List;

@Builder
public class ExecuteCodeRequest {

    private List<String> inputList;

    private String code;

    private String language;

}
