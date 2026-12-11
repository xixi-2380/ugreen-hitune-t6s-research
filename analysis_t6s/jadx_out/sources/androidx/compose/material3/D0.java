package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D0 implements C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f9839a = new LinkedHashMap();

    public final String b(Long l3, Locale locale, boolean z10) {
        if (l3 == null) {
            return null;
        }
        return AbstractC0581j.K(l3.longValue(), z10 ? "yMMMMEEEEd" : "yMMMd", locale, this.f9839a);
    }

    public final boolean equals(Object obj) {
        return obj instanceof D0;
    }

    public final int hashCode() {
        return 436998964;
    }
}
