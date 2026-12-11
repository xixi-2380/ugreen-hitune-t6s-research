package org.bouncycastle.pqc.jcajce.provider.xmss;

import Bd.g;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.pqc.crypto.xmss.o;
import org.bouncycastle.util.d;
import p058e3.a;
import p106he.b;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public class BCXMSSMTPublicKey implements PublicKey {
    private static final long serialVersionUID = 3230324130542413475L;
    private transient o keyParams;
    private transient C1922q treeDigest;

    public BCXMSSMTPublicKey(g gVar) throws IOException {
        init(gVar);
    }

    private void init(g gVar) throws IOException {
        o oVar = (o) b.a(gVar);
        this.keyParams = oVar;
        this.treeDigest = a.n(oVar.f13929b);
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
        if (obj instanceof BCXMSSMTPublicKey) {
            BCXMSSMTPublicKey bCXMSSMTPublicKey = (BCXMSSMTPublicKey) obj;
            if (this.treeDigest.o(bCXMSSMTPublicKey.treeDigest) && Arrays.equals(this.keyParams.a(), bCXMSSMTPublicKey.keyParams.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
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
        return this.keyParams.c.c;
    }

    public org.bouncycastle.crypto.b getKeyParams() {
        return this.keyParams;
    }

    public int getLayers() {
        return this.keyParams.c.f36650d;
    }

    public String getTreeDigest() {
        return a.r(this.treeDigest);
    }

    public int hashCode() {
        return (d.h(this.keyParams.a()) * 37) + this.treeDigest.f33691a.hashCode();
    }

    public BCXMSSMTPublicKey(C1922q c1922q, o oVar) {
        this.treeDigest = c1922q;
        this.keyParams = oVar;
    }
}
