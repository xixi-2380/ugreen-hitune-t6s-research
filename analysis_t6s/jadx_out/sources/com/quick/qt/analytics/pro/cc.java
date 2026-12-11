package com.quick.qt.analytics.pro;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class cc extends cj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final int f24177a = -65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final int f24178b = -2147418112;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final co f24179h = new co();
    protected boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f24180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f24181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f24182f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f24183i;
    private byte[] j;
    private byte[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f24184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f24185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f24186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f24187o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f24188p;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements cl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected boolean f24189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f24190b;
        protected int c;

        public a() {
            this(false, true);
        }

        @Override // com.quick.qt.analytics.pro.cl
        public cj a(cx cxVar) {
            cc ccVar = new cc(cxVar, this.f24189a, this.f24190b);
            int i3 = this.c;
            if (i3 != 0) {
                ccVar.c(i3);
            }
            return ccVar;
        }

        public a(boolean z10, boolean z11) {
            this(z10, z11, 0);
        }

        public a(boolean z10, boolean z11, int i3) {
            this.f24189a = z10;
            this.f24190b = z11;
            this.c = i3;
        }
    }

    public cc(cx cxVar) {
        this(cxVar, false, true);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public ByteBuffer A() throws bq {
        int iW = w();
        d(iW);
        if (this.f24226g.h() >= iW) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f24226g.f(), this.f24226g.g(), iW);
            this.f24226g.a(iW);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iW];
        this.f24226g.d(bArr, 0, iW);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void b() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void c() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void d() throws bq {
        a((byte) 0);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public ch h() throws bq {
        int iW = w();
        if (iW < 0) {
            if ((f24177a & iW) == f24178b) {
                return new ch(z(), (byte) (iW & 255), w());
            }
            throw new ck(4, "Bad version in readMessageBegin");
        }
        if (this.c) {
            throw new ck(4, "Missing version in readMessageBegin, old client?");
        }
        return new ch(b(iW), u(), w());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public co j() {
        return f24179h;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public ce l() throws bq {
        byte bU = u();
        return new ce("", bU, bU == 0 ? (short) 0 : v());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public cg n() throws bq {
        return new cg(u(), u(), w());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public cf p() throws bq {
        return new cf(u(), w());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public cn r() throws bq {
        return new cn(u(), w());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public boolean t() throws bq {
        return u() == 1;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public byte u() throws bq {
        if (this.f24226g.h() < 1) {
            a(this.f24185m, 0, 1);
            return this.f24185m[0];
        }
        byte b10 = this.f24226g.f()[this.f24226g.g()];
        this.f24226g.a(1);
        return b10;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public short v() throws bq {
        int iG;
        byte[] bArrF = this.f24186n;
        if (this.f24226g.h() >= 2) {
            bArrF = this.f24226g.f();
            iG = this.f24226g.g();
            this.f24226g.a(2);
        } else {
            a(this.f24186n, 0, 2);
            iG = 0;
        }
        return (short) ((bArrF[iG + 1] & 255) | ((bArrF[iG] & 255) << 8));
    }

    @Override // com.quick.qt.analytics.pro.cj
    public int w() throws bq {
        int iG;
        byte[] bArrF = this.f24187o;
        if (this.f24226g.h() >= 4) {
            bArrF = this.f24226g.f();
            iG = this.f24226g.g();
            this.f24226g.a(4);
        } else {
            a(this.f24187o, 0, 4);
            iG = 0;
        }
        return (bArrF[iG + 3] & 255) | ((bArrF[iG] & 255) << 24) | ((bArrF[iG + 1] & 255) << 16) | ((bArrF[iG + 2] & 255) << 8);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public long x() throws bq {
        int iG;
        byte[] bArrF = this.f24188p;
        if (this.f24226g.h() >= 8) {
            bArrF = this.f24226g.f();
            iG = this.f24226g.g();
            this.f24226g.a(8);
        } else {
            a(this.f24188p, 0, 8);
            iG = 0;
        }
        return ((long) (bArrF[iG + 7] & 255)) | (((long) (bArrF[iG] & 255)) << 56) | (((long) (bArrF[iG + 1] & 255)) << 48) | (((long) (bArrF[iG + 2] & 255)) << 40) | (((long) (bArrF[iG + 3] & 255)) << 32) | (((long) (bArrF[iG + 4] & 255)) << 24) | (((long) (bArrF[iG + 5] & 255)) << 16) | (((long) (bArrF[iG + 6] & 255)) << 8);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public double y() throws bq {
        return Double.longBitsToDouble(x());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public String z() throws bq {
        int iW = w();
        if (this.f24226g.h() < iW) {
            return b(iW);
        }
        try {
            String str = new String(this.f24226g.f(), this.f24226g.g(), iW, "UTF-8");
            this.f24226g.a(iW);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new bq("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public cc(cx cxVar, boolean z10, boolean z11) {
        super(cxVar);
        this.f24182f = false;
        this.f24183i = new byte[1];
        this.j = new byte[2];
        this.k = new byte[4];
        this.f24184l = new byte[8];
        this.f24185m = new byte[1];
        this.f24186n = new byte[2];
        this.f24187o = new byte[4];
        this.f24188p = new byte[8];
        this.c = z10;
        this.f24180d = z11;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(co coVar) {
    }

    public String b(int i3) throws bq {
        try {
            d(i3);
            byte[] bArr = new byte[i3];
            this.f24226g.d(bArr, 0, i3);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new bq("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public void c(int i3) {
        this.f24181e = i3;
        this.f24182f = true;
    }

    public void d(int i3) throws bq {
        if (i3 < 0) {
            throw new ck(B.b(i3, "Negative length: "));
        }
        if (this.f24182f) {
            int i10 = this.f24181e - i3;
            this.f24181e = i10;
            if (i10 < 0) {
                throw new ck(B.b(i3, "Message length exceeded: "));
            }
        }
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(ch chVar) throws bq {
        if (this.f24180d) {
            a(f24178b | chVar.f24222b);
            a(chVar.f24221a);
            a(chVar.c);
        } else {
            a(chVar.f24221a);
            a(chVar.f24222b);
            a(chVar.c);
        }
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(ce ceVar) throws bq {
        a(ceVar.f24216b);
        a(ceVar.c);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(cg cgVar) throws bq {
        a(cgVar.f24219a);
        a(cgVar.f24220b);
        a(cgVar.c);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(cf cfVar) throws bq {
        a(cfVar.f24217a);
        a(cfVar.f24218b);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(cn cnVar) throws bq {
        a(cnVar.f24235a);
        a(cnVar.f24236b);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(boolean z10) throws bq {
        a(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void e() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void f() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void g() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void i() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void k() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void m() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void o() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void q() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void s() {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(byte b10) throws bq {
        byte[] bArr = this.f24183i;
        bArr[0] = b10;
        this.f24226g.b(bArr, 0, 1);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(short s10) throws bq {
        byte[] bArr = this.j;
        bArr[0] = (byte) ((s10 >> 8) & 255);
        bArr[1] = (byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        this.f24226g.b(bArr, 0, 2);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(int i3) throws bq {
        byte[] bArr = this.k;
        bArr[0] = (byte) ((i3 >> 24) & 255);
        bArr[1] = (byte) ((i3 >> 16) & 255);
        bArr[2] = (byte) ((i3 >> 8) & 255);
        bArr[3] = (byte) (i3 & 255);
        this.f24226g.b(bArr, 0, 4);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(long j) throws bq {
        byte[] bArr = this.f24184l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f24226g.b(bArr, 0, 8);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(double d10) throws bq {
        a(Double.doubleToLongBits(d10));
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(String str) throws bq {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes.length);
            this.f24226g.b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bq("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(ByteBuffer byteBuffer) throws bq {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        a(iLimit);
        this.f24226g.b(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), iLimit);
    }

    private int a(byte[] bArr, int i3, int i10) throws bq {
        d(i10);
        return this.f24226g.d(bArr, i3, i10);
    }
}
