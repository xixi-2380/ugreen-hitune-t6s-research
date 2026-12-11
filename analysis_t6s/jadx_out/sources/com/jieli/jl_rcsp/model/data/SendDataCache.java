package com.jieli.jl_rcsp.model.data;

import D0.c;
import com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SendDataCache extends SendParams {
    private final OnDataEventCallback callback;
    private int offset;
    private int seq;

    public SendDataCache(SendParams sendParams, OnDataEventCallback onDataEventCallback) {
        super(sendParams.getDataType(), sendParams.getVersion(), sendParams.getSendLimit(), sendParams.getReceiveLimit(), sendParams.getData());
        this.seq = -1;
        this.callback = onDataEventCallback;
        this.offset = 0;
    }

    public OnDataEventCallback getCallback() {
        return this.callback;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getSeq() {
        return this.seq;
    }

    public void release() {
        this.seq = -1;
        this.offset = 0;
    }

    public void setOffset(int i3) {
        this.offset = i3;
    }

    public void setSeq(int i3) {
        this.seq = i3;
    }

    @Override // com.jieli.jl_rcsp.model.data.SendParams, com.jieli.jl_rcsp.model.data.DataParams
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SendDataCache{callback=");
        sb2.append(this.callback);
        sb2.append(", seq=");
        sb2.append(this.seq);
        sb2.append(", offset=");
        return c.m(sb2, this.offset, '}');
    }
}
