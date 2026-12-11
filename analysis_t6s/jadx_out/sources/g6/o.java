package g6;

import C4.C0171f;
import com.bumptech.glide.load.resource.bitmap.y;
import p113i6.q;
import p113i6.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f30613b;
    public final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.e f30614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f30615e;

    public /* synthetic */ o(s sVar, c cVar, D1.e eVar, a aVar, int i3) {
        this.f30612a = i3;
        this.f30613b = sVar;
        this.c = cVar;
        this.f30614d = eVar;
        this.f30615e = aVar;
    }

    @Override // g6.m
    public final y a(p126j6.d dVar, p126j6.a... aVarArr) {
        Nb.s sVarB;
        p126j6.d dVar2;
        switch (this.f30612a) {
            case 0:
                return new y(28, new p074f6.n(this.f30613b, this.c, this.f30615e, dVar, new C0171f(aVarArr), null), this.f30614d.B(dVar.f33461b));
            default:
                int i3 = dVar.f33461b;
                boolean zEquals = true;
                for (p126j6.a aVar : aVarArr) {
                    zEquals &= aVar.equals(p126j6.a.f33445m);
                }
                if ((i3 != 1) && zEquals) {
                    p019b6.g.a("ScanSettings.callbackType != CALLBACK_TYPE_ALL_MATCHES but no (or only empty) filters are specified. Falling back to callbackType emulation.", new Object[0]);
                    sVarB = this.f30614d.B(i3);
                    dVar2 = new p126j6.d(dVar.f33460a, 1, dVar.c, dVar.f33462d, dVar.f33463e, dVar.f33464f, dVar.f33465g);
                } else {
                    sVarB = q.f31108a;
                    dVar2 = dVar;
                }
                return new y(28, new p074f6.n(this.f30613b, this.c, this.f30615e, dVar2, new C0171f(new p126j6.a[0]), aVarArr), sVarB);
        }
    }
}
