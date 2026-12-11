package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0195x implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1046a = "Test Selection";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1047b;

    public C0195x(LinkedHashMap linkedHashMap) {
        this.f1047b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0195x)) {
            return false;
        }
        C0195x c0195x = (C0195x) obj;
        return this.f1046a.equals(c0195x.f1046a) && this.f1047b.equals(c0195x.f1047b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1046a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1047b;
    }

    public final int hashCode() {
        return this.f1047b.hashCode() + (this.f1046a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSelectionTrackingEvent(eventName=");
        sb2.append(this.f1046a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1047b, ')');
    }
}
