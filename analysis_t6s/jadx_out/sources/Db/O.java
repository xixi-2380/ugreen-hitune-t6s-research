package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f960a = "Test Setup Headphones Load Attempt";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f961b;

    public O(LinkedHashMap linkedHashMap) {
        this.f961b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        return this.f960a.equals(o3.f960a) && this.f961b.equals(o3.f961b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f960a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f961b;
    }

    public final int hashCode() {
        return this.f961b.hashCode() + (this.f960a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupHeadphonesLoadAttemptTrackingEvent(eventName=");
        sb2.append(this.f960a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f961b, ')');
    }
}
