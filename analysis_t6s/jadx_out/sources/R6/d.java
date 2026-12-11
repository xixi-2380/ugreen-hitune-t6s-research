package R6;

import Z6.k;
import android.content.Context;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f4527A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4529b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4535i;
    public boolean j;
    public byte[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f4537m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k f4538n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4539o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4546v;
    public boolean w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4547y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4548z;

    public static int a(int i3, int i10) {
        if (i10 >= 0) {
            return i10;
        }
        return (i3 == 11 || i3 == 17 || i3 == 19 || i3 == 10 || i3 == 13) ? 304 : 0;
    }

    public final boolean b(int i3) {
        int i10 = this.f4530d;
        int i11 = this.f4529b;
        k kVar = this.f4538n;
        if (kVar != null) {
            int i12 = this.c;
            if (i12 == 20) {
                if (i10 >= 2 && i3 == 2561 && kVar.f6758Q.f6650b && (i11 == 17 || i11 == 19)) {
                    return false;
                }
            } else if (i12 == 22) {
                if (i3 == 2561 && kVar.f6758Q.f6650b && (i11 == 17 || i11 == 19)) {
                    return false;
                }
            } else if (i12 == 21 && i10 >= 1 && i3 == 2561 && kVar.f6758Q.f6650b && i11 == 15) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LoadParams {");
        sb2.append(String.format("\n\ticType=0x%02X, protocolType=0x%04X, specVersion=0x%02X", Integer.valueOf(this.f4529b), Integer.valueOf(this.c), Integer.valueOf(this.f4530d)));
        sb2.append(String.format("\n\tNAndFlash=%b, compress=%b, dualBank=%b, updateBank=0x%02X,singleVpPackAllowedAtDualBank=%b", Boolean.valueOf(this.f4527A), Boolean.valueOf(this.w), Boolean.valueOf(this.f4544t), Integer.valueOf(this.f4545u), Boolean.valueOf(this.f4547y)));
        int i3 = this.f4543s;
        sb2.append(String.format("\n\tworkMode=0x%02X, preferredFileType=0x%02X, preferredCombineBinType=0x%02X", Integer.valueOf(i3), Integer.valueOf(this.f4531e), Integer.valueOf(this.f4532f)));
        sb2.append(String.format("\n\tlocation=0x%02X, path=%s", Integer.valueOf(this.f4533g), this.f4534h));
        if (this.j) {
            androidx.media3.common.d.A("\n\tfilterIndicator=", com.th3rdwave.safeareacontext.g.d(this.k), sb2);
        }
        if (this.f4536l) {
            androidx.media3.common.d.A("\n\tsortReference=", Arrays.toString(this.f4537m), sb2);
        }
        Locale locale = Locale.US;
        sb2.append("\n\tvalidate: versionCheck=" + this.f4539o + "(" + this.f4540p + "), icCheck=" + this.f4541q + ", sectionSizeCheck=" + this.f4542r + ",ignoreException=false, dataImageValidate=false");
        if (i3 == 24) {
            sb2.append(String.format("\n\tvpId=0x%04X", Integer.valueOf(this.f4548z)));
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
