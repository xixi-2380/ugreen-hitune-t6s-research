package p176nb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36139a = "Profile Disappear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36140b;

    public b(Map map) {
        this.f36140b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f36139a, bVar.f36139a) && h.b(this.f36140b, bVar.f36140b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f36139a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f36140b;
    }

    public final int hashCode() {
        return this.f36140b.hashCode() + (this.f36139a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileDisappearTrackingEvent(eventName=");
        sb2.append(this.f36139a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f36140b, ')');
    }
}
