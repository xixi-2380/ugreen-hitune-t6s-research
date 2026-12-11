package org.bouncycastle.jcajce;

import Bd.a;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p130jd.C1913h;
import p130jd.b0;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public class CompositePrivateKey implements PrivateKey {
    private final List<PrivateKey> keys;

    public CompositePrivateKey(PrivateKey... privateKeyArr) {
        if (privateKeyArr == null || privateKeyArr.length == 0) {
            throw new IllegalArgumentException("at least one public key must be provided");
        }
        ArrayList arrayList = new ArrayList(privateKeyArr.length);
        for (int i3 = 0; i3 != privateKeyArr.length; i3++) {
            arrayList.add(privateKeyArr[i3]);
        }
        this.keys = Collections.unmodifiableList(arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompositePrivateKey) {
            return this.keys.equals(((CompositePrivateKey) obj).keys);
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
            c1913h.a(c.h(this.keys.get(i3).getEncoded()));
        }
        try {
            a aVar = new a(p225rd.a.f37540a);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            return new c(aVar, b0Var, null, null).g();
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode composite key: " + e10.getMessage());
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public List<PrivateKey> getPrivateKeys() {
        return this.keys;
    }

    public int hashCode() {
        return this.keys.hashCode();
    }
}
