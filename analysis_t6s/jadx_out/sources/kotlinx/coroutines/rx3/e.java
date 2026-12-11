package kotlinx.coroutines.rx3;

import Nb.A;
import Nb.InterfaceC0243c;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements InterfaceC0243c, A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2122k f35358b;

    public /* synthetic */ e(C2122k c2122k, int i3) {
        this.f35357a = i3;
        this.f35358b = c2122k;
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        this.f35358b.resumeWith(Result.m708constructorimpl(m.f33901a));
    }

    @Override // Nb.InterfaceC0243c
    public final void onError(Throwable th) {
        switch (this.f35357a) {
            case 0:
                this.f35358b.resumeWith(Result.m708constructorimpl(kotlin.f.a(th)));
                break;
            default:
                this.f35358b.resumeWith(Result.m708constructorimpl(kotlin.f.a(th)));
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public final void onSubscribe(final io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f35357a) {
            case 0:
                this.f35358b.t(new Function1() { // from class: kotlinx.coroutines.rx3.RxAwaitKt$disposeOnCancellation$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return m.f33901a;
                    }

                    public final void invoke(Throwable th) {
                        bVar.dispose();
                    }
                });
                break;
            default:
                this.f35358b.t(new Function1() { // from class: kotlinx.coroutines.rx3.RxAwaitKt$disposeOnCancellation$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return m.f33901a;
                    }

                    public final void invoke(Throwable th) {
                        bVar.dispose();
                    }
                });
                break;
        }
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        this.f35358b.resumeWith(Result.m708constructorimpl(obj));
    }
}
