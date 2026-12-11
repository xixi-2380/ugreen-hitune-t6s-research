package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31205a = "Device Auth Scanning Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31206b;

    public g(Map map) {
        this.f31206b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.h.b(this.f31205a, gVar.f31205a) && kotlin.jvm.internal.h.b(this.f31206b, gVar.f31206b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f31205a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f31206b;
    }

    public final int hashCode() {
        return this.f31206b.hashCode() + (this.f31205a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceAuthScanningFailureTrackingEvent(eventName=");
        sb2.append(this.f31205a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f31206b, ')');
    }
}
