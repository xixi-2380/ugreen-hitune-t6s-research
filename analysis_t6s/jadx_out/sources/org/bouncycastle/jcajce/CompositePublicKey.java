package org.bouncycastle.jcajce;

import Bd.a;
import Bd.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p130jd.C1913h;
import p130jd.P;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public class CompositePublicKey implements PublicKey {
    private final List<PublicKey> keys;

    public CompositePublicKey(PublicKey... publicKeyArr) {
        if (publicKeyArr == null || publicKeyArr.length == 0) {
            throw new IllegalArgumentException("at least one public key must be provided");
        }
        ArrayList arrayList = new ArrayList(publicKeyArr.length);
        for (int i3 = 0; i3 != publicKeyArr.length; i3++) {
            arrayList.add(publicKeyArr[i3]);
        }
        this.keys = Collections.unmodifiableList(arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompositePublicKey) {
            return this.keys.equals(((CompositePublicKey) obj).keys);
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "Composite";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        C1913h c1913h = new C1913h();
        for (int i3 = 0; i3 != this.keys.size(); i3++) {
            c1913h.a(g.h(this.keys.get(i3).getEncoded()));
        }
        try {
            a aVar = new a(p225rd.a.f37540a);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            P p3 = new P(b0Var.g(), 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h2 = new C1913h(2);
            c1913h2.a(aVar);
            c1913h2.a(p3);
            b0 b0Var2 = new b0(c1913h2, 0);
            b0Var2.f33656d = -1;
            b0Var2.k(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode composite key: " + e10.getMessage());
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public List<PublicKey> getPublicKeys() {
        return this.keys;
    }

    public int hashCode() {
        return this.keys.hashCode();
    }
}
