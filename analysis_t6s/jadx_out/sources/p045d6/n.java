package p045d6;

import F8.m;
import Nb.y;
import Z5.q;
import io.reactivex.rxjava3.internal.operators.mixed.a;
import p074f6.j;
import p098h6.e;
import p192p2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f30060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f30061b;
    public final j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f30062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f30063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f30064f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f30065g = new w2.c(18);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f30066h;

    public n(e eVar, o oVar, x xVar, j jVar) {
        this.f30060a = eVar;
        this.f30063e = oVar;
        this.f30061b = xVar;
        this.c = jVar;
    }

    public final a a() {
        y yVar = this.f30062d;
        if (yVar == null) {
            throw new IllegalArgumentException("setCharacteristicUuid() or setCharacteristic() needs to be called before build()");
        }
        if (this.f30066h == null) {
            throw new IllegalArgumentException("setBytes() needs to be called before build()");
        }
        return new a(3, yVar, new m(this, 5));
    }
}
