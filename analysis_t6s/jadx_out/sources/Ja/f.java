package Ja;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2967a = "Login";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2968b;

    public f(Map map) {
        this.f2968b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f2967a, fVar.f2967a) && kotlin.jvm.internal.h.b(this.f2968b, fVar.f2968b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f2967a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f2968b;
    }

    public final int hashCode() {
        return this.f2968b.hashCode() + (this.f2967a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LoginTrackingEvent(eventName=");
        sb2.append(this.f2967a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f2968b, ')');
    }
}
