package p129jc;

import Gc.g;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.A0;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p107i.J;
import p119ic.i;
import p201pc.P;
import p201pc.Q;
import p201pc.u;
import ve.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f33580b;
    public final Member c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f33581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i[] f33582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33583f;

    /* JADX WARN: Code duplicated, block: B:143:0x02af  */
    /* JADX WARN: Code duplicated, block: B:182:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[LOOP:1: B:23:0x006c->B:25:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c7  */
    public B(f fVar, InterfaceC1962c descriptor, boolean z10) {
        Class clsZ;
        Method declaredMethod;
        boolean z11;
        int i3;
        J j;
        List listH;
        Method methodG;
        ArrayList arrayList;
        Iterator it;
        h.g(descriptor, "descriptor");
        this.f33579a = z10;
        boolean z12 = false;
        if (fVar instanceof s) {
            u uVarV = descriptor.V();
            uVarV = uVarV == null ? descriptor.R() : uVarV;
            AbstractC2037w type = uVarV != null ? uVarV.getType() : null;
            if (type != null && g.h(type)) {
                if (z10) {
                    List listN = descriptor.N();
                    h.f(listN, "getValueParameters(...)");
                    if (!listN.isEmpty()) {
                        Iterator it2 = listN.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((P) ((U) it2.next())).G1()) {
                                    ArrayList arrayListH = d.H(AbstractC2018c.b(type));
                                    h.d(arrayListH);
                                    arrayList = new ArrayList(kotlin.collections.u.h0(arrayListH));
                                    it = arrayListH.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((s) fVar).f33607g, null));
                                    }
                                    fVar = new t((Method) ((p) fVar).f33610a, arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    ArrayList arrayListH2 = d.H(AbstractC2018c.b(type));
                    h.d(arrayListH2);
                    arrayList = new ArrayList(kotlin.collections.u.h0(arrayListH2));
                    it = arrayListH2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((s) fVar).f33607g, null));
                    }
                    fVar = new t((Method) ((p) fVar).f33610a, arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f33580b = fVar;
        this.c = fVar.b();
        AbstractC2037w returnType = descriptor.getReturnType();
        h.d(returnType);
        boolean z13 = descriptor instanceof InterfaceC1977s;
        if (z13 && ((InterfaceC1977s) descriptor).isSuspend()) {
            A aI = g.i(returnType);
            AbstractC2037w abstractC2037wI = aI != null ? S.d(returnType).i(aI, Variance.INVARIANT) : null;
            if (abstractC2037wI == null || !p152lc.i.E(abstractC2037wI)) {
                clsZ = d.Z(returnType);
                if (clsZ != null) {
                    declaredMethod = clsZ.getDeclaredMethod("box-impl", d.G(clsZ, descriptor).getReturnType());
                } else {
                    declaredMethod = null;
                }
            } else {
                declaredMethod = null;
            }
        } else {
            clsZ = d.Z(returnType);
            if (clsZ != null) {
                try {
                    declaredMethod = clsZ.getDeclaredMethod("box-impl", d.G(clsZ, descriptor).getReturnType());
                } catch (NoSuchMethodException unused) {
                    throw new KotlinReflectionInternalError("No box method found in inline class: " + clsZ + " (calling " + descriptor + ')');
                }
            } else {
                declaredMethod = null;
            }
        }
        if (g.a(descriptor)) {
            j = new J(i.f31158d, new List[0], declaredMethod);
        } else {
            int i10 = -1;
            if (!(fVar instanceof s) && !(fVar instanceof t)) {
                if (descriptor instanceof InterfaceC1968i) {
                    if (!(fVar instanceof e)) {
                        i10 = 0;
                    }
                } else if (descriptor.R() == null || (fVar instanceof e)) {
                    i10 = 0;
                } else {
                    InterfaceC1969j interfaceC1969jG = descriptor.g();
                    h.f(interfaceC1969jG, "getContainingDeclaration(...)");
                    if (g.f(interfaceC1969jG)) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = fVar instanceof t ? -((t) fVar).f33608g.length : i10;
            Member memberB = fVar.b();
            ArrayList arrayList2 = new ArrayList();
            u uVarV2 = descriptor.V();
            AbstractC2037w type2 = uVarV2 != null ? uVarV2.getType() : null;
            if (type2 != null) {
                arrayList2.add(type2);
            } else if (descriptor instanceof InterfaceC1968i) {
                InterfaceC1964e interfaceC1964eK0 = ((InterfaceC1968i) descriptor).k0();
                h.f(interfaceC1964eK0, "getConstructedClass(...)");
                if (interfaceC1964eK0.e()) {
                    InterfaceC1969j interfaceC1969jG2 = interfaceC1964eK0.g();
                    h.e(interfaceC1969jG2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList2.add(((InterfaceC1964e) interfaceC1969jG2).l());
                }
            } else {
                InterfaceC1969j interfaceC1969jG3 = descriptor.g();
                h.f(interfaceC1969jG3, "getContainingDeclaration(...)");
                if (interfaceC1969jG3 instanceof InterfaceC1964e) {
                    InterfaceC1964e interfaceC1964e = (InterfaceC1964e) interfaceC1969jG3;
                    if (g.f(interfaceC1964e)) {
                        if (memberB == null) {
                            z11 = false;
                        } else {
                            Class<?> declaringClass = memberB.getDeclaringClass();
                            if (declaringClass == null ? false : !a.F(declaringClass).q()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        }
                        if (z11) {
                            A aL = interfaceC1964e.l();
                            h.f(aL, "getDefaultType(...)");
                            arrayList2.add(kotlin.reflect.full.a.J(aL));
                        } else {
                            arrayList2.add(interfaceC1964e.l());
                        }
                    }
                }
            }
            List listN2 = descriptor.N();
            h.f(listN2, "getValueParameters(...)");
            Iterator it3 = listN2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((Q) ((U) it3.next())).getType());
            }
            if (this.f33579a) {
                Iterator it4 = arrayList2.iterator();
                int size = 0;
                while (it4.hasNext()) {
                    ArrayList arrayListH3 = d.H(AbstractC2018c.b((AbstractC2037w) it4.next()));
                    size += arrayListH3 != null ? arrayListH3.size() : 1;
                }
                i3 = ((size + 31) / 32) + 1;
            } else {
                i3 = 0;
            }
            int i12 = i3 + ((z13 && ((InterfaceC1977s) descriptor).isSuspend()) ? 1 : 0);
            Iterator it5 = arrayList2.iterator();
            int size2 = 0;
            while (it5.hasNext()) {
                ArrayList arrayListH4 = d.H(AbstractC2018c.b((AbstractC2037w) it5.next()));
                size2 += arrayListH4 != null ? arrayListH4.size() : 1;
            }
            int i13 = size2 + i11 + i12;
            boolean z14 = this.f33579a;
            if (c.q(this) != i13) {
                throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + c.q(this) + " != " + i13 + "\nCalling: " + descriptor + "\nParameter types: " + this.f33580b.a() + ")\nDefault: " + z14);
            }
            i iVarD0 = p000a.a.D0(Math.max(i10, 0), arrayList2.size() + i10);
            List[] listArr = new List[i13];
            int i14 = 0;
            while (i14 < i13) {
                if (i14 <= iVarD0.f31154b && iVarD0.f31153a <= i14) {
                    A aB = AbstractC2018c.b((AbstractC2037w) arrayList2.get(i14 - i10));
                    listH = d.H(aB);
                    if (listH == null) {
                        Class clsZ2 = d.Z(aB);
                        if (clsZ2 == null || (methodG = d.G(clsZ2, descriptor)) == null) {
                            listH = null;
                        } else {
                            listH = kotlin.reflect.full.a.H(methodG);
                        }
                    }
                } else {
                    listH = null;
                }
                listArr[i14] = listH;
                i14++;
            }
            j = new J(iVarD0, listArr, declaredMethod);
        }
        this.f33581d = j;
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        f fVar2 = this.f33580b;
        int length = fVar2 instanceof t ? ((t) fVar2).f33608g.length : fVar2 instanceof s ? 1 : 0;
        if (length > 0) {
            listBuilderP.add(p000a.a.D0(0, length));
        }
        List[] listArr2 = (List[]) j.c;
        int length2 = listArr2.length;
        int i15 = 0;
        while (i15 < length2) {
            List list = listArr2[i15];
            int size3 = (list != null ? list.size() : 1) + length;
            listBuilderP.add(p000a.a.D0(length, size3));
            i15++;
            length = size3;
        }
        this.f33582e = (i[]) listBuilderP.build().toArray(new i[0]);
        Iterable iterable = (i) this.f33581d.f30880b;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it6 = iterable.iterator();
            while (((p119ic.h) it6).c) {
                List list2 = ((List[]) this.f33581d.c)[((C) it6).nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z12 = true;
                    break;
                }
            }
        }
        this.f33583f = z12;
    }

    @Override // p129jc.f
    public final List a() {
        return this.f33580b.a();
    }

    @Override // p129jc.f
    public final Member b() {
        return this.c;
    }

    public final i c(int i3) {
        i[] iVarArr = this.f33582e;
        if (i3 >= 0 && i3 < iVarArr.length) {
            return iVarArr[i3];
        }
        if (iVarArr.length == 0) {
            return new i(i3, i3, 1);
        }
        int length = ((i) p.F0(iVarArr)).f31154b + 1 + (i3 - iVarArr.length);
        return new i(length, length, 1);
    }

    @Override // p129jc.f
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objE;
        Object objE2;
        h.g(args, "args");
        J j = this.f33581d;
        i iVar = (i) j.f30880b;
        List[] listArr = (List[]) j.c;
        Method method = (Method) j.f30881d;
        boolean zIsEmpty = iVar.isEmpty();
        int i3 = iVar.f31154b;
        int i10 = iVar.f31153a;
        if (!zIsEmpty) {
            if (this.f33583f) {
                ListBuilder listBuilder = new ListBuilder(args.length);
                for (int i11 = 0; i11 < i10; i11++) {
                    listBuilder.add(args[i11]);
                }
                if (i10 <= i3) {
                    while (true) {
                        List<Method> list = listArr[i10];
                        Object obj = args[i10];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objE2 = method2.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    h.f(returnType, "getReturnType(...)");
                                    objE2 = A0.e(returnType);
                                }
                                listBuilder.add(objE2);
                            }
                        } else {
                            listBuilder.add(obj);
                        }
                        if (i10 == i3) {
                            break;
                        }
                        i10++;
                    }
                }
                int i12 = i3 + 1;
                int length = args.length - 1;
                if (i12 <= length) {
                    while (true) {
                        listBuilder.add(args[i12]);
                        if (i12 == length) {
                            break;
                        }
                        i12++;
                    }
                }
                args = listBuilder.build().toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i13 = 0; i13 < length2; i13++) {
                    if (i13 > i3 || i10 > i13) {
                        objE = args[i13];
                    } else {
                        List list2 = listArr[i13];
                        Method method3 = list2 != null ? (Method) s.T0(list2) : null;
                        objE = args[i13];
                        if (method3 != null) {
                            if (objE != null) {
                                objE = method3.invoke(objE, null);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                h.f(returnType2, "getReturnType(...)");
                                objE = A0.e(returnType2);
                            }
                        }
                    }
                    objArr[i13] = objE;
                }
                args = objArr;
            }
        }
        Object objCall = this.f33580b.call(args);
        return (objCall == CoroutineSingletons.COROUTINE_SUSPENDED || method == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // p129jc.f
    public final Type getReturnType() {
        return this.f33580b.getReturnType();
    }
}
