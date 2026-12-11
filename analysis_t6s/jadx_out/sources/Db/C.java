package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f936a = "Test Setup Device Prompt View Accessibility Explainer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f937b;

    public C(LinkedHashMap linkedHashMap) {
        this.f937b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c = (C) obj;
        return this.f936a.equals(c.f936a) && this.f937b.equals(c.f937b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f936a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f937b;
    }

    public final int hashCode() {
        return this.f937b.hashCode() + (this.f936a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupDevicePromptViewAccessibilityExplainerTrackingEvent(eventName=");
        sb2.append(this.f936a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f937b, ')');
    }
}
