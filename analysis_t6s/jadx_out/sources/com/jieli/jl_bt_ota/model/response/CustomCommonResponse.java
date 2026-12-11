package com.jieli.jl_bt_ota.model.response;

import D0.c;
import com.jieli.jl_bt_ota.model.base.CommonResponse;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CustomCommonResponse extends CommonResponse {
    private int jlOpCode;

    public int getJlOpCode() {
        return this.jlOpCode;
    }

    public void setJlOpCode(int i3) {
        this.jlOpCode = i3;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CustomCommonResponse{rawData=");
        sb2.append(Arrays.toString(getRawData()));
        sb2.append("\nxmOpCode=");
        sb2.append(getXmOpCode());
        sb2.append("\njlOpCode=");
        return c.m(sb2, this.jlOpCode, '}');
    }
}
