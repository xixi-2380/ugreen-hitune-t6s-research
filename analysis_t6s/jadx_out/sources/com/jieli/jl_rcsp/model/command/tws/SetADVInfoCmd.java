package com.jieli.jl_rcsp.model.command.tws;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.SetADVInfoParam;
import com.jieli.jl_rcsp.model.response.SetADVResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SetADVInfoCmd extends CommandWithParamAndResponse<SetADVInfoParam, SetADVResponse> {
    public SetADVInfoCmd(SetADVInfoParam setADVInfoParam) {
        super(192, "SetADVInfoCmd", setADVInfoParam);
    }
}
