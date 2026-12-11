package io.mimi.sdk.authflow.fragment.connectdevice;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31193a = "Device Auth Attempt";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31194b;

    public a(Map map) {
        this.f31194b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f31193a, aVar.f31193a) && kotlin.jvm.internal.h.b(this.f31194b, aVar.f31194b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f31193a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f31194b;
    }

    public final int hashCode() {
        return this.f31194b.hashCode() + (this.f31193a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceAuthAttemptEvent(eventName=");
        sb2.append(this.f31193a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f31194b, ')');
    }
}
