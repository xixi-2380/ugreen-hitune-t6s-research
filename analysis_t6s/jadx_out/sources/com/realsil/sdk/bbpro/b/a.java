package com.realsil.sdk.bbpro.b;

import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25261b;

    public a(byte b10, byte b11) {
        this.f25260a = b10;
        this.f25261b = b11;
    }

    public static a a(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            F6.b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return new a(byteBufferWrap.get(), byteBufferWrap.get());
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\n\tstatus=0x%02X, state=0x%02X", new Object[]{Byte.valueOf(this.f25260a), Byte.valueOf(this.f25261b)}, new StringBuilder("AptNrOnOffEvent {"), "\n}");
    }

    public boolean a() {
        return this.f25261b == 1;
    }
}
