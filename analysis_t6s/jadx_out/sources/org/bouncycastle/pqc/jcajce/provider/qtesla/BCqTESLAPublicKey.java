package org.bouncycastle.pqc.jcajce.provider.qtesla;

import Bd.g;
import F0.a;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.util.d;
import p053de.b;

/* JADX INFO: loaded from: classes5.dex */
public class BCqTESLAPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private transient b keyParams;

    public BCqTESLAPublicKey(g gVar) throws IOException {
        init(gVar);
    }

    private void init(g gVar) throws IOException {
        this.keyParams = (b) p106he.b.a(gVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(g.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCqTESLAPublicKey) {
            BCqTESLAPublicKey bCqTESLAPublicKey = (BCqTESLAPublicKey) obj;
            b bVar = this.keyParams;
            if (bVar.f30141b == bCqTESLAPublicKey.keyParams.f30141b && Arrays.equals(d.b(bVar.c), d.b(bCqTESLAPublicKey.keyParams.c))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return p078fc.b.A(this.keyParams.f30141b);
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return a.s(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public org.bouncycastle.crypto.b getKeyParams() {
        return this.keyParams;
    }

    public qe.a getParams() {
        getAlgorithm();
        return new qe.a();
    }

    public int hashCode() {
        b bVar = this.keyParams;
        return (d.h(d.b(bVar.c)) * 37) + bVar.f30141b;
    }

    public BCqTESLAPublicKey(b bVar) {
        this.keyParams = bVar;
    }
}
