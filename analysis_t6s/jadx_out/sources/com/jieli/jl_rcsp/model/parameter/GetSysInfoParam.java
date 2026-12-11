package com.jieli.jl_rcsp.model.parameter;

import D0.c;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class GetSysInfoParam extends BaseParameter {
    private byte function;
    private int mask;

    public GetSysInfoParam(byte b10, int i3) {
        this.mask = i3;
        this.function = b10;
    }

    public byte getFunction() {
        return this.function;
    }

    public int getMask() {
        return this.mask;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = new byte[5];
        bArr[0] = this.function;
        System.arraycopy(CHexConver.intToBigBytes(this.mask), 0, bArr, 1, 4);
        return bArr;
    }

    public GetSysInfoParam setFunction(byte b10) {
        this.function = b10;
        return this;
    }

    public GetSysInfoParam setMask(int i3) {
        this.mask = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetSysInfoParam{function=");
        sb2.append((int) this.function);
        sb2.append("mask=");
        return c.m(sb2, this.mask, '}');
    }
}
