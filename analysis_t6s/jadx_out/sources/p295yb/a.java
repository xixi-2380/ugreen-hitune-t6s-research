package p295yb;

import androidx.compose.foundation.text.o;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f39400b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39399a = "Result Conditions Appear";
    public final String c = "Result Conditions Disappear";

    public a(Map map) {
        this.f39400b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f39399a, aVar.f39399a) && h.b(this.f39400b, aVar.f39400b) && h.b(this.c, aVar.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f39399a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f39400b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f39400b.hashCode() + (this.f39399a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResultConditionsAppearTrackingEvent(eventName=");
        sb2.append(this.f39399a);
        sb2.append(", properties=");
        sb2.append(this.f39400b);
        sb2.append(", finishEventName=");
        return o.t(sb2, this.c, ')');
    }
}
