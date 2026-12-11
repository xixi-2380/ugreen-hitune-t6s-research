package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Id.AbstractC0230b;
import Id.q;
import Id.s;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.jcajce.interfaces.EdDSAPrivateKey;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;
import org.bouncycastle.util.d;
import org.bouncycastle.util.f;
import p130jd.AbstractC1928x;
import p130jd.r;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCEdDSAPrivateKey implements EdDSAPrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    transient AbstractC0230b eddsaPrivateKey;
    private final boolean hasPublicKey;

    public BCEdDSAPrivateKey(AbstractC0230b abstractC0230b) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.eddsaPrivateKey = abstractC0230b;
    }

    private void populateFromPrivateKeyInfo(c cVar) throws IOException {
        byte[] bArr = r.s(cVar.i()).f33694a;
        this.eddsaPrivateKey = p188od.a.f36407d.o(cVar.f37871b.f490a) ? new s(bArr) : new q(bArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPrivateKeyInfo(c.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public AbstractC0230b engineGetKeyParameters() {
        return this.eddsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PrivateKey) {
            return Arrays.equals(((PrivateKey) obj).getEncoded(), getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.eddsaPrivateKey instanceof s ? "Ed448" : "Ed25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            AbstractC1928x abstractC1928xT = AbstractC1928x.t(this.attributes);
            c cVarA = org.bouncycastle.crypto.util.c.a(this.eddsaPrivateKey, abstractC1928xT);
            return (!this.hasPublicKey || f.b("org.bouncycastle.pkcs8.v1_info_only")) ? new c(cVarA.f37871b, cVarA.i(), abstractC1928xT, null).getEncoded() : cVarA.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.jcajce.interfaces.EdDSAPrivateKey
    public EdDSAPublicKey getPublicKey() {
        AbstractC0230b abstractC0230b = this.eddsaPrivateKey;
        return abstractC0230b instanceof s ? new BCEdDSAPublicKey(((s) abstractC0230b).a()) : new BCEdDSAPublicKey(((q) abstractC0230b).a());
    }

    public int hashCode() {
        return d.h(getEncoded());
    }

    public String toString() {
        AbstractC0230b abstractC0230b = this.eddsaPrivateKey;
        return p289y3.a.J("Private Key", getAlgorithm(), abstractC0230b instanceof s ? ((s) abstractC0230b).a() : ((q) abstractC0230b).a());
    }

    public BCEdDSAPrivateKey(c cVar) throws IOException {
        this.hasPublicKey = cVar.f37873e != null;
        AbstractC1928x abstractC1928x = cVar.f37872d;
        this.attributes = abstractC1928x != null ? abstractC1928x.getEncoded() : null;
        populateFromPrivateKeyInfo(cVar);
    }
}
