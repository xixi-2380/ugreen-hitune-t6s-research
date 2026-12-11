package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f972a = "Test Setup Mic Permission Request";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f973b;

    public V(Map map) {
        this.f973b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v3 = (V) obj;
        return kotlin.jvm.internal.h.b(this.f972a, v3.f972a) && kotlin.jvm.internal.h.b(this.f973b, v3.f973b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f972a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f973b;
    }

    public final int hashCode() {
        return this.f973b.hashCode() + (this.f972a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupMicPermissionRequestTrackingEvent(eventName=");
        sb2.append(this.f972a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f973b, ')');
    }
}
