package p295yb;

import androidx.compose.foundation.text.o;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f39408b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39407a = "Results Appear";
    public final String c = "Results Disappear";

    public e(Map map) {
        this.f39408b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return h.b(this.f39407a, eVar.f39407a) && h.b(this.f39408b, eVar.f39408b) && h.b(this.c, eVar.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f39407a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f39408b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f39408b.hashCode() + (this.f39407a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestResultsAppearTrackingEvent(eventName=");
        sb2.append(this.f39407a);
        sb2.append(", properties=");
        sb2.append(this.f39408b);
        sb2.append(", finishEventName=");
        return o.t(sb2, this.c, ')');
    }
}
