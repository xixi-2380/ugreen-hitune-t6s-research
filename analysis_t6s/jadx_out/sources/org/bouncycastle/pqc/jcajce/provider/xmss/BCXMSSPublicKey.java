package org.bouncycastle.pqc.jcajce.provider.xmss;

import Bd.g;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.pqc.crypto.xmss.r;
import org.bouncycastle.util.d;
import p058e3.a;
import p106he.b;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public class BCXMSSPublicKey implements PublicKey {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient r keyParams;
    private transient C1922q treeDigest;

    public BCXMSSPublicKey(g gVar) throws IOException {
        init(gVar);
    }

    private void init(g gVar) throws IOException {
        r rVar = (r) b.a(gVar);
        this.keyParams = rVar;
        this.treeDigest = a.n(rVar.f13929b);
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
        if (obj instanceof BCXMSSPublicKey) {
            BCXMSSPublicKey bCXMSSPublicKey = (BCXMSSPublicKey) obj;
            try {
                if (this.treeDigest.o(bCXMSSPublicKey.treeDigest) && Arrays.equals(this.keyParams.getEncoded(), bCXMSSPublicKey.keyParams.getEncoded())) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return F0.a.s(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int getHeight() {
        return this.keyParams.c.f36669b;
    }

    public org.bouncycastle.crypto.b getKeyParams() {
        return this.keyParams;
    }

    public String getTreeDigest() {
        return a.r(this.treeDigest);
    }

    public int hashCode() {
        try {
            return (d.h(this.keyParams.getEncoded()) * 37) + this.treeDigest.f33691a.hashCode();
        } catch (IOException unused) {
            return this.treeDigest.f33691a.hashCode();
        }
    }

    public BCXMSSPublicKey(C1922q c1922q, r rVar) {
        this.treeDigest = c1922q;
        this.keyParams = rVar;
    }
}
