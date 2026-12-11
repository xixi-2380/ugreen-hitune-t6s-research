package p113i6;

import F8.m;
import Nb.o;
import Nb.t;
import Nb.x;
import com.swmansion.rnscreens.Y;
import io.reactivex.rxjava3.disposables.b;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.operators.mixed.a;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.concurrent.TimeUnit;
import p045d6.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f31091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f31092b;
    public final o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f31093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f31094e;

    public j(s sVar, o oVar, o oVar2, l lVar, x xVar) {
        this.f31091a = sVar;
        this.f31092b = oVar;
        this.c = oVar2;
        this.f31093d = lVar;
        this.f31094e = xVar;
    }

    @Override // Nb.o
    public final void o(t tVar) {
        if (this.f31091a.f31112a == null) {
            tVar.onSubscribe(b.d(c.f32732b));
            tVar.onComplete();
        } else {
            new a(3, new C1876j(new C1891z(o.i(0L, 1L, TimeUnit.SECONDS, this.f31094e), new Y(this.f31093d, 13), 1), 0).d(new h(10)), new m(this, 14)).subscribe(tVar);
        }
    }
}
