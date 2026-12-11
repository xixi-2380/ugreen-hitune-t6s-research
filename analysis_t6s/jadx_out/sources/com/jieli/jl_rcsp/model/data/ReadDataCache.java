package com.jieli.jl_rcsp.model.data;

import D0.c;
import com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadDataCache extends ReadParams {
    private OnDataEventCallback mCallback;
    private final ByteArrayOutputStream mOutputStream;
    private int offset;
    private int seq;

    public ReadDataCache(ReadParams readParams) {
        super(readParams.getDataType(), readParams.getVersion(), readParams.getSendLimit(), readParams.getReceiveLimit(), readParams.getDataLen(), readParams.getCrc());
        this.mOutputStream = new ByteArrayOutputStream();
        this.seq = -1;
    }

    public OnDataEventCallback getCallback() {
        return this.mCallback;
    }

    public int getOffset() {
        return this.offset;
    }

    public byte[] getOutputData() {
        return this.mOutputStream.toByteArray();
    }

    public int getSeq() {
        return this.seq;
    }

    public boolean putData(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        try {
            this.mOutputStream.write(bArr);
            return true;
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public void release() {
        this.mOutputStream.reset();
        this.offset = 0;
        this.seq = -1;
    }

    public void setCallback(OnDataEventCallback onDataEventCallback) {
        this.mCallback = onDataEventCallback;
    }

    public void setOffset(int i3) {
        this.offset = i3;
    }

    public void setSeq(int i3) {
        this.seq = i3;
    }

    @Override // com.jieli.jl_rcsp.model.data.ReadParams, com.jieli.jl_rcsp.model.data.DataParams
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReadDataCache{mOutputStream=");
        sb2.append(this.mOutputStream);
        sb2.append(", mCallback=");
        sb2.append(this.mCallback);
        sb2.append(", offset=");
        sb2.append(this.offset);
        sb2.append(", seq=");
        return c.m(sb2, this.seq, '}');
    }
}
