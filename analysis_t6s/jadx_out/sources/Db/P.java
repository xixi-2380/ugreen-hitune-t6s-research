package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class P implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f962a = "Test Setup Headphones Load Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f963b;

    public P(LinkedHashMap linkedHashMap) {
        this.f963b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        return this.f962a.equals(p3.f962a) && this.f963b.equals(p3.f963b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f962a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f963b;
    }

    public final int hashCode() {
        return this.f963b.hashCode() + (this.f962a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupHeadphonesLoadFailureTrackingEvent(eventName=");
        sb2.append(this.f962a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f963b, ')');
    }
}
