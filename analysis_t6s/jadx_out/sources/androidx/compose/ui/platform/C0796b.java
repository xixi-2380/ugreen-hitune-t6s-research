package androidx.compose.ui.platform;

import java.text.BreakIterator;

/* JADX INFO: renamed from: androidx.compose.ui.platform.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0796b extends S1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0796b f11915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0796b f11916f;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BreakIterator f11917d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0796b(int i3) {
        super(2, false);
        this.c = i3;
    }

    @Override // S1.c
    public final int[] f(int i3) {
        switch (this.c) {
            case 0:
                int length = m().length();
                if (length <= 0 || i3 >= length) {
                    return null;
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                do {
                    BreakIterator breakIterator = this.f11917d;
                    if (breakIterator == null) {
                        kotlin.jvm.internal.h.n("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i3)) {
                        BreakIterator breakIterator2 = this.f11917d;
                        if (breakIterator2 == null) {
                            kotlin.jvm.internal.h.n("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i3);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return i(i3, iFollowing);
                    }
                    BreakIterator breakIterator3 = this.f11917d;
                    if (breakIterator3 == null) {
                        kotlin.jvm.internal.h.n("impl");
                        throw null;
                    }
                    i3 = breakIterator3.following(i3);
                } while (i3 != -1);
                return null;
            default:
                if (m().length() <= 0 || i3 >= m().length()) {
                    return null;
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                while (!z(i3) && (!z(i3) || (i3 != 0 && z(i3 - 1)))) {
                    BreakIterator breakIterator4 = this.f11917d;
                    if (breakIterator4 == null) {
                        kotlin.jvm.internal.h.n("impl");
                        throw null;
                    }
                    i3 = breakIterator4.following(i3);
                    if (i3 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f11917d;
                if (breakIterator5 == null) {
                    kotlin.jvm.internal.h.n("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i3);
                if (iFollowing2 == -1 || !y(iFollowing2)) {
                    return null;
                }
                return i(i3, iFollowing2);
        }
    }

    @Override // S1.c
    public final int[] r(int i3) {
        switch (this.c) {
            case 0:
                int length = m().length();
                if (length <= 0 || i3 <= 0) {
                    return null;
                }
                if (i3 > length) {
                    i3 = length;
                }
                do {
                    BreakIterator breakIterator = this.f11917d;
                    if (breakIterator == null) {
                        kotlin.jvm.internal.h.n("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i3)) {
                        BreakIterator breakIterator2 = this.f11917d;
                        if (breakIterator2 == null) {
                            kotlin.jvm.internal.h.n("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i3);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return i(iPreceding, i3);
                    }
                    BreakIterator breakIterator3 = this.f11917d;
                    if (breakIterator3 == null) {
                        kotlin.jvm.internal.h.n("impl");
                        throw null;
                    }
                    i3 = breakIterator3.preceding(i3);
                } while (i3 != -1);
                return null;
            default:
                int length2 = m().length();
                if (length2 <= 0 || i3 <= 0) {
                    return null;
                }
                if (i3 > length2) {
                    i3 = length2;
                }
                while (i3 > 0 && !z(i3 - 1) && !y(i3)) {
                    BreakIterator breakIterator4 = this.f11917d;
                    if (breakIterator4 == null) {
                        kotlin.jvm.internal.h.n("impl");
                        throw null;
                    }
                    i3 = breakIterator4.preceding(i3);
                    if (i3 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f11917d;
                if (breakIterator5 == null) {
                    kotlin.jvm.internal.h.n("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i3);
                if (iPreceding2 == -1 || !z(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !z(iPreceding2 - 1)) {
                    return i(iPreceding2, i3);
                }
                return null;
        }
    }

    public final void x(String str) {
        switch (this.c) {
            case 0:
                this.f4633a = str;
                BreakIterator breakIterator = this.f11917d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    kotlin.jvm.internal.h.n("impl");
                    throw null;
                }
            default:
                this.f4633a = str;
                BreakIterator breakIterator2 = this.f11917d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    kotlin.jvm.internal.h.n("impl");
                    throw null;
                }
        }
    }

    public boolean y(int i3) {
        if (i3 <= 0 || !z(i3 - 1)) {
            return false;
        }
        return i3 == m().length() || !z(i3);
    }

    public boolean z(int i3) {
        if (i3 < 0 || i3 >= m().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m().codePointAt(i3));
    }
}
