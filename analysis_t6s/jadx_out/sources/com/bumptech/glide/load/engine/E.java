package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1037e f19350b;

    public /* synthetic */ E(InterfaceC1037e interfaceC1037e, Object obj) {
        this.f19350b = interfaceC1037e;
        this.f19349a = obj;
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(Exception exc) {
        F f10 = (F) this.f19350b;
        R1.q qVar = (R1.q) this.f19349a;
        R1.q qVar2 = f10.f19355f;
        if (qVar2 == null || qVar2 != qVar) {
            return;
        }
        F f11 = (F) this.f19350b;
        R1.q qVar3 = (R1.q) this.f19349a;
        j jVar = f11.f19352b;
        C1036d c1036d = f11.f19356g;
        com.bumptech.glide.load.data.e eVar = qVar3.c;
        jVar.c(c1036d, exc, eVar, eVar.d());
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(Object obj) {
        F f10 = (F) this.f19350b;
        R1.q qVar = (R1.q) this.f19349a;
        R1.q qVar2 = f10.f19355f;
        if (qVar2 == null || qVar2 != qVar) {
            return;
        }
        F f11 = (F) this.f19350b;
        R1.q qVar3 = (R1.q) this.f19349a;
        l lVar = f11.f19351a.f19411p;
        if (obj != null && lVar.a(qVar3.c.d())) {
            f11.f19354e = obj;
            f11.f19352b.l(DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            j jVar = f11.f19352b;
            N1.d dVar = qVar3.f4413a;
            com.bumptech.glide.load.data.e eVar = qVar3.c;
            jVar.a(dVar, obj, eVar, eVar.d(), f11.f19356g);
        }
    }
}
