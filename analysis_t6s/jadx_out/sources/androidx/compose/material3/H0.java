package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H0 extends L5.a implements G0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f9891f;

    public H0(Long l3, Long l10, p119ic.i iVar, int i3, D2 d10, Locale locale) {
        L lB;
        super(l10, iVar, d10, locale);
        if (l3 != null) {
            lB = ((M) this.c).b(l3.longValue());
            int i10 = lB.f9930a;
            if (!iVar.contains(i10)) {
                throw new IllegalArgumentException(("The provided initial date's year (" + i10 + ") is out of the years range of " + iVar + '.').toString());
            }
        } else {
            lB = null;
        }
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f9890e = C0663c.J(lB, t3);
        this.f9891f = C0663c.J(new P0(i3), t3);
    }

    public final int c() {
        return ((P0) this.f9891f.getValue()).f9978a;
    }

    public final Long d() {
        L l3 = (L) this.f9890e.getValue();
        if (l3 != null) {
            return Long.valueOf(l3.f9932d);
        }
        return null;
    }
}
