package io.mimi.sdk.profile.onboarding;

import io.mimi.sdk.core.MimiCoreException;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f31826b;

    public o(InterfaceC2084j interfaceC2084j, p pVar) {
        this.f31825a = interfaceC2084j;
        this.f31826b = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
        UserForcedLogOutViewModel$special$$inlined$map$1$2$1 userForcedLogOutViewModel$special$$inlined$map$1$2$1;
        if (continuation instanceof UserForcedLogOutViewModel$special$$inlined$map$1$2$1) {
            userForcedLogOutViewModel$special$$inlined$map$1$2$1 = (UserForcedLogOutViewModel$special$$inlined$map$1$2$1) continuation;
            int i3 = userForcedLogOutViewModel$special$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userForcedLogOutViewModel$special$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userForcedLogOutViewModel$special$$inlined$map$1$2$1 = new UserForcedLogOutViewModel$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            userForcedLogOutViewModel$special$$inlined$map$1$2$1 = new UserForcedLogOutViewModel$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = userForcedLogOutViewModel$special$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userForcedLogOutViewModel$special$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            Oa.a aVar = (Oa.a) obj;
            Oa.e eVar = aVar.f3917b;
            q qVar = null;
            Oa.c cVar = eVar instanceof Oa.c ? (Oa.c) eVar : null;
            if (!((cVar != null ? cVar.f3919a : null) instanceof MimiCoreException.ForciblyLoggedOut)) {
                aVar = null;
            }
            if (aVar != null) {
                Oa.e eVar2 = aVar.f3917b;
                Oa.c cVar2 = eVar2 instanceof Oa.c ? (Oa.c) eVar2 : null;
                Exception exc = cVar2 != null ? cVar2.f3919a : null;
                MimiCoreException.ForciblyLoggedOut forciblyLoggedOut = exc instanceof MimiCoreException.ForciblyLoggedOut ? (MimiCoreException.ForciblyLoggedOut) exc : null;
                if (forciblyLoggedOut != null) {
                    p176nb.l lVar = this.f31826b.c;
                    lVar.getClass();
                    ((io.mimi.sdk.core.internal.analytics.d) lVar.f36159a).a(new p176nb.n(io.mimi.sdk.core.internal.analytics.l.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.N(new Pair("user_was_anonymous", Boolean.valueOf(forciblyLoggedOut.getAnonymous())))), forciblyLoggedOut)), null);
                }
                Oa.c cVar3 = eVar2 instanceof Oa.c ? (Oa.c) eVar2 : null;
                Exception exc2 = cVar3 != null ? cVar3.f3919a : null;
                MimiCoreException.ForciblyLoggedOut forciblyLoggedOut2 = exc2 instanceof MimiCoreException.ForciblyLoggedOut ? (MimiCoreException.ForciblyLoggedOut) exc2 : null;
                qVar = new q(forciblyLoggedOut2 != null ? forciblyLoggedOut2.getAnonymous() : true);
            }
            userForcedLogOutViewModel$special$$inlined$map$1$2$1.label = 1;
            if (this.f31825a.emit(qVar, userForcedLogOutViewModel$special$$inlined$map$1$2$1) == coroutineSingletons) {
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
