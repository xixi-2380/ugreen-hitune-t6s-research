package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0188p implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1030a = "Test Run Finish";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1031b;

    public C0188p(LinkedHashMap linkedHashMap) {
        this.f1031b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0188p)) {
            return false;
        }
        C0188p c0188p = (C0188p) obj;
        return this.f1030a.equals(c0188p.f1030a) && this.f1031b.equals(c0188p.f1031b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1030a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1031b;
    }

    public final int hashCode() {
        return this.f1031b.hashCode() + (this.f1030a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestRunFinishTrackingEvent(eventName=");
        sb2.append(this.f1030a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1031b, ')');
    }
}
