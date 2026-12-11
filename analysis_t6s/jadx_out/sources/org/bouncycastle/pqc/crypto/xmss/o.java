package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends p025be.a implements org.bouncycastle.util.c {
    public final l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36666f;

    /* JADX WARN: Illegal instructions before constructor call */
    public o(kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar) {
        l lVar = (l) iVar.f34681a;
        p pVar = lVar.f36649b;
        super(false, pVar.f36672f);
        this.c = lVar;
        int i3 = pVar.f36673g;
        byte[] bArr = (byte[]) iVar.f34683d;
        if (bArr != null) {
            if (bArr.length == i3 + i3) {
                this.f36664d = 0;
                this.f36665e = com.bumptech.glide.d.y(0, i3, bArr);
                this.f36666f = com.bumptech.glide.d.y(i3, i3, bArr);
                return;
            } else {
                int i10 = i3 + 4;
                if (bArr.length != i10 + i3) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f36664d = org.bouncycastle.util.d.a(0, bArr);
                this.f36665e = com.bumptech.glide.d.y(4, i3, bArr);
                this.f36666f = com.bumptech.glide.d.y(i10, i3, bArr);
                return;
            }
        }
        a aVar = lVar.f36648a;
        if (aVar != null) {
            this.f36664d = aVar.f36620a;
        } else {
            this.f36664d = 0;
        }
        byte[] bArr2 = (byte[]) iVar.f34682b;
        if (bArr2 == null) {
            this.f36665e = new byte[i3];
        } else {
            if (bArr2.length != i3) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f36665e = bArr2;
        }
        byte[] bArr3 = (byte[]) iVar.c;
        if (bArr3 == null) {
            this.f36666f = new byte[i3];
        } else {
            if (bArr3.length != i3) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f36666f = bArr3;
        }
    }

    public final byte[] a() {
        byte[] bArr;
        int i3 = this.c.f36649b.f36673g;
        int i10 = 0;
        int i11 = this.f36664d;
        if (i11 != 0) {
            bArr = new byte[i3 + 4 + i3];
            org.bouncycastle.util.d.n(i11, 0, bArr);
            i10 = 4;
        } else {
            bArr = new byte[i3 + i3];
        }
        com.bumptech.glide.d.s(i10, bArr, this.f36665e);
        com.bumptech.glide.d.s(i10 + i3, bArr, this.f36666f);
        return bArr;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        return a();
    }
}
