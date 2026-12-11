package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0177e implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f999b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f998a = "TestFlow Start";
    public final String c = "TestFlow Finish";

    public C0177e(LinkedHashMap linkedHashMap) {
        this.f999b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0177e)) {
            return false;
        }
        C0177e c0177e = (C0177e) obj;
        return this.f998a.equals(c0177e.f998a) && this.f999b.equals(c0177e.f999b) && this.c.equals(c0177e.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f998a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f999b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f999b.hashCode() + (this.f998a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestFlowStartTrackingEvent(eventName=");
        sb2.append(this.f998a);
        sb2.append(", properties=");
        sb2.append(this.f999b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
