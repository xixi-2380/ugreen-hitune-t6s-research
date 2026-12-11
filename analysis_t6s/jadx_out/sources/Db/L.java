package Db;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f954a = "Test Setup Headphone Calibration Info";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f955b;

    public L(LinkedHashMap linkedHashMap) {
        this.f955b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l3 = (L) obj;
        return this.f954a.equals(l3.f954a) && this.f955b.equals(l3.f955b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f954a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f955b;
    }

    public final int hashCode() {
        return this.f955b.hashCode() + (this.f954a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSetupHeadphoneCalibrationInfoTrackingEvent(eventName=");
        sb2.append(this.f954a);
        sb2.append(", properties=");
        return p167n.B.c(sb2, this.f955b, ')');
    }
}
