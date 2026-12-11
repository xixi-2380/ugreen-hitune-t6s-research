package com.realsil.sdk.bbpro.g;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.llapt.LlAptBrightnessStatus;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25515b;
    public short c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f25516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short f25517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25518f;

    public c(byte b10, byte b11, short s10, byte b12, short s11, boolean z10) {
        this.f25514a = b10;
        this.f25515b = b11;
        this.c = s10;
        this.f25516d = b12;
        this.f25517e = s11;
        this.f25518f = z10;
    }

    public static c a(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            F6.b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return new c(byteBufferWrap.get(), byteBufferWrap.get(), byteBufferWrap.getShort(), byteBufferWrap.get(), byteBufferWrap.getShort(), bArr.length >= 8 && (byteBufferWrap.get() & 1) == 1);
    }

    public boolean b() {
        return this.f25514a == 0;
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\n\tresult=0x%02X, L=(%d/%d), R=(%d/%d), rwsSyncEnabled=%b", new Object[]{Byte.valueOf(this.f25514a), Byte.valueOf(this.f25515b), Short.valueOf(this.c), Byte.valueOf(this.f25516d), Short.valueOf(this.f25517e), Boolean.valueOf(this.f25518f)}, new StringBuilder("SetLlAptBrightnessRsp {"), "\n}");
    }

    public LlAptBrightnessStatus a() {
        return new LlAptBrightnessStatus(this.f25515b, this.f25516d, this.c, this.f25517e, this.f25518f);
    }
}
