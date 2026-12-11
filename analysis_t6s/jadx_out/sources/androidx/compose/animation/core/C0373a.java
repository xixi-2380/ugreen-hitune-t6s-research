package androidx.compose.animation.core;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.animation.core.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0373a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f8201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8202b;
    public final C0380h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f8203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f8204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f8207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final O f8208i;
    public final AbstractC0385m j;
    public final AbstractC0385m k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractC0385m f8209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AbstractC0385m f8210m;

    public C0373a(Object obj, Z z10, Object obj2) {
        this.f8201a = z10;
        this.f8202b = obj2;
        C0380h c0380h = new C0380h(z10, obj, null, 60);
        this.c = c0380h;
        Boolean bool = Boolean.FALSE;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f8203d = C0663c.J(bool, t3);
        this.f8204e = C0663c.J(obj, t3);
        this.f8207h = new K();
        this.f8208i = new O(obj2, 3);
        AbstractC0385m abstractC0385m = c0380h.c;
        boolean z11 = abstractC0385m instanceof C0381i;
        AbstractC0385m abstractC0385m2 = z11 ? AbstractC0374b.f8216e : abstractC0385m instanceof C0382j ? AbstractC0374b.f8217f : abstractC0385m instanceof C0383k ? AbstractC0374b.f8218g : AbstractC0374b.f8219h;
        this.j = abstractC0385m2;
        AbstractC0385m abstractC0385m3 = z11 ? AbstractC0374b.f8213a : abstractC0385m instanceof C0382j ? AbstractC0374b.f8214b : abstractC0385m instanceof C0383k ? AbstractC0374b.c : AbstractC0374b.f8215d;
        this.k = abstractC0385m3;
        this.f8209l = abstractC0385m2;
        this.f8210m = abstractC0385m3;
    }

    public static final void a(C0373a c0373a) {
        C0380h c0380h = c0373a.c;
        c0380h.c.d();
        c0380h.f8247d = Long.MIN_VALUE;
        c0373a.f8203d.setValue(Boolean.FALSE);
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
    public static Object b(C0373a c0373a, Object obj, InterfaceC0379g interfaceC0379g, Float f10, Function1 function1, Continuation continuation, int i3) {
        if ((i3 & 2) != 0) {
            interfaceC0379g = c0373a.f8208i;
        }
        InterfaceC0379g interfaceC0379g2 = interfaceC0379g;
        Object objInvoke = f10;
        if ((i3 & 4) != 0) {
            objInvoke = ((a0) c0373a.f8201a).f8212b.invoke(c0373a.c.c);
        }
        if ((i3 & 8) != 0) {
            function1 = null;
        }
        Object objD = c0373a.d();
        Z z10 = c0373a.f8201a;
        return K.b(c0373a.f8207h, new Animatable$runAnimation$2(c0373a, objInvoke, new P(interfaceC0379g2, z10, objD, obj, (AbstractC0385m) ((a0) z10).f8211a.invoke(objInvoke)), c0373a.c.f8247d, function1, null), continuation);
    }

    public final Object c(Object obj) {
        if (kotlin.jvm.internal.h.b(this.f8209l, this.j) && kotlin.jvm.internal.h.b(this.f8210m, this.k)) {
            return obj;
        }
        a0 a0Var = (a0) this.f8201a;
        AbstractC0385m abstractC0385m = (AbstractC0385m) a0Var.f8211a.invoke(obj);
        int iB = abstractC0385m.b();
        boolean z10 = false;
        for (int i3 = 0; i3 < iB; i3++) {
            if (abstractC0385m.a(i3) < this.f8209l.a(i3) || abstractC0385m.a(i3) > this.f8210m.a(i3)) {
                abstractC0385m.e(p000a.a.o(abstractC0385m.a(i3), this.f8209l.a(i3), this.f8210m.a(i3)), i3);
                z10 = true;
            }
        }
        return z10 ? a0Var.f8212b.invoke(abstractC0385m) : obj;
    }

    public final Object d() {
        return this.c.f8246b.getValue();
    }

    public final Object e(Object obj, Continuation continuation) {
        Object objB = K.b(this.f8207h, new Animatable$snapTo$2(this, obj, null), continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : kotlin.m.f33901a;
    }

    public /* synthetic */ C0373a(Object obj, Z z10, Object obj2, int i3) {
        this(obj, z10, (i3 & 4) != 0 ? null : obj2);
    }
}
