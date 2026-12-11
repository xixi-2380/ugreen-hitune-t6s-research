package p045d6;

import Nb.o;
import android.bluetooth.BluetoothAdapter;
import com.facebook.imagepipeline.cache.g;
import com.facebook.imagepipeline.cache.m;
import com.jakewharton.rxrelay3.b;
import com.ugreen.unisdk.h6magic.utlis.f;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.B;
import io.reactivex.rxjava3.internal.operators.observable.C1886u;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.X;
import io.reactivex.rxjava3.internal.operators.observable.Y;
import io.reactivex.rxjava3.internal.operators.observable.Z;
import io.reactivex.rxjava3.internal.operators.observable.r;
import java.util.concurrent.atomic.AtomicReference;
import p031c5.e;
import p113i6.s;
import p183o6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f30051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f30052b;
    public final o c;

    public i(String str, s sVar, o oVar) {
        b bVar = new b();
        this.f30051a = bVar;
        B bK = oVar.k(new h(1));
        BluetoothAdapter bluetoothAdapter = sVar.f31112a;
        int i3 = 0;
        int i10 = 18;
        B bK2 = new C1891z(o.b(o.j(Boolean.valueOf(bluetoothAdapter != null && bluetoothAdapter.isEnabled())), bK), new m(i10), i3).k(new F8.m(str, 4));
        g gVar = new g(i10);
        a aVar = c.f32733d;
        io.reactivex.rxjava3.internal.functions.a aVar2 = c.c;
        LambdaObserver lambdaObserverN = new r(bK2, gVar, aVar, aVar2).n(bVar, new e(), aVar2);
        C1886u c1886u = new C1886u(bVar, false);
        g gVar2 = new g(lambdaObserverN, 0);
        r rVar = new r(c1886u, aVar, new f(gVar2, 13), gVar2);
        AtomicReference atomicReference = new AtomicReference();
        X x = Z.f32897e;
        Z z10 = new Z(new Y(atomicReference, x), rVar, atomicReference, x);
        z10.u(aVar);
        this.f30052b = z10;
        this.c = z10.g(new h(i3), Integer.MAX_VALUE);
    }
}
