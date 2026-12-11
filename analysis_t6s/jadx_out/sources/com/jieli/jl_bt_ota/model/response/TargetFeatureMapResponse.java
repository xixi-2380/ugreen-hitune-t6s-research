package com.jieli.jl_bt_ota.model.response;

import D0.c;
import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class TargetFeatureMapResponse extends CommonResponse {
    private int mask;

    public TargetFeatureMapResponse() {
    }

    public int getMask() {
        return this.mask;
    }

    public void setMask(int i3) {
        this.mask = i3;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        return c.m(new StringBuilder("GetTargetFeatureMapResponse{mask="), this.mask, '}');
    }

    public TargetFeatureMapResponse(int i3) {
        setMask(i3);
    }
}
