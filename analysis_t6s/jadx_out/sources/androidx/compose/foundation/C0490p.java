package androidx.compose.foundation;

import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.ui.graphics.AbstractC0720c;
import androidx.compose.ui.graphics.AbstractC0724g;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.graphics.C0723f;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.C0729l;
import androidx.compose.ui.graphics.C0731n;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: androidx.compose.foundation.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0490p extends AbstractC0779k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0489o f9077p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f9078q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.ui.graphics.Y f9079r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.compose.ui.graphics.W f9080s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.compose.ui.draw.b f9081t;

    public C0490p(float f10, androidx.compose.ui.graphics.Y y6, androidx.compose.ui.graphics.W w) {
        this.f9078q = f10;
        this.f9079r = y6;
        this.f9080s = w;
        androidx.compose.ui.draw.b bVar = new androidx.compose.ui.draw.b(new androidx.compose.ui.draw.c(), new Function1() { // from class: androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:53:0x0189  */
            /* JADX WARN: Code duplicated, block: B:63:0x01be  */
            /* JADX WARN: Type inference failed for: r3v45, types: [T, androidx.compose.ui.graphics.f] */
            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.draw.g invoke(androidx.compose.ui.draw.c cVar) {
                float fCeil;
                int i3;
                final C0729l c0729l;
                boolean z10;
                if (cVar.b() * this.this$0.f9078q < CropImageView.DEFAULT_ASPECT_RATIO || F.f.c(cVar.f11046a.c()) <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    return cVar.a(new Function1() { // from class: androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((G.c) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(G.c cVar2) {
                            ((androidx.compose.ui.node.D) cVar2).a();
                        }
                    });
                }
                if (T.e.a(this.this$0.f9078q, CropImageView.DEFAULT_ASPECT_RATIO)) {
                    fCeil = 1.0f;
                } else {
                    fCeil = (float) Math.ceil(cVar.b() * this.this$0.f9078q);
                }
                float f11 = 2;
                final float fMin = Math.min(fCeil, (float) Math.ceil(F.f.c(cVar.f11046a.c()) / f11));
                final float f12 = fMin / f11;
                final long jB = p000a.a.b(f12, f12);
                final long jA = com.bumptech.glide.d.a(F.f.d(cVar.f11046a.c()) - fMin, F.f.b(cVar.f11046a.c()) - fMin);
                float f13 = fMin * f11;
                boolean z11 = f13 > F.f.c(cVar.f11046a.c());
                androidx.compose.ui.graphics.C cA = this.this$0.f9080s.a(cVar.f11046a.c(), cVar.f11046a.getLayoutDirection(), cVar);
                if (!(cA instanceof androidx.compose.ui.graphics.J)) {
                    if (!(cA instanceof androidx.compose.ui.graphics.L)) {
                        boolean z12 = z11;
                        if (!(cA instanceof androidx.compose.ui.graphics.K)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        final androidx.compose.ui.graphics.Y y10 = this.this$0.f9079r;
                        if (z12) {
                            jB = F.c.f1550b;
                        }
                        final long j = jB;
                        if (z12) {
                            jA = cVar.f11046a.c();
                        }
                        final long j2 = jA;
                        final G.f iVar = z12 ? G.h.f2096a : new G.i(fMin, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30);
                        return cVar.a(new Function1() { // from class: androidx.compose.foundation.BorderKt$drawRectBorder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((G.c) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(G.c cVar2) {
                                androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                                d10.a();
                                AbstractC0734q abstractC0734q = y10;
                                long j3 = j;
                                long jD0 = j2;
                                G.f fVar = iVar;
                                if ((104 & 2) != 0) {
                                    j3 = F.c.f1550b;
                                }
                                if ((104 & 4) != 0) {
                                    jD0 = G.e.d0(d10.f11578a.c(), j3);
                                }
                                float f14 = (104 & 8) != 0 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                                if ((104 & 16) != 0) {
                                    fVar = G.h.f2096a;
                                }
                                G.b bVar2 = d10.f11578a;
                                bVar2.f2092a.c.s(F.c.d(j3), F.c.e(j3), F.f.d(jD0) + F.c.d(j3), F.f.b(jD0) + F.c.e(j3), bVar2.d(abstractC0734q, fVar, f14, null, 3, 1));
                            }
                        });
                    }
                    C0490p c0490p = this.this$0;
                    final androidx.compose.ui.graphics.Y y11 = c0490p.f9079r;
                    F.e eVar = ((androidx.compose.ui.graphics.L) cA).f11127e;
                    if (com.bumptech.glide.c.A(eVar)) {
                        final long j3 = eVar.f1561e;
                        final G.i iVar2 = new G.i(fMin, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30);
                        final boolean z13 = z11;
                        return cVar.a(new Function1() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((G.c) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(G.c cVar2) {
                                androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                                d10.a();
                                G.b bVar2 = d10.f11578a;
                                if (z13) {
                                    G.e.V(d10, y11, 0L, 0L, j3, null, 246);
                                    return;
                                }
                                float fB = F.a.b(j3);
                                float f14 = f12;
                                if (fB >= f14) {
                                    G.e.V(d10, y11, jB, jA, AbstractC0446i.o(f14, j3), iVar2, 208);
                                    return;
                                }
                                float f15 = fMin;
                                float fD = F.f.d(bVar2.c()) - fMin;
                                float fB2 = F.f.b(bVar2.c()) - fMin;
                                AbstractC0734q abstractC0734q = y11;
                                long j9 = j3;
                                A3.a aVar = bVar2.f2093b;
                                long jF0 = aVar.F0();
                                aVar.B0().m();
                                ((A3.a) ((org.bouncycastle.jcajce.util.a) aVar.f49b).f36565b).B0().f(f15, f15, fD, fB2, 0);
                                G.e.V(d10, abstractC0734q, 0L, 0L, j9, null, 246);
                                aVar.B0().h();
                                aVar.Q0(jF0);
                            }
                        });
                    }
                    boolean z14 = z11;
                    if (c0490p.f9077p == null) {
                        c0490p.f9077p = new C0489o();
                    }
                    C0489o c0489o = c0490p.f9077p;
                    kotlin.jvm.internal.h.d(c0489o);
                    C0726i c0726iG = c0489o.f9076d;
                    if (c0726iG == null) {
                        c0726iG = androidx.compose.ui.graphics.C.g();
                        c0489o.f9076d = c0726iG;
                    }
                    final C0726i c0726i = c0726iG;
                    c0726i.e();
                    c0726i.b(eVar);
                    if (!z14) {
                        C0726i c0726iG2 = androidx.compose.ui.graphics.C.g();
                        c0726iG2.b(new F.e(fMin, fMin, eVar.b() - fMin, eVar.a() - fMin, AbstractC0446i.o(fMin, eVar.f1561e), AbstractC0446i.o(fMin, eVar.f1562f), AbstractC0446i.o(fMin, eVar.f1563g), AbstractC0446i.o(fMin, eVar.f1564h)));
                        c0726i.d(c0726i, c0726iG2, 0);
                    }
                    return cVar.a(new Function1() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((G.c) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(G.c cVar2) {
                            androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                            d10.a();
                            G.e.g0(d10, c0726i, y11, CropImageView.DEFAULT_ASPECT_RATIO, null, 60);
                        }
                    });
                }
                C0490p c0490p2 = this.this$0;
                final androidx.compose.ui.graphics.Y y12 = c0490p2.f9079r;
                final androidx.compose.ui.graphics.J j9 = (androidx.compose.ui.graphics.J) cA;
                C0726i c0726i2 = j9.f11125e;
                if (z11) {
                    return cVar.a(new Function1() { // from class: androidx.compose.foundation.BorderModifierNode$drawGenericBorder$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((G.c) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(G.c cVar2) {
                            androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                            d10.a();
                            G.e.g0(d10, j9.f11125e, y12, CropImageView.DEFAULT_ASPECT_RATIO, null, 60);
                        }
                    });
                }
                if (y12 != null) {
                    long j10 = y12.f11159a;
                    C0729l c0729l2 = new C0729l(j10, 5, Build.VERSION.SDK_INT >= 29 ? C0731n.f11246a.a(j10, 5) : new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j10), AbstractC0720c.b(5)));
                    i3 = 1;
                    c0729l = c0729l2;
                } else {
                    i3 = 0;
                    c0729l = null;
                }
                if (c0726i2.f11242b == null) {
                    c0726i2.f11242b = new RectF();
                }
                RectF rectF = c0726i2.f11242b;
                kotlin.jvm.internal.h.d(rectF);
                c0726i2.f11241a.computeBounds(rectF, true);
                float f14 = rectF.left;
                float f15 = rectF.top;
                final F.d dVar = new F.d(f14, f15, rectF.right, rectF.bottom);
                if (c0490p2.f9077p == null) {
                    c0490p2.f9077p = new C0489o();
                }
                C0489o c0489o2 = c0490p2.f9077p;
                kotlin.jvm.internal.h.d(c0489o2);
                C0726i c0726iG3 = c0489o2.f9076d;
                if (c0726iG3 == null) {
                    c0726iG3 = androidx.compose.ui.graphics.C.g();
                    c0489o2.f9076d = c0726iG3;
                }
                C0726i c0726i3 = c0726iG3;
                c0726i3.e();
                c0726i3.a(dVar);
                c0726i3.d(c0726i3, c0726i2, 0);
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                final long jA2 = F0.a.a((int) Math.ceil(dVar.g()), (int) Math.ceil(dVar.d()));
                C0489o c0489o3 = c0490p2.f9077p;
                kotlin.jvm.internal.h.d(c0489o3);
                C0723f c0723fE = c0489o3.f9074a;
                C0721d c0721dA = c0489o3.f9075b;
                androidx.compose.ui.graphics.G g3 = c0723fE != null ? new androidx.compose.ui.graphics.G(AbstractC0724g.c(c0723fE.f11238a.getConfig())) : null;
                if (g3 != null && g3.f11112a == 0) {
                    z10 = true;
                } else {
                    androidx.compose.ui.graphics.G g10 = c0723fE != null ? new androidx.compose.ui.graphics.G(AbstractC0724g.c(c0723fE.f11238a.getConfig())) : null;
                    if (g10 != null && i3 == g10.f11112a) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (c0723fE == null || c0721dA == null) {
                    c0723fE = androidx.compose.ui.graphics.C.e((int) (jA2 >> 32), (int) (jA2 & 4294967295L), i3);
                    c0489o3.f9074a = c0723fE;
                    c0721dA = androidx.compose.ui.graphics.C.a(c0723fE);
                    c0489o3.f9075b = c0721dA;
                } else {
                    float fD = F.f.d(cVar.f11046a.c());
                    Bitmap bitmap = c0723fE.f11238a;
                    if (fD > bitmap.getWidth() || F.f.b(cVar.f11046a.c()) > bitmap.getHeight() || !z10) {
                        c0723fE = androidx.compose.ui.graphics.C.e((int) (jA2 >> 32), (int) (jA2 & 4294967295L), i3);
                        c0489o3.f9074a = c0723fE;
                        c0721dA = androidx.compose.ui.graphics.C.a(c0723fE);
                        c0489o3.f9075b = c0721dA;
                    }
                }
                ?? r3 = c0723fE;
                C0721d c0721d = c0721dA;
                G.b bVar2 = c0489o3.c;
                if (bVar2 == null) {
                    bVar2 = new G.b();
                    c0489o3.c = bVar2;
                }
                A3.a aVar = bVar2.f2093b;
                G.a aVar2 = bVar2.f2092a;
                long jG0 = F0.a.g0(jA2);
                G.b bVar3 = bVar2;
                LayoutDirection layoutDirection = cVar.f11046a.getLayoutDirection();
                T.b bVar4 = aVar2.f2089a;
                LayoutDirection layoutDirection2 = aVar2.f2090b;
                InterfaceC0735s interfaceC0735s = aVar2.c;
                long j11 = aVar2.f2091d;
                aVar2.f2089a = cVar;
                aVar2.f2090b = layoutDirection;
                aVar2.c = c0721d;
                aVar2.f2091d = jG0;
                c0721d.m();
                G.e.m0(bVar3, C0737u.f11260b, 0L, jG0, CropImageView.DEFAULT_ASPECT_RATIO, 58);
                float f16 = -f14;
                float f17 = -f15;
                ((org.bouncycastle.jcajce.util.a) aVar.f49b).Q(f16, f17);
                G.e.g0(bVar3, c0726i2, y12, CropImageView.DEFAULT_ASPECT_RATIO, new G.i(f13, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30), 52);
                float f18 = 1;
                float fD2 = (F.f.d(bVar3.c()) + f18) / F.f.d(bVar3.c());
                float fB = (F.f.b(bVar3.c()) + f18) / F.f.b(bVar3.c());
                long jT0 = bVar3.t0();
                long jF0 = aVar.F0();
                aVar.B0().m();
                ((org.bouncycastle.jcajce.util.a) aVar.f49b).O(fD2, fB, jT0);
                G.e.g0(bVar3, c0726i3, y12, CropImageView.DEFAULT_ASPECT_RATIO, null, 28);
                aVar.B0().h();
                aVar.Q0(jF0);
                ((org.bouncycastle.jcajce.util.a) aVar.f49b).Q(-f16, -f17);
                c0721d.h();
                aVar2.f2089a = bVar4;
                aVar2.f2090b = layoutDirection2;
                aVar2.c = interfaceC0735s;
                aVar2.f2091d = j11;
                r3.f11238a.prepareToDraw();
                ref$ObjectRef.element = r3;
                return cVar.a(new Function1() { // from class: androidx.compose.foundation.BorderModifierNode$drawGenericBorder$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((G.c) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(G.c cVar2) {
                        androidx.compose.ui.node.D d10 = (androidx.compose.ui.node.D) cVar2;
                        d10.a();
                        F.d dVar2 = dVar;
                        float f19 = dVar2.f1555a;
                        float f20 = dVar2.f1556b;
                        Ref$ObjectRef<androidx.compose.ui.graphics.F> ref$ObjectRef2 = ref$ObjectRef;
                        long j12 = jA2;
                        AbstractC0738v abstractC0738v = c0729l;
                        G.b bVar5 = d10.f11578a;
                        ((org.bouncycastle.jcajce.util.a) bVar5.f2093b.f49b).Q(f19, f20);
                        G.e.E(d10, ref$ObjectRef2.element, 0L, j12, 0L, CropImageView.DEFAULT_ASPECT_RATIO, abstractC0738v, 0, 890);
                        ((org.bouncycastle.jcajce.util.a) bVar5.f2093b.f49b).Q(-f19, -f20);
                    }
                });
            }
        });
        M0(bVar);
        this.f9081t = bVar;
    }
}
