package androidx.compose.ui.platform;

import androidx.compose.ui.text.style.ResolvedTextDirection;

/* JADX INFO: renamed from: androidx.compose.ui.platform.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0798c extends S1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0798c f11920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ResolvedTextDirection f11921e = ResolvedTextDirection.Rtl;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ResolvedTextDirection f11922f = ResolvedTextDirection.Ltr;
    public androidx.compose.ui.text.z c;

    @Override // S1.c
    public final int[] f(int i3) {
        int iG;
        if (m().length() <= 0 || i3 >= m().length()) {
            return null;
        }
        ResolvedTextDirection resolvedTextDirection = f11921e;
        if (i3 < 0) {
            androidx.compose.ui.text.z zVar = this.c;
            if (zVar == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            iG = zVar.g(0);
        } else {
            androidx.compose.ui.text.z zVar2 = this.c;
            if (zVar2 == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            int iG2 = zVar2.g(i3);
            iG = x(iG2, resolvedTextDirection) == i3 ? iG2 : iG2 + 1;
        }
        androidx.compose.ui.text.z zVar3 = this.c;
        if (zVar3 == null) {
            kotlin.jvm.internal.h.n("layoutResult");
            throw null;
        }
        if (iG >= zVar3.f12469b.f12275f) {
            return null;
        }
        return i(x(iG, resolvedTextDirection), x(iG, f11922f) + 1);
    }

    @Override // S1.c
    public final int[] r(int i3) {
        int iG;
        if (m().length() <= 0 || i3 <= 0) {
            return null;
        }
        int length = m().length();
        ResolvedTextDirection resolvedTextDirection = f11922f;
        if (i3 > length) {
            androidx.compose.ui.text.z zVar = this.c;
            if (zVar == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            iG = zVar.g(m().length());
        } else {
            androidx.compose.ui.text.z zVar2 = this.c;
            if (zVar2 == null) {
                kotlin.jvm.internal.h.n("layoutResult");
                throw null;
            }
            int iG2 = zVar2.g(i3);
            iG = x(iG2, resolvedTextDirection) + 1 == i3 ? iG2 : iG2 - 1;
        }
        if (iG < 0) {
            return null;
        }
        return i(x(iG, f11921e), x(iG, resolvedTextDirection) + 1);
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
