package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f988a = "Test Setup Volume Adjust Set";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f989b;

    public b0(LinkedHashMap linkedHashMap) {
        this.f989b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f988a.equals(b0Var.f988a) && this.f989b.equals(b0Var.f989b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f988a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f989b;
    }

    public final int hashCode() {
        return this.f989b.hashCode() + (this.f988a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupVolumeAdjustSetTrackingEvent(eventName=");
        sb2.append(this.f988a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f989b, ')');
    }
}
