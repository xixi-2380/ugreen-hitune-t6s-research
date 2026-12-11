package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f950a = "Test Setup Familiarity Noise Set";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f951b;

    public J(Map map) {
        this.f951b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j = (J) obj;
        return kotlin.jvm.internal.h.b(this.f950a, j.f950a) && kotlin.jvm.internal.h.b(this.f951b, j.f951b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f950a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f951b;
    }

    public final int hashCode() {
        return this.f951b.hashCode() + (this.f950a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupFamiliarityNoiseSetTrackingEvent(eventName=");
        sb2.append(this.f950a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f951b, ')');
    }
}
