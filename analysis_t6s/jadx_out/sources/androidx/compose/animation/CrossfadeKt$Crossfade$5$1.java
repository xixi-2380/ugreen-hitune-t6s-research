package androidx.compose.animation;

import androidx.appcompat.widget.d1;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.animation.core.T;
import androidx.compose.animation.core.V;
import androidx.compose.animation.core.W;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.b0;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lkotlin/m;", "invoke", "(Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CrossfadeKt$Crossfade$5$1 extends Lambda implements Function2 {
    final /* synthetic */ InterfaceC0394w $animationSpec;
    final /* synthetic */ p051dc.o $content;
    final /* synthetic */ Object $stateForContent;
    final /* synthetic */ W $this_Crossfade;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$5$1(W w, InterfaceC0394w interfaceC0394w, Object obj, p051dc.o oVar) {
        super(2);
        this.$this_Crossfade = w;
        this.$animationSpec = interfaceC0394w;
        this.$stateForContent = obj;
        this.$content = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$1(Q0 q3) {
        return ((Number) q3.getValue()).floatValue();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        if ((i3 & 11) == 2) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        W w = this.$this_Crossfade;
        final InterfaceC0394w interfaceC0394w = this.$animationSpec;
        p051dc.o oVar = new p051dc.o() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$alpha$2
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((T) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final InterfaceC0394w invoke(T t3, InterfaceC0683j interfaceC0683j2, int i10) {
                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                c0691n2.U(438406499);
                InterfaceC0394w interfaceC0394w2 = interfaceC0394w;
                c0691n2.q(false);
                return interfaceC0394w2;
            }
        };
        Object obj = this.$stateForContent;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.U(-1338768149);
        a0 a0Var = b0.f8220a;
        c0691n2.U(-142660079);
        Object objB = w.b();
        c0691n2.U(-438678252);
        boolean zB = kotlin.jvm.internal.h.b(objB, obj);
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        float f11 = zB ? 1.0f : 0.0f;
        c0691n2.q(false);
        Float fValueOf = Float.valueOf(f11);
        Object value = w.c.getValue();
        c0691n2.U(-438678252);
        if (kotlin.jvm.internal.h.b(value, obj)) {
            f10 = 1.0f;
        }
        c0691n2.q(false);
        final V vQ = AbstractC0374b.q(w, fValueOf, Float.valueOf(f10), (InterfaceC0394w) oVar.invoke(w.c(), c0691n2, 0), a0Var, c0691n2);
        c0691n2.q(false);
        c0691n2.q(false);
        c0691n2.U(-928915735);
        boolean zF = c0691n2.f(vQ);
        Object objJ = c0691n2.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new Function1() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((androidx.compose.ui.graphics.D) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.graphics.D d10) {
                    ((androidx.compose.ui.graphics.T) d10).a(CrossfadeKt$Crossfade$5$1.invoke$lambda$1(vQ));
                }
            };
            c0691n2.d0(objJ);
        }
        c0691n2.q(false);
        androidx.compose.ui.p pVarL = androidx.compose.ui.graphics.C.l(androidx.compose.ui.m.f11532a, (Function1) objJ);
        p051dc.o oVar2 = this.$content;
        Object obj2 = this.$stateForContent;
        c0691n2.U(733328855);
        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n2);
        c0691n2.U(-1323940314);
        int i10 = c0691n2.f10798P;
        InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
        InterfaceC0776h.f11724n1.getClass();
        p051dc.a aVar = C0775g.f11719b;
        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarL);
        c0691n2.X();
        if (c0691n2.f10797O) {
            c0691n2.l(aVar);
        } else {
            c0691n2.g0();
        }
        C0663c.R(c0691n2, hC, C0775g.f11722f);
        C0663c.R(c0691n2, interfaceC0688l0M, C0775g.f11721e);
        Function2 function2 = C0775g.f11723g;
        if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i10))) {
            d1.v(i10, c0691n2, i10, function2);
        }
        d1.y(c0691n2, aVarL, c0691n2, 0, 2058660585);
        oVar2.invoke(obj2, c0691n2, 0);
        d1.A(c0691n2, false, true, false, false);
    }
}
