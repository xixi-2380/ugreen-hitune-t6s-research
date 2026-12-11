package kotlin.reflect.jvm.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.CallableReference;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k0 extends r implements kotlin.reflect.y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f34910m = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D f34911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f34913i;
    public final Object j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t0 f34914l;

    public k0(D d10, String str, String str2, kotlin.reflect.jvm.internal.impl.descriptors.J j, Object obj) {
        this.f34911g = d10;
        this.f34912h = str;
        this.f34913i = str2;
        this.j = obj;
        this.k = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new e0(this, 0));
        this.f34914l = com.ugreen.unisdk.h6magic.custom.ota.a.S(j, new e0(this, 1));
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final p129jc.f c() {
        return n().c();
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final D d() {
        return this.f34911g;
    }

    public final boolean equals(Object obj) {
        k0 k0VarC = A0.c(obj);
        return k0VarC != null && kotlin.jvm.internal.h.b(this.f34911g, k0VarC.f34911g) && kotlin.jvm.internal.h.b(this.f34912h, k0VarC.f34912h) && kotlin.jvm.internal.h.b(this.f34913i, k0VarC.f34913i) && kotlin.jvm.internal.h.b(this.j, k0VarC.j);
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final p129jc.f f() {
        n().getClass();
        return null;
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final String getName() {
        return this.f34912h;
    }

    public final int hashCode() {
        return this.f34913i.hashCode() + androidx.compose.foundation.text.o.d(this.f34911g.hashCode() * 31, 31, this.f34912h);
    }

    @Override // kotlin.reflect.y
    public final boolean isConst() {
        return g().isConst();
    }

    @Override // kotlin.reflect.y
    public final boolean isLateinit() {
        return g().E0();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final boolean isSuspend() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final boolean j() {
        return this.j != CallableReference.NO_RECEIVER;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
    public final Member k() {
        if (!g().H()) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVar = y0.f34972a;
        com.facebook.imagepipeline.nativecode.b bVarB = y0.b(g());
        if (bVarB instanceof C2041m) {
            C2041m c2041m = (C2041m) bVarB;
            Dc.f fVar = c2041m.f34920e;
            JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = c2041m.f34919d;
            if (jvmProtoBuf$JvmPropertySignature.hasDelegateMethod()) {
                JvmProtoBuf$JvmMethodSignature delegateMethod = jvmProtoBuf$JvmPropertySignature.getDelegateMethod();
                if (!delegateMethod.hasName() || !delegateMethod.hasDesc()) {
                    return null;
                }
                return this.f34911g.d(fVar.getString(delegateMethod.getName()), fVar.getString(delegateMethod.getDesc()));
            }
        }
        return (Field) this.k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object l(Member member, Object obj, Object obj2) throws IllegalPropertyDelegateAccessException {
        try {
            Object obj3 = f34910m;
            if ((obj == obj3 || obj2 == obj3) && g().V() == null) {
                throw new RuntimeException("'" + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objP = j() ? com.bumptech.glide.d.p(this.j, g()) : obj;
            if (objP == obj3) {
                objP = null;
            }
            if (!j()) {
                obj = obj2;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(kotlin.reflect.jvm.a.f(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objP);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objP == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    kotlin.jvm.internal.h.f(cls, "get(...)");
                    objP = A0.e(cls);
                }
                return method.invoke(null, objP);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                kotlin.jvm.internal.h.f(cls2, "get(...)");
                obj = A0.e(cls2);
            }
            return method2.invoke(null, objP, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalPropertyDelegateAccessException(e10);
        }
    }

    @Override // kotlin.reflect.jvm.internal.r
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final kotlin.reflect.jvm.internal.impl.descriptors.J g() {
        Object objInvoke = this.f34914l.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "invoke(...)");
        return (kotlin.reflect.jvm.internal.impl.descriptors.J) objInvoke;
    }

    public abstract h0 n();

    public final String toString() {
        kotlin.reflect.jvm.internal.impl.renderer.i iVar = x0.f34970a;
        return x0.c(g());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k0(D d10, String name, String signature, Object obj) {
        this(d10, name, signature, null, obj);
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k0(D d10, kotlin.reflect.jvm.internal.impl.descriptors.J descriptor) {
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        this(d10, strB, y0.b(descriptor).h(), descriptor, CallableReference.NO_RECEIVER);
    }
}
