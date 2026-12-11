package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f976a = "Test Setup Phone May Not Be Supported Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f977b;

    public X(LinkedHashMap linkedHashMap) {
        this.f977b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x = (X) obj;
        return this.f976a.equals(x.f976a) && this.f977b.equals(x.f977b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f976a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f977b;
    }

    public final int hashCode() {
        return this.f977b.hashCode() + (this.f976a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupPhoneMayNotBeSupportedAppearEvent(eventName=");
        sb2.append(this.f976a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f977b, ')');
    }
}
