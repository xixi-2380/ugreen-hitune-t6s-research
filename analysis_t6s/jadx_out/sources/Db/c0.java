package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f993b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f992a = "Test Setup Volume Adjust Start";
    public final String c = "Test Setup Volume Adjust Set";

    public c0(LinkedHashMap linkedHashMap) {
        this.f993b = linkedHashMap;
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f992a.equals(c0Var.f992a) && this.f993b.equals(c0Var.f993b) && this.c.equals(c0Var.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f992a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f993b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f993b.hashCode() + (this.f992a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupVolumeAdjustStartTrackingEvent(eventName=");
        sb2.append(this.f992a);
        sb2.append(", properties=");
        sb2.append(this.f993b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
