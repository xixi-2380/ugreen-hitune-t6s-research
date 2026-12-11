package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f967b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f966a = "Test Setup Headphones Selection Appear";
    public final String c = "Test Setup Headphones Selection";

    public S(LinkedHashMap linkedHashMap) {
        this.f967b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return this.f966a.equals(s10.f966a) && this.f967b.equals(s10.f967b) && this.c.equals(s10.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f966a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f967b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f967b.hashCode() + (this.f966a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupHeadphonesSelectionAppearsTrackingEvent(eventName=");
        sb2.append(this.f966a);
        sb2.append(", properties=");
        sb2.append(this.f967b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
