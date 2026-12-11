package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0182j implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1016a = "Test Practice Finish";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1017b;

    public C0182j(LinkedHashMap linkedHashMap) {
        this.f1017b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0182j)) {
            return false;
        }
        C0182j c0182j = (C0182j) obj;
        return this.f1016a.equals(c0182j.f1016a) && this.f1017b.equals(c0182j.f1017b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1016a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1017b;
    }

    public final int hashCode() {
        return this.f1017b.hashCode() + (this.f1016a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestPracticeFinishTrackingEvent(eventName=");
        sb2.append(this.f1016a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1017b, ')');
    }
}
