package org.bouncycastle.pqc.jcajce.provider.qtesla;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.util.d;
import p053de.a;
import p078fc.b;
import p130jd.AbstractC1928x;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCqTESLAPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private transient AbstractC1928x attributes;
    private transient a keyParams;

    public BCqTESLAPrivateKey(a aVar) {
        this.keyParams = aVar;
    }

    private void init(c cVar) throws IOException {
        this.attributes = cVar.f37872d;
        this.keyParams = (a) ve.a.u(cVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(c.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCqTESLAPrivateKey) {
            BCqTESLAPrivateKey bCqTESLAPrivateKey = (BCqTESLAPrivateKey) obj;
            a aVar = this.keyParams;
            if (aVar.f30140b == bCqTESLAPrivateKey.keyParams.f30140b && Arrays.equals(d.b(aVar.c), d.b(bCqTESLAPrivateKey.keyParams.c))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return b.A(this.keyParams.f30140b);
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return p289y3.a.u(this.keyParams, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public org.bouncycastle.crypto.b getKeyParams() {
        return this.keyParams;
    }

    public qe.a getParams() {
        getAlgorithm();
        return new qe.a();
    }

    public int hashCode() {
        a aVar = this.keyParams;
        return (d.h(d.b(aVar.c)) * 37) + aVar.f30140b;
    }

    public BCqTESLAPrivateKey(c cVar) throws IOException {
        init(cVar);
    }
}
