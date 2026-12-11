package p137k8;

import Nb.o;
import Nb.x;
import com.facebook.react.packagerconnection.a;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.ugreen.unisdk.h6magic.utlis.f;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f33778b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f33779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BleDisconnectedException f33780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Future f33781f;

    public c(String str, ExecutorService operationQueueExecutor, x operationCallbackScheduler) {
        h.g(operationQueueExecutor, "operationQueueExecutor");
        h.g(operationCallbackScheduler, "operationCallbackScheduler");
        this.f33777a = str;
        this.f33778b = operationCallbackScheduler;
        this.c = new f(14);
        this.f33779d = true;
        Future<?> futureSubmit = operationQueueExecutor.submit(new a(this, 29));
        h.f(futureSubmit, "operationQueueExecutor.s…, deviceMacAddress)\n    }");
        this.f33781f = futureSubmit;
    }

    public final synchronized o a(j8.a operation) {
        C1869c c1869c;
        try {
            h.g(operation, "operation");
            if (this.f33779d) {
                c1869c = new C1869c(new com.jieli.jl_rcsp.watch.fatfs.a(3, operation, this), 1);
            } else {
                BleDisconnectedException bleDisconnectedException = this.f33780e;
                if (bleDisconnectedException == null) {
                    h.n("disconnectionException");
                    throw null;
                }
                c1869c = o.f(bleDisconnectedException);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c1869c;
    }
}
