package com.realsil.sdk.bbpro.g;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25519a;

    public d(byte b10) {
        this.f25519a = b10;
    }

    public static d a(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            F6.b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return new d(byteBufferWrap.get());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SetLlAptScenarioChooseResultRsp {");
        Locale locale = Locale.US;
        sb2.append("\n\tresult=" + (this.f25519a == 0));
        sb2.append("\n}");
        return sb2.toString();
    }

    public boolean a() {
        return this.f25519a == 0;
    }
}
