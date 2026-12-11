package kotlinx.coroutines.rx3;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f35355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f35356b;

    public c(d dVar, Function1 function1) {
        this.f35355a = dVar;
        this.f35356b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d.c;
        this.f35355a.getClass();
        D.A(null, null, null, new DispatcherScheduler$scheduleDirect$1$1$1(this.f35356b, null), 3);
    }
}
