package org.bouncycastle.pqc.jcajce.provider.sphincs;

import Bd.g;
import F0.a;
import Zd.e;
import Zd.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;
import org.bouncycastle.util.d;
import p091ge.b;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public class BCSphincs256PublicKey implements PublicKey, SPHINCSKey {
    private static final long serialVersionUID = 1;
    private transient b params;
    private transient C1922q treeDigest;

    public BCSphincs256PublicKey(g gVar) throws IOException {
        init(gVar);
    }

    private void init(g gVar) throws IOException {
        this.treeDigest = h.h(gVar.f500a.f491b).f6873b.f490a;
        this.params = (b) p106he.b.a(gVar);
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
        if (obj instanceof BCSphincs256PublicKey) {
            BCSphincs256PublicKey bCSphincs256PublicKey = (BCSphincs256PublicKey) obj;
            if (this.treeDigest.o(bCSphincs256PublicKey.treeDigest) && Arrays.equals(d.b(this.params.c), d.b(bCSphincs256PublicKey.params.c))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            b bVar = this.params;
            return (bVar.f13929b != null ? a.s(bVar) : new g(new Bd.a(e.f6854d, new h(new Bd.a(this.treeDigest))), d.b(this.params.c))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey
    public byte[] getKeyData() {
        return d.b(this.params.c);
    }

    public org.bouncycastle.crypto.b getKeyParams() {
        return this.params;
    }

    public C1922q getTreeDigest() {
        return this.treeDigest;
    }

    public int hashCode() {
        return (d.h(d.b(this.params.c)) * 37) + this.treeDigest.f33691a.hashCode();
    }

    public BCSphincs256PublicKey(C1922q c1922q, b bVar) {
        this.treeDigest = c1922q;
        this.params = bVar;
    }
}
