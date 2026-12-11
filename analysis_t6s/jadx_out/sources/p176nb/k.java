package p176nb;

import androidx.appcompat.widget.d1;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36157a = "Profile Show Audiogram Per Ear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36158b;

    public k(Map map) {
        this.f36158b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return h.b(this.f36157a, kVar.f36157a) && h.b(this.f36158b, kVar.f36158b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f36157a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f36158b;
    }

    public final int hashCode() {
        return this.f36158b.hashCode() + (this.f36157a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileShowAudiogramPerEarTrackingEvent(eventName=");
        sb2.append(this.f36157a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f36158b, ')');
    }
}
