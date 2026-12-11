package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import Nb.y;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.operators.flowable.AbstractC1854a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32757b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f32756a = i3;
        this.f32757b = obj;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        switch (this.f32756a) {
            case 0:
                CompletableCreate$Emitter completableCreate$Emitter = new CompletableCreate$Emitter(interfaceC0243c);
                interfaceC0243c.onSubscribe(completableCreate$Emitter);
                try {
                    ((Nb.d) this.f32757b).a(completableCreate$Emitter);
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    completableCreate$Emitter.onError(th);
                    return;
                }
                break;
            case 1:
                try {
                    Object obj = ((Ob.j) this.f32757b).get();
                    Objects.requireNonNull(obj, "The completableSupplier returned a null CompletableSource");
                    ((AbstractC0241a) ((Nb.e) obj)).g(interfaceC0243c);
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    EmptyDisposable.error(th2, interfaceC0243c);
                    return;
                }
                break;
            case 2:
                EmptyDisposable.error((RuntimeException) this.f32757b, interfaceC0243c);
                break;
            case 3:
                io.reactivex.rxjava3.disposables.b bVarD = io.reactivex.rxjava3.disposables.b.d(io.reactivex.rxjava3.internal.functions.c.f32732b);
                interfaceC0243c.onSubscribe(bVarD);
                if (!bVarD.isDisposed()) {
                    try {
                        ((Ob.a) this.f32757b).run();
                        if (!bVarD.isDisposed()) {
                            interfaceC0243c.onComplete();
                        }
                        break;
                    } catch (Throwable th3) {
                        com.facebook.imagepipeline.nativecode.b.j0(th3);
                        if (bVarD.isDisposed()) {
                            com.ugreen.unisdk.h6magic.custom.ota.a.V(th3);
                            return;
                        } else {
                            interfaceC0243c.onError(th3);
                            return;
                        }
                    }
                }
                break;
            case 4:
                ((AbstractC1854a) this.f32757b).subscribe(new e(interfaceC0243c));
                break;
            default:
                ((y) this.f32757b).e(new com.ugreen.unisdk.h6magic.utlis.g(interfaceC0243c, 12));
                break;
        }
    }
}
