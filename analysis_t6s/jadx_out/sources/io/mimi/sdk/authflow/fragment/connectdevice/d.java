package io.mimi.sdk.authflow.fragment.connectdevice;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31200b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31199a = "Device Auth Scanning Start";
    public final String c = "Device Auth Scanning Finish";

    public d(Map map) {
        this.f31200b = map;
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.h.b(this.f31199a, dVar.f31199a) && kotlin.jvm.internal.h.b(this.f31200b, dVar.f31200b) && kotlin.jvm.internal.h.b(this.c, dVar.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f31199a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f31200b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f31200b.hashCode() + (this.f31199a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceAuthCameraScanningStartTrackingEvent(eventName=");
        sb2.append(this.f31199a);
        sb2.append(", properties=");
        sb2.append(this.f31200b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
