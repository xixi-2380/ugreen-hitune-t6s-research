package androidx.compose.ui.draw;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements T.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f11046a = i.f11051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f11047b;

    public final g a(Function1 function1) {
        g gVar = new g();
        gVar.f11049a = function1;
        this.f11047b = gVar;
        return gVar;
    }

    @Override // T.b
    public final float b() {
        return this.f11046a.b().b();
    }

    @Override // T.b
    public final float i0() {
        return this.f11046a.b().i0();
    }
}
