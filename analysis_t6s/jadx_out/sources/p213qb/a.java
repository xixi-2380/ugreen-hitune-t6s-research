package p213qb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37481a = "Profile Show Disclaimer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f37482b;

    public a(Map map) {
        this.f37482b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f37481a, aVar.f37481a) && h.b(this.f37482b, aVar.f37482b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f37481a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f37482b;
    }

    public final int hashCode() {
        return this.f37482b.hashCode() + (this.f37481a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileOnboardedShowDisclaimerTrackingEvent(eventName=");
        sb2.append(this.f37481a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f37482b, ')');
    }
}
