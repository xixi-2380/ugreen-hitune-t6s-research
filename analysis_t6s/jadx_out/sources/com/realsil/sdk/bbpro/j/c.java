package com.realsil.sdk.bbpro.j;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final c c = new c(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25561b;

    public c(int i3, int i10) {
        this.f25560a = i3;
        this.f25561b = i10;
    }

    public int a() {
        return this.f25560a;
    }

    public int b() {
        return this.f25561b;
    }

    public String toString() {
        return String.format(Locale.US, "CmdSetInfo{ cmdSetVersion=0x%04X, eqSpecVersion=0x%04X }", Integer.valueOf(this.f25560a), Integer.valueOf(this.f25561b));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    public static c a(byte[] bArr) {
        int length = bArr.length;
        int i3 = 1;
        int i10 = 0;
        if (bArr[1] == 0) {
            int i11 = length >= 4 ? ((bArr[2] << 8) | (bArr[3] & 255)) & 65535 : 0;
            if (length >= 6) {
                i3 = ((bArr[5] & 255) | (bArr[4] << 8)) & 65535;
            } else if (i11 == 0 || i11 == 1) {
                i3 = 0;
            } else if (i11 != 256) {
                if (i11 == 257) {
                    i3 = 2;
                } else if (i11 == 258) {
                    i3 = 3;
                } else if (i11 == 259) {
                    i3 = 4;
                } else if (i11 == 260) {
                    i10 = i11;
                    i3 = 5;
                } else {
                    i3 = 0;
                }
            }
            i10 = i11;
        } else {
            i3 = 0;
        }
        return new c(i10, i3);
    }
}
