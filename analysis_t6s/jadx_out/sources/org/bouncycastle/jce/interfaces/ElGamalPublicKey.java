package org.bouncycastle.jce.interfaces;

import Pd.g;
import java.math.BigInteger;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPublicKey;

/* JADX INFO: loaded from: classes5.dex */
public interface ElGamalPublicKey extends DHKey, DHPublicKey {
    /* synthetic */ g getParameters();

    BigInteger getY();
}
