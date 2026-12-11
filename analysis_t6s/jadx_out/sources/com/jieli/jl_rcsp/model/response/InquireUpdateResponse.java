package com.jieli.jl_rcsp.model.response;

import D0.c;
import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class InquireUpdateResponse extends CommonResponse {
    private final int canUpdateFlag;

    public InquireUpdateResponse(int i3) {
        this.canUpdateFlag = i3;
    }

    public int getCanUpdateFlag() {
        return this.canUpdateFlag;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return c.m(new StringBuilder("InquireUpdateResponse{canUpdateFlag="), this.canUpdateFlag, '}');
    }
}
