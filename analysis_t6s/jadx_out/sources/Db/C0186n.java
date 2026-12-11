package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0186n implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1026a = "Test Practice Start";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1027b;

    public C0186n(LinkedHashMap linkedHashMap) {
        this.f1027b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0186n)) {
            return false;
        }
        C0186n c0186n = (C0186n) obj;
        return this.f1026a.equals(c0186n.f1026a) && this.f1027b.equals(c0186n.f1027b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1026a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1027b;
    }

    public final int hashCode() {
        return this.f1027b.hashCode() + (this.f1026a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestPracticeStartTrackingEvent(eventName=");
        sb2.append(this.f1026a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1027b, ')');
    }
}
