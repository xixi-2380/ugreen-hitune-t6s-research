package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f957b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f956a = "Test Setup Headphones Check Appear";
    public final String c = "Test Setup Headphones Check Set";

    public M(LinkedHashMap linkedHashMap) {
        this.f957b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m2 = (M) obj;
        return this.f956a.equals(m2.f956a) && this.f957b.equals(m2.f957b) && this.c.equals(m2.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f956a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f957b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f957b.hashCode() + (this.f956a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupHeadphonesCheckAppearsTrackingEvent(eventName=");
        sb2.append(this.f956a);
        sb2.append(", properties=");
        sb2.append(this.f957b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
