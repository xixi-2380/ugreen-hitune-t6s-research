package p045d6;

import F8.m;
import android.bluetooth.BluetoothGatt;
import b3.s;
import com.ugreen.unisdk.h6magic.utlis.f;
import io.reactivex.rxjava3.internal.operators.maybe.d;
import io.reactivex.rxjava3.internal.operators.maybe.g;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.single.a;
import io.reactivex.rxjava3.internal.operators.single.b;
import io.reactivex.rxjava3.subjects.c;
import io.reactivex.rxjava3.subjects.h;
import p074f6.j;
import p098h6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f30034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothGatt f30035b;
    public final j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f30036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f30037e = c.v().u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30038f = false;

    public C(e eVar, BluetoothGatt bluetoothGatt, j jVar) {
        this.f30034a = eVar;
        this.f30035b = bluetoothGatt;
        this.c = jVar;
        a();
    }

    public final void a() {
        this.f30038f = false;
        g gVar = new g(new d(new b(new L1.a(this, 9), 4), new s(19)), new h(4), 2);
        h hVar = this.f30037e;
        hVar.getClass();
        this.f30036d = new a(new io.reactivex.rxjava3.internal.operators.single.c(new io.reactivex.rxjava3.internal.operators.single.c(new io.reactivex.rxjava3.internal.operators.maybe.j(gVar, new io.reactivex.rxjava3.internal.operators.single.d(new C1876j(hVar, 1), new m(this, 6), 0)), new f(new B(this, 0), 13), 6), new f(new B(this, 1), 13), 4));
    }
}
