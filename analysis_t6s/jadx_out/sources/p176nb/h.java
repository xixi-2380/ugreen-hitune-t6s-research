package p176nb;

import io.mimi.sdk.core.internal.analytics.k;
import java.util.LinkedHashMap;
import java.util.Map;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36151a = "Profile Onboarding Failure";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f36152b;

    public h(LinkedHashMap linkedHashMap) {
        this.f36152b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f36151a.equals(hVar.f36151a) && this.f36152b.equals(hVar.f36152b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f36151a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f36152b;
    }

    public final int hashCode() {
        return this.f36152b.hashCode() + (this.f36151a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileOnboardingFailureTrackingEvent(eventName=");
        sb2.append(this.f36151a);
        sb2.append(", properties=");
        return B.c(sb2, this.f36152b, ')');
    }
}
