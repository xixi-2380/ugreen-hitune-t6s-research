package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f952a = "Test Setup Familiarity Tone Set";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f953b;

    public K(Map map) {
        this.f953b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k = (K) obj;
        return kotlin.jvm.internal.h.b(this.f952a, k.f952a) && kotlin.jvm.internal.h.b(this.f953b, k.f953b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f952a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f953b;
    }

    public final int hashCode() {
        return this.f953b.hashCode() + (this.f952a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupFamiliarityToneSetTrackingEvent(eventName=");
        sb2.append(this.f952a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f953b, ')');
    }
}
