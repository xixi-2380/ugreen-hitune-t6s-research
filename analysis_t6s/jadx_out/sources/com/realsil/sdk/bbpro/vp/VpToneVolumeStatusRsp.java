package com.realsil.sdk.bbpro.vp;

import F6.b;
import androidx.media3.common.d;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class VpToneVolumeStatusRsp {
    public byte leftCurVolumeLevel;
    public int leftMaxVolumeLevel;
    public int leftMinVolumeLevel;
    public byte rightCurVolumeLevel;
    public int rightMaxVolumeLevel;
    public int rightMinVolumeLevel;
    public boolean rwsSyncEnabled;
    public boolean rwsSyncSupported;

    public VpToneVolumeStatusRsp(int i3, int i10, byte b10, int i11, int i12, byte b11, boolean z10, boolean z11) {
        this.leftMinVolumeLevel = i3;
        this.leftMaxVolumeLevel = i10;
        this.leftCurVolumeLevel = b10;
        this.rightMinVolumeLevel = i11;
        this.rightMaxVolumeLevel = i12;
        this.rightCurVolumeLevel = b11;
        this.rwsSyncSupported = z10;
        this.rwsSyncEnabled = z11;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public static VpToneVolumeStatusRsp parse(byte[] bArr) {
        boolean z10;
        boolean z11;
        if (bArr == null || bArr.length < 6) {
            b.i("invalid packet");
            return null;
        }
        int i3 = bArr[0] & 255;
        int i10 = bArr[1] & 255;
        byte b10 = bArr[2];
        int i11 = bArr[3] & 255;
        int i12 = bArr[4] & 255;
        byte b11 = bArr[5];
        if (bArr.length >= 7) {
            byte b12 = bArr[6];
            if ((b12 & 255) == 255) {
                z10 = false;
            } else if ((b12 & 1) == 1) {
                z10 = true;
            } else {
                z11 = false;
                z10 = true;
            }
            z11 = z10;
        } else {
            z10 = false;
            z11 = z10;
        }
        return new VpToneVolumeStatusRsp(i3, i10, b10, i11, i12, b11, z10, z11);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VpToneVolumeStatusRsp {");
        if (this.rwsSyncSupported) {
            sb2.append("\n\trwsSyncEnabled=" + this.rwsSyncEnabled);
        } else {
            sb2.append("\n\trwsSyncSupported=" + Boolean.FALSE);
        }
        Locale locale = Locale.US;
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
