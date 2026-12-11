package p295yb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39405a = "Results Disclaimer Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f39406b;

    public d(Map map) {
        this.f39406b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return h.b(this.f39405a, dVar.f39405a) && h.b(this.f39406b, dVar.f39406b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f39405a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f39406b;
    }

    public final int hashCode() {
        return this.f39406b.hashCode() + (this.f39405a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResultsDisclaimerAppearTrackingEvent(eventName=");
        sb2.append(this.f39405a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f39406b, ')');
    }
}
