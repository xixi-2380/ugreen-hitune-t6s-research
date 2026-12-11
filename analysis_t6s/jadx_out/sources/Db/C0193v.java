package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: renamed from: Db.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0193v implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1042a = "Test Selection Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f1043b;

    public C0193v(Map map) {
        this.f1043b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0193v)) {
            return false;
        }
        C0193v c0193v = (C0193v) obj;
        return kotlin.jvm.internal.h.b(this.f1042a, c0193v.f1042a) && kotlin.jvm.internal.h.b(this.f1043b, c0193v.f1043b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1042a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1043b;
    }

    public final int hashCode() {
        return this.f1043b.hashCode() + (this.f1042a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSelectionAppearTrackingEvent(eventName=");
        sb2.append(this.f1042a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f1043b, ')');
    }
}
