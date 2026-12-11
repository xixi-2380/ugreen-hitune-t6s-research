package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BaseNFCResponse extends CommonResponse {
    private final byte[] data;
    private final byte result;

    public BaseNFCResponse(byte b10, byte[] bArr) {
        this.result = b10;
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    public byte getResult() {
        return this.result;
    }
}
