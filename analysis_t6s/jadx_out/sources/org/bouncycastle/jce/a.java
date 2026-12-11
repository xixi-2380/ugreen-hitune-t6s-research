package org.bouncycastle.jce;

import Bd.i;
import java.io.IOException;
import java.security.Principal;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends i implements Principal {
    @Override // p130jd.AbstractC1919n, org.bouncycastle.util.c
    public final byte[] getEncoded() {
        try {
            return g();
        } catch (IOException e10) {
            throw new RuntimeException(e10.toString());
        }
    }
}
