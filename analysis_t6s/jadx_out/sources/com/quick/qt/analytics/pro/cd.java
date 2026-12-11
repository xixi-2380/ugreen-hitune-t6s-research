package com.quick.qt.analytics.pro;

import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class cd extends cj {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final co f24191d = new co("");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ce f24192e = new ce("", (byte) 0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f24193f = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f24194h = -126;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte f24195i = 1;
    private static final byte j = 31;
    private static final byte k = -32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f24196l = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f24197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f24198b;
    byte[] c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private bi f24199m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short f24200n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ce f24201o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f24202p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f24203q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f24204r;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte f24206a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final byte f24207b = 2;
        public static final byte c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final byte f24208d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte f24209e = 5;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte f24210f = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final byte f24211g = 7;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final byte f24212h = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final byte f24213i = 9;
        public static final byte j = 10;
        public static final byte k = 11;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final byte f24214l = 12;

        private b() {
        }
    }

    public cd(cx cxVar, long j2) {
        super(cxVar);
        this.f24199m = new bi(15);
        this.f24200n = (short) 0;
        this.f24201o = null;
        this.f24202p = null;
        this.f24197a = new byte[5];
        this.f24198b = new byte[10];
        this.f24204r = new byte[1];
        this.c = new byte[1];
        this.f24203q = j2;
    }

    private int E() throws bq {
        int i3 = 0;
        if (this.f24226g.h() >= 5) {
            byte[] bArrF = this.f24226g.f();
            int iG = this.f24226g.g();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                byte b10 = bArrF[iG + i3];
                i10 |= (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) << i11;
                if ((b10 & 128) != 128) {
                    this.f24226g.a(i3 + 1);
                    return i10;
                }
                i11 += 7;
                i3++;
            }
        } else {
            int i12 = 0;
            while (true) {
                byte bU = u();
                i3 |= (bU & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) << i12;
                if ((bU & 128) != 128) {
                    return i3;
                }
                i12 += 7;
            }
        }
    }

    private long F() throws bq {
        int i3 = 0;
        long j2 = 0;
        if (this.f24226g.h() >= 10) {
            byte[] bArrF = this.f24226g.f();
            int iG = this.f24226g.g();
            long j3 = 0;
            int i10 = 0;
            while (true) {
                byte b10 = bArrF[iG + i3];
                j3 |= ((long) (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT)) << i10;
                if ((b10 & 128) != 128) {
                    this.f24226g.a(i3 + 1);
                    return j3;
                }
                i10 += 7;
                i3++;
            }
        } else {
            while (true) {
                byte bU = u();
                j2 |= ((long) (bU & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT)) << i3;
                if ((bU & 128) != 128) {
                    return j2;
                }
                i3 += 7;
            }
        }
    }

    private int c(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    private long d(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    private int g(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public ByteBuffer A() throws bq {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[iE];
        this.f24226g.d(bArr, 0, iE);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void B() {
        this.f24199m.c();
        this.f24200n = (short) 0;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void b() throws bq {
        this.f24200n = this.f24199m.a();
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void e() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void f() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public ch h() throws bq {
        byte bU = u();
        if (bU != -126) {
            throw new ck("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(bU));
        }
        byte bU2 = u();
        byte b10 = (byte) (bU2 & j);
        if (b10 != 1) {
            throw new ck(B.b(b10, "Expected version 1 but got "));
        }
        return new ch(z(), (byte) ((bU2 >> 5) & 3), E());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public co j() throws bq {
        this.f24199m.a(this.f24200n);
        this.f24200n = (short) 0;
        return f24191d;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void k() throws bq {
        this.f24200n = this.f24199m.a();
    }

    @Override // com.quick.qt.analytics.pro.cj
    public ce l() throws bq {
        byte bU = u();
        if (bU == 0) {
            return f24192e;
        }
        short s10 = (short) ((bU & Mmi.AU_MMI_START_ROLESWAP) >> 4);
        byte b10 = (byte) (bU & 15);
        ce ceVar = new ce("", d(b10), s10 == 0 ? v() : (short) (this.f24200n + s10));
        if (c(bU)) {
            this.f24202p = b10 == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f24200n = ceVar.c;
        return ceVar;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public cg n() throws bq {
        int iE = E();
        byte bU = iE == 0 ? (byte) 0 : u();
        return new cg(d((byte) (bU >> 4)), d((byte) (bU & 15)), iE);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public cf p() throws bq {
        byte bU = u();
        int iE = (bU >> 4) & 15;
        if (iE == 15) {
            iE = E();
        }
        return new cf(d(bU), iE);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public cn r() throws bq {
        return new cn(p());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public boolean t() throws bq {
        Boolean bool = this.f24202p;
        if (bool == null) {
            return u() == 1;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.f24202p = null;
        return zBooleanValue;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public byte u() throws bq {
        if (this.f24226g.h() <= 0) {
            this.f24226g.d(this.c, 0, 1);
            return this.c[0];
        }
        byte b10 = this.f24226g.f()[this.f24226g.g()];
        this.f24226g.a(1);
        return b10;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public short v() throws bq {
        return (short) g(E());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public int w() throws bq {
        return g(E());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public long x() throws bq {
        return d(F());
    }

    @Override // com.quick.qt.analytics.pro.cj
    public double y() throws bq {
        byte[] bArr = new byte[8];
        this.f24226g.d(bArr, 0, 8);
        return Double.longBitsToDouble(a(bArr));
    }

    @Override // com.quick.qt.analytics.pro.cj
    public String z() throws bq {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return "";
        }
        try {
            if (this.f24226g.h() < iE) {
                return new String(e(iE), "UTF-8");
            }
            String str = new String(this.f24226g.f(), this.f24226g.g(), iE, "UTF-8");
            this.f24226g.a(iE);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new bq("UTF-8 not supported!");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements cl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f24205a;

        public a() {
            this.f24205a = -1L;
        }

        @Override // com.quick.qt.analytics.pro.cl
        public cj a(cx cxVar) {
            return new cd(cxVar, this.f24205a);
        }

        public a(int i3) {
            this.f24205a = i3;
        }
    }

    private void b(int i3) throws bq {
        int i10 = 0;
        while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
            this.f24197a[i10] = (byte) ((i3 & 127) | 128);
            i3 >>>= 7;
            i10++;
        }
        byte[] bArr = this.f24197a;
        bArr[i10] = (byte) i3;
        this.f24226g.b(bArr, 0, i10 + 1);
    }

    private long c(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    private byte[] e(int i3) throws bq {
        if (i3 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i3];
        this.f24226g.d(bArr, 0, i3);
        return bArr;
    }

    private void f(int i3) throws ck {
        if (i3 < 0) {
            throw new ck(B.b(i3, "Negative length: "));
        }
        long j2 = this.f24203q;
        if (j2 != -1 && i3 > j2) {
            throw new ck(B.b(i3, "Length exceeded max allowed: "));
        }
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(ch chVar) throws bq {
        b((byte) -126);
        d(((chVar.f24222b << 5) & (-32)) | 1);
        b(chVar.c);
        a(chVar.f24221a);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void d() throws bq {
        b((byte) 0);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void g() throws bq {
    }

    private void d(int i3) throws bq {
        b((byte) i3);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void c() throws bq {
    }

    private boolean c(byte b10) {
        int i3 = b10 & 15;
        return i3 == 1 || i3 == 2;
    }

    private byte d(byte b10) throws ck {
        byte b11 = (byte) (b10 & 15);
        switch (b11) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                throw new ck(B.b(b11, "don't know what type: "));
        }
    }

    private void b(long j2) throws bq {
        int i3 = 0;
        while (((-128) & j2) != 0) {
            this.f24198b[i3] = (byte) ((127 & j2) | 128);
            j2 >>>= 7;
            i3++;
        }
        byte[] bArr = this.f24198b;
        bArr[i3] = (byte) j2;
        this.f24226g.b(bArr, 0, i3 + 1);
    }

    private byte e(byte b10) {
        return f24193f[b10];
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(co coVar) throws bq {
        this.f24199m.a(this.f24200n);
        this.f24200n = (short) 0;
    }

    private void b(byte b10) throws bq {
        byte[] bArr = this.f24204r;
        bArr[0] = b10;
        this.f24226g.b(bArr);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(ce ceVar) throws bq {
        if (ceVar.f24216b == 2) {
            this.f24201o = ceVar;
        } else {
            a(ceVar, (byte) -1);
        }
    }

    public cd(cx cxVar) {
        this(cxVar, -1L);
    }

    private void a(ce ceVar, byte b10) throws bq {
        if (b10 == -1) {
            b10 = e(ceVar.f24216b);
        }
        short s10 = ceVar.c;
        short s11 = this.f24200n;
        if (s10 > s11 && s10 - s11 <= 15) {
            d(b10 | ((s10 - s11) << 4));
        } else {
            b(b10);
            a(ceVar.c);
        }
        this.f24200n = ceVar.c;
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(cg cgVar) throws bq {
        int i3 = cgVar.c;
        if (i3 == 0) {
            d(0);
            return;
        }
        b(i3);
        d(e(cgVar.f24220b) | (e(cgVar.f24219a) << 4));
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void i() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void m() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void o() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void q() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void s() throws bq {
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(cf cfVar) throws bq {
        a(cfVar.f24217a, cfVar.f24218b);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(cn cnVar) throws bq {
        a(cnVar.f24235a, cnVar.f24236b);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(boolean z10) throws bq {
        ce ceVar = this.f24201o;
        if (ceVar != null) {
            a(ceVar, z10 ? (byte) 1 : (byte) 2);
            this.f24201o = null;
        } else {
            b(z10 ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(byte b10) throws bq {
        b(b10);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(short s10) throws bq {
        b(c((int) s10));
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(int i3) throws bq {
        b(c(i3));
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(long j2) throws bq {
        b(c(j2));
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(double d10) throws bq {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        a(Double.doubleToLongBits(d10), bArr, 0);
        this.f24226g.b(bArr);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(String str) throws bq {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bq("UTF-8 not supported!");
        }
    }

    @Override // com.quick.qt.analytics.pro.cj
    public void a(ByteBuffer byteBuffer) throws bq {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        a(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), iLimit);
    }

    private void a(byte[] bArr, int i3, int i10) throws bq {
        b(i10);
        this.f24226g.b(bArr, i3, i10);
    }

    public void a(byte b10, int i3) throws bq {
        if (i3 <= 14) {
            d(e(b10) | (i3 << 4));
        } else {
            d(e(b10) | Mmi.AU_MMI_START_ROLESWAP);
            b(i3);
        }
    }

    private void a(long j2, byte[] bArr, int i3) {
        bArr[i3] = (byte) (j2 & 255);
        bArr[i3 + 1] = (byte) ((j2 >> 8) & 255);
        bArr[i3 + 2] = (byte) ((j2 >> 16) & 255);
        bArr[i3 + 3] = (byte) ((j2 >> 24) & 255);
        bArr[i3 + 4] = (byte) ((j2 >> 32) & 255);
        bArr[i3 + 5] = (byte) ((j2 >> 40) & 255);
        bArr[i3 + 6] = (byte) ((j2 >> 48) & 255);
        bArr[i3 + 7] = (byte) ((j2 >> 56) & 255);
    }

    private long a(byte[] bArr) {
        return ((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (255 & ((long) bArr[0]));
    }
}
