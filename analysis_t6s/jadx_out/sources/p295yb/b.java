package p295yb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39401a = "Result Conditions Disappear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f39402b;

    public b(Map map) {
        this.f39402b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f39401a, bVar.f39401a) && h.b(this.f39402b, bVar.f39402b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f39401a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f39402b;
    }

    public final int hashCode() {
        return this.f39402b.hashCode() + (this.f39401a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResultConditionsDisappearTrackingEvent(eventName=");
        sb2.append(this.f39401a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f39402b, ')');
    }
}
