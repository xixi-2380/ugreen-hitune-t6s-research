package Db;

import java.util.Map;

/* JADX INFO: renamed from: Db.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0181i implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f1014b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1013a = "Test Practice Appear";
    public final String c = "Test Practice Finish";

    public C0181i(Map map) {
        this.f1014b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0181i)) {
            return false;
        }
        C0181i c0181i = (C0181i) obj;
        return kotlin.jvm.internal.h.b(this.f1013a, c0181i.f1013a) && kotlin.jvm.internal.h.b(this.f1014b, c0181i.f1014b) && kotlin.jvm.internal.h.b(this.c, c0181i.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1013a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1014b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f1014b.hashCode() + (this.f1013a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestPracticeAppearTrackingEvent(eventName=");
        sb2.append(this.f1013a);
        sb2.append(", properties=");
        sb2.append(this.f1014b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
