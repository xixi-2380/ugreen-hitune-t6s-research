package com.jieli.jl_rcsp.model.command.phone;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.model.parameter.PhoneCallRequestParam;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PhoneCallRequestCmd extends CommandWithParamAndResponse<PhoneCallRequestParam, CommonResponse> {
    public PhoneCallRequestCmd(PhoneCallRequestParam phoneCallRequestParam) {
        super(10, "PhoneCallRequestCmd", phoneCallRequestParam);
    }
}
