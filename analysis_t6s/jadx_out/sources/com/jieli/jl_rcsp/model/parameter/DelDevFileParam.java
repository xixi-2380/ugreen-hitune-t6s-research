package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DelDevFileParam extends BaseParameter {
    private final int cluster;
    private final int devHandle;
    private final boolean last;
    private final byte type;

    public DelDevFileParam(int i3, byte b10, int i10, boolean z10) {
        this.devHandle = i3;
        this.type = b10;
        this.cluster = i10;
        this.last = z10;
    }

    public int getCluster() {
        return this.cluster;
    }

    public int getDevHandle() {
        return this.devHandle;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArr = new byte[10];
        bArr[0] = this.last ? (byte) 1 : (byte) 0;
        System.arraycopy(CHexConver.intToBigBytes(this.devHandle), 0, bArr, 1, 4);
        bArr[5] = this.type;
        System.arraycopy(CHexConver.intToBigBytes(this.cluster), 0, bArr, 6, 4);
        return bArr;
    }

    public byte getType() {
        return this.type;
    }

    public boolean isLast() {
        return this.last;
    }
}
