package p295yb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39409a = "Results Disappear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f39410b;

    public f(Map map) {
        this.f39410b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return h.b(this.f39409a, fVar.f39409a) && h.b(this.f39410b, fVar.f39410b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f39409a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f39410b;
    }

    public final int hashCode() {
        return this.f39410b.hashCode() + (this.f39409a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestResultsDisappearTrackingEvent(eventName=");
        sb2.append(this.f39409a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f39410b, ')');
    }
}
