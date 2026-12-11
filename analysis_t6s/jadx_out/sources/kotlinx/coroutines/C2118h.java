package kotlinx.coroutines;

import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlinx.coroutines.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2118h implements InterfaceC2120i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35271b;

    public /* synthetic */ C2118h(Object obj, int i3) {
        this.f35270a = i3;
        this.f35271b = obj;
    }

    @Override // kotlinx.coroutines.InterfaceC2120i
    public final void a(Throwable th) {
        switch (this.f35270a) {
            case 0:
                if (th != null) {
                    ((ScheduledFuture) this.f35271b).cancel(false);
                }
                break;
            case 1:
                ((Function1) this.f35271b).invoke(th);
                break;
            default:
                ((N) this.f35271b).dispose();
                break;
        }
    }

    public final String toString() {
        switch (this.f35270a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f35271b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((Function1) this.f35271b).getClass().getSimpleName() + '@' + D.r(this) + ']';
            default:
                return "DisposeOnCancel[" + ((N) this.f35271b) + ']';
        }
    }
}
