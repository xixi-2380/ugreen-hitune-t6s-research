package Kd;

import Dd.k;
import java.util.Hashtable;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f3130h = {1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Hashtable f3131i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f3132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f3133b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Jd.c f3135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3137g;

    static {
        Hashtable hashtable = new Hashtable();
        f3131i = hashtable;
        hashtable.put(MessageDigestAlgorithms.SHA_1, 440);
        hashtable.put(MessageDigestAlgorithms.SHA_224, 440);
        hashtable.put(MessageDigestAlgorithms.SHA_256, 440);
        hashtable.put("SHA-512/256", 440);
        hashtable.put("SHA-512/224", 440);
        hashtable.put(MessageDigestAlgorithms.SHA_384, 888);
        hashtable.put(MessageDigestAlgorithms.SHA_512, 888);
    }

    public static void c(byte[] bArr, byte[] bArr2) {
        int i3 = 0;
        for (int i10 = 1; i10 <= bArr2.length; i10++) {
            int i11 = (bArr[bArr.length - i10] & 255) + (bArr2[bArr2.length - i10] & 255) + i3;
            i3 = i11 > 255 ? 1 : 0;
            bArr[bArr.length - i10] = (byte) i11;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i12 = (bArr[bArr.length - length] & 255) + i3;
            i3 = i12 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i12;
        }
    }

    @Override // Kd.c
    public final int a(byte[] bArr, boolean z10) {
        k kVar = this.f3132a;
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f3134d > 140737488355328L) {
            return -1;
        }
        if (z10) {
            b(null);
        }
        byte[] bArr2 = this.f3133b;
        kVar.getClass();
        int i3 = length / 8;
        int i10 = i3 / 64;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        byte[] bArr4 = new byte[i3];
        byte[] bArr5 = new byte[64];
        for (int i11 = 0; i11 <= i10; i11++) {
            kVar.update(bArr3, 0, length2);
            kVar.d(0, bArr5);
            int i12 = i11 * 64;
            int i13 = i3 - i12;
            if (i13 > 64) {
                i13 = 64;
            }
            System.arraycopy(bArr5, 0, bArr4, i12, i13);
            c(bArr3, f3130h);
        }
        byte[] bArr6 = this.f3133b;
        int length3 = bArr6.length + 1;
        byte[] bArr7 = new byte[length3];
        System.arraycopy(bArr6, 0, bArr7, 1, bArr6.length);
        bArr7[0] = 3;
        kVar.getClass();
        byte[] bArr8 = new byte[64];
        kVar.update(bArr7, 0, length3);
        kVar.d(0, bArr8);
        c(this.f3133b, bArr8);
        c(this.f3133b, this.c);
        long j = this.f3134d;
        c(this.f3133b, new byte[]{(byte) (j >> 24), (byte) (j >> 16), (byte) (j >> 8), (byte) j});
        this.f3134d++;
        System.arraycopy(bArr4, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // Kd.c
    public final void b(byte[] bArr) {
        byte[] bArrF = this.f3135e.f();
        if (bArrF.length < (this.f3136f + 7) / 8) {
            throw new IllegalStateException("Insufficient entropy provided by entropy source");
        }
        byte[] bArrF2 = org.bouncycastle.util.d.f(f3130h, this.f3133b, bArrF, bArr);
        k kVar = this.f3132a;
        int i3 = this.f3137g;
        byte[] bArrA = d.a(kVar, bArrF2, i3);
        this.f3133b = bArrA;
        byte[] bArr2 = new byte[bArrA.length + 1];
        bArr2[0] = 0;
        System.arraycopy(bArrA, 0, bArr2, 1, bArrA.length);
        this.c = d.a(kVar, bArr2, i3);
        this.f3134d = 1L;
    }
}
