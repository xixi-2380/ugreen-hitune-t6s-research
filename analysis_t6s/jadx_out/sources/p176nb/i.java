package p176nb;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import io.mimi.sdk.core.internal.analytics.k;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36153a = "Profile Onboarding Start";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36154b = "Profile Onboarding Complete";
    public final Map c;

    public i(Map map) {
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return h.b(this.f36153a, iVar.f36153a) && h.b(this.f36154b, iVar.f36154b) && h.b(this.c, iVar.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f36153a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f36153a.hashCode() * 31, 31, this.f36154b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProfileOnboardingStartEvent(eventName=");
        sb2.append(this.f36153a);
        sb2.append(", finishEventName=");
        sb2.append(this.f36154b);
        sb2.append(", properties=");
        return d1.t(sb2, this.c, ')');
    }
}
