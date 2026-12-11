package org.bouncycastle.pqc.jcajce.provider.sphincs;

import Zd.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.crypto.b;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;
import org.bouncycastle.util.d;
import p091ge.a;
import p130jd.AbstractC1928x;
import p130jd.C1922q;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class BCSphincs256PrivateKey implements PrivateKey, SPHINCSKey {
    private static final long serialVersionUID = 1;
    private transient AbstractC1928x attributes;
    private transient a params;
    private transient C1922q treeDigest;

    public BCSphincs256PrivateKey(C1922q c1922q, a aVar) {
        this.treeDigest = c1922q;
        this.params = aVar;
    }

    private void init(c cVar) throws IOException {
        this.attributes = cVar.f37872d;
        this.treeDigest = h.h(cVar.f37871b.f491b).f6873b.f490a;
        this.params = (a) ve.a.u(cVar);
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
        if (obj instanceof BCSphincs256PrivateKey) {
            BCSphincs256PrivateKey bCSphincs256PrivateKey = (BCSphincs256PrivateKey) obj;
            if (this.treeDigest.o(bCSphincs256PrivateKey.treeDigest) && Arrays.equals(d.b(this.params.c), d.b(bCSphincs256PrivateKey.params.c))) {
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
            a aVar = this.params;
            String str = aVar.f13929b;
            return p289y3.a.u(aVar, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey
    public byte[] getKeyData() {
        return d.b(this.params.c);
    }

    public b getKeyParams() {
        return this.params;
    }

    public C1922q getTreeDigest() {
        return this.treeDigest;
    }

    public int hashCode() {
        return (d.h(d.b(this.params.c)) * 37) + this.treeDigest.f33691a.hashCode();
    }

    public BCSphincs256PrivateKey(c cVar) throws IOException {
        init(cVar);
    }
}
