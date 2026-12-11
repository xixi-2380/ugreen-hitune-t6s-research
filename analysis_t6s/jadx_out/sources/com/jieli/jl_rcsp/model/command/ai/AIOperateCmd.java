package com.jieli.jl_rcsp.model.command.ai;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.AIOperateParam;
import com.jieli.jl_rcsp.model.response.AIOperateResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AIOperateCmd extends CommandWithParamAndResponse<AIOperateParam, AIOperateResponse> {
    public AIOperateCmd(AIOperateParam aIOperateParam) {
        super(50, "AIOperateCmd", aIOperateParam);
    }
}
