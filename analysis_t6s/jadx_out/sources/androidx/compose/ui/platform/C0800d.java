package androidx.compose.ui.platform;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.ui.platform.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0800d extends S1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0800d f11925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ResolvedTextDirection f11926f = ResolvedTextDirection.Rtl;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ResolvedTextDirection f11927g = ResolvedTextDirection.Ltr;
    public androidx.compose.ui.text.z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.semantics.p f11928d;

    @Override // S1.c
    public final int[] f(int i3) {
        int iH;
        if (m().length() <= 0 || i3 >= m().length()) {
            return null;
        }
        try {
            androidx.compose.ui.semantics.p pVar = this.f11928d;
            if (pVar == null) {
                kotlin.jvm.internal.h.n("node");
                throw null;
            }
            int iX = p078fc.b.X(pVar.e().d());
            if (i3 <= 0) {
                i3 = 0;
            }
            androidx.compose.ui.text.z zVar = this.c;
            if (zVar == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            int iG = zVar.g(i3);
            androidx.compose.ui.text.z zVar2 = this.c;
            if (zVar2 == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            float fL = zVar2.l(iG) + iX;
            androidx.compose.ui.text.z zVar3 = this.c;
            if (zVar3 == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            if (zVar3 == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            if (fL < zVar3.l(zVar3.f12469b.f12275f - 1)) {
                androidx.compose.ui.text.z zVar4 = this.c;
                if (zVar4 == null) {
                    kotlin.jvm.internal.h.n("layoutResult");
                    throw null;
                }
                iH = zVar4.h(fL);
            } else {
                androidx.compose.ui.text.z zVar5 = this.c;
                if (zVar5 == null) {
                    kotlin.jvm.internal.h.n("layoutResult");
                    throw null;
                }
                iH = zVar5.f12469b.f12275f;
            }
            return i(i3, x(iH - 1, f11927g) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // S1.c
    public final int[] r(int i3) {
        int iH;
        if (m().length() <= 0 || i3 <= 0) {
            return null;
        }
        try {
            androidx.compose.ui.semantics.p pVar = this.f11928d;
            if (pVar == null) {
                kotlin.jvm.internal.h.n("node");
                throw null;
            }
            int iX = p078fc.b.X(pVar.e().d());
            int length = m().length();
            if (length <= i3) {
                i3 = length;
            }
            androidx.compose.ui.text.z zVar = this.c;
            if (zVar == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            int iG = zVar.g(i3);
            androidx.compose.ui.text.z zVar2 = this.c;
            if (zVar2 == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            float fL = zVar2.l(iG) - iX;
            if (fL > CropImageView.DEFAULT_ASPECT_RATIO) {
                androidx.compose.ui.text.z zVar3 = this.c;
                if (zVar3 == null) {
                    kotlin.jvm.internal.h.n("layoutResult");
                    throw null;
                }
                iH = zVar3.h(fL);
            } else {
                iH = 0;
            }
            if (i3 == m().length() && iH < iG) {
                iH++;
            }
            return i(x(iH, f11926f), i3);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int x(int i3, ResolvedTextDirection resolvedTextDirection) {
        androidx.compose.ui.text.z zVar = this.c;
        if (zVar == null) {
            kotlin.jvm.internal.h.n("layoutResult");
            throw null;
        }
        int iK = zVar.k(i3);
        androidx.compose.ui.text.z zVar2 = this.c;
        if (zVar2 == null) {
            kotlin.jvm.internal.h.n("layoutResult");
            throw null;
        }
        if (resolvedTextDirection != zVar2.m(iK)) {
            androidx.compose.ui.text.z zVar3 = this.c;
            if (zVar3 != null) {
                return zVar3.k(i3);
            }
            kotlin.jvm.internal.h.n("layoutResult");
            throw null;
        }
        androidx.compose.ui.text.z zVar4 = this.c;
        if (zVar4 != null) {
            return zVar4.f(i3, false) - 1;
        }
        kotlin.jvm.internal.h.n("layoutResult");
        throw null;
    }
}
