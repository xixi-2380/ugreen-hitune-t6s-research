package androidx.compose.foundation.pager;

import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.v;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/v;", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/semantics/v;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PagerKt$pagerSemantics$1 extends Lambda implements Function1 {
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ B $scope;
    final /* synthetic */ o $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$pagerSemantics$1(boolean z10, o oVar, B b10) {
        super(1);
        this.$isVertical = z10;
        this.$state = oVar;
        this.$scope = b10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((v) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(v vVar) {
        if (this.$isVertical) {
            final o oVar = this.$state;
            final B b10 = this.$scope;
            p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Boolean invoke() {
                    boolean z10;
                    o oVar2 = oVar;
                    B b11 = b10;
                    if (oVar2.c()) {
                        D.A(b11, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(oVar2, null), 3);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    return Boolean.valueOf(z10);
                }
            };
            y[] yVarArr = t.f12164a;
            androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
            kVar.d(androidx.compose.ui.semantics.j.f12124v, new androidx.compose.ui.semantics.a(null, aVar));
            final o oVar2 = this.$state;
            final B b11 = this.$scope;
            kVar.d(androidx.compose.ui.semantics.j.x, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Boolean invoke() {
                    boolean z10;
                    o oVar3 = oVar2;
                    B b12 = b11;
                    if (oVar3.a()) {
                        D.A(b12, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(oVar3, null), 3);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    return Boolean.valueOf(z10);
                }
            }));
            return;
        }
        final o oVar3 = this.$state;
        final B b12 = this.$scope;
        p051dc.a aVar2 = new p051dc.a() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                boolean z10;
                o oVar4 = oVar3;
                B b13 = b12;
                if (oVar4.c()) {
                    D.A(b13, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(oVar4, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        };
        y[] yVarArr2 = t.f12164a;
        androidx.compose.ui.semantics.k kVar2 = (androidx.compose.ui.semantics.k) vVar;
        kVar2.d(androidx.compose.ui.semantics.j.w, new androidx.compose.ui.semantics.a(null, aVar2));
        final o oVar4 = this.$state;
        final B b13 = this.$scope;
        kVar2.d(androidx.compose.ui.semantics.j.f12125y, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                boolean z10;
                o oVar5 = oVar4;
                B b14 = b13;
                if (oVar5.a()) {
                    D.A(b14, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(oVar5, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        }));
    }
}
