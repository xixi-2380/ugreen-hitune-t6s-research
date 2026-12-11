package S;

import B4.C0165e;
import java.util.Locale;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0165e f4607a;

    public a(C0165e c0165e) {
        this.f4607a = c0165e;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return h.b(((Locale) this.f4607a.f234b).toLanguageTag(), ((Locale) ((a) obj).f4607a.f234b).toLanguageTag());
    }

    public final int hashCode() {
        return ((Locale) this.f4607a.f234b).toLanguageTag().hashCode();
    }

    public final String toString() {
        return ((Locale) this.f4607a.f234b).toLanguageTag();
    }
}
