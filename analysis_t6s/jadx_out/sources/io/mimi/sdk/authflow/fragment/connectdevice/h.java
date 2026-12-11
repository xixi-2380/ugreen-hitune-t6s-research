package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31207a = "Device Auth Scanning Finish";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31208b;

    public h(Map map) {
        this.f31208b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.h.b(this.f31207a, hVar.f31207a) && kotlin.jvm.internal.h.b(this.f31208b, hVar.f31208b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f31207a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f31208b;
    }

    public final int hashCode() {
        return this.f31208b.hashCode() + (this.f31207a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceAuthScanningFinishTrackingEvent(eventName=");
        sb2.append(this.f31207a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f31208b, ')');
    }
}
