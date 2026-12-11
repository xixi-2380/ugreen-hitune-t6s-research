package org.bouncycastle.pqc.jcajce.provider.gmss;

import Zd.e;
import java.security.PublicKey;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.bouncycastle.crypto.b;
import p010ae.a;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public class BCGMSSPublicKey implements b, PublicKey {
    private static final long serialVersionUID = 1;
    private a gmssParameterSet;
    private a gmssParams;
    private byte[] publicKeyBytes;

    public BCGMSSPublicKey(p010ae.b bVar) {
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        C1922q c1922q = e.f6852a;
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public a getParameterSet() {
        return null;
    }

    public byte[] getPublicKeyBytes() {
        return this.publicKeyBytes;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GMSS public key : ");
        byte[] bArr = this.publicKeyBytes;
        z zVar = se.b.f37708a;
        sb2.append(new String(se.b.d(bArr, 0, bArr.length)));
        sb2.append("\nHeight of Trees: \n");
        throw null;
    }

    public BCGMSSPublicKey(byte[] bArr, a aVar) {
        this.publicKeyBytes = bArr;
    }
}
