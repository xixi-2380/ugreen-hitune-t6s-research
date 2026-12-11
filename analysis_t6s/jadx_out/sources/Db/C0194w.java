package Db;

import androidx.appcompat.widget.d1;
import java.util.Map;

/* JADX INFO: renamed from: Db.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0194w implements io.mimi.sdk.core.internal.analytics.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1044a = "Test Selection Details Appear";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f1045b;

    public C0194w(Map map) {
        this.f1045b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0194w)) {
            return false;
        }
        C0194w c0194w = (C0194w) obj;
        return kotlin.jvm.internal.h.b(this.f1044a, c0194w.f1044a) && kotlin.jvm.internal.h.b(this.f1045b, c0194w.f1045b);
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final String getEventName() {
        return this.f1044a;
    }

    @Override // io.mimi.sdk.core.internal.analytics.k
    public final Map getProperties() {
        return this.f1045b;
    }

    public final int hashCode() {
        return this.f1045b.hashCode() + (this.f1044a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestSelectionDetailsAppearTrackingEvent(eventName=");
        sb2.append(this.f1044a);
        sb2.append(", properties=");
        return d1.t(sb2, this.f1045b, ')');
    }
}
