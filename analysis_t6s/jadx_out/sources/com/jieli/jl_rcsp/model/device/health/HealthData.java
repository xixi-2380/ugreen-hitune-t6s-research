package com.jieli.jl_rcsp.model.device.health;

import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HealthData {
    public byte[] data;
    public byte subMask;
    public int type;
    public int version;

    public HealthData(int i3, byte b10, byte[] bArr, int i10) {
        this.type = i3;
        this.subMask = b10;
        this.data = bArr;
        this.version = i10;
    }

    public String toString() {
        return "healthData : type=" + this.type + ", subMask=" + ((int) this.subMask) + ",version=" + this.version + ", data=" + CHexConver.byte2HexStr(this.data);
    }
}
