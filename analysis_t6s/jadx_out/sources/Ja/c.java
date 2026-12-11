package Ja;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2961a = "Login Attempt";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2962b;

    public c(Map map) {
        this.f2962b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.h.b(this.f2961a, cVar.f2961a) && kotlin.jvm.internal.h.b(this.f2962b, cVar.f2962b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f2961a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f2962b;
    }

    public final int hashCode() {
        return this.f2962b.hashCode() + (this.f2961a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LoginAttemptTrackingEvent(eventName=");
        sb2.append(this.f2961a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f2962b, ')');
    }
}
