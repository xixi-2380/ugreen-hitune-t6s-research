package p113i6;

import Z5.f;
import Z5.h;
import android.os.Build;
import bleshadow.dagger.internal.b;
import p095h3.c;
import p123j1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31101a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f31102b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f31103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f31104e;

    public o(c cVar, a aVar, f fVar, a aVar2) {
        this.f31102b = cVar;
        this.c = aVar;
        this.f31103d = fVar;
        this.f31104e = aVar2;
    }

    @Override // p123j1.a
    public final Object get() {
        switch (this.f31101a) {
            case 0:
                return new n((g) this.f31102b.get(), (i) this.c.get(), ((Integer) this.f31104e.get()).intValue(), Integer.valueOf(Build.VERSION.SDK_INT).intValue(), ((Boolean) this.f31103d.get()).booleanValue());
            default:
                return new p((g) this.f31102b.get(), (i) this.c.get(), ((Boolean) this.f31103d.get()).booleanValue(), ((Boolean) this.f31104e.get()).booleanValue());
        }
    }

    public o(c cVar, a aVar, h hVar, f fVar) {
        this.f31102b = cVar;
        this.c = aVar;
        this.f31104e = hVar;
        this.f31103d = fVar;
    }
}
