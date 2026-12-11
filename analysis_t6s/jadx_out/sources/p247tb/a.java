package p247tb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37748a = "Processing Set Enabled";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f37749b;

    public a(Map map) {
        this.f37749b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f37748a, aVar.f37748a) && h.b(this.f37749b, aVar.f37749b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f37748a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f37749b;
    }

    public final int hashCode() {
        return this.f37749b.hashCode() + (this.f37748a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessingSetEnabledTrackingEvent(eventName=");
        sb2.append(this.f37748a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f37749b, ')');
    }
}
