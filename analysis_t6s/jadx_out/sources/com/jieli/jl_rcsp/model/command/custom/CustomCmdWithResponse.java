package com.jieli.jl_rcsp.model.command.custom;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.CustomCommonParam;
import com.jieli.jl_rcsp.model.response.CustomCommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class CustomCmdWithResponse<P extends CustomCommonParam, R extends CustomCommonResponse> extends CommandWithParamAndResponse {
    private R customResponse;

    public CustomCmdWithResponse(String str, P p3) {
        super(240, str, p3);
    }

    public R getCustomResponse() {
        return this.customResponse;
    }

    public void setCustomResponse(R r3) {
        this.customResponse = r3;
        setResponse(r3);
    }
}
