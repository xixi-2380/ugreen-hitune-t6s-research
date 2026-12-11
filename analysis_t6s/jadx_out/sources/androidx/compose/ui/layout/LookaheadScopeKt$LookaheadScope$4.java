package androidx.compose.ui.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class LookaheadScopeKt$LookaheadScope$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ p051dc.o $content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LookaheadScopeKt$LookaheadScope$4(p051dc.o oVar, int i3) {
        super(2);
        this.$content = oVar;
        this.$$changed = i3;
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
        int i10;
        p051dc.o oVar = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1078066484);
        if ((iV & 14) == 0) {
            i10 = (c0691n.h(oVar) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i10 & 11) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(-492369756);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = new F();
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            Object obj = (F) objJ;
            p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$1
                @Override // p051dc.a
                public final androidx.compose.ui.node.B invoke() {
                    return new androidx.compose.ui.node.B(2);
                }
            };
            c0691n.U(-692256719);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.D(c0691n, new Function1() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((androidx.compose.ui.node.B) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.node.B b10) {
                    b10.c = true;
                }
            });
            C0663c.R(c0691n, obj, new Function2() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((androidx.compose.ui.node.B) obj2, (F) obj3);
                    return kotlin.m.f33901a;
                }

                public final void invoke(final androidx.compose.ui.node.B b10, F f10) {
                    new p051dc.a() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$2.1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final InterfaceC0759p invoke() {
                            androidx.compose.ui.node.B bP = b10.p();
                            kotlin.jvm.internal.h.d(bP);
                            androidx.compose.ui.node.r rVar = (androidx.compose.ui.node.r) bP.f11577z.c;
                            rVar.getClass();
                            return rVar;
                        }
                    };
                    f10.getClass();
                }
            });
            oVar.invoke(obj, c0691n, Integer.valueOf(((i10 << 3) & 112) | 8));
            c0691n.q(true);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new LookaheadScopeKt$LookaheadScope$4(oVar, iV);
        }
    }
}
