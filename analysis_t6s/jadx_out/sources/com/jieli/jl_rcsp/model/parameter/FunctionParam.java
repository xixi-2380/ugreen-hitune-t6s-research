package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FunctionParam extends BaseParameter {
    private byte cmd;
    private byte[] extend;
    private byte function;

    public FunctionParam(byte b10, byte b11) {
        this.function = b10;
        this.cmd = b11;
    }

    public byte getCmd() {
        return this.cmd;
    }

    public byte[] getExtend() {
        return this.extend;
    }

    public byte getFunction() {
        return this.function;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = this.extend;
        if (bArr == null || bArr.length == 0) {
            return new byte[]{this.function, this.cmd};
        }
        byte[] bArr2 = new byte[bArr.length + 2];
        bArr2[0] = this.function;
        bArr2[1] = this.cmd;
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        return bArr2;
    }

    public FunctionParam setCmd(byte b10) {
        this.cmd = b10;
        return this;
    }

    public FunctionParam setExtend(byte[] bArr) {
        this.extend = bArr;
        return this;
    }

    public FunctionParam setFunction(byte b10) {
        this.function = b10;
        return this;
    }

    public FunctionParam() {
    }
}
