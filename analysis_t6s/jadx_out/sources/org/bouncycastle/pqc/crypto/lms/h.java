package org.bouncycastle.pqc.crypto.lms;

import com.swmansion.rnscreens.Y;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.WeakHashMap;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g f36597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final g[] f36598m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f36599b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f36600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakHashMap f36603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.bouncycastle.crypto.d f36605i;
    public int j;
    public i k;

    static {
        g gVar = new g(1);
        f36597l = gVar;
        g[] gVarArr = new g[129];
        f36598m = gVarArr;
        gVarArr[1] = gVar;
        int i3 = 2;
        while (true) {
            g[] gVarArr2 = f36598m;
            if (i3 >= gVarArr2.length) {
                return;
            }
            gVarArr2[i3] = new g(i3);
            i3++;
        }
    }

    public h(h hVar, int i3, int i10) {
        super(true);
        k kVar = hVar.c;
        this.c = kVar;
        this.f36600d = hVar.f36600d;
        this.j = i3;
        this.f36599b = hVar.f36599b;
        this.f36601e = i10;
        this.f36602f = hVar.f36602f;
        this.f36604h = 1 << kVar.f36619b;
        this.f36603g = hVar.f36603g;
        this.f36605i = a.a(kVar.c);
        this.k = hVar.k;
    }

    public static h e(Object obj) {
        Throwable th;
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("expected version 0 lms private key");
            }
            k kVar = (k) ((HashMap) k.f36617i).get(Integer.valueOf(dataInputStream.readInt()));
            d dVar = (d) ((HashMap) d.j).get(Integer.valueOf(dataInputStream.readInt()));
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            int i3 = dataInputStream.readInt();
            int i10 = dataInputStream.readInt();
            int i11 = dataInputStream.readInt();
            if (i11 < 0) {
                throw new IllegalStateException("secret length less than zero");
            }
            if (i11 <= dataInputStream.available()) {
                byte[] bArr2 = new byte[i11];
                dataInputStream.readFully(bArr2);
                return new h(kVar, dVar, i3, bArr, i10, bArr2);
            }
            throw new IOException("secret length exceeded " + dataInputStream.available());
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return e(kotlin.reflect.full.a.P((InputStream) obj));
            }
            throw new IllegalArgumentException(androidx.media3.common.d.f(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                h hVarE = e(dataInputStream3);
                dataInputStream3.close();
                return hVarE;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th;
                }
                dataInputStream2.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final byte[] a(int i3) {
        int i10;
        int i11 = 1;
        int i12 = 1 << this.c.f36619b;
        byte[] bArr = this.f36599b;
        org.bouncycastle.crypto.d dVar = this.f36605i;
        if (i3 < i12) {
            int i13 = i3 * 2;
            byte[] bArrB = b(i13);
            byte[] bArrB2 = b(i13 + 1);
            byte[] bArrB3 = org.bouncycastle.util.d.b(bArr);
            dVar.update(bArrB3, 0, bArrB3.length);
            p000a.b.T(i3, dVar);
            dVar.a((byte) 16777091);
            dVar.a((byte) (-31869));
            dVar.update(bArrB, 0, bArrB.length);
            dVar.update(bArrB2, 0, bArrB2.length);
            byte[] bArr2 = new byte[dVar.c()];
            dVar.d(0, bArr2);
            return bArr2;
        }
        byte[] bArrB4 = org.bouncycastle.util.d.b(bArr);
        dVar.update(bArrB4, 0, bArrB4.length);
        p000a.b.T(i3, dVar);
        dVar.a((byte) 16777090);
        dVar.a((byte) (-32126));
        byte[] bArrB5 = org.bouncycastle.util.d.b(bArr);
        int i14 = i3 - i12;
        byte[] bArrB6 = org.bouncycastle.util.d.b(this.f36602f);
        d dVar2 = this.f36600d;
        C1922q c1922q = dVar2.f36593e;
        org.bouncycastle.crypto.d dVarA = a.a(c1922q);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(bArrB5);
            byte b10 = (byte) (i14 >>> 24);
            byteArrayOutputStream.write(b10);
            byte b11 = (byte) (i14 >>> 16);
            byteArrayOutputStream.write(b11);
            byte b12 = (byte) (i14 >>> 8);
            byteArrayOutputStream.write(b12);
            byte b13 = (byte) i14;
            byteArrayOutputStream.write(b13);
            byteArrayOutputStream.write((byte) 128);
            byteArrayOutputStream.write((byte) 32896);
            while (true) {
                i10 = i11;
                if (byteArrayOutputStream.size() >= 22) {
                    break;
                }
                byteArrayOutputStream.write(0);
                i11 = i10;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            dVarA.update(byteArray, 0, byteArray.length);
            org.bouncycastle.crypto.d dVarA2 = a.a(c1922q);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream2.write(bArrB5);
                byteArrayOutputStream2.write(b10);
                byteArrayOutputStream2.write(b11);
                byteArrayOutputStream2.write(b12);
                byteArrayOutputStream2.write(b13);
                int iC = dVarA2.c() + 23;
                while (byteArrayOutputStream2.size() < iC) {
                    byteArrayOutputStream2.write(0);
                }
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                androidx.compose.runtime.snapshots.j jVar = new androidx.compose.runtime.snapshots.j(bArrB5, bArrB6, a.a(c1922q));
                jVar.f10928a = i14;
                jVar.f10929b = 0;
                int i15 = dVar2.c;
                int i16 = (i10 << dVar2.f36591b) - 1;
                int i17 = 0;
                while (i17 < i15) {
                    jVar.b(23, byteArray2, i17 < i15 + (-1) ? i10 : 0);
                    short s10 = (short) i17;
                    byteArray2[20] = (byte) (s10 >>> 8);
                    byteArray2[21] = (byte) s10;
                    for (int i18 = 0; i18 < i16; i18++) {
                        byteArray2[22] = (byte) i18;
                        dVarA2.update(byteArray2, 0, byteArray2.length);
                        dVarA2.d(23, byteArray2);
                    }
                    dVarA.update(byteArray2, 23, 32);
                    i17++;
                }
                int iC2 = dVarA.c();
                byte[] bArr3 = new byte[iC2];
                dVarA.d(0, bArr3);
                dVar.update(bArr3, 0, iC2);
                byte[] bArr4 = new byte[dVar.c()];
                dVar.d(0, bArr4);
                return bArr4;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    public final byte[] b(int i3) {
        if (i3 < this.f36604h) {
            return c(i3 < 129 ? f36598m[i3] : new g(i3));
        }
        return a(i3);
    }

    public final byte[] c(g gVar) {
        synchronized (this.f36603g) {
            try {
                byte[] bArr = (byte[]) this.f36603g.get(gVar);
                if (bArr != null) {
                    return bArr;
                }
                byte[] bArrA = a(gVar.f36596a);
                this.f36603g.put(gVar, bArrA);
                return bArrA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized int d() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        i iVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        d dVar = hVar.f36600d;
        k kVar = hVar.c;
        if (this.j != hVar.j || this.f36601e != hVar.f36601e || !Arrays.equals(this.f36599b, hVar.f36599b)) {
            return false;
        }
        k kVar2 = this.c;
        if (kVar2 == null ? kVar != null : !kVar2.equals(kVar)) {
            return false;
        }
        d dVar2 = this.f36600d;
        if (dVar2 == null ? dVar != null : !dVar2.equals(dVar)) {
            return false;
        }
        if (!Arrays.equals(this.f36602f, hVar.f36602f)) {
            return false;
        }
        i iVar2 = this.k;
        if (iVar2 == null || (iVar = hVar.k) == null) {
            return true;
        }
        return iVar2.equals(iVar);
    }

    public final i f() {
        i iVar;
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new i(this.c, this.f36600d, c(f36597l), this.f36599b);
                }
                iVar = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        Y y6 = new Y(22);
        y6.j(0);
        y6.j(this.c.f36618a);
        y6.j(this.f36600d.f36590a);
        y6.c(this.f36599b);
        y6.j(this.j);
        y6.j(this.f36601e);
        byte[] bArr = this.f36602f;
        y6.j(bArr.length);
        y6.c(bArr);
        return ((ByteArrayOutputStream) y6.f26121b).toByteArray();
    }

    public final int hashCode() {
        int iH = (org.bouncycastle.util.d.h(this.f36599b) + (this.j * 31)) * 31;
        k kVar = this.c;
        int iHashCode = (iH + (kVar != null ? kVar.hashCode() : 0)) * 31;
        d dVar = this.f36600d;
        int iH2 = (org.bouncycastle.util.d.h(this.f36602f) + ((((iHashCode + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.f36601e) * 31)) * 31;
        i iVar = this.k;
        return iH2 + (iVar != null ? iVar.hashCode() : 0);
    }

    public h(k kVar, d dVar, int i3, byte[] bArr, int i10, byte[] bArr2) {
        super(true);
        this.c = kVar;
        this.f36600d = dVar;
        this.j = i3;
        this.f36599b = org.bouncycastle.util.d.b(bArr);
        this.f36601e = i10;
        this.f36602f = org.bouncycastle.util.d.b(bArr2);
        this.f36604h = 1 << (kVar.f36619b + 1);
        this.f36603g = new WeakHashMap();
        this.f36605i = a.a(kVar.c);
    }
}
