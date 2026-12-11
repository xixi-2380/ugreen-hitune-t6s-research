package C2;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f554a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f555b = a("RIFF");
    public static final byte[] c = a("WEBP");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f556d = a("VP8 ");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f557e = a("VP8L");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f558f = a("VP8X");

    public static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("ASCII not found!", e10);
        }
    }

    public static boolean b(int i3, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length + i3 <= bArr.length) {
            for (int i10 = 0; i10 < bArr2.length; i10++) {
                if (bArr[i10 + i3] == bArr2[i10]) {
                }
            }
            return true;
        }
        return false;
    }
}
