package com.jieli.jl_rcsp.model.response;

import D0.c;
import com.jieli.jl_rcsp.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StartLargeFileTransferResponse extends CommonResponse {
    private short transferMtu;

    public StartLargeFileTransferResponse(short s10) {
        this.transferMtu = s10;
    }

    public short getTransferMtu() {
        return this.transferMtu;
    }

    public void setTransferMtu(short s10) {
        this.transferMtu = s10;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return c.m(new StringBuilder("StartLargeFileTransferResponse{transferMtu="), this.transferMtu, '}');
    }

    public StartLargeFileTransferResponse() {
        this.transferMtu = (short) 265;
    }
}
