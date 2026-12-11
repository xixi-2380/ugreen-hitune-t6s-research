package p200pb;

import androidx.appcompat.widget.d1;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37169a = "Profile Onboarding Log In";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f37170b;

    public b(Map map) {
        this.f37170b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f37169a, bVar.f37169a) && h.b(this.f37170b, bVar.f37170b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f37169a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f37170b;
    }

    public final int hashCode() {
        return this.f37170b.hashCode() + (this.f37169a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileOnboardingLogInTrackingEvent(eventName=");
        sb2.append(this.f37169a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f37170b, ')');
    }
}
