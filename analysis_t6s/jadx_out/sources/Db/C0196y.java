package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0196y implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1048a = "Test Selection View Details";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1049b;

    public C0196y(LinkedHashMap linkedHashMap) {
        this.f1049b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0196y)) {
            return false;
        }
        C0196y c0196y = (C0196y) obj;
        return this.f1048a.equals(c0196y.f1048a) && this.f1049b.equals(c0196y.f1049b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1048a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1049b;
    }

    public final int hashCode() {
        return this.f1049b.hashCode() + (this.f1048a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSelectionViewDetailsTrackingEvent(eventName=");
        sb2.append(this.f1048a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1049b, ')');
    }
}
