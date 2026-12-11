package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0175c implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f990a = "Test Abort";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f991b;

    public C0175c(LinkedHashMap linkedHashMap) {
        this.f991b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0175c)) {
            return false;
        }
        C0175c c0175c = (C0175c) obj;
        return this.f990a.equals(c0175c.f990a) && this.f991b.equals(c0175c.f991b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f990a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f991b;
    }

    public final int hashCode() {
        return this.f991b.hashCode() + (this.f990a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestAbortTrackingEvent(eventName=");
        sb2.append(this.f990a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f991b, ')');
    }
}
