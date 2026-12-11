package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0416d implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f8406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F.c f8407b;
    public final EdgeEffect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EdgeEffect f8408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f8409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f8410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f8411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EdgeEffect f8412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EdgeEffect f8413i;
    public final EdgeEffect j;
    public final EdgeEffect k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0676f0 f8415m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f8416n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8417o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f8418p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Function1 f8419q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.n f8420r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.compose.ui.p f8421s;

    public C0416d(Context context, b0 b0Var) {
        this.f8406a = b0Var;
        EdgeEffect edgeEffectG = AbstractC0446i.g(context);
        this.c = edgeEffectG;
        EdgeEffect edgeEffectG2 = AbstractC0446i.g(context);
        this.f8408d = edgeEffectG2;
        EdgeEffect edgeEffectG3 = AbstractC0446i.g(context);
        this.f8409e = edgeEffectG3;
        EdgeEffect edgeEffectG4 = AbstractC0446i.g(context);
        this.f8410f = edgeEffectG4;
        List listB0 = kotlin.collections.t.b0(edgeEffectG3, edgeEffectG, edgeEffectG4, edgeEffectG2);
        this.f8411g = listB0;
        this.f8412h = AbstractC0446i.g(context);
        this.f8413i = AbstractC0446i.g(context);
        this.j = AbstractC0446i.g(context);
        this.k = AbstractC0446i.g(context);
        int size = listB0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((EdgeEffect) listB0.get(i3)).setColor(androidx.compose.ui.graphics.C.s(this.f8406a.f8397a));
        }
        this.f8414l = -1;
        this.f8415m = C0663c.I(0);
        this.f8416n = true;
        this.f8418p = F.f.f1565b;
        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$onNewSize$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m51invokeozmzZPI(((T.k) obj).f4796a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
            public final void m51invokeozmzZPI(long j) {
                boolean zA = F.f.a(F0.a.g0(j), this.this$0.f8418p);
                this.this$0.f8418p = F0.a.g0(j);
                if (!zA) {
                    int i10 = (int) (j >> 32);
                    int i11 = (int) (j & 4294967295L);
                    this.this$0.c.setSize(i10, i11);
                    this.this$0.f8408d.setSize(i10, i11);
                    this.this$0.f8409e.setSize(i11, i10);
                    this.this$0.f8410f.setSize(i11, i10);
                    this.this$0.f8412h.setSize(i10, i11);
                    this.this$0.f8413i.setSize(i10, i11);
                    this.this$0.j.setSize(i11, i10);
                    this.this$0.k.setSize(i11, i10);
                }
                if (zA) {
                    return;
                }
                this.this$0.i();
                this.this$0.e();
            }
        };
        this.f8419q = function1;
        this.f8421s = AbstractC0760q.n(androidx.compose.ui.input.pointer.x.a(AbstractC0419g.f8426a, kotlin.m.f33901a, new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null)), function1).f0(new B(this, AbstractC0825p0.f11982a));
    }

    @Override // androidx.compose.foundation.d0
    public final boolean a() {
        List list = this.f8411g;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!((Build.VERSION.SDK_INT >= 31 ? C0445h.f8565a.b((EdgeEffect) list.get(i3)) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.d0
    public final androidx.compose.ui.p b() {
        return this.f8421s;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x018b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0190  */
    /* JADX WARN: Code duplicated, block: B:120:0x0198  */
    /* JADX WARN: Code duplicated, block: B:121:0x019c  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    @Override // androidx.compose.foundation.d0
    public final long c(long j, int i3, Function1 function1) {
        float fM;
        float fK;
        float f10;
        boolean z10;
        boolean zIsFinished;
        boolean z11;
        boolean z12;
        int i10;
        if (F.f.e(this.f8418p)) {
            return ((F.c) function1.invoke(new F.c(j))).f1553a;
        }
        boolean z13 = this.f8417o;
        EdgeEffect edgeEffect = this.f8408d;
        EdgeEffect edgeEffect2 = this.c;
        EdgeEffect edgeEffect3 = this.f8410f;
        EdgeEffect edgeEffect4 = this.f8409e;
        C0445h c0445h = C0445h.f8565a;
        if (!z13) {
            long jE = com.bumptech.glide.d.E(this.f8418p);
            int i11 = Build.VERSION.SDK_INT;
            if ((i11 >= 31 ? c0445h.b(edgeEffect4) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                i10 = 31;
            } else {
                k(F.c.f1550b, jE);
                i10 = 31;
            }
            if ((i11 >= i10 ? c0445h.b(edgeEffect3) : 0.0f) != CropImageView.DEFAULT_ASPECT_RATIO) {
                l(F.c.f1550b, jE);
                i10 = 31;
            }
            if ((i11 >= i10 ? c0445h.b(edgeEffect2) : 0.0f) != CropImageView.DEFAULT_ASPECT_RATIO) {
                m(F.c.f1550b, jE);
                i10 = 31;
            }
            if ((i11 >= i10 ? c0445h.b(edgeEffect) : 0.0f) != CropImageView.DEFAULT_ASPECT_RATIO) {
                j(F.c.f1550b, jE);
            }
            this.f8417o = true;
        }
        F.c cVar = this.f8407b;
        long jE2 = cVar != null ? cVar.f1553a : com.bumptech.glide.d.E(this.f8418p);
        if (F.c.e(j) != CropImageView.DEFAULT_ASPECT_RATIO) {
            int i12 = Build.VERSION.SDK_INT;
            if ((i12 >= 31 ? c0445h.b(edgeEffect2) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                if ((i12 >= 31 ? c0445h.b(edgeEffect) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    fM = 0.0f;
                } else {
                    fM = j(j, jE2);
                    if ((i12 >= 31 ? c0445h.b(edgeEffect) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        edgeEffect.onRelease();
                    }
                }
            } else {
                fM = m(j, jE2);
                if ((i12 >= 31 ? c0445h.b(edgeEffect2) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    edgeEffect2.onRelease();
                }
            }
        } else {
            fM = 0.0f;
        }
        if (F.c.d(j) != CropImageView.DEFAULT_ASPECT_RATIO) {
            int i13 = Build.VERSION.SDK_INT;
            if ((i13 >= 31 ? c0445h.b(edgeEffect4) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                if ((i13 >= 31 ? c0445h.b(edgeEffect3) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    f10 = 0.0f;
                } else {
                    fK = l(j, jE2);
                    if ((i13 >= 31 ? c0445h.b(edgeEffect3) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        edgeEffect3.onRelease();
                    }
                }
            } else {
                fK = k(j, jE2);
                if ((i13 >= 31 ? c0445h.b(edgeEffect4) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    edgeEffect4.onRelease();
                }
            }
            f10 = fK;
        } else {
            f10 = 0.0f;
        }
        long jB = p000a.a.b(f10, fM);
        if (!F.c.b(jB, F.c.f1550b)) {
            i();
        }
        long jF = F.c.f(j, jB);
        long j2 = ((F.c) function1.invoke(new F.c(jF))).f1553a;
        long jF2 = F.c.f(jF, j2);
        if (i3 != 1) {
            z10 = false;
        } else {
            if (F.c.d(jF2) > 0.5f) {
                k(jF2, jE2);
            } else {
                if (F.c.d(jF2) < -0.5f) {
                    l(jF2, jE2);
                } else {
                    z11 = false;
                }
                if (F.c.e(jF2) > 0.5f) {
                    m(jF2, jE2);
                } else {
                    if (F.c.e(jF2) < -0.5f) {
                        j(jF2, jE2);
                    } else {
                        z12 = false;
                    }
                    if (!z11 || z12) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                z12 = true;
                if (z11) {
                }
                z10 = true;
            }
            z11 = true;
            if (F.c.e(jF2) > 0.5f) {
                m(jF2, jE2);
            } else {
                if (F.c.e(jF2) < -0.5f) {
                    j(jF2, jE2);
                } else {
                    z12 = false;
                }
                if (z11) {
                }
                z10 = true;
            }
            z12 = true;
            if (z11) {
            }
            z10 = true;
        }
        if (edgeEffect4.isFinished() || F.c.d(j) >= CropImageView.DEFAULT_ASPECT_RATIO) {
            zIsFinished = false;
        } else {
            float fD = F.c.d(j);
            if (edgeEffect4 instanceof L) {
                L l3 = (L) edgeEffect4;
                float f11 = l3.f8360b + fD;
                l3.f8360b = f11;
                if (Math.abs(f11) > l3.f8359a) {
                    l3.onRelease();
                }
            } else {
                edgeEffect4.onRelease();
            }
            zIsFinished = edgeEffect4.isFinished();
        }
        if (!edgeEffect3.isFinished() && F.c.d(j) > CropImageView.DEFAULT_ASPECT_RATIO) {
            float fD2 = F.c.d(j);
            if (edgeEffect3 instanceof L) {
                L l10 = (L) edgeEffect3;
                float f12 = l10.f8360b + fD2;
                l10.f8360b = f12;
                if (Math.abs(f12) > l10.f8359a) {
                    l10.onRelease();
                }
            } else {
                edgeEffect3.onRelease();
            }
            zIsFinished = zIsFinished || edgeEffect3.isFinished();
        }
        if (!edgeEffect2.isFinished() && F.c.e(j) < CropImageView.DEFAULT_ASPECT_RATIO) {
            float fE = F.c.e(j);
            if (edgeEffect2 instanceof L) {
                L l11 = (L) edgeEffect2;
                float f13 = l11.f8360b + fE;
                l11.f8360b = f13;
                if (Math.abs(f13) > l11.f8359a) {
                    l11.onRelease();
                }
            } else {
                edgeEffect2.onRelease();
            }
            zIsFinished = zIsFinished || edgeEffect2.isFinished();
        }
        if (!edgeEffect.isFinished() && F.c.e(j) > CropImageView.DEFAULT_ASPECT_RATIO) {
            float fE2 = F.c.e(j);
            if (edgeEffect instanceof L) {
                L l12 = (L) edgeEffect;
                float f14 = l12.f8360b + fE2;
                l12.f8360b = f14;
                if (Math.abs(f14) > l12.f8359a) {
                    l12.onRelease();
                }
            } else {
                edgeEffect.onRelease();
            }
            zIsFinished = zIsFinished || edgeEffect.isFinished();
        }
        if (zIsFinished || z10) {
            i();
        }
        return F.c.g(jB, j2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x0116  */
    /* JADX WARN: Code duplicated, block: B:77:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    @Override // androidx.compose.foundation.d0
    public final Object d(long j, Function2 function2, Continuation continuation) {
        AndroidEdgeEffectOverscrollEffect$applyToFling$1 androidEdgeEffectOverscrollEffect$applyToFling$1;
        float fB;
        int i3;
        EdgeEffect edgeEffect;
        float fB2;
        int i10;
        float fC;
        int i11;
        EdgeEffect edgeEffect2;
        float fB3;
        int i12;
        long jD;
        C0416d c0416d;
        if (continuation instanceof AndroidEdgeEffectOverscrollEffect$applyToFling$1) {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = (AndroidEdgeEffectOverscrollEffect$applyToFling$1) continuation;
            int i13 = androidEdgeEffectOverscrollEffect$applyToFling$1.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                androidEdgeEffectOverscrollEffect$applyToFling$1.label = i13 - Integer.MIN_VALUE;
            } else {
                androidEdgeEffectOverscrollEffect$applyToFling$1 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuation);
            }
        } else {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuation);
        }
        Object objInvoke = androidEdgeEffectOverscrollEffect$applyToFling$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = androidEdgeEffectOverscrollEffect$applyToFling$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i14 == 0) {
            kotlin.f.b(objInvoke);
            if (F.f.e(this.f8418p)) {
                Object oVar = new T.o(j);
                androidEdgeEffectOverscrollEffect$applyToFling$1.label = 1;
                if (function2.invoke(oVar, androidEdgeEffectOverscrollEffect$applyToFling$1) != obj) {
                    return mVar;
                }
            } else {
                float fB4 = T.o.b(j);
                C0445h c0445h = C0445h.f8565a;
                if (fB4 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    int i15 = Build.VERSION.SDK_INT;
                    EdgeEffect edgeEffect3 = this.f8409e;
                    if ((i15 >= 31 ? c0445h.b(edgeEffect3) : 0.0f) != CropImageView.DEFAULT_ASPECT_RATIO) {
                        int iX = p078fc.b.X(T.o.b(j));
                        if (i15 >= 31 || edgeEffect3.isFinished()) {
                            edgeEffect3.onAbsorb(iX);
                        }
                        fB = T.o.b(j);
                    } else if (T.o.b(j) < CropImageView.DEFAULT_ASPECT_RATIO) {
                        i3 = Build.VERSION.SDK_INT;
                        edgeEffect = this.f8410f;
                        if (i3 >= 31) {
                            fB2 = c0445h.b(edgeEffect);
                        } else {
                            fB2 = 0.0f;
                        }
                        if (fB2 == CropImageView.DEFAULT_ASPECT_RATIO) {
                            fB = 0.0f;
                        } else {
                            i10 = -p078fc.b.X(T.o.b(j));
                            if (i3 < 31 || edgeEffect.isFinished()) {
                                edgeEffect.onAbsorb(i10);
                            }
                            fB = T.o.b(j);
                        }
                    } else {
                        fB = 0.0f;
                    }
                } else if (T.o.b(j) < CropImageView.DEFAULT_ASPECT_RATIO) {
                    i3 = Build.VERSION.SDK_INT;
                    edgeEffect = this.f8410f;
                    if (i3 >= 31) {
                        fB2 = c0445h.b(edgeEffect);
                    } else {
                        fB2 = 0.0f;
                    }
                    if (fB2 == CropImageView.DEFAULT_ASPECT_RATIO) {
                        fB = 0.0f;
                    } else {
                        i10 = -p078fc.b.X(T.o.b(j));
                        if (i3 < 31) {
                            edgeEffect.onAbsorb(i10);
                        } else {
                            edgeEffect.onAbsorb(i10);
                        }
                        fB = T.o.b(j);
                    }
                } else {
                    fB = 0.0f;
                }
                if (T.o.c(j) > CropImageView.DEFAULT_ASPECT_RATIO) {
                    int i16 = Build.VERSION.SDK_INT;
                    EdgeEffect edgeEffect4 = this.c;
                    if ((i16 >= 31 ? c0445h.b(edgeEffect4) : 0.0f) != CropImageView.DEFAULT_ASPECT_RATIO) {
                        int iX2 = p078fc.b.X(T.o.c(j));
                        if (i16 >= 31 || edgeEffect4.isFinished()) {
                            edgeEffect4.onAbsorb(iX2);
                        }
                        fC = T.o.c(j);
                    } else if (T.o.c(j) < CropImageView.DEFAULT_ASPECT_RATIO) {
                        i11 = Build.VERSION.SDK_INT;
                        edgeEffect2 = this.f8408d;
                        if (i11 >= 31) {
                            fB3 = c0445h.b(edgeEffect2);
                        } else {
                            fB3 = 0.0f;
                        }
                        if (fB3 == CropImageView.DEFAULT_ASPECT_RATIO) {
                            fC = 0.0f;
                        } else {
                            i12 = -p078fc.b.X(T.o.c(j));
                            if (i11 < 31 || edgeEffect2.isFinished()) {
                                edgeEffect2.onAbsorb(i12);
                            }
                            fC = T.o.c(j);
                        }
                    } else {
                        fC = 0.0f;
                    }
                } else if (T.o.c(j) < CropImageView.DEFAULT_ASPECT_RATIO) {
                    i11 = Build.VERSION.SDK_INT;
                    edgeEffect2 = this.f8408d;
                    if (i11 >= 31) {
                        fB3 = c0445h.b(edgeEffect2);
                    } else {
                        fB3 = 0.0f;
                    }
                    if (fB3 == CropImageView.DEFAULT_ASPECT_RATIO) {
                        fC = 0.0f;
                    } else {
                        i12 = -p078fc.b.X(T.o.c(j));
                        if (i11 < 31) {
                            edgeEffect2.onAbsorb(i12);
                        } else {
                            edgeEffect2.onAbsorb(i12);
                        }
                        fC = T.o.c(j);
                    }
                } else {
                    fC = 0.0f;
                }
                long jA = J.c.a(fB, fC);
                if (jA != T.o.f4801b) {
                    i();
                }
                jD = T.o.d(j, jA);
                Object oVar2 = new T.o(jD);
                androidEdgeEffectOverscrollEffect$applyToFling$1.L$0 = this;
                androidEdgeEffectOverscrollEffect$applyToFling$1.J$0 = jD;
                androidEdgeEffectOverscrollEffect$applyToFling$1.label = 2;
                objInvoke = function2.invoke(oVar2, androidEdgeEffectOverscrollEffect$applyToFling$1);
                if (objInvoke != obj) {
                    c0416d = this;
                }
            }
            return obj;
        }
        if (i14 == 1) {
            kotlin.f.b(objInvoke);
            return mVar;
        }
        if (i14 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jD = androidEdgeEffectOverscrollEffect$applyToFling$1.J$0;
        c0416d = (C0416d) androidEdgeEffectOverscrollEffect$applyToFling$1.L$0;
        kotlin.f.b(objInvoke);
        long jD2 = T.o.d(jD, ((T.o) objInvoke).f4802a);
        c0416d.f8417o = false;
        if (T.o.b(jD2) > CropImageView.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect5 = c0416d.f8409e;
            int iX3 = p078fc.b.X(T.o.b(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect5.isFinished()) {
                edgeEffect5.onAbsorb(iX3);
            }
        } else if (T.o.b(jD2) < CropImageView.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect6 = c0416d.f8410f;
            int i17 = -p078fc.b.X(T.o.b(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect6.isFinished()) {
                edgeEffect6.onAbsorb(i17);
            }
        }
        if (T.o.c(jD2) > CropImageView.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect7 = c0416d.c;
            int iX4 = p078fc.b.X(T.o.c(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect7.isFinished()) {
                edgeEffect7.onAbsorb(iX4);
            }
        } else if (T.o.c(jD2) < CropImageView.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect8 = c0416d.f8408d;
            int i18 = -p078fc.b.X(T.o.c(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect8.isFinished()) {
                edgeEffect8.onAbsorb(i18);
            }
        }
        if (jD2 != T.o.f4801b) {
            c0416d.i();
        }
        c0416d.e();
        return mVar;
    }

    public final void e() {
        List list = this.f8411g;
        int size = list.size();
        boolean z10 = false;
        for (int i3 = 0; i3 < size; i3++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i3);
            edgeEffect.onRelease();
            z10 = edgeEffect.isFinished() || z10;
        }
        if (z10) {
            i();
        }
    }

    public final boolean f(androidx.compose.ui.node.D d10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-F.f.d(this.f8418p), (-F.f.b(this.f8418p)) + d10.k0(this.f8406a.f8398b.f8668d));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean g(androidx.compose.ui.node.D d10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-F.f.b(this.f8418p), d10.k0(this.f8406a.f8398b.b(d10.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean h(androidx.compose.ui.node.D d10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iX = p078fc.b.X(F.f.d(this.f8418p));
        float fC = this.f8406a.f8398b.c(d10.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, d10.k0(fC) + (-iX));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final void i() {
        if (this.f8416n) {
            int i3 = this.f8414l;
            C0676f0 c0676f0 = this.f8415m;
            if (i3 == c0676f0.k()) {
                c0676f0.l(c0676f0.k() + 1);
            }
        }
    }

    public final float j(long j, long j2) {
        float fD = F.c.d(j2) / F.f.d(this.f8418p);
        float fC = -(F.c.e(j) / F.f.b(this.f8418p));
        float f10 = 1 - fD;
        int i3 = Build.VERSION.SDK_INT;
        C0445h c0445h = C0445h.f8565a;
        EdgeEffect edgeEffect = this.f8408d;
        if (i3 >= 31) {
            fC = c0445h.c(edgeEffect, fC, f10);
        } else {
            edgeEffect.onPull(fC, f10);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0445h.b(edgeEffect) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO ? F.f.b(this.f8418p) * (-fC) : F.c.e(j);
    }

    public final float k(long j, long j2) {
        float fE = F.c.e(j2) / F.f.b(this.f8418p);
        float fD = F.c.d(j) / F.f.d(this.f8418p);
        float f10 = 1 - fE;
        int i3 = Build.VERSION.SDK_INT;
        C0445h c0445h = C0445h.f8565a;
        EdgeEffect edgeEffect = this.f8409e;
        if (i3 >= 31) {
            fD = c0445h.c(edgeEffect, fD, f10);
        } else {
            edgeEffect.onPull(fD, f10);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0445h.b(edgeEffect) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO ? F.f.d(this.f8418p) * fD : F.c.d(j);
    }

    public final float l(long j, long j2) {
        float fE = F.c.e(j2) / F.f.b(this.f8418p);
        float fC = -(F.c.d(j) / F.f.d(this.f8418p));
        int i3 = Build.VERSION.SDK_INT;
        C0445h c0445h = C0445h.f8565a;
        EdgeEffect edgeEffect = this.f8410f;
        if (i3 >= 31) {
            fC = c0445h.c(edgeEffect, fC, fE);
        } else {
            edgeEffect.onPull(fC, fE);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0445h.b(edgeEffect) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO ? F.f.d(this.f8418p) * (-fC) : F.c.d(j);
    }

    public final float m(long j, long j2) {
        float fD = F.c.d(j2) / F.f.d(this.f8418p);
        float fE = F.c.e(j) / F.f.b(this.f8418p);
        int i3 = Build.VERSION.SDK_INT;
        C0445h c0445h = C0445h.f8565a;
        EdgeEffect edgeEffect = this.c;
        if (i3 >= 31) {
            fE = c0445h.c(edgeEffect, fE, fD);
        } else {
            edgeEffect.onPull(fE, fD);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0445h.b(edgeEffect) : 0.0f) == CropImageView.DEFAULT_ASPECT_RATIO ? F.f.b(this.f8418p) * fE : F.c.e(j);
    }
}
