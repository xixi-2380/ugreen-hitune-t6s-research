package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0178f implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1002a = "Test Interruption Disable";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1003b;

    public C0178f(LinkedHashMap linkedHashMap) {
        this.f1003b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0178f)) {
            return false;
        }
        C0178f c0178f = (C0178f) obj;
        return this.f1002a.equals(c0178f.f1002a) && this.f1003b.equals(c0178f.f1003b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1002a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1003b;
    }

    public final int hashCode() {
        return this.f1003b.hashCode() + (this.f1002a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestInterruptionDisableTrackingEvent(eventName=");
        sb2.append(this.f1002a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1003b, ')');
    }
}
