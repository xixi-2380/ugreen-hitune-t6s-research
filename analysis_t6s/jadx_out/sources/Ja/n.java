package Ja;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2983a = "Sign Up Landing Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2984b;

    public n(Map map) {
        this.f2984b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.h.b(this.f2983a, nVar.f2983a) && kotlin.jvm.internal.h.b(this.f2984b, nVar.f2984b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f2983a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f2984b;
    }

    public final int hashCode() {
        return this.f2984b.hashCode() + (this.f2983a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SignUpLandingAppearTrackingEvent(eventName=");
        sb2.append(this.f2983a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f2984b, ')');
    }
}
