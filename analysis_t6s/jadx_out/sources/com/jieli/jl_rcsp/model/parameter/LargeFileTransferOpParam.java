package com.jieli.jl_rcsp.model.parameter;

import D0.c;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LargeFileTransferOpParam extends BaseParameter {
    private short buffer;
    private int offset;
    private byte op;

    public LargeFileTransferOpParam(byte b10, short s10, int i3) {
        this.buffer = s10;
        this.offset = i3;
        this.op = b10;
    }

    public short getBuffer() {
        return this.buffer;
    }

    public int getOffset() {
        return this.offset;
    }

    public byte getOp() {
        return this.op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = new byte[7];
        bArr[0] = this.op;
        System.arraycopy(CHexConver.shortToBigBytes(this.buffer), 0, bArr, 1, 2);
        System.arraycopy(CHexConver.intToBigBytes(this.offset), 0, bArr, 3, 4);
        return bArr;
    }

    public void setBuffer(short s10) {
        this.buffer = s10;
    }

    public void setOffset(int i3) {
        this.offset = i3;
    }

    public void setOp(byte b10) {
        this.op = b10;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LargeFileTransferOpParam{buffer=");
        sb2.append((int) this.buffer);
        sb2.append(", offset=");
        sb2.append(this.offset);
        sb2.append(", op=");
        return c.m(sb2, this.op, '}');
    }
}
