package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0190s implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1036a = "Test Run Resume";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1037b;

    public C0190s(LinkedHashMap linkedHashMap) {
        this.f1037b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0190s)) {
            return false;
        }
        C0190s c0190s = (C0190s) obj;
        return this.f1036a.equals(c0190s.f1036a) && this.f1037b.equals(c0190s.f1037b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1036a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1037b;
    }

    public final int hashCode() {
        return this.f1037b.hashCode() + (this.f1036a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestRunResumeTrackingEvent(eventName=");
        sb2.append(this.f1036a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1037b, ')');
    }
}
