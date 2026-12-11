package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SetADVResponse extends CommonResponse {
    private int result;

    public SetADVResponse() {
    }

    public int getResult() {
        return this.result;
    }

    public SetADVResponse setResult(int i3) {
        this.result = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "SetADVResponse{result=" + this.result + "} " + super.toString();
    }

    public SetADVResponse(int i3) {
        setResult(i3);
    }
}
