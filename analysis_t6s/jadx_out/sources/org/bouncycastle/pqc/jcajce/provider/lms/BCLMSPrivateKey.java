package org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bouncycastle.pqc.crypto.lms.b;
import org.bouncycastle.pqc.crypto.lms.f;
import org.bouncycastle.pqc.crypto.lms.h;
import org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey;
import org.bouncycastle.util.d;
import p130jd.AbstractC1928x;
import ud.c;
import ve.a;

/* JADX INFO: loaded from: classes5.dex */
public class BCLMSPrivateKey implements PrivateKey, LMSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient AbstractC1928x attributes;
    private transient f keyParams;

    public BCLMSPrivateKey(f fVar) {
        this.keyParams = fVar;
    }

    private void init(c cVar) throws IOException {
        this.attributes = cVar.f37872d;
        this.keyParams = (f) a.u(cVar);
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
        if (!(obj instanceof BCLMSPrivateKey)) {
            return false;
        }
        try {
            return Arrays.equals(this.keyParams.getEncoded(), ((BCLMSPrivateKey) obj).keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey
    public LMSPrivateKey extractKeyShard(int i3) {
        long j;
        long j2;
        ArrayList arrayList;
        List list;
        h hVar;
        f fVar = this.keyParams;
        if (fVar instanceof h) {
            h hVar2 = (h) fVar;
            synchronized (hVar2) {
                int i10 = hVar2.j;
                int i11 = i10 + i3;
                if (i11 >= hVar2.f36601e) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
                hVar = new h(hVar2, i10, i11);
                hVar2.j += i3;
            }
            return new BCLMSPrivateKey(hVar);
        }
        b bVar = (b) fVar;
        synchronized (bVar) {
            long j3 = bVar.f36583f;
            j = bVar.f36584g;
            long j9 = i3;
            if (j3 - j < j9) {
                throw new IllegalArgumentException("usageCount exceeds usages remaining in current leaf");
            }
            j2 = j + j9;
            bVar.f36584g = j2;
            synchronized (bVar) {
                list = bVar.f36581d;
            }
            try {
                b bVarA = b.a(new b(bVar.f36580b, arrayList, new ArrayList(bVar.f36582e), j, j2, true).getEncoded());
                bVar.b();
                return new BCLMSPrivateKey(bVarA);
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        }
        arrayList = new ArrayList(list);
        synchronized (bVar) {
            b bVarA2 = b.a(new b(bVar.f36580b, arrayList, new ArrayList(bVar.f36582e), j, j2, true).getEncoded());
            bVar.b();
        }
        return new BCLMSPrivateKey(bVarA2);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "LMS";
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

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey
    public long getIndex() {
        long j;
        if (getUsagesRemaining() == 0) {
            throw new IllegalStateException("key exhausted");
        }
        f fVar = this.keyParams;
        if (fVar instanceof h) {
            return ((h) fVar).d();
        }
        b bVar = (b) fVar;
        synchronized (bVar) {
            j = bVar.f36584g;
        }
        return j;
    }

    public org.bouncycastle.crypto.b getKeyParams() {
        return this.keyParams;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSKey
    public int getLevels() {
        f fVar = this.keyParams;
        if (fVar instanceof h) {
            return 1;
        }
        return ((b) fVar).f36580b;
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey
    public long getUsagesRemaining() {
        f fVar = this.keyParams;
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            return hVar.f36601e - hVar.j;
        }
        b bVar = (b) fVar;
        return bVar.f36583f - bVar.f36584g;
    }

    public int hashCode() {
        try {
            return d.h(this.keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }

    public BCLMSPrivateKey(c cVar) throws IOException {
        init(cVar);
    }
}
