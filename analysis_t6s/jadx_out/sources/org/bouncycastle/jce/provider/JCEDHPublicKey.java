package org.bouncycastle.jce.provider;

import Bd.g;
import Cd.m;
import Id.C0232d;
import Id.C0234f;
import J.c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1917l;
import p130jd.C1922q;
import ud.b;

/* JADX INFO: loaded from: classes5.dex */
public class JCEDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private DHParameterSpec dhSpec;
    private g info;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f36566y;

    public JCEDHPublicKey(g gVar) {
        this.info = gVar;
        try {
            AbstractC1924t abstractC1924tI = gVar.i();
            Bd.a aVar = gVar.f500a;
            this.f36566y = ((C1917l) abstractC1924tI).u();
            AbstractC1927w abstractC1927wU = AbstractC1927w.u(aVar.f491b);
            C1922q c1922q = aVar.f490a;
            if (!c1922q.o(b.f37868w1) && !isPKCSParam(abstractC1927wU)) {
                if (c1922q.o(m.f783a1)) {
                    Cd.a aVarH = Cd.a.h(abstractC1927wU);
                    this.dhSpec = new DHParameterSpec(aVarH.f730a.u(), aVarH.f731b.u());
                    return;
                } else {
                    throw new IllegalArgumentException("unknown algorithm type: " + c1922q);
                }
            }
            ud.a aVarH2 = ud.a.h(abstractC1927wU);
            BigInteger bigIntegerI = aVarH2.i();
            C1917l c1917l = aVarH2.f37861b;
            C1917l c1917l2 = aVarH2.f37860a;
            if (bigIntegerI != null) {
                this.dhSpec = new DHParameterSpec(c1917l2.t(), c1917l.t(), aVarH2.i().intValue());
            } else {
                this.dhSpec = new DHParameterSpec(c1917l2.t(), c1917l.t());
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }

    private boolean isPKCSParam(AbstractC1927w abstractC1927w) {
        if (abstractC1927w.size() == 2) {
            return true;
        }
        if (abstractC1927w.size() > 3) {
            return false;
        }
        return C1917l.s(abstractC1927w.v(2)).u().compareTo(BigInteger.valueOf((long) C1917l.s(abstractC1927w.v(0)).u().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f36566y = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getY());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        g gVar = this.info;
        if (gVar == null) {
            return c.B(new Bd.a(b.f37868w1, new ud.a(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new C1917l(this.f36566y));
        }
        try {
            return gVar.g();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return this.f36566y;
    }

    public JCEDHPublicKey(C0234f c0234f) {
        this.f36566y = c0234f.c;
        C0232d c0232d = c0234f.f2795b;
        this.dhSpec = new DHParameterSpec(c0232d.f2797b, c0232d.f2796a, c0232d.f2800f);
    }

    public JCEDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.f36566y = bigInteger;
        this.dhSpec = dHParameterSpec;
    }

    public JCEDHPublicKey(DHPublicKey dHPublicKey) {
        this.f36566y = dHPublicKey.getY();
        this.dhSpec = dHPublicKey.getParams();
    }

    public JCEDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f36566y = dHPublicKeySpec.getY();
        this.dhSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }
}
