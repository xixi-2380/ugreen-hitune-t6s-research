package com.jieli.jl_rcsp.model.response;

import D0.c;
import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FirmwareUpdateStatusResponse extends CommonResponse {
    private final int result;

    public FirmwareUpdateStatusResponse(int i3) {
        this.result = i3;
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FirmwareUpdateStatusResponse{rawData size =");
        sb2.append(getRawData() == null ? 0 : getRawData().length);
        sb2.append("\nxmOpCode=");
        sb2.append(getXmOpCode());
        sb2.append("\nresult=");
        return c.m(sb2, this.result, '}');
    }
}
