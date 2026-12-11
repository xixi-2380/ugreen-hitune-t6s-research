package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f938a = "Test Setup Device Prompt View Do Not Disturb Explainer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f939b;

    public D(LinkedHashMap linkedHashMap) {
        this.f939b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return this.f938a.equals(d10.f938a) && this.f939b.equals(d10.f939b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f938a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f939b;
    }

    public final int hashCode() {
        return this.f939b.hashCode() + (this.f938a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupDevicePromptViewDoNotDisturbExplainerTrackingEvent(eventName=");
        sb2.append(this.f938a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f939b, ')');
    }
}
