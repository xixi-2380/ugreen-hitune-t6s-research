package org.bouncycastle.pqc.crypto.xmss;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.changelist.D;
import com.google.android.exoplayer2.P;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f36639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A.n f36640b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f36641d;

    public i(D d10) {
        if (d10 == null) {
            throw new NullPointerException("params == null");
        }
        this.f36639a = d10;
        int i3 = d10.f10688a;
        this.f36640b = new A.n(i3, (C1922q) d10.f10690d);
        this.c = new byte[i3];
        this.f36641d = new byte[i3];
    }

    public final byte[] a(byte[] bArr, int i3, h hVar) {
        D d10 = this.f36639a;
        int i10 = d10.f10688a;
        if (bArr.length != i10) {
            throw new IllegalArgumentException(d1.m(i10, "startHash needs to be ", "bytes"));
        }
        hVar.a();
        if (i3 > d10.f10689b - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i3 == 0) {
            return bArr;
        }
        byte[] bArrA = a(bArr, i3 - 1, hVar);
        f fVar = new f(1);
        fVar.c = hVar.f36644a;
        fVar.f36645b = hVar.f36645b;
        fVar.f36630e = hVar.f36636e;
        fVar.f36631f = hVar.f36637f;
        fVar.f36632g = i3 - 1;
        fVar.f36646d = 0;
        h hVar2 = new h(fVar);
        byte[] bArr2 = this.f36641d;
        byte[] bArrA2 = hVar2.a();
        A.n nVar = this.f36640b;
        byte[] bArrN = nVar.n(bArr2, bArrA2);
        f fVar2 = new f(1);
        fVar2.c = hVar2.f36644a;
        fVar2.f36645b = hVar2.f36645b;
        fVar2.f36630e = hVar2.f36636e;
        fVar2.f36631f = hVar2.f36637f;
        fVar2.f36632g = hVar2.f36638g;
        fVar2.f36646d = 1;
        byte[] bArrN2 = nVar.n(this.f36641d, new h(fVar2).a());
        byte[] bArr3 = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr3[i11] = (byte) (bArrA[i11] ^ bArrN2[i11]);
        }
        int length = bArrN.length;
        int i12 = nVar.f32b;
        if (length != i12) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (i10 == i12) {
            return nVar.s(0, bArrN, bArr3);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public final P b(h hVar) {
        D d10 = this.f36639a;
        byte[][] bArr = new byte[d10.c][];
        int i3 = 0;
        while (true) {
            int i10 = d10.c;
            if (i3 >= i10) {
                return new P(d10, bArr);
            }
            f fVar = new f(1);
            fVar.c = hVar.f36644a;
            fVar.f36645b = hVar.f36645b;
            fVar.f36630e = hVar.f36636e;
            fVar.f36631f = i3;
            fVar.f36632g = hVar.f36638g;
            fVar.f36646d = hVar.f36646d;
            hVar = new h(fVar);
            if (i3 < 0 || i3 >= i10) {
                throw new IllegalArgumentException("index out of bounds");
            }
            bArr[i3] = a(this.f36640b.n(this.c, com.bumptech.glide.d.X(32, i3)), d10.f10689b - 1, hVar);
            i3++;
        }
    }

    public final byte[] c(byte[] bArr, h hVar) {
        f fVar = new f(1);
        fVar.c = hVar.f36644a;
        fVar.f36645b = hVar.f36645b;
        fVar.f36630e = hVar.f36636e;
        return this.f36640b.n(bArr, new h(fVar).a());
    }

    public final void d(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i3 = this.f36639a.f10688a;
        if (length != i3) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != i3) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.c = bArr;
        this.f36641d = bArr2;
    }
}
