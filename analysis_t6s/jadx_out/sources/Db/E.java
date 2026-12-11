package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f940a = "Test Setup Device Prompt View Effects Explainer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f941b;

    public E(LinkedHashMap linkedHashMap) {
        this.f941b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f940a.equals(e10.f940a) && this.f941b.equals(e10.f941b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f940a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f941b;
    }

    public final int hashCode() {
        return this.f941b.hashCode() + (this.f940a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupDevicePromptViewEffectsExplainerTrackingEvent(eventName=");
        sb2.append(this.f940a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f941b, ')');
    }
}
