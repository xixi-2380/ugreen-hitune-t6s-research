package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0179g implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1006a = "Test Interruption Finish";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1007b;

    public C0179g(LinkedHashMap linkedHashMap) {
        this.f1007b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0179g)) {
            return false;
        }
        C0179g c0179g = (C0179g) obj;
        return this.f1006a.equals(c0179g.f1006a) && this.f1007b.equals(c0179g.f1007b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1006a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1007b;
    }

    public final int hashCode() {
        return this.f1007b.hashCode() + (this.f1006a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestInterruptionFinishTrackingEvent(eventName=");
        sb2.append(this.f1006a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1007b, ')');
    }
}
