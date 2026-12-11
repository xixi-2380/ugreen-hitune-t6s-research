package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f944a = "Test Setup Environment Set";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f945b;

    public G(LinkedHashMap linkedHashMap) {
        this.f945b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g3 = (G) obj;
        return this.f944a.equals(g3.f944a) && this.f945b.equals(g3.f945b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f944a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f945b;
    }

    public final int hashCode() {
        return this.f945b.hashCode() + (this.f944a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupEnvironmentSetTrackingEvent(eventName=");
        sb2.append(this.f944a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f945b, ')');
    }
}
