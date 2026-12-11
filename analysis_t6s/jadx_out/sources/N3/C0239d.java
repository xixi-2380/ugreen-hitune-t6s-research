package N3;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Arrays;

/* JADX INFO: renamed from: N3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0239d {
    public static final C0239d c = new C0239d(8, new int[]{2});

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0239d f3581d = new C0239d(8, new int[]{2, 5, 6});

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f3582e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3584b;

    public C0239d(int i3, int[] iArr) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f3583a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f3583a = new int[0];
        }
        this.f3584b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0239d)) {
            return false;
        }
        C0239d c0239d = (C0239d) obj;
        return Arrays.equals(this.f3583a, c0239d.f3583a) && this.f3584b == c0239d.f3584b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f3583a) * 31) + this.f3584b;
    }

    public final String toString() {
        String string = Arrays.toString(this.f3583a);
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(67, string));
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(this.f3584b);
        sb2.append(", supportedEncodings=");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
