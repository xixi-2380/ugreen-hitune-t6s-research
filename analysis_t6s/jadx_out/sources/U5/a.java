package U5;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f5212a = new char[64];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5213b;

    static {
        char c = 'A';
        int i3 = 0;
        while (c <= 'Z') {
            f5212a[i3] = c;
            c = (char) (c + 1);
            i3++;
        }
        char c10 = 'a';
        while (c10 <= 'z') {
            f5212a[i3] = c10;
            c10 = (char) (c10 + 1);
            i3++;
        }
        char c11 = '0';
        while (c11 <= '9') {
            f5212a[i3] = c11;
            c11 = (char) (c11 + 1);
            i3++;
        }
        char[] cArr = f5212a;
        cArr[i3] = '+';
        cArr[i3 + 1] = '/';
        f5213b = new byte[128];
        int i10 = 0;
        while (true) {
            byte[] bArr = f5213b;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = -1;
            i10++;
        }
        for (int i11 = 0; i11 < 64; i11++) {
            f5213b[f5212a[i11]] = (byte) i11;
        }
    }
}
