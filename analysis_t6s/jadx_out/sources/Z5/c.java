package Z5;

import io.reactivex.rxjava3.internal.schedulers.u;
import java.util.concurrent.ExecutorService;
import p045d6.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p123j1.a f6570b;

    public /* synthetic */ c(p123j1.a aVar, int i3) {
        this.f6569a = i3;
        this.f6570b = aVar;
    }

    @Override // p123j1.a
    public final Object get() {
        int i3 = this.f6569a;
        p123j1.a aVar = this.f6570b;
        switch (i3) {
            case 0:
                ExecutorService executorService = (ExecutorService) aVar.get();
                u uVar = io.reactivex.rxjava3.schedulers.e.f33110a;
                return new io.reactivex.rxjava3.internal.schedulers.i(executorService);
            default:
                A a2 = (A) aVar.get();
                Integer num = 23;
                return new p045d6.p(a2, num.intValue());
        }
    }
}
