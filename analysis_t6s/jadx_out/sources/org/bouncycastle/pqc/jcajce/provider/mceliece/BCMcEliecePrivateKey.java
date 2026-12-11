package org.bouncycastle.pqc.jcajce.provider.mceliece;

import Id.AbstractC0230b;
import Zd.c;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.crypto.b;
import p025be.d;
import re.a;
import re.e;

/* JADX INFO: loaded from: classes5.dex */
public class BCMcEliecePrivateKey implements b, PrivateKey {
    private static final long serialVersionUID = 1;
    private d params;

    public BCMcEliecePrivateKey(d dVar) {
        this.params = dVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePrivateKey)) {
            return false;
        }
        BCMcEliecePrivateKey bCMcEliecePrivateKey = (BCMcEliecePrivateKey) obj;
        return getN() == bCMcEliecePrivateKey.getN() && getK() == bCMcEliecePrivateKey.getK() && getField().equals(bCMcEliecePrivateKey.getField()) && getGoppaPoly().equals(bCMcEliecePrivateKey.getGoppaPoly()) && getSInv().equals(bCMcEliecePrivateKey.getSInv()) && getP1().equals(bCMcEliecePrivateKey.getP1()) && getP2().equals(bCMcEliecePrivateKey.getP2());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        d dVar = this.params;
        int i3 = dVar.f13938b;
        int i10 = dVar.c;
        re.b bVar = dVar.f13939d;
        e eVar = dVar.f13940e;
        re.d dVar2 = dVar.f13942g;
        re.d dVar3 = dVar.f13943h;
        a aVar = dVar.f13941f;
        c cVar = new c();
        cVar.f6844a = i3;
        cVar.f6845b = i10;
        int i11 = bVar.f37545b;
        cVar.c = new byte[]{(byte) i11, (byte) (i11 >>> 8), (byte) (i11 >>> 16), (byte) (i11 >>> 24)};
        cVar.f6846d = eVar.f();
        cVar.f6847e = aVar.a();
        cVar.f6848f = dVar2.a();
        cVar.f6849g = dVar3.a();
        try {
            return new ud.c(new Bd.a(Zd.e.f6853b), cVar, null, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public re.b getField() {
        return this.params.f13939d;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public e getGoppaPoly() {
        return this.params.f13940e;
    }

    public a getH() {
        return this.params.f13944i;
    }

    public int getK() {
        return this.params.c;
    }

    public AbstractC0230b getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.f13938b;
    }

    public re.d getP1() {
        return this.params.f13942g;
    }

    public re.d getP2() {
        return this.params.f13943h;
    }

    public e[] getQInv() {
        return this.params.j;
    }

    public a getSInv() {
        return this.params.f13941f;
    }

    public int hashCode() {
        d dVar = this.params;
        return this.params.f13941f.hashCode() + ((org.bouncycastle.util.d.i(this.params.f13943h.f37547a) + ((org.bouncycastle.util.d.i(this.params.f13942g.f37547a) + ((dVar.f13940e.hashCode() + (((((dVar.c * 37) + dVar.f13938b) * 37) + dVar.f13939d.f37545b) * 37)) * 37)) * 37)) * 37);
    }
}
