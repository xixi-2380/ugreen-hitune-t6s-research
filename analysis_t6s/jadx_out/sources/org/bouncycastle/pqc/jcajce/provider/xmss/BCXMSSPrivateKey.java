package org.bouncycastle.pqc.jcajce.provider.xmss;

import I8.b;
import Zd.i;
import com.bumptech.glide.d;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.h;
import org.bouncycastle.pqc.crypto.xmss.q;
import org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey;
import p130jd.AbstractC1928x;
import p130jd.C1922q;
import ud.c;
import ve.a;

/* JADX INFO: loaded from: classes5.dex */
public class BCXMSSPrivateKey implements PrivateKey, XMSSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient AbstractC1928x attributes;
    private transient q keyParams;
    private transient C1922q treeDigest;

    public BCXMSSPrivateKey(C1922q c1922q, q qVar) {
        this.treeDigest = c1922q;
        this.keyParams = qVar;
    }

    private void init(c cVar) throws IOException {
        this.attributes = cVar.f37872d;
        this.treeDigest = i.h(cVar.f37871b.f491b).c.f490a;
        this.keyParams = (q) a.u(cVar);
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
        if (obj instanceof BCXMSSPrivateKey) {
            BCXMSSPrivateKey bCXMSSPrivateKey = (BCXMSSPrivateKey) obj;
            if (this.treeDigest.o(bCXMSSPrivateKey.treeDigest) && Arrays.equals(this.keyParams.b(), bCXMSSPrivateKey.keyParams.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v8, types: [byte[], java.io.Serializable] */
    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey
    public XMSSPrivateKey extractKeyShard(int i3) {
        q qVar;
        C1922q c1922q = this.treeDigest;
        q qVar2 = this.keyParams;
        if (i3 < 1) {
            qVar2.getClass();
            throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
        }
        synchronized (qVar2) {
            long j = i3;
            try {
                if (j > qVar2.a()) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
                b bVar = new b(qVar2.c);
                bVar.f2726d = d.n(qVar2.f36675d);
                bVar.f2727e = d.n(qVar2.f36676e);
                bVar.f2728f = d.n(qVar2.f36677f);
                bVar.f2729g = d.n(qVar2.f36678g);
                bVar.f2724a = qVar2.f36679h.getIndex();
                bVar.f2730h = qVar2.f36679h.withMaxIndex((qVar2.f36679h.getIndex() + i3) - 1, qVar2.c.f36670d);
                qVar = new q(bVar);
                if (j == qVar2.a()) {
                    qVar2.f36679h = new BDS(qVar2.c, qVar2.f36679h.getMaxIndex(), qVar2.f36679h.getIndex() + i3);
                } else {
                    h hVar = new h(new f(1));
                    for (int i10 = 0; i10 != i3; i10++) {
                        qVar2.f36679h = qVar2.f36679h.getNextState(qVar2.f36677f, qVar2.f36675d, hVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new BCXMSSPrivateKey(c1922q, qVar);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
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

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey
    public int getHeight() {
        return this.keyParams.c.f36669b;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey
    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            return this.keyParams.f36679h.getIndex();
        }
        throw new IllegalStateException("key exhausted");
    }

    public org.bouncycastle.crypto.b getKeyParams() {
        return this.keyParams;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey
    public String getTreeDigest() {
        return p058e3.a.r(this.treeDigest);
    }

    public C1922q getTreeDigestOID() {
        return this.treeDigest;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey
    public long getUsagesRemaining() {
        return this.keyParams.a();
    }

    public int hashCode() {
        return (org.bouncycastle.util.d.h(this.keyParams.b()) * 37) + this.treeDigest.f33691a.hashCode();
    }

    public BCXMSSPrivateKey(c cVar) throws IOException {
        init(cVar);
    }
}
