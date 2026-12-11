package org.bouncycastle.pqc.jcajce.provider.rainbow;

import Bd.a;
import Zd.e;
import Zd.g;
import java.io.ByteArrayOutputStream;
import java.security.PublicKey;
import org.bouncycastle.util.d;
import p067ee.b;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.P;
import p130jd.W;
import p130jd.b0;
import qe.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCRainbowPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private short[][] coeffquadratic;
    private short[] coeffscalar;
    private short[][] coeffsingular;
    private int docLength;
    private b rainbowParams;

    public BCRainbowPublicKey(int i3, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.docLength = i3;
        this.coeffquadratic = sArr;
        this.coeffsingular = sArr2;
        this.coeffscalar = sArr3;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof BCRainbowPublicKey)) {
            BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) obj;
            if (this.docLength == bCRainbowPublicKey.getDocLength() && p000a.b.C(this.coeffquadratic, bCRainbowPublicKey.getCoeffQuadratic()) && p000a.b.C(this.coeffsingular, bCRainbowPublicKey.getCoeffSingular()) && p000a.b.B(this.coeffscalar, bCRainbowPublicKey.getCoeffScalar())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[][] getCoeffQuadratic() {
        return this.coeffquadratic;
    }

    public short[] getCoeffScalar() {
        return d.c(this.coeffscalar);
    }

    public short[][] getCoeffSingular() {
        short[][] sArr = new short[this.coeffsingular.length][];
        int i3 = 0;
        while (true) {
            short[][] sArr2 = this.coeffsingular;
            if (i3 == sArr2.length) {
                return sArr;
            }
            sArr[i3] = d.c(sArr2[i3]);
            i3++;
        }
    }

    public int getDocLength() {
        return this.docLength;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        int i3 = this.docLength;
        short[][] sArr = this.coeffquadratic;
        short[][] sArr2 = this.coeffsingular;
        short[] sArr3 = this.coeffscalar;
        g gVar = new g();
        gVar.f6867a = new C1917l(0L);
        gVar.c = new C1917l(i3);
        gVar.f6869d = p000a.b.t(sArr);
        gVar.f6870e = p000a.b.t(sArr2);
        gVar.f6871f = p000a.b.r(sArr3);
        a aVar = new a(e.f6852a, W.f33651a);
        try {
            P p3 = new P(gVar.e().g(), 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h = new C1913h(2);
            c1913h.a(aVar);
            c1913h.a(p3);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            b0Var.k(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return d.l(this.coeffscalar) + ((d.m(this.coeffsingular) + ((d.m(this.coeffquadratic) + (this.docLength * 37)) * 37)) * 37);
    }

    public BCRainbowPublicKey(p067ee.d dVar) {
        throw null;
    }

    public BCRainbowPublicKey(c cVar) {
        this(cVar.f37492d, cVar.f37490a, cVar.f37491b, cVar.c);
    }
}
