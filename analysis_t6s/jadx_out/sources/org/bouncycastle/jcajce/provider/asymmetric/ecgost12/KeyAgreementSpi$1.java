package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes5.dex */
class KeyAgreementSpi$1 extends InvalidKeyException {
    final /* synthetic */ a this$0;
    final /* synthetic */ Exception val$e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyAgreementSpi$1(a aVar, String str, Exception exc) {
        super(str);
        this.val$e = exc;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.val$e;
    }
}
