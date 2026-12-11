package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31197a = "Device Auth Camera Permission Request";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31198b;

    public c(Map map) {
        this.f31198b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.h.b(this.f31197a, cVar.f31197a) && kotlin.jvm.internal.h.b(this.f31198b, cVar.f31198b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f31197a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f31198b;
    }

    public final int hashCode() {
        return this.f31198b.hashCode() + (this.f31197a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceAuthCameraPermissionRequestTrackingEvent(eventName=");
        sb2.append(this.f31197a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f31198b, ')');
    }
}
