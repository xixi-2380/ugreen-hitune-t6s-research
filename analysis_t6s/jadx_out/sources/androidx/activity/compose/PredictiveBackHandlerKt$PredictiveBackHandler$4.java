package androidx.activity.compose;

import androidx.activity.F;
import androidx.activity.H;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.G;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import androidx.compose.ui.platform.N;
import androidx.p011lifecycle.C;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class PredictiveBackHandlerKt$PredictiveBackHandler$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2 $onBack;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PredictiveBackHandlerKt$PredictiveBackHandler$4(boolean z10, Function2 function2, int i3, int i10) {
        super(2);
        this.$enabled = z10;
        this.$onBack = function2;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) throws Throwable {
        int i10;
        boolean z10 = this.$enabled;
        Function2 function2 = this.$onBack;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-642000585);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                z10 = true;
            }
            InterfaceC0662b0 interfaceC0662b0N = C0663c.N(function2, c0691n);
            Object objJ = c0691n.J();
            T t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
            Object objJ2 = c0691n.J();
            Object obj = objJ2;
            if (objJ2 == t3) {
                Function2 function3 = (Function2) interfaceC0662b0N.getValue();
                i iVar = new i(z10);
                iVar.f7454a = eVar;
                iVar.f7455b = function3;
                c0691n.d0(iVar);
                obj = iVar;
            }
            final i iVar2 = (i) obj;
            boolean zF = c0691n.f((Function2) interfaceC0662b0N.getValue()) | c0691n.f(eVar);
            Object objJ3 = c0691n.J();
            if (zF || objJ3 == t3) {
                iVar2.f7455b = (Function2) interfaceC0662b0N.getValue();
                iVar2.f7454a = eVar;
                c0691n.d0(m.f33901a);
            }
            Boolean boolValueOf = Boolean.valueOf(z10);
            boolean zH = ((i10 & 14) == 4) | c0691n.h(iVar2);
            Object objJ4 = c0691n.J();
            if (zH || objJ4 == t3) {
                objJ4 = new PredictiveBackHandlerKt$PredictiveBackHandler$2$1(iVar2, z10, null);
                c0691n.d0(objJ4);
            }
            C0663c.e(c0691n, boolValueOf, (Function2) objJ4);
            H hA = g.a(c0691n);
            if (hA == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            final F onBackPressedDispatcher = hA.getOnBackPressedDispatcher();
            final C c = (C) c0691n.k(N.f11853d);
            boolean zH2 = c0691n.h(onBackPressedDispatcher) | c0691n.h(c) | c0691n.h(iVar2);
            Object objJ5 = c0691n.J();
            if (zH2 || objJ5 == t3) {
                objJ5 = new Function1() { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final androidx.compose.runtime.F invoke(G g3) {
                        onBackPressedDispatcher.a(c, iVar2);
                        return new c(iVar2, 1);
                    }
                };
                c0691n.d0(objJ5);
            }
            C0663c.c(c, onBackPressedDispatcher, (Function1) objJ5, c0691n);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new PredictiveBackHandlerKt$PredictiveBackHandler$4(z10, function2, iV, i11);
        }
    }
}
