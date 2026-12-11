package org.bouncycastle.jcajce.provider.asymmetric.gost;

import Bd.g;
import Id.x;
import Id.z;
import Od.a;
import Pd.j;
import Pd.l;
import Pd.m;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import p130jd.C1922q;
import p130jd.Y;
import p178nd.e;

/* JADX INFO: loaded from: classes5.dex */
public class BCGOST3410PublicKey implements GOST3410PublicKey {
    static final long serialVersionUID = -6251023343619275990L;
    private transient a gost3410Spec;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f36549y;

    public BCGOST3410PublicKey(g gVar) {
        e eVarH = e.h(gVar.f500a.f491b);
        try {
            byte[] bArr = ((Y) gVar.i()).f33694a;
            byte[] bArr2 = new byte[bArr.length];
            for (int i3 = 0; i3 != bArr.length; i3++) {
                bArr2[i3] = bArr[(bArr.length - 1) - i3];
            }
            this.f36549y = new BigInteger(1, bArr2);
            this.gost3410Spec = j.a(eVarH);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new j(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
            return;
        }
        this.gost3410Spec = new j(new l((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
        objectInputStream.readObject();
        objectInputStream.readObject();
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
        if (obj instanceof BCGOST3410PublicKey) {
            BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) obj;
            if (this.f36549y.equals(bCGOST3410PublicKey.f36549y) && this.gost3410Spec.equals(bCGOST3410PublicKey.gost3410Spec)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        g gVar;
        byte[] byteArray = getY().toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i3 = 0; i3 != bArr.length; i3++) {
            bArr[i3] = byteArray[(byteArray.length - 1) - i3];
        }
        try {
            a aVar = this.gost3410Spec;
            if (!(aVar instanceof j)) {
                gVar = new g(new Bd.a(p178nd.a.f36183a), new Y(bArr));
            } else if (((j) aVar).f4123d != null) {
                C1922q c1922q = p178nd.a.f36183a;
                C1922q c1922q2 = new C1922q(((j) this.gost3410Spec).f4122b);
                C1922q c1922q3 = new C1922q(((j) this.gost3410Spec).c);
                C1922q c1922q4 = new C1922q(((j) this.gost3410Spec).f4123d);
                e eVar = new e();
                eVar.f36197a = c1922q2;
                eVar.f36198b = c1922q3;
                eVar.c = c1922q4;
                gVar = new g(new Bd.a(c1922q, eVar), new Y(bArr));
            } else {
                gVar = new g(new Bd.a(p178nd.a.f36183a, new e(new C1922q(((j) this.gost3410Spec).f4122b), new C1922q(((j) this.gost3410Spec).c))), new Y(bArr));
            }
            return gVar.g();
        } catch (IOException | Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.bouncycastle.jce.interfaces.GOST3410PublicKey
    public a getParameters() {
        return this.gost3410Spec;
    }

    @Override // org.bouncycastle.jce.interfaces.GOST3410PublicKey
    public BigInteger getY() {
        return this.f36549y;
    }

    public int hashCode() {
        return this.f36549y.hashCode() ^ this.gost3410Spec.hashCode();
    }

    public String toString() {
        try {
            BigInteger bigInteger = this.f36549y;
            l lVar = ((j) getParameters()).f4121a;
            getY();
            return F0.a.U(bigInteger, new x(lVar.f4124a, lVar.f4125b, lVar.c));
        } catch (InvalidKeyException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public BCGOST3410PublicKey(z zVar, j jVar) {
        zVar.getClass();
        this.f36549y = null;
        this.gost3410Spec = jVar;
    }

    public BCGOST3410PublicKey(m mVar) {
        throw null;
    }

    public BCGOST3410PublicKey(BigInteger bigInteger, j jVar) {
        this.f36549y = bigInteger;
        this.gost3410Spec = jVar;
    }

    public BCGOST3410PublicKey(GOST3410PublicKey gOST3410PublicKey) {
        this.f36549y = gOST3410PublicKey.getY();
        this.gost3410Spec = gOST3410PublicKey.getParameters();
    }
}
