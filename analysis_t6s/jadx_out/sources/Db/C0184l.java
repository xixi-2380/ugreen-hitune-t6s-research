package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0184l implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1022a = "Test Practice Skip";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1023b;

    public C0184l(LinkedHashMap linkedHashMap) {
        this.f1023b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0184l)) {
            return false;
        }
        C0184l c0184l = (C0184l) obj;
        return this.f1022a.equals(c0184l.f1022a) && this.f1023b.equals(c0184l.f1023b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1022a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1023b;
    }

    public final int hashCode() {
        return this.f1023b.hashCode() + (this.f1022a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestPracticeSkipTrackingEvent(eventName=");
        sb2.append(this.f1022a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1023b, ')');
    }
}
