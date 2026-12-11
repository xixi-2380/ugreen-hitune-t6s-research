package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f958a = "Test Setup Headphones Check Set";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f959b;

    public N(LinkedHashMap linkedHashMap) {
        this.f959b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n6 = (N) obj;
        return this.f958a.equals(n6.f958a) && this.f959b.equals(n6.f959b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f958a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f959b;
    }

    public final int hashCode() {
        return this.f959b.hashCode() + (this.f958a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupHeadphonesCheckSetTrackingEvent(eventName=");
        sb2.append(this.f958a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f959b, ')');
    }
}
