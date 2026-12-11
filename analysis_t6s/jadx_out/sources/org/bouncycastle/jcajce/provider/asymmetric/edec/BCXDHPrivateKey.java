package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Id.AbstractC0230b;
import Id.D;
import Id.F;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.jcajce.interfaces.XDHPrivateKey;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import org.bouncycastle.util.d;
import org.bouncycastle.util.f;
import p130jd.AbstractC1928x;
import p130jd.Y;
import p130jd.r;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCXDHPrivateKey implements XDHPrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    private final boolean hasPublicKey;
    transient AbstractC0230b xdhPrivateKey;

    public BCXDHPrivateKey(AbstractC0230b abstractC0230b) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.xdhPrivateKey = abstractC0230b;
    }

    private void populateFromPrivateKeyInfo(c cVar) throws IOException {
        byte[] bArr = cVar.c.f33694a;
        new Y(bArr);
        if (bArr.length != 32 && bArr.length != 56) {
            bArr = r.s(cVar.i()).f33694a;
        }
        this.xdhPrivateKey = p188od.a.f36406b.o(cVar.f37871b.f490a) ? new F(bArr) : new D(bArr);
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
        return this.xdhPrivateKey;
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
        return this.xdhPrivateKey instanceof F ? "X448" : "X25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            AbstractC1928x abstractC1928xT = AbstractC1928x.t(this.attributes);
            c cVarA = org.bouncycastle.crypto.util.c.a(this.xdhPrivateKey, abstractC1928xT);
            return (!this.hasPublicKey || f.b("org.bouncycastle.pkcs8.v1_info_only")) ? new c(cVarA.f37871b, cVarA.i(), abstractC1928xT, null).getEncoded() : cVarA.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.jcajce.interfaces.XDHPrivateKey
    public XDHPublicKey getPublicKey() {
        AbstractC0230b abstractC0230b = this.xdhPrivateKey;
        return abstractC0230b instanceof F ? new BCXDHPublicKey(((F) abstractC0230b).a()) : new BCXDHPublicKey(((D) abstractC0230b).a());
    }

    public int hashCode() {
        return d.h(getEncoded());
    }

    public String toString() {
        AbstractC0230b abstractC0230b = this.xdhPrivateKey;
        return p289y3.a.J("Private Key", getAlgorithm(), abstractC0230b instanceof F ? ((F) abstractC0230b).a() : ((D) abstractC0230b).a());
    }

    public BCXDHPrivateKey(c cVar) throws IOException {
        this.hasPublicKey = cVar.f37873e != null;
        AbstractC1928x abstractC1928x = cVar.f37872d;
        this.attributes = abstractC1928x != null ? abstractC1928x.getEncoded() : null;
        populateFromPrivateKeyInfo(cVar);
    }
}
