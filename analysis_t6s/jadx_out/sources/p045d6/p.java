package p045d6;

import Ob.g;
import io.reactivex.rxjava3.disposables.d;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements InterfaceC1747c, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f30069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1882p f30070b;
    public final d c = new d();

    public p(A a2, int i3) {
        this.f30070b = new C1882p(a2.b(a2.f30028m).c(0L, TimeUnit.SECONDS, a2.f30019a), new p192p2.d(18), 1);
        this.f30069a = Integer.valueOf(i3);
    }

    @Override // p045d6.InterfaceC1747c
    public final void a() {
        this.c.dispose();
    }

    @Override // Ob.g
    public final void accept(Object obj) {
        this.f30069a = (Integer) obj;
    }

    @Override // p045d6.InterfaceC1747c
    public final void c() {
        DisposableHelper.set(this.c.f32727a, this.f30070b.n(this, c.f32733d, c.c));
    }
}
