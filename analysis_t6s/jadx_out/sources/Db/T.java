package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f968a = "Test Setup Headphones Selection";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f969b;

    public T(LinkedHashMap linkedHashMap) {
        this.f969b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t3 = (T) obj;
        return this.f968a.equals(t3.f968a) && this.f969b.equals(t3.f969b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f968a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f969b;
    }

    public final int hashCode() {
        return this.f969b.hashCode() + (this.f968a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupHeadphonesSelectionTrackingEvent(eventName=");
        sb2.append(this.f968a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f969b, ')');
    }
}
