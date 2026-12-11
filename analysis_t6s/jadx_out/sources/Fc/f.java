package Fc;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends Dc.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f2078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f2079h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2080f;

    static {
        f fVar = new f(new int[]{2, 0, 0}, false);
        f2078g = fVar;
        int i3 = fVar.c;
        int i10 = fVar.f1053b;
        f2079h = (i10 == 1 && i3 == 9) ? new f(new int[]{2, 0, 0}, false) : new f(new int[]{i10, i3 + 1, 0}, false);
        new f(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int[] versionArray, boolean z10) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        kotlin.jvm.internal.h.g(versionArray, "versionArray");
        this.f2080f = z10;
    }

    public final boolean b(f metadataVersionFromLanguageVersion) {
        kotlin.jvm.internal.h.g(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        f fVar = f2078g;
        int i3 = this.c;
        int i10 = this.f1053b;
        if (i10 == 2 && i3 == 0 && fVar.f1053b == 1 && fVar.c == 8) {
            return true;
        }
        if (!this.f2080f) {
            fVar = f2079h;
        }
        int i11 = fVar.f1053b;
        int i12 = metadataVersionFromLanguageVersion.f1053b;
        if (i11 > i12 || (i11 >= i12 && fVar.c > metadataVersionFromLanguageVersion.c)) {
            metadataVersionFromLanguageVersion = fVar;
        }
        boolean z10 = false;
        if ((i10 == 1 && i3 == 0) || i10 == 0) {
            return false;
        }
        int i13 = metadataVersionFromLanguageVersion.f1053b;
        if (i10 > i13 || (i10 >= i13 && i3 > metadataVersionFromLanguageVersion.c)) {
            z10 = true;
        }
        return !z10;
    }
}
