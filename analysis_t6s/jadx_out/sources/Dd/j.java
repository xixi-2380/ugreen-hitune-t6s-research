package Dd;

import androidx.appcompat.widget.d1;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i3) {
        super(i3);
        if (i3 != 224 && i3 != 256 && i3 != 384 && i3 != 512) {
            throw new IllegalArgumentException(d1.m(i3, "'bitLength' ", " not supported for SHA-3"));
        }
    }

    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return "SHA3-" + this.f1113e;
    }

    @Override // org.bouncycastle.crypto.d
    public final int d(int i3, byte[] bArr) {
        h(2, 2);
        j(i3, this.f1113e, bArr);
        reset();
        return c();
    }
}
