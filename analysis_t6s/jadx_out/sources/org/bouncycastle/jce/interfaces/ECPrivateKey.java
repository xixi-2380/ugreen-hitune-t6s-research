package org.bouncycastle.jce.interfaces;

import Pd.d;
import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes5.dex */
public interface ECPrivateKey extends PrivateKey {
    BigInteger getD();

    /* synthetic */ d getParameters();
}
