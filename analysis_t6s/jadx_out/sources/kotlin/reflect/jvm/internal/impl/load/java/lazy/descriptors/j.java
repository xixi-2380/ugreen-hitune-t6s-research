package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.C1980v;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p201pc.AbstractC2177j;
import p201pc.C2176i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends AbstractC2177j implements kotlin.reflect.jvm.internal.impl.load.java.descriptors.c {
    public static final Set w = kotlin.collections.p.U0(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U2.a f34220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j f34221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC1964e f34222i;
    public final U2.a j;
    public final Lazy k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ClassKind f34223l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Modality f34224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g0 f34225n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f34226o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h f34227p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o f34228q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final K f34229r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Lc.i f34230s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final E f34231t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p266vc.c f34232u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34233v;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(U2.a outerContext, InterfaceC1969j containingDeclaration, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jClass, InterfaceC1964e interfaceC1964e) throws IllegalAccessException, InvocationTargetException {
        ClassKind classKind;
        Modality modality;
        g0 g0Var;
        kotlin.jvm.internal.h.g(outerContext, "outerContext");
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(jClass, "jClass");
        p266vc.a aVar = (p266vc.a) outerContext.f5075b;
        super(aVar.f37968a, containingDeclaration, jClass.f(), aVar.j.c(jClass));
        this.f34220g = outerContext;
        this.f34221h = jClass;
        this.f34222i = interfaceC1964e;
        U2.a aVarH = com.bumptech.glide.e.h(outerContext, this, jClass, 4);
        this.j = aVarH;
        p266vc.a aVar2 = (p266vc.a) aVarH.f5075b;
        kotlin.reflect.jvm.internal.impl.storage.n storageManager = aVar2.f37968a;
        aVar2.f37973g.getClass();
        this.k = kotlin.d.b(new C1994g(this, 0));
        Class cls = jClass.f34110a;
        if (cls.isAnnotation()) {
            classKind = ClassKind.ANNOTATION_CLASS;
        } else if (cls.isInterface()) {
            classKind = ClassKind.INTERFACE;
        } else {
            classKind = cls.isEnum() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        }
        this.f34223l = classKind;
        if (cls.isAnnotation() || cls.isEnum()) {
            modality = Modality.FINAL;
        } else {
            C1980v c1980v = Modality.Companion;
            boolean zI = jClass.i();
            boolean z10 = jClass.i() || Modifier.isAbstract(cls.getModifiers()) || cls.isInterface();
            boolean zIsFinal = Modifier.isFinal(cls.getModifiers());
            c1980v.getClass();
            if (zI) {
                modality = Modality.SEALED;
            } else if (z10) {
                modality = Modality.ABSTRACT;
            } else {
                modality = !zIsFinal ? Modality.OPEN : Modality.FINAL;
            }
        }
        this.f34224m = modality;
        int modifiers = cls.getModifiers();
        if (Modifier.isPublic(modifiers)) {
            g0Var = d0.c;
        } else if (Modifier.isPrivate(modifiers)) {
            g0Var = a0.c;
        } else if (Modifier.isProtected(modifiers)) {
            g0Var = Modifier.isStatic(modifiers) ? p214qc.c.c : p214qc.b.c;
        } else {
            g0Var = p214qc.a.c;
        }
        this.f34225n = g0Var;
        Class<?> declaringClass = cls.getDeclaringClass();
        this.f34226o = ((declaringClass != null ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j(declaringClass) : null) == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
        this.f34227p = new h(this);
        o oVar = new o(aVarH, this, jClass, interfaceC1964e != null, null);
        this.f34228q = oVar;
        N n6 = K.f34058d;
        ((kotlin.reflect.jvm.internal.impl.types.checker.n) aVar2.f37985u).getClass();
        Gc.o oVar2 = new Gc.o(this, 7);
        n6.getClass();
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.f34229r = new K(this, storageManager, oVar2);
        this.f34230s = new Lc.i(oVar);
        this.f34231t = new E(aVarH, jClass, this);
        this.f34232u = com.facebook.imagepipeline.nativecode.b.Z(aVarH, jClass);
        C1994g c1994g = new C1994g(this, 1);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) storageManager;
        kVar.getClass();
        this.f34233v = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, c1994g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection E() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        kotlin.sequences.j jVarU0;
        if (this.f34224m != Modality.SEALED) {
            return EmptyList.INSTANCE;
        }
        Object obj = null;
        p273wc.a aVarR = G2.a.R(TypeUsage.COMMON, false, null, 7);
        Class clazz = this.f34221h.f34110a;
        kotlin.jvm.internal.h.g(clazz, "clazz");
        D1.e eVar = kotlin.reflect.full.a.f33917b;
        if (eVar == null) {
            try {
                eVar = new D1.e(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 25);
            } catch (NoSuchMethodException unused) {
                eVar = new D1.e(obj, obj, obj, obj, 25);
            }
            kotlin.reflect.full.a.f33917b = eVar;
        }
        Method method = (Method) eVar.c;
        if (method == null) {
            clsArr = null;
        } else {
            Object objInvoke = method.invoke(clazz, null);
            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr != null) {
            ArrayList arrayList = new ArrayList(clsArr.length);
            for (Class cls : clsArr) {
                arrayList.add(new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l(cls));
            }
            jVarU0 = kotlin.collections.s.u0(arrayList);
        } else {
            jVarU0 = kotlin.sequences.g.f34985a;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = jVarU0.iterator();
        while (it.hasNext()) {
            InterfaceC1966g interfaceC1966gA = ((p082g1.c) this.j.f5078f).l((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l) it.next(), aVarR).s().a();
            InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
            if (interfaceC1964e != null) {
                arrayList2.add(interfaceC1964e);
            }
        }
        return kotlin.collections.s.Y0(arrayList2, new i());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final C2176i K() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean Q0() {
        return false;
    }

    @Override // p201pc.AbstractC2169b, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Lc.n Z() {
        return this.f34230s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final S a0() {
        return null;
    }

    @Override // p201pc.AbstractC2169b, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Lc.n b0() {
        return (o) super.b0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final boolean e() {
        return this.f34226o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean g0() {
        return false;
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        return this.f34232u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final ClassKind getKind() {
        return this.f34223l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m c1972m = AbstractC1973n.f34072a;
        g0 g0Var = this.f34225n;
        if (kotlin.jvm.internal.h.b(g0Var, c1972m)) {
            Class<?> declaringClass = this.f34221h.f34110a.getDeclaringClass();
            if ((declaringClass != null ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j(declaringClass) : null) == null) {
                C1972m c1972m2 = kotlin.reflect.jvm.internal.impl.load.java.n.f34280a;
                kotlin.jvm.internal.h.d(c1972m2);
                return c1972m2;
            }
        }
        return Q3.l.g0(g0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean isInline() {
        return false;
    }

    @Override // p201pc.y
    public final Lc.n j(kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        K k = this.f34229r;
        kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(k.f34060a);
        return (o) ((Lc.n) ve.a.G(k.c, K.f34059e[0]));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean m0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final List n() {
        return (List) this.f34233v.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        return this.f34224m;
    }

    public final o p() {
        return (o) super.b0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean q() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Lc.n t0() {
        return this.f34231t;
    }

    public final String toString() {
        return "Lazy Java class " + kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final kotlin.reflect.jvm.internal.impl.types.K x() {
        return this.f34227p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection z() {
        return (List) this.f34228q.f34249q.invoke();
    }
}
