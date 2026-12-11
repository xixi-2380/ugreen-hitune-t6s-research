package Ja;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2991a = "Sign Up Validation Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2992b;

    public r(Map map) {
        this.f2992b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.h.b(this.f2991a, rVar.f2991a) && kotlin.jvm.internal.h.b(this.f2992b, rVar.f2992b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f2991a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f2992b;
    }

    public final int hashCode() {
        return this.f2992b.hashCode() + (this.f2991a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SignUpValidationFailureTrackingEvent(eventName=");
        sb2.append(this.f2991a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f2992b, ')');
    }
}
