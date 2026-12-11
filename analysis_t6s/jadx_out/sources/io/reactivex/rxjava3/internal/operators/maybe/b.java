package io.reactivex.rxjava3.internal.operators.maybe;

import com.polidea.rxandroidble3.exceptions.BleScanException;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends Nb.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32827b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f32826a = i3;
        this.f32827b = obj;
    }

    @Override // Nb.j
    public final void c(Nb.l lVar) {
        switch (this.f32826a) {
            case 0:
                MaybeCreate$Emitter maybeCreate$Emitter = new MaybeCreate$Emitter(lVar);
                lVar.onSubscribe(maybeCreate$Emitter);
                try {
                    ((F8.d) this.f32827b).a(maybeCreate$Emitter);
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    maybeCreate$Emitter.onError(th);
                    return;
                }
                break;
            default:
                lVar.onSubscribe(EmptyDisposable.INSTANCE);
                lVar.onError((BleScanException) this.f32827b);
                break;
        }
    }
}
