package androidx.compose.material3;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.ui.platform.AbstractC0801d0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class L2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9933a = 22;

    public static final M2 a(final Function1 function1, final SheetValue sheetValue, C0691n c0691n, int i3, int i10) {
        c0691n.U(1032784200);
        boolean z10 = true;
        final boolean z11 = (i10 & 8) == 0;
        final T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
        final boolean z12 = false;
        Object[] objArr = {false, function1};
        SheetState$Companion$Saver$1 sheetState$Companion$Saver$1 = new Function2() { // from class: androidx.compose.material3.SheetState$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final SheetValue invoke(androidx.compose.runtime.saveable.l lVar, M2 m2) {
                return m2.b();
            }
        };
        Function1 function2 = new Function1() { // from class: androidx.compose.material3.SheetState$Companion$Saver$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final M2 invoke(SheetValue sheetValue2) {
                return new M2(z12, bVar, sheetValue2, function1, false);
            }
        };
        X1.b bVar2 = androidx.compose.runtime.saveable.k.f10893a;
        X1.b bVar3 = new X1.b(15, sheetState$Companion$Saver$1, function2);
        c0691n.U(1097108455);
        boolean zF = ((((i3 & 14) ^ 6) > 4 && c0691n.g(false)) || (i3 & 6) == 4) | c0691n.f(bVar);
        if ((((i3 & 896) ^ 384) <= 256 || !c0691n.f(sheetValue)) && (i3 & 384) != 256) {
            z10 = false;
        }
        boolean zF2 = zF | z10 | c0691n.f(function1) | c0691n.g(z11);
        Object objJ = c0691n.J();
        if (zF2 || objJ == C0681i.f10754a) {
            Object obj = new p051dc.a() { // from class: androidx.compose.material3.SheetDefaultsKt$rememberSheetState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final M2 invoke() {
                    return new M2(z12, bVar, sheetValue, function1, z11);
                }
            };
            c0691n.d0(obj);
            objJ = obj;
        }
        c0691n.q(false);
        M2 m2 = (M2) androidx.compose.runtime.saveable.a.d(objArr, bVar3, (p051dc.a) objJ, c0691n, 0, 4);
        c0691n.q(false);
        return m2;
    }
}
