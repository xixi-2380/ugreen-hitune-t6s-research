package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31203a = "Device Auth Scanner Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31204b;

    public f(Map map) {
        this.f31204b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f31203a, fVar.f31203a) && kotlin.jvm.internal.h.b(this.f31204b, fVar.f31204b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f31203a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f31204b;
    }

    public final int hashCode() {
        return this.f31204b.hashCode() + (this.f31203a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceAuthScannerAppearTrackingEvent(eventName=");
        sb2.append(this.f31203a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f31204b, ')');
    }
}
