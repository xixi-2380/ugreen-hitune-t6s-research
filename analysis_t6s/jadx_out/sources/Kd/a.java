package Kd;

import Id.A;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f3126b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Jd.c f3127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Hd.a f3128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3129f;

    @Override // Kd.c
    public final int a(byte[] bArr, boolean z10) {
        Hd.a aVar = this.f3128e;
        byte[] bArr2 = this.f3126b;
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.c > 140737488355328L) {
            return -1;
        }
        if (z10) {
            b(null);
        }
        int length2 = bArr.length;
        byte[] bArr3 = new byte[length2];
        int length3 = bArr.length / bArr2.length;
        aVar.b(new A(this.f3125a));
        for (int i3 = 0; i3 < length3; i3++) {
            aVar.c(bArr2, bArr2.length);
            aVar.a(bArr2);
            System.arraycopy(bArr2, 0, bArr3, bArr2.length * i3, bArr2.length);
        }
        if (bArr2.length * length3 < length2) {
            aVar.c(bArr2, bArr2.length);
            aVar.a(bArr2);
            System.arraycopy(bArr2, 0, bArr3, bArr2.length * length3, length2 - (length3 * bArr2.length));
        }
        c((byte) 0, null);
        this.c++;
        System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // Kd.c
    public final void b(byte[] bArr) {
        byte[] bArrF = this.f3127d.f();
        if (bArrF.length < (this.f3129f + 7) / 8) {
            throw new IllegalStateException("Insufficient entropy provided by entropy source");
        }
        byte[] bArrD = org.bouncycastle.util.d.d(bArrF, bArr);
        c((byte) 0, bArrD);
        if (bArrD != null) {
            c((byte) 1, bArrD);
        }
        this.c = 1L;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, org.bouncycastle.crypto.d] */
    public final void c(byte b10, byte[] bArr) {
        Hd.a aVar = this.f3128e;
        byte[] bArr2 = this.f3125a;
        aVar.b(new A(bArr2));
        byte[] bArr3 = this.f3126b;
        aVar.c(bArr3, bArr3.length);
        aVar.f2539a.a(b10);
        if (bArr != null) {
            aVar.c(bArr, bArr.length);
        }
        aVar.a(bArr2);
        aVar.b(new A(bArr2));
        aVar.c(bArr3, bArr3.length);
        aVar.a(bArr3);
    }
}
