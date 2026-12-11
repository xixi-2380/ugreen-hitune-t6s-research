package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f970a = "Test Setup Mic Permission Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f971b;

    public U(Map map) {
        this.f971b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u3 = (U) obj;
        return kotlin.jvm.internal.h.b(this.f970a, u3.f970a) && kotlin.jvm.internal.h.b(this.f971b, u3.f971b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f970a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f971b;
    }

    public final int hashCode() {
        return this.f971b.hashCode() + (this.f970a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupMicPermissionFailureTrackingEvent(eventName=");
        sb2.append(this.f970a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f971b, ')');
    }
}
