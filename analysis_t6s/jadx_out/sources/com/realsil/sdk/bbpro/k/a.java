package com.realsil.sdk.bbpro.k;

import com.realsil.sdk.bbpro.model.DeviceStatusInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25567b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f25568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25572h;

    public a(byte b10, byte b11, byte b12, byte b13, int i3, int i10, boolean z10, int i11) {
        this.f25566a = b10;
        this.f25567b = b11;
        this.c = b12;
        this.f25568d = b13;
        this.f25569e = i3;
        this.f25570f = i10;
        this.f25571g = z10;
        this.f25572h = i11;
    }

    public static a a(byte[] bArr) {
        byte b10;
        boolean z10 = false;
        int length = bArr != null ? bArr.length : 0;
        if (length < 5) {
            return null;
        }
        int i3 = length;
        byte b11 = bArr[0];
        byte b12 = bArr[1];
        byte b13 = bArr[2];
        byte b14 = (byte) ((b13 & Mmi.AU_MMI_START_ROLESWAP) >> 4);
        byte b15 = (byte) (b13 & 15);
        byte b16 = bArr[3];
        byte b17 = bArr[4];
        if (i3 >= 6) {
            byte b18 = bArr[5];
            z10 = (b18 & 255) != 255;
            b10 = b18;
        } else {
            b10 = 0;
        }
        return new a(b11, b12, b14, b15, b16, b17, z10, b10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BudInfoReportEvent{");
        Locale locale = Locale.US;
        sb2.append(String.format(locale, "\n\tbudType=%02X, activeBud=%02X", Byte.valueOf(this.f25566a), Byte.valueOf(this.f25567b)));
        sb2.append(String.format(locale, "\n\tLCH: channel=%02X, battery=%d(0x%02X) }", Byte.valueOf(this.c), Integer.valueOf(this.f25569e), Integer.valueOf(this.f25569e)));
        sb2.append(String.format(locale, "\n\tRCH: channel=%02X, battery=%d(0x%02X) }", Byte.valueOf(this.f25568d), Integer.valueOf(this.f25570f), Integer.valueOf(this.f25570f)));
        if (this.f25571g) {
            sb2.append(String.format(locale, "\n\tCASE: battery=%d(0x%02X) }", Integer.valueOf(this.f25572h), Integer.valueOf(this.f25572h)));
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public DeviceStatusInfo a() {
        return new DeviceStatusInfo(this.f25566a, this.f25567b, this.c, this.f25569e, this.f25568d, this.f25570f, this.f25571g, this.f25572h);
    }
}
