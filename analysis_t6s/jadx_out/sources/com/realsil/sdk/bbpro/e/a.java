package com.realsil.sdk.bbpro.e;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25421b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25422d;

    public a(boolean z10, int i3, int i10, int i11) {
        this.f25420a = z10;
        this.f25421b = i3;
        this.c = i10;
        this.f25422d = i11;
    }

    public static a a(byte[] bArr) {
        int i3;
        int i10;
        int length = bArr != null ? bArr.length : 0;
        if (length < 1) {
            return null;
        }
        boolean z10 = bArr[0] == 1;
        int i11 = length >= 3 ? ((bArr[2] << 8) | (bArr[1] & 255)) & 65535 : 0;
        if (length >= 5) {
            i3 = bArr[3] & 255;
            i10 = bArr[4] & 255;
        } else {
            i3 = -1;
            i10 = -1;
        }
        return new a(z10, i11, i3, i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LowLatencyInfo{");
        Locale locale = Locale.US;
        boolean z10 = this.f25420a;
        int i3 = this.f25421b;
        int i10 = this.c;
        int i11 = this.f25422d;
        StringBuilder sb3 = new StringBuilder("\n\tenabled=");
        sb3.append(z10);
        sb3.append(", latencyValue=");
        sb3.append(i3);
        sb3.append(", maxLatencyLevel=");
        return d1.p(o.q(sb3, i10, ", currentLatencyLevel=", i11, " }"), "\n}", sb2);
    }
}
