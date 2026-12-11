package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M0 extends L5.a implements L0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f9938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f9939g;

    public M0(Long l3, Long l10, Long l11, p119ic.i iVar, int i3, D2 d10, Locale locale) {
        super(l11, iVar, d10, locale);
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f9937e = C0663c.J(null, t3);
        this.f9938f = C0663c.J(null, t3);
        f(l3, l10);
        this.f9939g = C0663c.J(new P0(i3), t3);
    }

    public final int c() {
        return ((P0) this.f9939g.getValue()).f9978a;
    }

    public final Long d() {
        L l3 = (L) this.f9938f.getValue();
        if (l3 != null) {
            return Long.valueOf(l3.f9932d);
        }
        return null;
    }

    public final Long e() {
        L l3 = (L) this.f9937e.getValue();
        if (l3 != null) {
            return Long.valueOf(l3.f9932d);
        }
        return null;
    }

    public final void f(Long l3, Long l10) {
        M m2 = (M) this.c;
        p119ic.i iVar = (p119ic.i) this.f3200b;
        L lB = l3 != null ? m2.b(l3.longValue()) : null;
        L lB2 = l10 != null ? m2.b(l10.longValue()) : null;
        if (lB != null) {
            int i3 = lB.f9930a;
            if (!iVar.contains(i3)) {
                throw new IllegalArgumentException(("The provided start date year (" + i3 + ") is out of the years range of " + iVar + '.').toString());
            }
        }
        if (lB2 != null) {
            int i10 = lB2.f9930a;
            if (!iVar.contains(i10)) {
                throw new IllegalArgumentException(("The provided end date year (" + i10 + ") is out of the years range of " + iVar + '.').toString());
            }
        }
        if (lB2 != null) {
            if (lB == null) {
                throw new IllegalArgumentException("An end date was provided without a start date.");
            }
            if (lB.f9932d > lB2.f9932d) {
                throw new IllegalArgumentException("The provided end date appears before the start date.");
            }
        }
        this.f9937e.setValue(lB);
        this.f9938f.setValue(lB2);
    }
}
