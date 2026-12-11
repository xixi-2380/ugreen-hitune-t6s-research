package com.realsil.sdk.bbpro.vp;

import F6.b;
import androidx.media3.common.d;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class VpToneVolumeLevelSetRsp {
    public byte leftCurVolumeLevel;
    public int leftMaxVolumeLevel;
    public int leftMinVolumeLevel;
    public byte rightCurVolumeLevel;
    public int rightMaxVolumeLevel;
    public int rightMinVolumeLevel;
    public boolean rwsSyncEnabled;
    public boolean rwsSyncSupported;
    public int status;

    public VpToneVolumeLevelSetRsp(int i3, int i10, int i11, byte b10, int i12, int i13, byte b11, boolean z10, boolean z11) {
        this.status = i3;
        this.leftMinVolumeLevel = i10;
        this.leftMaxVolumeLevel = i11;
        this.leftCurVolumeLevel = b10;
        this.rightMinVolumeLevel = i12;
        this.rightMaxVolumeLevel = i13;
        this.rightCurVolumeLevel = b11;
        this.rwsSyncSupported = z10;
        this.rwsSyncEnabled = z11;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031 A[PHI: r0
  0x0031: PHI (r0v2 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v5 boolean) binds: [B:7:0x0025, B:9:0x002b, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    public static VpToneVolumeLevelSetRsp parse(byte[] bArr) {
        boolean z10;
        if (bArr == null || bArr.length < 7) {
            b.i("invalid packet");
            return null;
        }
        boolean z11 = false;
        byte b10 = bArr[0];
        int i3 = bArr[1] & 255;
        int i10 = bArr[2] & 255;
        byte b11 = bArr[3];
        int i11 = bArr[4] & 255;
        int i12 = bArr[5] & 255;
        byte b12 = bArr[6];
        if (bArr.length >= 8) {
            byte b13 = bArr[7];
            if ((b13 & 255) == 255) {
                z10 = z11;
            } else if ((b13 & 1) == 1) {
                z11 = true;
                z10 = z11;
            } else {
                z10 = false;
                z11 = true;
            }
        } else {
            z10 = z11;
        }
        return new VpToneVolumeLevelSetRsp(b10, i3, i10, b11, i11, i12, b12, z11, z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(Locale.US, "VpToneVolumeLevelSetRsp { status=0x%02X", Integer.valueOf(this.status)));
        if (this.rwsSyncSupported) {
            sb2.append("\n\trwsSyncEnabled=" + this.rwsSyncEnabled);
        } else {
            sb2.append("\n\trwsSyncSupported=" + Boolean.FALSE);
        }
        byte b10 = this.leftCurVolumeLevel;
        int i3 = this.leftMinVolumeLevel;
        int i10 = this.leftMaxVolumeLevel;
        StringBuilder sbL = d.l(b10, i3, "\n\tL=", "/(", "~");
        sbL.append(i10);
        sbL.append(")");
        sb2.append(sbL.toString());
        byte b11 = this.rightCurVolumeLevel;
        int i11 = this.rightMinVolumeLevel;
        int i12 = this.rightMaxVolumeLevel;
        StringBuilder sbL2 = d.l(b11, i11, "\n\tR=", "/(", "~");
        sbL2.append(i12);
        sbL2.append(")");
        sb2.append(sbL2.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public VpVolumeInfo toVpVolumeInfo() {
        return new VpVolumeInfo(this.leftMinVolumeLevel, this.leftMaxVolumeLevel, this.leftCurVolumeLevel, this.rightMinVolumeLevel, this.rightMaxVolumeLevel, this.rightCurVolumeLevel, this.rwsSyncSupported, this.rwsSyncEnabled);
    }
}
