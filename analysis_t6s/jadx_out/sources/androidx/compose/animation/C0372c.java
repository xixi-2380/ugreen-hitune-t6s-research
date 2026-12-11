package androidx.compose.animation;

import java.util.Map;

/* JADX INFO: renamed from: androidx.compose.animation.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0372c implements androidx.compose.runtime.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8127a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8128b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8129d;

    public C0372c(androidx.compose.runtime.saveable.e eVar, Object obj, androidx.compose.runtime.saveable.d dVar) {
        this.c = dVar;
        this.f8129d = eVar;
        this.f8128b = obj;
    }

    @Override // androidx.compose.runtime.F
    public final void dispose() {
        switch (this.f8127a) {
            case 0:
                androidx.compose.runtime.snapshots.p pVar = (androidx.compose.runtime.snapshots.p) this.c;
                Object obj = this.f8128b;
                pVar.remove(obj);
                ((C0405k) this.f8129d).f8285d.remove(obj);
                break;
            default:
                androidx.compose.runtime.saveable.d dVar = (androidx.compose.runtime.saveable.d) this.c;
                androidx.compose.runtime.saveable.e eVar = (androidx.compose.runtime.saveable.e) this.f8129d;
                Map map = eVar.f10888a;
                Object obj2 = dVar.f10885a;
                if (dVar.f10886b) {
                    Map mapA = dVar.c.a();
                    if (mapA.isEmpty()) {
                        map.remove(obj2);
                    } else {
                        map.put(obj2, mapA);
                    }
                }
                eVar.f10889b.remove(this.f8128b);
                break;
        }
    }

    public C0372c(androidx.compose.runtime.snapshots.p pVar, Object obj, C0405k c0405k) {
        this.c = pVar;
        this.f8128b = obj;
        this.f8129d = c0405k;
    }
}
