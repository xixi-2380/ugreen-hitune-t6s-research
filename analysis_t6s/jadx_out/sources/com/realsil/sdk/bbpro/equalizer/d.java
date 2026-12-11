package com.realsil.sdk.bbpro.equalizer;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25501b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25502d;

    public d(int i3, int i10, int i11, int i12) {
        this.f25500a = i3;
        this.f25501b = i10;
        this.c = i11;
        this.f25502d = i12;
    }

    public static d a(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            F6.b.i("invalid params");
            return null;
        }
        return new d(1, 0, bArr[0], bArr.length >= 2 ? bArr[1] : (byte) 254);
    }

    public static d b(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            F6.b.i("invalid params");
            return null;
        }
        int length = bArr.length;
        return new d(0, length >= 2 ? bArr[1] : (byte) 0, bArr[0], length >= 3 ? bArr[2] : (byte) 254);
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\n\teqType=0x%02X, eqMode=0x%02X, eqIndex=%d, scene=%d", new Object[]{Integer.valueOf(this.f25500a), Integer.valueOf(this.f25501b), Integer.valueOf(this.c), Integer.valueOf(this.f25502d)}, new StringBuilder("EqIndexEvent {"), "\n}");
    }

    public EqEntryIndex a() {
        return new EqEntryIndex(this.f25500a, this.f25501b, this.c, this.f25502d);
    }
}
