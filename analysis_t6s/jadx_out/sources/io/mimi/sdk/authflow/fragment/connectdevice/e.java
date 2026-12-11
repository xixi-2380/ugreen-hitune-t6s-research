package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31201a = "Device Auth Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31202b;

    public e(Map map) {
        this.f31202b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f31201a, eVar.f31201a) && kotlin.jvm.internal.h.b(this.f31202b, eVar.f31202b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f31201a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f31202b;
    }

    public final int hashCode() {
        return this.f31202b.hashCode() + (this.f31201a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceAuthFailureTrackingEvent(eventName=");
        sb2.append(this.f31201a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f31202b, ')');
    }
}
