package org.bouncycastle.pqc.jcajce.provider.mceliece;

import Bd.a;
import Id.AbstractC0230b;
import Zd.e;
import java.io.IOException;
import java.security.PrivateKey;
import p025be.b;
import re.d;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCMcElieceCCA2PrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private b params;

    public BCMcElieceCCA2PrivateKey(b bVar) {
        this.params = bVar;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof BCMcElieceCCA2PrivateKey)) {
            BCMcElieceCCA2PrivateKey bCMcElieceCCA2PrivateKey = (BCMcElieceCCA2PrivateKey) obj;
            if (getN() == bCMcElieceCCA2PrivateKey.getN() && getK() == bCMcElieceCCA2PrivateKey.getK() && getField().equals(bCMcElieceCCA2PrivateKey.getField()) && getGoppaPoly().equals(bCMcElieceCCA2PrivateKey.getGoppaPoly()) && getP().equals(bCMcElieceCCA2PrivateKey.getP()) && getH().equals(bCMcElieceCCA2PrivateKey.getH())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new c(new a(e.c), new Zd.a(getN(), getK(), getField(), getGoppaPoly(), getP(), p078fc.b.x(this.params.f13929b)), null, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public re.b getField() {
        return this.params.f13931e;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public re.e getGoppaPoly() {
        return this.params.f13932f;
    }

    public re.a getH() {
        return this.params.f13934h;
    }

    public int getK() {
        return this.params.f13930d;
    }

    public AbstractC0230b getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.c;
    }

    public d getP() {
        return this.params.f13933g;
    }

    public re.e[] getQInv() {
        return this.params.f13935i;
    }

    public int getT() {
        return this.params.f13932f.e();
    }

    public int hashCode() {
        b bVar = this.params;
        return this.params.f13934h.hashCode() + ((org.bouncycastle.util.d.i(this.params.f13933g.f37547a) + ((bVar.f13932f.hashCode() + (((((bVar.f13930d * 37) + bVar.c) * 37) + bVar.f13931e.f37545b) * 37)) * 37)) * 37);
    }
}
