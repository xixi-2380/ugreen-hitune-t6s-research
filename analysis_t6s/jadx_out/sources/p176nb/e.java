package p176nb;

import io.mimi.sdk.core.internal.analytics.k;
import java.util.LinkedHashMap;
import java.util.Map;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36145a = "Profile Launch Personalization Visualization";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f36146b;

    public e(LinkedHashMap linkedHashMap) {
        this.f36146b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f36145a.equals(eVar.f36145a) && this.f36146b.equals(eVar.f36146b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f36145a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f36146b;
    }

    public final int hashCode() {
        return this.f36146b.hashCode() + (this.f36145a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileLaunchPersonalizationVisualizationTrackingEvent(eventName=");
        sb2.append(this.f36145a);
        sb2.append(", properties=");
        return B.c(sb2, this.f36146b, ')');
    }
}
