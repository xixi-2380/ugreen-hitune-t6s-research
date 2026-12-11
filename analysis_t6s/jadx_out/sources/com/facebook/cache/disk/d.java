package com.facebook.cache.disk;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p242t2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f19887a;

    public d(e eVar) {
        this.f19887a = eVar;
    }

    @Override // p242t2.f
    public final Object get() {
        e eVar = this.f19887a;
        eVar.j.getClass();
        return eVar.j.getApplicationContext().getCacheDir();
    }
}
