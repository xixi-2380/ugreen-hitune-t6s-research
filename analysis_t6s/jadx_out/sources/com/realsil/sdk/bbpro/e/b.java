package com.realsil.sdk.bbpro.e;

import androidx.appcompat.widget.d1;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25424b;

    public b(int i3, int i10) {
        this.f25424b = i3;
        this.f25423a = i10;
    }

    public static b a(byte[] bArr) {
        if ((bArr != null ? bArr.length : 0) < 3) {
            return null;
        }
        return new b(((bArr[1] & 255) | (bArr[2] << 8)) & 65535, bArr[0] & 255);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LowLatencyLevelReport{");
        Locale locale = Locale.US;
        return d1.p(d1.l(this.f25424b, this.f25423a, "\n\tlatencyValue=", ", currentLatencyLevel=", " }"), "\n}", sb2);
    }
}
