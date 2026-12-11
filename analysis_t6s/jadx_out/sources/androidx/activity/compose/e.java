package androidx.activity.compose;

import androidx.activity.F;
import androidx.activity.H;
import androidx.activity.w;
import androidx.activity.x;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.G;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.ui.platform.N;
import androidx.p011lifecycle.C;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final void a(final boolean z10, final p051dc.a aVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) throws Throwable {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-361453782);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.g(z10) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.h(aVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                z10 = true;
            }
            InterfaceC0662b0 interfaceC0662b0N = C0663c.N(aVar, c0691n);
            Object objJ = c0691n.J();
            T t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = new d(z10, interfaceC0662b0N);
                c0691n.d0(objJ);
            }
            final d dVar = (d) objJ;
            boolean z11 = (i11 & 14) == 4;
            Object objJ2 = c0691n.J();
            if (z11 || objJ2 == t3) {
                objJ2 = new p051dc.a() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m8invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m8invoke() {
                        dVar.setEnabled(z10);
                    }
                };
                c0691n.d0(objJ2);
            }
            C0663c.g((p051dc.a) objJ2, c0691n);
            H hA = g.a(c0691n);
            if (hA == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            final F onBackPressedDispatcher = hA.getOnBackPressedDispatcher();
            final C c = (C) c0691n.k(N.f11853d);
            boolean zH = c0691n.h(onBackPressedDispatcher) | c0691n.h(c);
            Object objJ3 = c0691n.J();
            if (zH || objJ3 == t3) {
                objJ3 = new Function1() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final androidx.compose.runtime.F invoke(G g3) {
                        onBackPressedDispatcher.a(c, dVar);
                        return new c(dVar, 0);
                    }
                };
                c0691n.d0(objJ3);
            }
            C0663c.c(c, onBackPressedDispatcher, (Function1) objJ3, c0691n);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) throws Throwable {
                    e.a(z10, aVar, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void b(final Function1 function1, InterfaceC0683j interfaceC0683j, final int i3) throws Throwable {
        int i10;
        w fullyDrawnReporter;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(945311272);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(function1) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 3) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            x xVarA = f.a(c0691n);
            if (xVarA == null || (fullyDrawnReporter = xVarA.getFullyDrawnReporter()) == null) {
                C0699r0 c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$fullyDrawnReporter$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) throws Throwable {
                            e.b(function1, interfaceC0683j2, C0663c.V(i3 | 1));
                        }
                    };
                    return;
                }
                return;
            }
            boolean zH = c0691n.h(fullyDrawnReporter) | c0691n.h(function1);
            Object objJ = c0691n.J();
            if (zH || objJ == C0681i.f10754a) {
                objJ = new ReportDrawnKt$ReportDrawnAfter$1$1(fullyDrawnReporter, function1, null);
                c0691n.d0(objJ);
            }
            C0663c.f(function1, fullyDrawnReporter, (Function2) objJ, c0691n);
        }
        C0699r0 c0699r0S2 = c0691n.s();
        if (c0699r0S2 != null) {
            c0699r0S2.f10839d = new Function2() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) throws Throwable {
                    e.b(function1, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void c(final p051dc.a aVar, InterfaceC0683j interfaceC0683j, final int i3) throws Throwable {
        int i10;
        final w fullyDrawnReporter;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2047119994);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.h(aVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 3) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            x xVarA = f.a(c0691n);
            if (xVarA == null || (fullyDrawnReporter = xVarA.getFullyDrawnReporter()) == null) {
                C0699r0 c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) throws Throwable {
                            e.c(aVar, interfaceC0683j2, C0663c.V(i3 | 1));
                        }
                    };
                    return;
                }
                return;
            }
            boolean zH = ((i10 & 14) == 4) | c0691n.h(fullyDrawnReporter);
            Object objJ = c0691n.J();
            if (zH || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final androidx.compose.runtime.F invoke(G g3) {
                        boolean z10;
                        w wVar = fullyDrawnReporter;
                        synchronized (wVar.c) {
                            z10 = wVar.f7508f;
                        }
                        return z10 ? new k() : new c(new j(fullyDrawnReporter, aVar), 2);
                    }
                };
                c0691n.d0(objJ);
            }
            C0663c.c(fullyDrawnReporter, aVar, (Function1) objJ, c0691n);
        }
        C0699r0 c0699r0S2 = c0691n.s();
        if (c0699r0S2 != null) {
            c0699r0S2.f10839d = new Function2() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) throws Throwable {
                    e.c(aVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
