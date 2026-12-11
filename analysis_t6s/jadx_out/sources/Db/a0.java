package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f984a = "Test Setup Volume Adjust Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f985b;

    public a0(LinkedHashMap linkedHashMap) {
        this.f985b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f984a.equals(a0Var.f984a) && this.f985b.equals(a0Var.f985b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f984a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f985b;
    }

    public final int hashCode() {
        return this.f985b.hashCode() + (this.f984a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupVolumeAdjustAppearTrackingEvent(eventName=");
        sb2.append(this.f984a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f985b, ')');
    }
}
