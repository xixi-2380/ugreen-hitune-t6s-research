package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class W implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f974a = "Test Setup Phone Blacklisted Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f975b;

    public W(LinkedHashMap linkedHashMap) {
        this.f975b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w = (W) obj;
        return this.f974a.equals(w.f974a) && this.f975b.equals(w.f975b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f974a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f975b;
    }

    public final int hashCode() {
        return this.f975b.hashCode() + (this.f974a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupPhoneBlacklistedAppearEvent(eventName=");
        sb2.append(this.f974a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f975b, ')');
    }
}
