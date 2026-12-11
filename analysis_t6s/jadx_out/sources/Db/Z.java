package Db;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f981b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f980a = "Test Setup Start";
    public final String c = "Test Setup Complete";

    public Z(Map map) {
        this.f981b = map;
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z10 = (Z) obj;
        return kotlin.jvm.internal.h.b(this.f980a, z10.f980a) && kotlin.jvm.internal.h.b(this.f981b, z10.f981b) && kotlin.jvm.internal.h.b(this.c, z10.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f980a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f981b;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f981b.hashCode() + (this.f980a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupStartTrackingEvent(eventName=");
        sb2.append(this.f980a);
        sb2.append(", properties=");
        sb2.append(this.f981b);
        sb2.append(", finishEventName=");
        return androidx.compose.foundation.text.o.t(sb2, this.c, ')');
    }
}
