package org.bouncycastle.jcajce;

import org.bouncycastle.crypto.a;

/* JADX INFO: loaded from: classes5.dex */
public class PBKDF2Key implements PBKDFKey {
    private final a converter;
    private final char[] password;

    public PBKDF2Key(char[] cArr, a aVar) {
        this.password = cArr == null ? null : (char[]) cArr.clone();
        this.converter = aVar;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "PBKDF2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return this.converter.convert(this.password);
    }

    @Override // java.security.Key
    public String getFormat() {
        return this.converter.getType();
    }

    public char[] getPassword() {
        return this.password;
    }
}
