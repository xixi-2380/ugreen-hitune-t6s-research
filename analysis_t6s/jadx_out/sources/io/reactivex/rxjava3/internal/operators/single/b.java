package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.B;
import Nb.C;
import Nb.x;
import Nb.y;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33005b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f33004a = i3;
        this.f33005b = obj;
    }

    @Override // Nb.y
    public final void f(A a2) {
        int i3 = this.f33004a;
        Object obj = this.f33005b;
        switch (i3) {
            case 0:
                SingleCreate$Emitter singleCreate$Emitter = new SingleCreate$Emitter(a2);
                a2.onSubscribe(singleCreate$Emitter);
                try {
                    ((B) obj).a(singleCreate$Emitter);
                    return;
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    singleCreate$Emitter.onError(th);
                    return;
                }
            case 1:
                SingleTimer$TimerDisposable singleTimer$TimerDisposable = new SingleTimer$TimerDisposable(a2);
                a2.onSubscribe(singleTimer$TimerDisposable);
                singleTimer$TimerDisposable.setFuture(((x) obj).f(singleTimer$TimerDisposable, 5L, TimeUnit.SECONDS));
                return;
            case 2:
                try {
                    ((y) ((C) ((Q8.f) obj).get())).e(a2);
                    return;
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    EmptyDisposable.error(th2, a2);
                    return;
                }
            case 3:
                try {
                    Object obj2 = ((io.reactivex.rxjava3.internal.functions.b) obj).f32730a;
                    if (obj2 == null) {
                        throw io.reactivex.rxjava3.internal.util.d.b("Supplier returned a null Throwable.");
                    }
                    Throwable th3 = io.reactivex.rxjava3.internal.util.d.f33081a;
                    th = (Throwable) obj2;
                    EmptyDisposable.error(th, a2);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                }
                break;
            case 4:
                io.reactivex.rxjava3.disposables.b bVarD = io.reactivex.rxjava3.disposables.b.d(io.reactivex.rxjava3.internal.functions.c.f32732b);
                a2.onSubscribe(bVarD);
                if (bVarD.isDisposed()) {
                    return;
                }
                try {
                    Object objCall = ((Callable) obj).call();
                    Objects.requireNonNull(objCall, "The callable returned a null value");
                    if (bVarD.isDisposed()) {
                        return;
                    }
                    a2.onSuccess(objCall);
                    return;
                } catch (Throwable th5) {
                    com.facebook.imagepipeline.nativecode.b.j0(th5);
                    if (bVarD.isDisposed()) {
                        com.ugreen.unisdk.h6magic.custom.ota.a.V(th5);
                        return;
                    } else {
                        a2.onError(th5);
                        return;
                    }
                }
            default:
                a2.onSubscribe(EmptyDisposable.INSTANCE);
                a2.onSuccess(obj);
                return;
        }
    }

    public b(x xVar) {
        this.f33004a = 1;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f33005b = xVar;
    }
}
