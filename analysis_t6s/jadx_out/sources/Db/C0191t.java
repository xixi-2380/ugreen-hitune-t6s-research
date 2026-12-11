package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0191t implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1038a = "Test Run Skip";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1039b;

    public C0191t(LinkedHashMap linkedHashMap) {
        this.f1039b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0191t)) {
            return false;
        }
        C0191t c0191t = (C0191t) obj;
        return this.f1038a.equals(c0191t.f1038a) && this.f1039b.equals(c0191t.f1039b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1038a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1039b;
    }

    public final int hashCode() {
        return this.f1039b.hashCode() + (this.f1038a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestRunSkipTrackingEvent(eventName=");
        sb2.append(this.f1038a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1039b, ')');
    }
}
