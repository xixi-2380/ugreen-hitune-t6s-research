package org.bouncycastle.pqc.crypto.xmss;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends p025be.a implements org.bouncycastle.util.c {
    public final l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f36661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f36662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile BDSStateMap f36663i;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(m mVar) {
        l lVar = mVar.f36651a;
        p pVar = lVar.f36649b;
        super(true, pVar.f36672f);
        this.c = lVar;
        int i3 = pVar.f36673g;
        this.f36662h = mVar.f36652b;
        byte[] bArr = mVar.f36653d;
        if (bArr == null) {
            this.f36658d = new byte[i3];
        } else {
            if (bArr.length != i3) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f36658d = bArr;
        }
        byte[] bArr2 = mVar.f36654e;
        if (bArr2 == null) {
            this.f36659e = new byte[i3];
        } else {
            if (bArr2.length != i3) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f36659e = bArr2;
        }
        byte[] bArr3 = mVar.f36655f;
        if (bArr3 == null) {
            this.f36660f = new byte[i3];
        } else {
            if (bArr3.length != i3) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f36660f = bArr3;
        }
        byte[] bArr4 = mVar.f36656g;
        if (bArr4 == null) {
            this.f36661g = new byte[i3];
        } else {
            if (bArr4.length != i3) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f36661g = bArr4;
        }
        BDSStateMap bDSStateMap = mVar.f36657h;
        if (bDSStateMap == null) {
            bDSStateMap = (!com.bumptech.glide.d.Q(lVar.c, mVar.f36652b) || bArr3 == null || bArr == null) ? new BDSStateMap(mVar.c + 1) : new BDSStateMap(lVar, mVar.f36652b, bArr3, bArr);
        }
        this.f36663i = bDSStateMap;
        long j = mVar.c;
        if (j >= 0 && j != this.f36663i.getMaxIndex()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.f36662h < this.f36663i.getMaxIndex()) {
                    this.f36663i.updateState(this.c, this.f36662h, this.f36660f, this.f36658d);
                    this.f36662h++;
                } else {
                    this.f36662h = this.f36663i.getMaxIndex() + 1;
                    this.f36663i = new BDSStateMap(this.f36663i.getMaxIndex());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final byte[] b() {
        byte[] bArrD;
        synchronized (this) {
            try {
                l lVar = this.c;
                int i3 = lVar.f36649b.f36673g;
                int i10 = (lVar.c + 7) / 8;
                int i11 = i10 + i3;
                int i12 = i11 + i3;
                int i13 = i12 + i3;
                byte[] bArr = new byte[i3 + i13];
                com.bumptech.glide.d.s(0, bArr, com.bumptech.glide.d.X(i10, this.f36662h));
                com.bumptech.glide.d.s(i10, bArr, this.f36658d);
                com.bumptech.glide.d.s(i11, bArr, this.f36659e);
                com.bumptech.glide.d.s(i12, bArr, this.f36660f);
                com.bumptech.glide.d.s(i13, bArr, this.f36661g);
                try {
                    BDSStateMap bDSStateMap = this.f36663i;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(bDSStateMap);
                    objectOutputStream.flush();
                    bArrD = org.bouncycastle.util.d.d(bArr, byteArrayOutputStream.toByteArray());
                } catch (IOException e10) {
                    throw new IllegalStateException("error serializing bds state: " + e10.getMessage(), e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrD;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        byte[] bArrB;
        synchronized (this) {
            bArrB = b();
        }
        return bArrB;
    }
}
