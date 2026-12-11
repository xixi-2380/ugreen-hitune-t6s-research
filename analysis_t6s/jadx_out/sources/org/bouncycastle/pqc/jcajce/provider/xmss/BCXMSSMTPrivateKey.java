package org.bouncycastle.pqc.jcajce.provider.xmss;

import Zd.j;
import com.bumptech.glide.d;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.crypto.b;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.bouncycastle.pqc.crypto.xmss.m;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey;
import p130jd.AbstractC1928x;
import p130jd.C1922q;
import ud.c;
import ve.a;

/* JADX INFO: loaded from: classes5.dex */
public class BCXMSSMTPrivateKey implements PrivateKey, XMSSMTPrivateKey {
    private static final long serialVersionUID = 7682140473044521395L;
    private transient AbstractC1928x attributes;
    private transient n keyParams;
    private transient C1922q treeDigest;

    public BCXMSSMTPrivateKey(C1922q c1922q, n nVar) {
        this.treeDigest = c1922q;
        this.keyParams = nVar;
    }

    private void init(c cVar) throws IOException {
        this.attributes = cVar.f37872d;
        this.treeDigest = j.h(cVar.f37871b.f491b).f6878d.f490a;
        this.keyParams = (n) a.u(cVar);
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
        if (obj instanceof BCXMSSMTPrivateKey) {
            BCXMSSMTPrivateKey bCXMSSMTPrivateKey = (BCXMSSMTPrivateKey) obj;
            if (this.treeDigest.o(bCXMSSMTPrivateKey.treeDigest) && Arrays.equals(this.keyParams.b(), bCXMSSMTPrivateKey.keyParams.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey
    public XMSSMTPrivateKey extractKeyShard(int i3) {
        long j;
        long maxIndex;
        C1922q c1922q = this.treeDigest;
        n nVar = this.keyParams;
        if (i3 < 1) {
            nVar.getClass();
            throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
        }
        synchronized (nVar) {
            j = i3;
            try {
                synchronized (nVar) {
                    maxIndex = (nVar.f36663i.getMaxIndex() - nVar.f36662h) + 1;
                }
                return new BCXMSSMTPrivateKey(c1922q, nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (j > maxIndex) {
            throw new IllegalArgumentException("usageCount exceeds usages remaining");
        }
        m mVar = new m(nVar.c);
        mVar.f36653d = d.n(nVar.f36658d);
        mVar.f36654e = d.n(nVar.f36659e);
        mVar.f36655f = d.n(nVar.f36660f);
        mVar.f36656g = d.n(nVar.f36661g);
        mVar.f36652b = nVar.f36662h;
        mVar.a(new BDSStateMap(nVar.f36663i, (nVar.f36662h + j) - 1));
        n nVar2 = new n(mVar);
        for (int i10 = 0; i10 != i3; i10++) {
            nVar.a();
        }
        return new BCXMSSMTPrivateKey(c1922q, nVar2);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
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

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey
    public int getHeight() {
        return this.keyParams.c.c;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey
    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            return this.keyParams.f36662h;
        }
        throw new IllegalStateException("key exhausted");
    }

    public b getKeyParams() {
        return this.keyParams;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey
    public int getLayers() {
        return this.keyParams.c.f36650d;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey
    public String getTreeDigest() {
        return p058e3.a.r(this.treeDigest);
    }

    public C1922q getTreeDigestOID() {
        return this.treeDigest;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey
    public long getUsagesRemaining() {
        long maxIndex;
        n nVar = this.keyParams;
        synchronized (nVar) {
            maxIndex = (nVar.f36663i.getMaxIndex() - nVar.f36662h) + 1;
        }
        return maxIndex;
    }

    public int hashCode() {
        return (org.bouncycastle.util.d.h(this.keyParams.b()) * 37) + this.treeDigest.f33691a.hashCode();
    }

    public BCXMSSMTPrivateKey(c cVar) throws IOException {
        init(cVar);
    }
}
