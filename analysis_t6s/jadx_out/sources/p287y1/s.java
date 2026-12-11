package p287y1;

import E1.k;
import E1.l;
import F1.b;
import com.airbnb.lottie.w;
import java.util.List;
import p298z1.a;
import p298z1.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f39279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f39280b;
    public l c;

    public s(w wVar, b bVar, k kVar) {
        this.f39279a = wVar;
        d dVarL0 = kVar.f1212a.L0();
        this.f39280b = dVarL0;
        bVar.g(dVarL0);
        dVarL0.a(this);
    }

    public static int d(int i3, int i10) {
        int i11 = i3 / i10;
        if ((i3 ^ i10) < 0 && i11 * i10 != i3) {
            i11--;
        }
        return i3 - (i11 * i10);
    }

    @Override // p298z1.a
    public final void a() {
        this.f39279a.invalidateSelf();
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
    }
}
