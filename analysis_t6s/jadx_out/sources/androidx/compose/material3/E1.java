package androidx.compose.material3;

import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E1 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f9853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G1 f9854b;

    public E1(InterfaceC2084j interfaceC2084j, G1 g3) {
        this.f9853a = interfaceC2084j;
        this.f9854b = g3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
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
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        MappedInteractionSource$special$$inlined$map$1$2$1 mappedInteractionSource$special$$inlined$map$1$2$1;
        androidx.compose.foundation.interaction.q qVar;
        androidx.compose.foundation.interaction.o oVar;
        Object qVar2;
        G1 g3 = this.f9854b;
        LinkedHashMap linkedHashMap = g3.f9872b;
        if (continuation instanceof MappedInteractionSource$special$$inlined$map$1$2$1) {
            mappedInteractionSource$special$$inlined$map$1$2$1 = (MappedInteractionSource$special$$inlined$map$1$2$1) continuation;
            int i3 = mappedInteractionSource$special$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mappedInteractionSource$special$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mappedInteractionSource$special$$inlined$map$1$2$1 = new MappedInteractionSource$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            mappedInteractionSource$special$$inlined$map$1$2$1 = new MappedInteractionSource$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = mappedInteractionSource$special$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mappedInteractionSource$special$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) obj;
            if (kVar instanceof androidx.compose.foundation.interaction.p) {
                androidx.compose.foundation.interaction.p pVar = new androidx.compose.foundation.interaction.p(F.c.f(((androidx.compose.foundation.interaction.p) kVar).f8575a, g3.f9871a));
                linkedHashMap.put(kVar, pVar);
                qVar2 = pVar;
            } else if (kVar instanceof androidx.compose.foundation.interaction.o) {
                oVar = (androidx.compose.foundation.interaction.o) kVar;
                androidx.compose.foundation.interaction.p pVar2 = (androidx.compose.foundation.interaction.p) linkedHashMap.remove(oVar.f8574a);
                if (pVar2 != null) {
                    qVar2 = oVar;
                    qVar2 = new androidx.compose.foundation.interaction.o(pVar2);
                }
            } else if (kVar instanceof androidx.compose.foundation.interaction.q) {
                qVar = (androidx.compose.foundation.interaction.q) kVar;
                androidx.compose.foundation.interaction.p pVar3 = (androidx.compose.foundation.interaction.p) linkedHashMap.remove(qVar.f8576a);
                if (pVar3 != null) {
                    qVar2 = kVar;
                    qVar2 = qVar;
                    qVar2 = new androidx.compose.foundation.interaction.q(pVar3);
                }
            }
            qVar2 = kVar;
            qVar2 = qVar;
            qVar2 = kVar;
            qVar2 = oVar;
            mappedInteractionSource$special$$inlined$map$1$2$1.label = 1;
            if (this.f9853a.emit(qVar2, mappedInteractionSource$special$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return kotlin.m.f33901a;
    }
}
