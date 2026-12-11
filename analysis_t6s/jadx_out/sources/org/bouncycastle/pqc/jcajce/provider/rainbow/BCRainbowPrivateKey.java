package org.bouncycastle.pqc.jcajce.provider.rainbow;

import Zd.e;
import Zd.f;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.util.d;
import p000a.b;
import p067ee.a;
import p067ee.c;
import p130jd.C1917l;
import p130jd.W;

/* JADX INFO: loaded from: classes5.dex */
public class BCRainbowPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private short[][] A1inv;
    private short[][] A2inv;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private short[] f36685b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private short[] f36686b2;
    private a[] layers;

    /* JADX INFO: renamed from: vi, reason: collision with root package name */
    private int[] f36687vi;

    public BCRainbowPrivateKey(c cVar) {
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
            return false;
        }
        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) obj;
        boolean zEquals = b.C(this.A1inv, bCRainbowPrivateKey.getInvA1()) && b.C(this.A2inv, bCRainbowPrivateKey.getInvA2()) && b.B(this.f36685b1, bCRainbowPrivateKey.getB1()) && b.B(this.f36686b2, bCRainbowPrivateKey.getB2()) && Arrays.equals(this.f36687vi, bCRainbowPrivateKey.getVi());
        if (this.layers.length != bCRainbowPrivateKey.getLayers().length) {
            return false;
        }
        for (int length = this.layers.length - 1; length >= 0; length--) {
            zEquals &= this.layers[length].equals(bCRainbowPrivateKey.getLayers()[length]);
        }
        return zEquals;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[] getB1() {
        return this.f36685b1;
    }

    public short[] getB2() {
        return this.f36686b2;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        short[][] sArr = this.A1inv;
        short[] sArr2 = this.f36685b1;
        short[][] sArr3 = this.A2inv;
        short[] sArr4 = this.f36686b2;
        int[] iArr = this.f36687vi;
        a[] aVarArr = this.layers;
        f fVar = new f();
        fVar.f6860a = new C1917l(serialVersionUID);
        fVar.c = b.t(sArr);
        fVar.f6862d = b.r(sArr2);
        fVar.f6863e = b.t(sArr3);
        fVar.f6864f = b.r(sArr4);
        byte[] bArr = new byte[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            bArr[i3] = (byte) iArr[i3];
        }
        fVar.f6865g = bArr;
        fVar.f6866h = aVarArr;
        try {
            return new ud.c(new Bd.a(e.f6852a, W.f33651a), fVar, null, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public a[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.f36687vi;
    }

    public int hashCode() {
        int i3 = d.i(this.f36687vi) + ((d.l(this.f36686b2) + ((d.m(this.A2inv) + ((d.l(this.f36685b1) + ((d.m(this.A1inv) + (this.layers.length * 37)) * 37)) * 37)) * 37)) * 37);
        for (int length = this.layers.length - 1; length >= 0; length--) {
            i3 = (i3 * 37) + this.layers[length].hashCode();
        }
        return i3;
    }

    public BCRainbowPrivateKey(qe.b bVar) {
        this(bVar.f37485a, bVar.f37486b, bVar.c, bVar.f37487d, bVar.f37488e, bVar.f37489f);
    }

    public BCRainbowPrivateKey(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        this.A1inv = sArr;
        this.f36685b1 = sArr2;
        this.A2inv = sArr3;
        this.f36686b2 = sArr4;
        this.f36687vi = iArr;
        this.layers = aVarArr;
    }
}
