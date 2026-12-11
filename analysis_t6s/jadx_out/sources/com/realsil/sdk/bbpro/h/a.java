package com.realsil.sdk.bbpro.h;

import F6.b;
import com.realsil.sdk.bbpro.multilink.MultiLinkInfo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25521a;

    public a(int i3) {
        this.f25521a = i3;
    }

    public static a a(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return new a(byteBufferWrap.get() & 255);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetMultiLinkConnNumRsp {");
        Locale locale = Locale.US;
        sb2.append("\n\tconnNum=" + this.f25521a);
        sb2.append("\n}");
        return sb2.toString();
    }

    public MultiLinkInfo a() {
        MultiLinkInfo multiLinkInfo = new MultiLinkInfo();
        multiLinkInfo.setConnNum(this.f25521a);
        return multiLinkInfo;
    }
}
