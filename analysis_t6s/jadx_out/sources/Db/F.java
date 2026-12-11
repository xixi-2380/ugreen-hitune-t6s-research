package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f942a = "Test Setup Environment Prompt Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f943b;

    public F(Map map) {
        this.f943b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return kotlin.jvm.internal.h.b(this.f942a, f10.f942a) && kotlin.jvm.internal.h.b(this.f943b, f10.f943b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f942a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f943b;
    }

    public final int hashCode() {
        return this.f943b.hashCode() + (this.f942a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupEnvironmentPromptAppearTrackingEvent(eventName=");
        sb2.append(this.f942a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f943b, ')');
    }
}
