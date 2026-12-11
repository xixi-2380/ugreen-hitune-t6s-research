package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: renamed from: Db.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0176d implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f994a = "TestFlow Finish";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f995b;

    public C0176d(Map map) {
        this.f995b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0176d)) {
            return false;
        }
        C0176d c0176d = (C0176d) obj;
        return kotlin.jvm.internal.h.b(this.f994a, c0176d.f994a) && kotlin.jvm.internal.h.b(this.f995b, c0176d.f995b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f994a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f995b;
    }

    public final int hashCode() {
        return this.f995b.hashCode() + (this.f994a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestFlowFinishTrackingEvent(eventName=");
        sb2.append(this.f994a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f995b, ')');
    }
}
