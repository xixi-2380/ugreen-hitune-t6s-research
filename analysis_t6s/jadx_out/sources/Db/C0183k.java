package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: renamed from: Db.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0183k implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1019a = "Test Practice Restart";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f1020b;

    public C0183k(Map map) {
        this.f1020b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0183k)) {
            return false;
        }
        C0183k c0183k = (C0183k) obj;
        return kotlin.jvm.internal.h.b(this.f1019a, c0183k.f1019a) && kotlin.jvm.internal.h.b(this.f1020b, c0183k.f1020b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1019a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1020b;
    }

    public final int hashCode() {
        return this.f1020b.hashCode() + (this.f1019a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestPracticeRestartTrackingEvent(eventName=");
        sb2.append(this.f1019a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f1020b, ')');
    }
}
