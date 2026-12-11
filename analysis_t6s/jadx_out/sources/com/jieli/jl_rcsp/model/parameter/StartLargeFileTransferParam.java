package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StartLargeFileTransferParam extends BaseParameter {
    public short crc16;
    public byte[] hash;
    public int size;

    public StartLargeFileTransferParam(byte[] bArr, int i3, short s10) {
        this.hash = bArr;
        this.size = i3;
        this.crc16 = s10;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = new byte[this.hash.length + 6];
        System.arraycopy(CHexConver.intToBigBytes(this.size), 0, bArr, 0, 4);
        System.arraycopy(CHexConver.shortToBigBytes(this.crc16), 0, bArr, 4, 2);
        byte[] bArr2 = this.hash;
        System.arraycopy(bArr2, 0, bArr, 6, bArr2.length);
        return bArr;
    }

    public int getSize() {
        return this.size;
    }

    public StartLargeFileTransferParam setSize(int i3) {
        this.size = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "StartLargeFileTransferParam{, hash='" + CHexConver.byte2HexStr(this.hash) + "', size=" + this.size + ", crc16=" + ((int) this.crc16) + "}\n" + super.toString();
    }
}
