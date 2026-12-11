package androidx.compose.foundation;

import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: androidx.compose.foundation.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0447j extends androidx.compose.ui.o implements InterfaceC0781m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f8577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.ui.graphics.W f8578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public F.f f8579p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LayoutDirection f8580q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.ui.graphics.C f8581r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.compose.ui.graphics.W f8582s;

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(androidx.compose.ui.node.D d10) {
        androidx.compose.ui.graphics.C cA;
        androidx.compose.ui.graphics.C c;
        long j;
        boolean z10;
        G.h hVar;
        long j2;
        C0726i c0726i;
        androidx.compose.ui.graphics.L l3;
        G.b bVar = d10.f11578a;
        if (this.f8578o != androidx.compose.ui.graphics.C.f11108a) {
            long jC = bVar.c();
            F.f fVar = this.f8579p;
            if (fVar == null) {
                int i3 = F.f.f1566d;
            } else {
                if (jC == fVar.f1567a && d10.getLayoutDirection() == this.f8580q && kotlin.jvm.internal.h.b(this.f8582s, this.f8578o)) {
                    cA = this.f8581r;
                    kotlin.jvm.internal.h.d(cA);
                }
                c = cA;
                if (!C0737u.c(this.f8577n, C0737u.f11263f)) {
                    j = this.f8577n;
                    z10 = c instanceof androidx.compose.ui.graphics.K;
                    hVar = G.h.f2096a;
                    if (z10) {
                        F.d dVar = ((androidx.compose.ui.graphics.K) c).f11126e;
                        d10.X(j, p000a.a.b(dVar.f1555a, dVar.f1556b), com.bumptech.glide.d.a(dVar.g(), dVar.d()), 1.0f, hVar, 3);
                    } else {
                        if (c instanceof androidx.compose.ui.graphics.L) {
                            l3 = (androidx.compose.ui.graphics.L) c;
                            j2 = j;
                            c0726i = l3.f11128f;
                            if (c0726i != null) {
                                F.e eVar = l3.f11127e;
                                float fB = F.a.b(eVar.f1564h);
                                d10.g(j2, p000a.a.b(eVar.f1558a, eVar.f1559b), com.bumptech.glide.d.a(eVar.b(), eVar.a()), Q3.l.a(fB, fB), hVar);
                            }
                        } else {
                            if (c instanceof androidx.compose.ui.graphics.J) {
                                throw new NoWhenBranchMatchedException();
                            }
                            j2 = j;
                            c0726i = ((androidx.compose.ui.graphics.J) c).f11125e;
                        }
                        d10.r0(c0726i, j2, 1.0f, hVar);
                    }
                }
                this.f8581r = c;
                this.f8579p = new F.f(bVar.c());
                this.f8580q = d10.getLayoutDirection();
                this.f8582s = this.f8578o;
            }
            cA = this.f8578o.a(bVar.c(), d10.getLayoutDirection(), d10);
            c = cA;
            if (!C0737u.c(this.f8577n, C0737u.f11263f)) {
                j = this.f8577n;
                z10 = c instanceof androidx.compose.ui.graphics.K;
                hVar = G.h.f2096a;
                if (z10) {
                    F.d dVar2 = ((androidx.compose.ui.graphics.K) c).f11126e;
                    d10.X(j, p000a.a.b(dVar2.f1555a, dVar2.f1556b), com.bumptech.glide.d.a(dVar2.g(), dVar2.d()), 1.0f, hVar, 3);
                } else {
                    if (c instanceof androidx.compose.ui.graphics.L) {
                        l3 = (androidx.compose.ui.graphics.L) c;
                        j2 = j;
                        c0726i = l3.f11128f;
                        if (c0726i != null) {
                            F.e eVar2 = l3.f11127e;
                            float fB2 = F.a.b(eVar2.f1564h);
                            d10.g(j2, p000a.a.b(eVar2.f1558a, eVar2.f1559b), com.bumptech.glide.d.a(eVar2.b(), eVar2.a()), Q3.l.a(fB2, fB2), hVar);
                        }
                    } else {
                        if (c instanceof androidx.compose.ui.graphics.J) {
                            throw new NoWhenBranchMatchedException();
                        }
                        j2 = j;
                        c0726i = ((androidx.compose.ui.graphics.J) c).f11125e;
                    }
                    d10.r0(c0726i, j2, 1.0f, hVar);
                }
            }
            this.f8581r = c;
            this.f8579p = new F.f(bVar.c());
            this.f8580q = d10.getLayoutDirection();
            this.f8582s = this.f8578o;
        } else if (!C0737u.c(this.f8577n, C0737u.f11263f)) {
            G.e.m0(d10, this.f8577n, 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, 126);
        }
        d10.a();
    }
}
