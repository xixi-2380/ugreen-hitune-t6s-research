package kotlin.reflect.jvm.internal;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.reflect.InterfaceC1943c;
import kotlin.reflect.KParameter$Kind;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r implements InterfaceC1943c, r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f34941a = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2043o(this, 0));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f34942b = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2043o(this, 1));
    public final t0 c = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2043o(this, 2));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f34943d = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2043o(this, 3));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f34944e = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2043o(this, 4));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f34945f = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new C2043o(this, 5));

    public static Object b(o0 o0Var) {
        Class clsC = ve.a.C(kotlin.reflect.jvm.a.e(o0Var));
        if (clsC.isArray()) {
            Object objNewInstance = Array.newInstance(clsC.getComponentType(), 0);
            kotlin.jvm.internal.h.f(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsC.getSimpleName() + ", because it is not an array type");
    }

    public abstract p129jc.f c();

    @Override // kotlin.reflect.InterfaceC1943c
    public final Object call(Object... args) throws IllegalCallableAccessException {
        kotlin.jvm.internal.h.g(args, "args");
        try {
            return c().call(args);
        } catch (IllegalAccessException e10) {
            throw new IllegalCallableAccessException(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.InterfaceC1943c
    public final Object callBy(Map args) throws IllegalCallableAccessException {
        boolean z10;
        Object objB;
        kotlin.jvm.internal.h.g(args, "args");
        boolean z11 = false;
        if (i()) {
            List<kotlin.reflect.p> parameters = getParameters();
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(parameters));
            for (kotlin.reflect.p pVar : parameters) {
                if (args.containsKey(pVar)) {
                    objB = args.get(pVar);
                    if (objB == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + pVar + ')');
                    }
                } else {
                    U u3 = (U) pVar;
                    if (u3.c()) {
                        objB = null;
                    } else {
                        if (!u3.d()) {
                            throw new IllegalArgumentException("No argument provided for a required parameter: " + u3);
                        }
                        objB = b(u3.b());
                    }
                }
                arrayList.add(objB);
            }
            p129jc.f fVarF = f();
            if (fVarF != null) {
                try {
                    return fVarF.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e10) {
                    throw new IllegalCallableAccessException(e10);
                }
            }
            throw new KotlinReflectionInternalError("This callable does not support a default call: " + g());
        }
        List<kotlin.reflect.p> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return c().call(isSuspend() ? new Continuation[]{null} : new Continuation[0]);
            } catch (IllegalAccessException e11) {
                throw new IllegalCallableAccessException(e11);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) ((Object[]) this.f34944e.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f34945f.getValue()).booleanValue();
        int i3 = 0;
        for (kotlin.reflect.p pVar2 : parameters2) {
            int iH = zBooleanValue ? h(pVar2) : 1;
            if (args.containsKey(pVar2)) {
                objArr[((U) pVar2).f33953b] = args.get(pVar2);
            } else {
                U u5 = (U) pVar2;
                if (u5.c()) {
                    if (zBooleanValue) {
                        int i10 = i3 + iH;
                        for (int i11 = i3; i11 < i10; i11++) {
                            int i12 = (i11 / 32) + size;
                            Object obj = objArr[i12];
                            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Int");
                            objArr[i12] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i11 % 32)));
                        }
                        z10 = true;
                    } else {
                        z10 = true;
                        int i13 = (i3 / 32) + size;
                        Object obj2 = objArr[i13];
                        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i13] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i3 % 32)));
                    }
                    z11 = z10;
                } else if (!u5.d()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + u5);
                }
            }
            if (((U) pVar2).c == KParameter$Kind.VALUE) {
                i3 += iH;
            }
        }
        if (!z11) {
            try {
                p129jc.f fVarC = c();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(...)");
                return fVarC.call(objArrCopyOf);
            } catch (IllegalAccessException e12) {
                throw new IllegalCallableAccessException(e12);
            }
        }
        p129jc.f fVarF2 = f();
        if (fVarF2 != null) {
            try {
                return fVarF2.call(objArr);
            } catch (IllegalAccessException e13) {
                throw new IllegalCallableAccessException(e13);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + g());
    }

    public abstract D d();

    public abstract p129jc.f f();

    public abstract InterfaceC1962c g();

    @Override // kotlin.reflect.InterfaceC1942b
    public final List getAnnotations() {
        Object objInvoke = this.f34941a.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final List getParameters() {
        Object objInvoke = this.f34942b.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final kotlin.reflect.z getReturnType() {
        Object objInvoke = this.c.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "invoke(...)");
        return (kotlin.reflect.z) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final List getTypeParameters() {
        Object objInvoke = this.f34943d.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final KVisibility getVisibility() {
        C1972m visibility = g().getVisibility();
        kotlin.jvm.internal.h.f(visibility, "getVisibility(...)");
        kotlin.reflect.jvm.internal.impl.name.c cVar = A0.f33920a;
        if (visibility.equals(AbstractC1973n.f34075e)) {
            return KVisibility.PUBLIC;
        }
        if (visibility.equals(AbstractC1973n.c)) {
            return KVisibility.PROTECTED;
        }
        if (visibility.equals(AbstractC1973n.f34074d)) {
            return KVisibility.INTERNAL;
        }
        if (visibility.equals(AbstractC1973n.f34072a) || visibility.equals(AbstractC1973n.f34073b)) {
            return KVisibility.PRIVATE;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final int h(kotlin.reflect.p pVar) {
        if (!((Boolean) this.f34945f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        U u3 = (U) pVar;
        if (!A0.h(u3.b())) {
            return 1;
        }
        ArrayList arrayListH = com.bumptech.glide.d.H(AbstractC2018c.b(u3.b().f34930a));
        kotlin.jvm.internal.h.d(arrayListH);
        return arrayListH.size();
    }

    public final boolean i() {
        return kotlin.jvm.internal.h.b(getName(), "<init>") && d().a().isAnnotation();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final boolean isAbstract() {
        return g().o() == Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final boolean isFinal() {
        return g().o() == Modality.FINAL;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final boolean isOpen() {
        return g().o() == Modality.OPEN;
    }

    public abstract boolean j();
}
