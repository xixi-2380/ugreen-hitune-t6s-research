package org.bouncycastle.jcajce.provider.asymmetric.gost;

import Id.x;
import Id.y;
import Od.a;
import Od.b;
import Pd.j;
import Pd.k;
import Pd.l;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.e;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import p130jd.AbstractC1924t;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.Y;
import p130jd.r;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCGOST3410PrivateKey implements GOST3410PrivateKey, b {
    static final long serialVersionUID = 8581661527592305464L;
    private transient b attrCarrier = new e();
    private transient a gost3410Spec;
    private BigInteger x;

    public BCGOST3410PrivateKey() {
    }

    private boolean compareObj(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new j(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        } else {
            this.gost3410Spec = new j(new l((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
            objectInputStream.readObject();
            objectInputStream.readObject();
        }
        this.attrCarrier = new e();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object obj;
        objectOutputStream.defaultWriteObject();
        a aVar = this.gost3410Spec;
        if (((j) aVar).f4122b != null) {
            obj = ((j) aVar).f4122b;
        } else {
            objectOutputStream.writeObject(null);
            objectOutputStream.writeObject(((j) this.gost3410Spec).f4121a.f4124a);
            objectOutputStream.writeObject(((j) this.gost3410Spec).f4121a.f4125b);
            obj = ((j) this.gost3410Spec).f4121a.c;
        }
        objectOutputStream.writeObject(obj);
        objectOutputStream.writeObject(((j) this.gost3410Spec).c);
        objectOutputStream.writeObject(((j) this.gost3410Spec).f4123d);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410PrivateKey)) {
            return false;
        }
        GOST3410PrivateKey gOST3410PrivateKey = (GOST3410PrivateKey) obj;
        return getX().equals(gOST3410PrivateKey.getX()) && ((j) getParameters()).f4121a.equals(((j) gOST3410PrivateKey.getParameters()).f4121a) && ((j) getParameters()).c.equals(((j) gOST3410PrivateKey.getParameters()).c) && compareObj(((j) getParameters()).f4123d, ((j) gOST3410PrivateKey.getParameters()).f4123d);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
    }

    @Override // Od.b
    public InterfaceC1912g getBagAttribute(C1922q c1922q) {
        return this.attrCarrier.getBagAttribute(c1922q);
    }

    @Override // Od.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        byte[] byteArray = getX().toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i3 = 0; i3 != bArr.length; i3++) {
            bArr[i3] = byteArray[(byteArray.length - 1) - i3];
        }
        try {
            return (this.gost3410Spec instanceof j ? new c(new Bd.a(p178nd.a.f36183a, new p178nd.e(new C1922q(((j) this.gost3410Spec).f4122b), new C1922q(((j) this.gost3410Spec).c))), new Y(bArr), null, null) : new c(new Bd.a(p178nd.a.f36183a), new Y(bArr), null, null)).g();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.jce.interfaces.GOST3410PrivateKey
    public a getParameters() {
        return this.gost3410Spec;
    }

    @Override // org.bouncycastle.jce.interfaces.GOST3410PrivateKey
    public BigInteger getX() {
        return this.x;
    }

    public int hashCode() {
        return getX().hashCode() ^ this.gost3410Spec.hashCode();
    }

    @Override // Od.b
    public void setBagAttribute(C1922q c1922q, InterfaceC1912g interfaceC1912g) {
        this.attrCarrier.setBagAttribute(c1922q, interfaceC1912g);
    }

    public String toString() {
        try {
            BigInteger bigInteger = this.x;
            l lVar = ((j) getParameters()).f4121a;
            getX();
            return F0.a.T(bigInteger, new x(lVar.f4124a, lVar.f4125b, lVar.c));
        } catch (InvalidKeyException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public BCGOST3410PrivateKey(y yVar, j jVar) {
        yVar.getClass();
        this.x = null;
        this.gost3410Spec = jVar;
        if (jVar == null) {
            throw new IllegalArgumentException("spec is null");
        }
    }

    public BCGOST3410PrivateKey(k kVar) {
        throw null;
    }

    public BCGOST3410PrivateKey(GOST3410PrivateKey gOST3410PrivateKey) {
        this.x = gOST3410PrivateKey.getX();
        this.gost3410Spec = gOST3410PrivateKey.getParameters();
    }

    public BCGOST3410PrivateKey(c cVar) throws IOException {
        BigInteger bigInteger;
        p178nd.e eVarH = p178nd.e.h(cVar.f37871b.f491b);
        AbstractC1924t abstractC1924tI = cVar.i();
        if (abstractC1924tI instanceof C1917l) {
            bigInteger = C1917l.s(abstractC1924tI).t();
        } else {
            byte[] bArr = r.s(cVar.i()).f33694a;
            byte[] bArr2 = new byte[bArr.length];
            for (int i3 = 0; i3 != bArr.length; i3++) {
                bArr2[i3] = bArr[(bArr.length - 1) - i3];
            }
            bigInteger = new BigInteger(1, bArr2);
        }
        this.x = bigInteger;
        this.gost3410Spec = j.a(eVarH);
    }
}
