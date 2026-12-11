package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends p025be.a implements org.bouncycastle.util.c {
    public final p c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36682f;

    /* JADX WARN: Illegal instructions before constructor call */
    public r(kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar) {
        p pVar = (p) iVar.f34681a;
        super(false, pVar.f36672f);
        this.c = pVar;
        int i3 = pVar.f36673g;
        byte[] bArr = (byte[]) iVar.f34683d;
        if (bArr != null) {
            if (bArr.length == i3 + i3) {
                this.f36680d = 0;
                this.f36681e = com.bumptech.glide.d.y(0, i3, bArr);
                this.f36682f = com.bumptech.glide.d.y(i3, i3, bArr);
                return;
            } else {
                int i10 = i3 + 4;
                if (bArr.length != i10 + i3) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f36680d = org.bouncycastle.util.d.a(0, bArr);
                this.f36681e = com.bumptech.glide.d.y(4, i3, bArr);
                this.f36682f = com.bumptech.glide.d.y(i10, i3, bArr);
                return;
            }
        }
        b bVar = pVar.f36668a;
        if (bVar != null) {
            this.f36680d = bVar.f36622a;
        } else {
            this.f36680d = 0;
        }
        byte[] bArr2 = (byte[]) iVar.f34682b;
        if (bArr2 == null) {
            this.f36681e = new byte[i3];
        } else {
            if (bArr2.length != i3) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f36681e = bArr2;
        }
        byte[] bArr3 = (byte[]) iVar.c;
        if (bArr3 == null) {
            this.f36682f = new byte[i3];
        } else {
            if (bArr3.length != i3) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f36682f = bArr3;
        }
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        byte[] bArr;
        int i3 = this.c.f36673g;
        int i10 = 0;
        int i11 = this.f36680d;
        if (i11 != 0) {
            bArr = new byte[i3 + 4 + i3];
            org.bouncycastle.util.d.n(i11, 0, bArr);
            i10 = 4;
        } else {
            bArr = new byte[i3 + i3];
        }
        com.bumptech.glide.d.s(i10, bArr, this.f36681e);
        com.bumptech.glide.d.s(i10 + i3, bArr, this.f36682f);
        return bArr;
    }
}
