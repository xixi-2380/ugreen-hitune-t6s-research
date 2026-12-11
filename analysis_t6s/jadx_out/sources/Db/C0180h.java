package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0180h implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1011b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1010a = "Test Interruption Start";
    public final String c = "Test Interruption Finish";

    public C0180h(LinkedHashMap linkedHashMap) {
        this.f1011b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0180h)) {
            return false;
        }
        C0180h c0180h = (C0180h) obj;
        return this.f1010a.equals(c0180h.f1010a) && this.f1011b.equals(c0180h.f1011b) && this.c.equals(c0180h.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1010a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1011b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f1011b.hashCode() + (this.f1010a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestInterruptionStartTrackingEvent(eventName=");
        sb2.append(this.f1010a);
        sb2.append(", properties=");
        sb2.append(this.f1011b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
