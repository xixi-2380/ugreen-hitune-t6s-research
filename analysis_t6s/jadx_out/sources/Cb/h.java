package Cb;

import io.mimi.sdk.core.model.host.MimiAbsoluteVolumeSupportStatus;
import io.mimi.sdk.testflow.activity.TestType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TestType f716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p289y3.a f717b;
    public final MimiAbsoluteVolumeSupportStatus c;

    public h(TestType selectedTest, p289y3.a aVar, MimiAbsoluteVolumeSupportStatus absoluteVolumeSupport) {
        kotlin.jvm.internal.h.g(selectedTest, "selectedTest");
        kotlin.jvm.internal.h.g(absoluteVolumeSupport, "absoluteVolumeSupport");
        this.f716a = selectedTest;
        this.f717b = aVar;
        this.c = absoluteVolumeSupport;
    }

    public static h a(h hVar, p289y3.a aVar, MimiAbsoluteVolumeSupportStatus absoluteVolumeSupport, int i3) {
        TestType selectedTest = hVar.f716a;
        if ((i3 & 2) != 0) {
            aVar = hVar.f717b;
        }
        if ((i3 & 4) != 0) {
            absoluteVolumeSupport = hVar.c;
        }
        hVar.getClass();
        kotlin.jvm.internal.h.g(selectedTest, "selectedTest");
        kotlin.jvm.internal.h.g(absoluteVolumeSupport, "absoluteVolumeSupport");
        return new h(selectedTest, aVar, absoluteVolumeSupport);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f716a == hVar.f716a && kotlin.jvm.internal.h.b(this.f717b, hVar.f717b) && this.c == hVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f717b.hashCode() + (this.f716a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TestFlowStartConfiguration(selectedTest=" + this.f716a + ", automaticVolumeAdjustmentType=" + this.f717b + ", absoluteVolumeSupport=" + this.c + ')';
    }
}
