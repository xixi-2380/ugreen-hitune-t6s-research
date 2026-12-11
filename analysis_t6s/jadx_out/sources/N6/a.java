package N6;

import com.th3rdwave.safeareacontext.g;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f3752d = p000a.a.f6898b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3754b;
    public byte[] c;

    public static String a(byte[] bArr) {
        int length = bArr.length;
        for (int length2 = bArr.length - 1; length2 >= 0; length2--) {
            byte b10 = bArr[length2];
            if (b10 == -1 || b10 == 0) {
                length--;
            }
        }
        return new String(bArr, 0, length, StandardCharsets.US_ASCII);
    }

    public final String toString() {
        return String.format(Locale.US, "definedId:0x%04d, data: (%d) %s", Integer.valueOf(this.f3753a), Integer.valueOf(this.f3754b), g.d(this.c));
    }
}
