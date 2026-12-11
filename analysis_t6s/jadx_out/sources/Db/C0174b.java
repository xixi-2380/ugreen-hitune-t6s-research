package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: Db.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0174b implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f986a = "Partner Headphone Connected";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f987b;

    public C0174b(LinkedHashMap linkedHashMap) {
        this.f987b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0174b)) {
            return false;
        }
        C0174b c0174b = (C0174b) obj;
        return this.f986a.equals(c0174b.f986a) && this.f987b.equals(c0174b.f987b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f986a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f987b;
    }

    public final int hashCode() {
        return this.f987b.hashCode() + (this.f986a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PartnerHeadphoneConnectedTrackingEvent(eventName=");
        sb2.append(this.f986a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f987b, ')');
    }
}
