package com.realsil.sdk.bbpro.b;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.apt.AptVolumeStatus;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25266b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25268e;

    public d(byte b10, int i3, int i10, int i11, int i12) {
        this.f25265a = b10;
        this.f25266b = i3;
        this.c = i10;
        this.f25267d = i11;
        this.f25268e = i12;
    }

    public static d a(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            F6.b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = byteBufferWrap.get();
        byte b11 = byteBufferWrap.get();
        short s10 = byteBufferWrap.getShort();
        byte b12 = byteBufferWrap.get();
        short s11 = byteBufferWrap.getShort();
        if (b11 == -1) {
            b11 = 0;
        }
        if (s10 == -1) {
            s10 = 0;
        }
        if (b12 == -1) {
            b12 = 0;
        }
        return new d(b10, b11, s10, b12, s11 == -1 ? (short) 0 : s11);
    }

    public boolean b() {
        return this.f25265a == 0;
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\n\tresult=0x%02X, L=(%d/%d), R=(%d/%d)", new Object[]{Byte.valueOf(this.f25265a), Integer.valueOf(this.f25266b), Integer.valueOf(this.c), Integer.valueOf(this.f25267d), Integer.valueOf(this.f25268e)}, new StringBuilder("SetAptVolumeRsp {"), "\n}");
    }

    public AptVolumeStatus a() {
        return new AptVolumeStatus(this.f25266b, this.c, this.f25267d, this.f25268e);
    }
}
