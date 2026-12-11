package p045d6;

import bleshadow.dagger.internal.b;
import com.google.android.exoplayer2.P;
import com.ugreen.unisdk.h6magic.utlis.f;
import p019b6.e;
import p074f6.j;
import p123j1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f30094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f30095b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f30096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f30097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f30098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f30099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f30100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f30101i;
    public final a j;
    public final f k;

    public y(a aVar, a aVar2, P p3, a aVar3, a aVar4, a aVar5, a aVar6, U2.a aVar7, e eVar, a aVar8, f fVar) {
        this.f30094a = aVar;
        this.f30095b = aVar2;
        this.c = p3;
        this.f30096d = aVar3;
        this.f30097e = aVar4;
        this.f30098f = aVar5;
        this.f30099g = aVar6;
        this.f30100h = aVar7;
        this.f30101i = eVar;
        this.j = aVar8;
        this.k = fVar;
    }

    @Override // p123j1.a
    public final Object get() {
        p098h6.e eVar = (p098h6.e) this.f30094a.get();
        Object obj = this.f30096d.get();
        Object obj2 = this.f30097e.get();
        Object obj3 = this.f30098f.get();
        Object obj4 = this.f30099g.get();
        j jVar = (j) this.f30100h.get();
        return new x(eVar, (C) obj, (u) obj2, (p) obj3, jVar, this.f30101i, (com.ugreen.unisdk.h6magic.custom.ota.e) this.k.get());
    }
}
