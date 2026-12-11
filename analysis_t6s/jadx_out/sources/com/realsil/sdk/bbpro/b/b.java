package com.realsil.sdk.bbpro.b;

import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25262a;

    public b(int i3) {
        this.f25262a = i3;
    }

    public static b a(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            F6.b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return new b(byteBufferWrap.get());
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\n\ttime=0x%02X(%d)", new Object[]{Integer.valueOf(this.f25262a), Integer.valueOf(this.f25262a)}, new StringBuilder("AptPowerOnDelayTimeEvent {"), "\n}");
    }

    public int a() {
        return this.f25262a;
    }
}
