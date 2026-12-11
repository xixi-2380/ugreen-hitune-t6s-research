package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f946a = "Test Setup Familiarity Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f947b;

    public H(Map map) {
        this.f947b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        return kotlin.jvm.internal.h.b(this.f946a, h10.f946a) && kotlin.jvm.internal.h.b(this.f947b, h10.f947b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f946a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f947b;
    }

    public final int hashCode() {
        return this.f947b.hashCode() + (this.f946a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupFamiliarityAppearTrackingEvent(eventName=");
        sb2.append(this.f946a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f947b, ')');
    }
}
