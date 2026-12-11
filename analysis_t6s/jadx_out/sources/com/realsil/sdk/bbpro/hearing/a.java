package com.realsil.sdk.bbpro.hearing;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25523b;

    public a(byte b10, int i3) {
        this.f25522a = b10;
        this.f25523b = i3;
    }

    public static a a(byte[] bArr) {
        if ((bArr != null ? bArr.length : 0) < 2) {
            return null;
        }
        return new a(bArr[0], bArr[1] & 255);
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\n\tmode=%02X, activeGroupIndex=%d }", new Object[]{Byte.valueOf(this.f25522a), Integer.valueOf(this.f25523b)}, new StringBuilder("ListeningModeStateReport{"), "\n}");
    }
}
