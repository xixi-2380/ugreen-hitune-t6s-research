package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0192u implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1041b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1040a = "Test Run Start";
    public final String c = "Test Run Finish";

    public C0192u(LinkedHashMap linkedHashMap) {
        this.f1041b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0192u)) {
            return false;
        }
        C0192u c0192u = (C0192u) obj;
        return this.f1040a.equals(c0192u.f1040a) && this.f1041b.equals(c0192u.f1041b) && this.c.equals(c0192u.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1040a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1041b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f1041b.hashCode() + (this.f1040a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestRunStartTrackingEvent(eventName=");
        sb2.append(this.f1040a);
        sb2.append(", properties=");
        sb2.append(this.f1041b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
