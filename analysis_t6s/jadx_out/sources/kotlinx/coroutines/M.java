package kotlinx.coroutines;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class M implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f35056a;

    public M(ScheduledFuture scheduledFuture) {
        this.f35056a = scheduledFuture;
    }

    @Override // kotlinx.coroutines.N
    public final void dispose() {
        this.f35056a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f35056a + ']';
    }
}
