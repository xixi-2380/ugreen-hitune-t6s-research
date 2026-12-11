package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.internal.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f35409e;

    public i(long j, i iVar, int i3) {
        super(j, iVar, i3);
        this.f35409e = new AtomicReferenceArray(h.f35408f);
    }

    @Override // kotlinx.coroutines.internal.r
    public final int g() {
        return h.f35408f;
    }

    @Override // kotlinx.coroutines.internal.r
    public final void h(int i3, kotlin.coroutines.h hVar) {
        this.f35409e.set(i3, h.f35407e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }
}
