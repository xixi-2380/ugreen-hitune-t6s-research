package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f934a = "Test Setup Device Prompt Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f935b;

    public B(LinkedHashMap linkedHashMap) {
        this.f935b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return this.f934a.equals(b10.f934a) && this.f935b.equals(b10.f935b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f934a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f935b;
    }

    public final int hashCode() {
        return this.f935b.hashCode() + (this.f934a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupDevicePromptAppearsTrackingEvent(eventName=");
        sb2.append(this.f934a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f935b, ')');
    }
}
