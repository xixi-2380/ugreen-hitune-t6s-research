package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f996a = "Test Setup Volume Adjust Troubleshoot";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f997b;

    public d0(LinkedHashMap linkedHashMap) {
        this.f997b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f996a.equals(d0Var.f996a) && this.f997b.equals(d0Var.f997b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f996a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f997b;
    }

    public final int hashCode() {
        return this.f997b.hashCode() + (this.f996a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupVolumeAdjustTroubleshootTrackingEvent(eventName=");
        sb2.append(this.f996a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f997b, ')');
    }
}
