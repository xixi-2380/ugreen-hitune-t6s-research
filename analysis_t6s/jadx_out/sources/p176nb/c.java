package p176nb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36141a = "Profile Launch Account Portal";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36142b;

    public c(Map map) {
        this.f36142b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return h.b(this.f36141a, cVar.f36141a) && h.b(this.f36142b, cVar.f36142b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f36141a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f36142b;
    }

    public final int hashCode() {
        return this.f36142b.hashCode() + (this.f36141a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileLaunchAccountPortalTrackingEvent(eventName=");
        sb2.append(this.f36141a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f36142b, ')');
    }
}
