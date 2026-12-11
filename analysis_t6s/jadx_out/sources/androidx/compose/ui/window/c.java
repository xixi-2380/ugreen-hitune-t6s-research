package androidx.compose.ui.window;

import android.view.View;
import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0687l;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.G;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.x0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.N;
import androidx.compose.ui.semantics.v;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void a(final p051dc.a aVar, j jVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        j jVar2;
        int i12;
        final j jVar3;
        View view;
        T.b bVar;
        final LayoutDirection layoutDirection;
        C0687l c0687lM;
        final InterfaceC0662b0 interfaceC0662b0N;
        UUID uuid;
        boolean zF;
        Object objJ;
        i iVar;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2032877254);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.h(aVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i13 = i10 & 2;
        if (i13 == 0) {
            if ((i3 & 112) == 0) {
                jVar2 = jVar;
                i11 |= c0691n.f(jVar2) ? 32 : 16;
            }
            if ((i10 & 4) != 0) {
                i11 |= 384;
            } else if ((i3 & 896) == 0) {
                if (c0691n.h(function2)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i11 |= i12;
            }
            if ((i11 & 731) == 146 || !c0691n.z()) {
                if (i13 != 0) {
                    jVar3 = new j();
                } else {
                    jVar3 = jVar2;
                }
                view = (View) c0691n.k(N.f11855f);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                c0687lM = C0663c.M(c0691n);
                interfaceC0662b0N = C0663c.N(function2, c0691n);
                uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1
                    @Override // p051dc.a
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, c0691n, 3080, 6);
                c0691n.U(511388516);
                zF = c0691n.f(view) | c0691n.f(bVar);
                objJ = c0691n.J();
                if (zF || objJ == C0681i.f10754a) {
                    l lVar = new l(aVar, jVar3, view, layoutDirection, bVar, uuid);
                    androidx.compose.runtime.internal.a aVar2 = new androidx.compose.runtime.internal.a(488261145, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1$2, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                            if ((i14 & 11) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(v vVar) {
                                    y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                    ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12156r, kotlin.m.f33901a);
                                }
                            });
                            final Q0 q3 = interfaceC0662b0N;
                            c.b(pVarB, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -533674951, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i15) {
                                    if ((i15 & 11) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    ((Function2) q3.getValue()).invoke(interfaceC0683j3, 0);
                                }
                            }), interfaceC0683j2, 48, 0);
                        }
                    }, true);
                    iVar = lVar.f12524g;
                    iVar.setParentCompositionContext(c0687lM);
                    iVar.j.setValue(aVar2);
                    iVar.f12515l = true;
                    if (iVar.f11909d != null && !iVar.isAttachedToWindow()) {
                        throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
                    }
                    iVar.d();
                    c0691n.d0(lVar);
                    objJ = lVar;
                }
                c0691n.q(false);
                final l lVar2 = (l) objJ;
                C0663c.d(lVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        lVar2.show();
                        return new androidx.activity.compose.c(lVar2, 10);
                    }
                }, c0691n);
                C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m369invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m369invoke() {
                        lVar2.d(aVar, jVar3, layoutDirection);
                    }
                }, c0691n);
            } else {
                c0691n.N();
                jVar3 = jVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                        c.a(aVar, jVar3, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        jVar2 = jVar;
        if ((i10 & 4) != 0) {
            i11 |= 384;
        } else if ((i3 & 896) == 0) {
            if (c0691n.h(function2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        if ((i11 & 731) == 146) {
            if (i13 != 0) {
                jVar3 = new j();
            } else {
                jVar3 = jVar2;
            }
            view = (View) c0691n.k(N.f11855f);
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
            c0687lM = C0663c.M(c0691n);
            interfaceC0662b0N = C0663c.N(function2, c0691n);
            uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1
                @Override // p051dc.a
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, c0691n, 3080, 6);
            c0691n.U(511388516);
            zF = c0691n.f(view) | c0691n.f(bVar);
            objJ = c0691n.J();
            if (zF) {
                l lVar3 = new l(aVar, jVar3, view, layoutDirection, bVar, uuid);
                androidx.compose.runtime.internal.a aVar3 = new androidx.compose.runtime.internal.a(488261145, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1$2, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                        if ((i14 & 11) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(v vVar) {
                                y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12156r, kotlin.m.f33901a);
                            }
                        });
                        final Q0 q3 = interfaceC0662b0N;
                        c.b(pVarB, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -533674951, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i15) {
                                if ((i15 & 11) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                ((Function2) q3.getValue()).invoke(interfaceC0683j3, 0);
                            }
                        }), interfaceC0683j2, 48, 0);
                    }
                }, true);
                iVar = lVar3.f12524g;
                iVar.setParentCompositionContext(c0687lM);
                iVar.j.setValue(aVar3);
                iVar.f12515l = true;
                if (iVar.f11909d != null) {
                }
                iVar.d();
                c0691n.d0(lVar3);
                objJ = lVar3;
            } else {
                l lVar4 = new l(aVar, jVar3, view, layoutDirection, bVar, uuid);
                androidx.compose.runtime.internal.a aVar4 = new androidx.compose.runtime.internal.a(488261145, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1$2, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                        if ((i14 & 11) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(v vVar) {
                                y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12156r, kotlin.m.f33901a);
                            }
                        });
                        final Q0 q3 = interfaceC0662b0N;
                        c.b(pVarB, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -533674951, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i15) {
                                if ((i15 & 11) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                ((Function2) q3.getValue()).invoke(interfaceC0683j3, 0);
                            }
                        }), interfaceC0683j2, 48, 0);
                    }
                }, true);
                iVar = lVar4.f12524g;
                iVar.setParentCompositionContext(c0687lM);
                iVar.j.setValue(aVar4);
                iVar.f12515l = true;
                if (iVar.f11909d != null) {
                }
                iVar.d();
                c0691n.d0(lVar4);
                objJ = lVar4;
            }
            c0691n.q(false);
            final l lVar5 = (l) objJ;
            C0663c.d(lVar5, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final F invoke(G g3) {
                    lVar5.show();
                    return new androidx.activity.compose.c(lVar5, 10);
                }
            }, c0691n);
            C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m369invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m369invoke() {
                    lVar5.d(aVar, jVar3, layoutDirection);
                }
            }, c0691n);
        } else {
            if (i13 != 0) {
                jVar3 = new j();
            } else {
                jVar3 = jVar2;
            }
            view = (View) c0691n.k(N.f11855f);
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
            c0687lM = C0663c.M(c0691n);
            interfaceC0662b0N = C0663c.N(function2, c0691n);
            uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1
                @Override // p051dc.a
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, c0691n, 3080, 6);
            c0691n.U(511388516);
            zF = c0691n.f(view) | c0691n.f(bVar);
            objJ = c0691n.J();
            if (zF) {
                l lVar6 = new l(aVar, jVar3, view, layoutDirection, bVar, uuid);
                androidx.compose.runtime.internal.a aVar5 = new androidx.compose.runtime.internal.a(488261145, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1$2, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                        if ((i14 & 11) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(v vVar) {
                                y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12156r, kotlin.m.f33901a);
                            }
                        });
                        final Q0 q3 = interfaceC0662b0N;
                        c.b(pVarB, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -533674951, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i15) {
                                if ((i15 & 11) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                ((Function2) q3.getValue()).invoke(interfaceC0683j3, 0);
                            }
                        }), interfaceC0683j2, 48, 0);
                    }
                }, true);
                iVar = lVar6.f12524g;
                iVar.setParentCompositionContext(c0687lM);
                iVar.j.setValue(aVar5);
                iVar.f12515l = true;
                if (iVar.f11909d != null) {
                }
                iVar.d();
                c0691n.d0(lVar6);
                objJ = lVar6;
            } else {
                l lVar7 = new l(aVar, jVar3, view, layoutDirection, bVar, uuid);
                androidx.compose.runtime.internal.a aVar6 = new androidx.compose.runtime.internal.a(488261145, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1$2, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                        if ((i14 & 11) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(v vVar) {
                                y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12156r, kotlin.m.f33901a);
                            }
                        });
                        final Q0 q3 = interfaceC0662b0N;
                        c.b(pVarB, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -533674951, new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i15) {
                                if ((i15 & 11) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                ((Function2) q3.getValue()).invoke(interfaceC0683j3, 0);
                            }
                        }), interfaceC0683j2, 48, 0);
                    }
                }, true);
                iVar = lVar7.f12524g;
                iVar.setParentCompositionContext(c0687lM);
                iVar.j.setValue(aVar6);
                iVar.f12515l = true;
                if (iVar.f11909d != null) {
                }
                iVar.d();
                c0691n.d0(lVar7);
                objJ = lVar7;
            }
            c0691n.q(false);
            final l lVar8 = (l) objJ;
            C0663c.d(lVar8, new Function1() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final F invoke(G g3) {
                    lVar8.show();
                    return new androidx.activity.compose.c(lVar8, 10);
                }
            }, c0691n);
            C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m369invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m369invoke() {
                    lVar8.d(aVar, jVar3, layoutDirection);
                }
            }, c0691n);
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    c.a(aVar, jVar3, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void b(final androidx.compose.ui.p pVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1177876616);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 112) == 0) {
            i11 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            b bVar = b.f12507b;
            c0691n.U(-1323940314);
            int i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVar);
            int i14 = (((((i11 << 3) & 112) | (((i11 >> 3) & 14) | 384)) << 9) & 7168) | 6;
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, bVar, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function3 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                d1.v(i13, c0691n, i13, function3);
            }
            d1.w(0, aVarL, new x0(c0691n), c0691n, 2058660585);
            d1.x((i14 >> 9) & 14, function2, c0691n, false, true);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    c.b(pVar, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
