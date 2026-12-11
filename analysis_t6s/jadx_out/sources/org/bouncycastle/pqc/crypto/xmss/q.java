package org.bouncycastle.pqc.crypto.xmss;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends p025be.a implements org.bouncycastle.util.c {
    public final p c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f36678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile BDS f36679h;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(I8.b bVar) {
        p pVar = (p) bVar.c;
        super(true, pVar.f36672f);
        this.c = pVar;
        int i3 = pVar.f36673g;
        byte[] bArr = (byte[]) bVar.f2726d;
        if (bArr == null) {
            this.f36675d = new byte[i3];
        } else {
            if (bArr.length != i3) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f36675d = bArr;
        }
        byte[] bArr2 = (byte[]) bVar.f2727e;
        if (bArr2 == null) {
            this.f36676e = new byte[i3];
        } else {
            if (bArr2.length != i3) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f36676e = bArr2;
        }
        byte[] bArr3 = (byte[]) bVar.f2728f;
        if (bArr3 == null) {
            this.f36677f = new byte[i3];
        } else {
            if (bArr3.length != i3) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f36677f = bArr3;
        }
        byte[] bArr4 = (byte[]) bVar.f2729g;
        if (bArr4 == null) {
            this.f36678g = new byte[i3];
        } else {
            if (bArr4.length != i3) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f36678g = bArr4;
        }
        BDS bds = (BDS) bVar.f2730h;
        if (bds != null) {
            this.f36679h = bds;
        } else {
            int i10 = bVar.f2724a;
            int i11 = 1 << pVar.f36669b;
            if (i10 >= i11 - 2 || bArr3 == null || bArr == null) {
                this.f36679h = new BDS(pVar, i11 - 1, i10);
            } else {
                this.f36679h = new BDS(pVar, bArr3, bArr, new h(new f(1)), i10);
            }
        }
        int i12 = bVar.f2725b;
        if (i12 >= 0 && i12 != this.f36679h.getMaxIndex()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public final long a() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (this.f36679h.getMaxIndex() - this.f36679h.getIndex()) + 1;
        }
        return maxIndex;
    }

    public final byte[] b() {
        byte[] bArrD;
        synchronized (this) {
            try {
                int i3 = this.c.f36673g;
                int i10 = i3 + 4;
                int i11 = i10 + i3;
                int i12 = i11 + i3;
                byte[] bArr = new byte[i3 + i12];
                org.bouncycastle.util.d.n(this.f36679h.getIndex(), 0, bArr);
                com.bumptech.glide.d.s(4, bArr, this.f36675d);
                com.bumptech.glide.d.s(i10, bArr, this.f36676e);
                com.bumptech.glide.d.s(i11, bArr, this.f36677f);
                com.bumptech.glide.d.s(i12, bArr, this.f36678g);
                try {
                    BDS bds = this.f36679h;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(bds);
                    objectOutputStream.flush();
                    bArrD = org.bouncycastle.util.d.d(bArr, byteArrayOutputStream.toByteArray());
                } catch (IOException e10) {
                    throw new RuntimeException("error serializing bds state: " + e10.getMessage());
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
