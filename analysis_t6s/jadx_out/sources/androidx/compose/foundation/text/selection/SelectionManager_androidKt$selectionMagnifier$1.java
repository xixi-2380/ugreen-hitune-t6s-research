package androidx.compose.foundation.text.selection;

import android.os.Build;
import androidx.compose.animation.core.C0382j;
import androidx.compose.foundation.U;
import androidx.compose.foundation.h0;
import androidx.compose.foundation.j0;
import androidx.compose.foundation.text.Handle;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.AbstractC0825p0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SelectionManager_androidKt$selectionMagnifier$1 extends Lambda implements p051dc.o {
    final /* synthetic */ C $manager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionManager_androidKt$selectionMagnifier$1(C c) {
        super(3);
        this.$manager = c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invoke$lambda$1(InterfaceC0662b0 interfaceC0662b0) {
        return ((T.k) interfaceC0662b0.getValue()).f4796a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(InterfaceC0662b0 interfaceC0662b0, long j) {
        interfaceC0662b0.setValue(new T.k(j));
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1914520728);
        final T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        androidx.compose.runtime.T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = C0663c.J(new T.k(0L), androidx.compose.runtime.T.f10671f);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        final C c = this.$manager;
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* synthetic */ Object invoke() {
                return new F.c(m149invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m149invokeF1C5BW0() {
                C c10 = c;
                long jInvoke$lambda$1 = SelectionManager_androidKt$selectionMagnifier$1.invoke$lambda$1(interfaceC0662b0);
                C0521n c0521nF = c10.f();
                if (c0521nF == null) {
                    return F.c.f1551d;
                }
                Handle handleD = c10.d();
                int i10 = handleD == null ? -1 : D.f9383a[handleD.ordinal()];
                if (i10 == -1) {
                    return F.c.f1551d;
                }
                if (i10 == 1) {
                    return AbstractC0508a.r(c10, jInvoke$lambda$1, c0521nF.f9461a);
                }
                if (i10 == 2) {
                    return AbstractC0508a.r(c10, jInvoke$lambda$1, c0521nF.f9462b);
                }
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("SelectionContainer does not support cursor");
            }
        };
        c0691n.U(-1347892975);
        boolean zF = c0691n.f(interfaceC0662b0) | c0691n.f(bVar);
        Object objJ2 = c0691n.J();
        if (zF || objJ2 == t3) {
            objJ2 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.ui.p invoke(final p051dc.a aVar2) {
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1$2$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new F.c(m150invoketuRUvjQ((T.b) obj));
                        }

                        /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
                        public final long m150invoketuRUvjQ(T.b bVar2) {
                            return ((F.c) aVar2.invoke()).f1553a;
                        }
                    };
                    final T.b bVar2 = bVar;
                    final InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                    Function1 function2 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1$2$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            m151invokeEaSLcWc(((T.g) obj).f4789a);
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke-EaSLcWc, reason: not valid java name */
                        public final void m151invokeEaSLcWc(long j) {
                            InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b1;
                            T.b bVar3 = bVar2;
                            SelectionManager_androidKt$selectionMagnifier$1.invoke$lambda$2(interfaceC0662b2, F0.a.a(bVar3.L(T.g.b(j)), bVar3.L(T.g.a(j))));
                        }
                    };
                    if (U.a()) {
                        return U.b(function1, function2, Build.VERSION.SDK_INT == 28 ? h0.f8566a : j0.f8583a);
                    }
                    throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0382j c0382j = z.f9489a;
        androidx.compose.ui.p pVarB = androidx.compose.ui.a.b(pVar, AbstractC0825p0.f11982a, new SelectionMagnifierKt$animatedSelectionMagnifier$1(aVar, (Function1) objJ2));
        c0691n.q(false);
        return pVarB;
    }
}
