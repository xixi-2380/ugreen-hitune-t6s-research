package kotlinx.coroutines;

import androidx.appcompat.widget.d1;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0 extends kotlinx.coroutines.internal.q implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35040e;

    public C0(long j, ContinuationImpl continuationImpl) {
        super(continuationImpl, continuationImpl.getContext());
        this.f35040e = j;
    }

    @Override // kotlinx.coroutines.p0
    public final String a0() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.a0());
        sb2.append("(timeMillis=");
        return d1.s(sb2, this.f35040e, ')');
    }

    @Override // java.lang.Runnable
    public final void run() {
        D.q(this.c);
        D(new TimeoutCancellationException("Timed out waiting for " + this.f35040e + " ms", this));
    }
}
