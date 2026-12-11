package com.jieli.jl_bt_ota.model.base;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CommonResponse extends BaseResponse {
    private int xmOpCode = -1;

    public int getXmOpCode() {
        return this.xmOpCode;
    }

    public void setXmOpCode(int i3) {
        this.xmOpCode = i3;
    }

    public String toString() {
        return c.m(new StringBuilder("CommonResponse{xmOpCode="), this.xmOpCode, '}');
    }
}
