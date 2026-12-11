package p045d6;

import Nb.o;
import Nb.x;
import bleshadow.dagger.internal.b;
import p113i6.s;
import p123j1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f30054b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f30055d;

    public /* synthetic */ j(a aVar, a aVar2, a aVar3, int i3) {
        this.f30053a = i3;
        this.f30054b = aVar;
        this.c = aVar2;
        this.f30055d = aVar3;
    }

    @Override // p123j1.a
    public final Object get() {
        switch (this.f30053a) {
            case 0:
                return new i((String) this.f30054b.get(), (s) this.c.get(), (o) this.f30055d.get());
            default:
                return new A((x) this.f30054b.get(), (C1745a) this.c.get(), (i) this.f30055d.get(), new p206q2.a(18));
        }
    }
}
