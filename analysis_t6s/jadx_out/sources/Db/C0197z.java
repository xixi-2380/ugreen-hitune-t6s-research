package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0197z implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1050a = "Test Setup Activation Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1051b;

    public C0197z(LinkedHashMap linkedHashMap) {
        this.f1051b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0197z)) {
            return false;
        }
        C0197z c0197z = (C0197z) obj;
        return this.f1050a.equals(c0197z.f1050a) && this.f1051b.equals(c0197z.f1051b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1050a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1051b;
    }

    public final int hashCode() {
        return this.f1051b.hashCode() + (this.f1050a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupActivationFailureTrackingEvent(eventName=");
        sb2.append(this.f1050a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f1051b, ')');
    }
}
