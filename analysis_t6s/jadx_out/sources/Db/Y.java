package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f978a = "Test Setup Phone May Not Be Supported View Explainer";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f979b;

    public Y(LinkedHashMap linkedHashMap) {
        this.f979b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y6 = (Y) obj;
        return this.f978a.equals(y6.f978a) && this.f979b.equals(y6.f979b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f978a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f979b;
    }

    public final int hashCode() {
        return this.f979b.hashCode() + (this.f978a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupPhoneMayNotBeSupportedViewExplainerEvent(eventName=");
        sb2.append(this.f978a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f979b, ')');
    }
}
