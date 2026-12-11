package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Bd.g;
import Id.AbstractC0230b;
import Id.E;
import Id.G;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public class BCXDHPublicKey implements XDHPublicKey {
    static final long serialVersionUID = 1;
    transient AbstractC0230b xdhPublicKey;

    public BCXDHPublicKey(g gVar) {
        populateFromPubKeyInfo(gVar);
    }

    private void populateFromPubKeyInfo(g gVar) {
        AbstractC0230b e10;
        byte[] bArrV = gVar.f501b.v();
        if (p188od.a.f36406b.o(gVar.f500a.f490a)) {
            if (bArrV.length != 56) {
                throw new IllegalArgumentException("'buf' must have length 56");
            }
            e10 = new G(bArrV, 0);
        } else {
            if (bArrV.length != 32) {
                throw new IllegalArgumentException("'buf' must have length 32");
            }
            e10 = new E(bArrV, 0);
        }
        this.xdhPublicKey = e10;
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
        return this.xdhPublicKey;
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
        return this.xdhPublicKey instanceof G ? "X448" : "X25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.xdhPublicKey instanceof G) {
            byte[] bArr = a.f36545a;
            byte[] bArr2 = new byte[bArr.length + 56];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            G g3 = (G) this.xdhPublicKey;
            System.arraycopy(g3.f2785b, 0, bArr2, bArr.length, 56);
            return bArr2;
        }
        byte[] bArr3 = a.f36546b;
        byte[] bArr4 = new byte[bArr3.length + 32];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        E e10 = (E) this.xdhPublicKey;
        System.arraycopy(e10.f2783b, 0, bArr4, bArr3.length, 32);
        return bArr4;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.bouncycastle.jcajce.interfaces.XDHPublicKey
    public BigInteger getU() {
        byte[] uEncoding = getUEncoding();
        if (uEncoding != null) {
            int length = uEncoding.length - 1;
            for (int i3 = 0; i3 < length; i3++) {
                byte b10 = uEncoding[i3];
                uEncoding[i3] = uEncoding[length];
                uEncoding[length] = b10;
                length--;
            }
        }
        return new BigInteger(1, uEncoding);
    }

    @Override // org.bouncycastle.jcajce.interfaces.XDHPublicKey
    public byte[] getUEncoding() {
        AbstractC0230b abstractC0230b = this.xdhPublicKey;
        return abstractC0230b instanceof G ? d.b(((G) abstractC0230b).f2785b) : d.b(((E) abstractC0230b).f2783b);
    }

    public int hashCode() {
        return d.h(getEncoded());
    }

    public String toString() {
        return p289y3.a.J("Public Key", getAlgorithm(), this.xdhPublicKey);
    }

    public BCXDHPublicKey(AbstractC0230b abstractC0230b) {
        this.xdhPublicKey = abstractC0230b;
    }

    public BCXDHPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        AbstractC0230b e10;
        int length = bArr.length;
        if (!p289y3.a.H(bArr, bArr2)) {
            throw new InvalidKeySpecException("raw key data not recognised");
        }
        if (bArr2.length - length == 56) {
            e10 = new G(bArr2, length);
        } else {
            if (bArr2.length - length != 32) {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            e10 = new E(bArr2, length);
        }
        this.xdhPublicKey = e10;
    }
}
