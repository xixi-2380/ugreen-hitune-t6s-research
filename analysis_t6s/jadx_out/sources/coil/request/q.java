package coil.request;

import androidx.appcompat.widget.d1;
import java.util.Map;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f14434b = new q(E.J());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f14435a;

    public q(Map map) {
        this.f14435a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return kotlin.jvm.internal.h.b(this.f14435a, ((q) obj).f14435a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14435a.hashCode();
    }

    public final String toString() {
        return d1.t(new StringBuilder("Tags(tags="), this.f14435a, ')');
    }
}
