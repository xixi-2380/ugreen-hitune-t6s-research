package Ja;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2959a = "AuthFlow Start";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2960b = "AuthFlow Finish";
    public final Map c;

    public b(Map map) {
        this.c = map;
    }

    public final String a() {
        return this.f2960b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.h.b(this.f2959a, bVar.f2959a) && kotlin.jvm.internal.h.b(this.f2960b, bVar.f2960b) && kotlin.jvm.internal.h.b(this.c, bVar.c);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f2959a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.compose.foundation.text.o.d(this.f2959a.hashCode() * 31, 31, this.f2960b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AuthFlowStartTrackingEvent(eventName=");
        sb2.append(this.f2959a);
        sb2.append(", finishEventName=");
        sb2.append(this.f2960b);
        sb2.append(", properties=");
        return d1.t(sb2, this.c, ')');
    }
}
