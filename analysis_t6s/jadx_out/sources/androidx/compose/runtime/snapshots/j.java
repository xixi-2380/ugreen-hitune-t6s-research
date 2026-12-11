package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10929b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10931e;

    public j(byte[] bArr, byte[] bArr2, org.bouncycastle.crypto.d dVar) {
        this.c = bArr;
        this.f10930d = bArr2;
        this.f10931e = dVar;
    }

    public int a(int i3) {
        int i10 = this.f10928a + 1;
        int[] iArr = (int[]) this.c;
        int length = iArr.length;
        if (i10 > length) {
            int i11 = length * 2;
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            kotlin.collections.p.j0(0, 0, iArr, iArr2, 14);
            kotlin.collections.p.j0(0, 0, (int[]) this.f10930d, iArr3, 14);
            this.c = iArr2;
            this.f10930d = iArr3;
        }
        int i12 = this.f10928a;
        this.f10928a = i12 + 1;
        int length2 = ((int[]) this.f10931e).length;
        if (this.f10929b >= length2) {
            int i13 = length2 * 2;
            int[] iArr4 = new int[i13];
            int i14 = 0;
            while (i14 < i13) {
                int i15 = i14 + 1;
                iArr4[i14] = i15;
                i14 = i15;
            }
            kotlin.collections.p.j0(0, 0, (int[]) this.f10931e, iArr4, 14);
            this.f10931e = iArr4;
        }
        int i16 = this.f10929b;
        int[] iArr5 = (int[]) this.f10931e;
        this.f10929b = iArr5[i16];
        int[] iArr6 = (int[]) this.c;
        iArr6[i12] = i3;
        ((int[]) this.f10930d)[i12] = i16;
        iArr5[i16] = i12;
        int i17 = iArr6[i12];
        while (i12 > 0) {
            int i18 = ((i12 + 1) >> 1) - 1;
            if (iArr6[i18] <= i17) {
                break;
            }
            c(i18, i12);
            i12 = i18;
        }
        return i16;
    }

    public void b(int i3, byte[] bArr, boolean z10) {
        int length = bArr.length;
        org.bouncycastle.crypto.d dVar = (org.bouncycastle.crypto.d) this.f10931e;
        if (length < dVar.c()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        byte[] bArr2 = (byte[]) this.c;
        dVar.update(bArr2, 0, bArr2.length);
        dVar.a((byte) (this.f10928a >>> 24));
        dVar.a((byte) (this.f10928a >>> 16));
        dVar.a((byte) (this.f10928a >>> 8));
        dVar.a((byte) this.f10928a);
        dVar.a((byte) (this.f10929b >>> 8));
        dVar.a((byte) this.f10929b);
        dVar.a((byte) -1);
        byte[] bArr3 = (byte[]) this.f10930d;
        dVar.update(bArr3, 0, bArr3.length);
        dVar.d(i3, bArr);
        if (z10) {
            this.f10929b++;
        }
    }

    public void c(int i3, int i10) {
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.f10930d;
        int[] iArr3 = (int[]) this.f10931e;
        int i11 = iArr[i3];
        iArr[i3] = iArr[i10];
        iArr[i10] = i11;
        int i12 = iArr2[i3];
        iArr2[i3] = iArr2[i10];
        iArr2[i10] = i12;
        iArr3[iArr2[i3]] = i3;
        iArr3[iArr2[i10]] = i10;
    }
}
