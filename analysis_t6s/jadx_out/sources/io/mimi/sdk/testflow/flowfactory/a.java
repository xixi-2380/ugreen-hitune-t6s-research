package io.mimi.sdk.testflow.flowfactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p289y3.a {
    public final Wa.a j;
    public final Wa.b k;

    public a(Wa.a volumeAdjustmentApplicator, Wa.b htPauseNotificationReceiver) {
        kotlin.jvm.internal.h.g(volumeAdjustmentApplicator, "volumeAdjustmentApplicator");
        kotlin.jvm.internal.h.g(htPauseNotificationReceiver, "htPauseNotificationReceiver");
        this.j = volumeAdjustmentApplicator;
        this.k = htPauseNotificationReceiver;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.j, aVar.j) && kotlin.jvm.internal.h.b(this.k, aVar.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + (this.j.hashCode() * 31);
    }

    public final String toString() {
        return "HeadphoneFirmware(volumeAdjustmentApplicator=" + this.j + ", htPauseNotificationReceiver=" + this.k + ')';
    }
}
