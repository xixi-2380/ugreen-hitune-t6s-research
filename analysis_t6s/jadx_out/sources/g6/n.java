package g6;

import C4.C0171f;
import com.bumptech.glide.load.resource.bitmap.y;
import java.util.concurrent.TimeUnit;
import p113i6.q;
import p113i6.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f30610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f30611b;
    public final D1.e c;

    public n(s sVar, c cVar, D1.e eVar) {
        this.f30610a = sVar;
        this.f30611b = cVar;
        this.c = eVar;
    }

    @Override // g6.m
    public final y a(p126j6.d dVar, p126j6.a... aVarArr) {
        He.b bVar;
        Object obj;
        int i3 = dVar.f33460a;
        D1.e eVar = this.c;
        eVar.getClass();
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 != 1) {
                    obj = q.f31108a;
                } else {
                    bVar = new He.b(eVar, 2500, Math.max(TimeUnit.SECONDS.toMillis(5L) - ((long) 2500), 0L));
                }
                Nb.s sVarB = eVar.B(dVar.f33461b);
                return new y(28, new p074f6.m(this.f30610a, this.f30611b, new C0171f(aVarArr)), new y(29, obj, sVarB));
            }
            obj = bVar;
            Nb.s sVarB2 = eVar.B(dVar.f33461b);
            return new y(28, new p074f6.m(this.f30610a, this.f30611b, new C0171f(aVarArr)), new y(29, obj, sVarB2));
        }
        p019b6.g.g("Cannot emulate opportunistic scan mode since it is OS dependent - fallthrough to low power", new Object[0]);
        bVar = new He.b(eVar, 500, Math.max(TimeUnit.SECONDS.toMillis(5L) - ((long) 500), 0L));
        obj = bVar;
        Nb.s sVarB3 = eVar.B(dVar.f33461b);
        return new y(28, new p074f6.m(this.f30610a, this.f30611b, new C0171f(aVarArr)), new y(29, obj, sVarB3));
    }
}
