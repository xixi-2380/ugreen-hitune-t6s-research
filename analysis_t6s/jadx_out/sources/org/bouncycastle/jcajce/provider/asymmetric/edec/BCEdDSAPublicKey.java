package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Bd.g;
import Id.AbstractC0230b;
import Id.r;
import Id.t;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public class BCEdDSAPublicKey implements EdDSAPublicKey {
    static final long serialVersionUID = 1;
    transient AbstractC0230b eddsaPublicKey;

    public BCEdDSAPublicKey(g gVar) {
        populateFromPubKeyInfo(gVar);
    }

    private void populateFromPubKeyInfo(g gVar) {
        AbstractC0230b rVar;
        byte[] bArrV = gVar.f501b.v();
        if (p188od.a.f36407d.o(gVar.f500a.f490a)) {
            if (bArrV.length != 57) {
                throw new IllegalArgumentException("'buf' must have length 57");
            }
            rVar = new t(bArrV, 0);
        } else {
            if (bArrV.length != 32) {
                throw new IllegalArgumentException("'buf' must have length 32");
            }
            rVar = new r(bArrV, 0);
        }
        this.eddsaPublicKey = rVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(g.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public AbstractC0230b engineGetKeyParameters() {
        return this.eddsaPublicKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PublicKey) {
            return Arrays.equals(((PublicKey) obj).getEncoded(), getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.eddsaPublicKey instanceof t ? "Ed448" : "Ed25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.eddsaPublicKey instanceof t) {
            byte[] bArr = a.c;
            byte[] bArr2 = new byte[bArr.length + 57];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            t tVar = (t) this.eddsaPublicKey;
            System.arraycopy(tVar.f2821b, 0, bArr2, bArr.length, 57);
            return bArr2;
        }
        byte[] bArr3 = a.f36547d;
        byte[] bArr4 = new byte[bArr3.length + 32];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        r rVar = (r) this.eddsaPublicKey;
        System.arraycopy(rVar.f2819b, 0, bArr4, bArr3.length, 32);
        return bArr4;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.bouncycastle.jcajce.interfaces.EdDSAPublicKey
    public byte[] getPointEncoding() {
        AbstractC0230b abstractC0230b = this.eddsaPublicKey;
        return abstractC0230b instanceof t ? d.b(((t) abstractC0230b).f2821b) : d.b(((r) abstractC0230b).f2819b);
    }

    public int hashCode() {
        return d.h(getEncoded());
    }

    public String toString() {
        return p289y3.a.J("Public Key", getAlgorithm(), this.eddsaPublicKey);
    }

    public BCEdDSAPublicKey(AbstractC0230b abstractC0230b) {
        this.eddsaPublicKey = abstractC0230b;
    }

    public BCEdDSAPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        AbstractC0230b rVar;
        int length = bArr.length;
        if (!p289y3.a.H(bArr, bArr2)) {
            throw new InvalidKeySpecException("raw key data not recognised");
        }
        if (bArr2.length - length == 57) {
            rVar = new t(bArr2, length);
        } else {
            if (bArr2.length - length != 32) {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            rVar = new r(bArr2, length);
        }
        this.eddsaPublicKey = rVar;
    }
}
