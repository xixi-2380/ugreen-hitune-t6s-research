package com.jieli.jl_rcsp.model.data;

import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CryptoUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SendParams extends DataParams {
    private final byte[] data;

    public SendParams(int i3, int i10, int i11, int i12, byte[] bArr) {
        super(1, i3, i10, i11, i12);
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    public short getDataCrc() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return (short) 0;
        }
        return CryptoUtil.CRC16(bArr, (short) 0);
    }

    public int getDataLen() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    @Override // com.jieli.jl_rcsp.model.data.DataParams
    public String toString() {
        return "SendParams{data=" + CHexConver.bytesToStr(this.data) + ", dataType=" + getDataType() + ", version=" + getVersion() + ", sendLimit=" + getSendLimit() + ", receiveLimit=" + getReceiveLimit() + '}';
    }
}
