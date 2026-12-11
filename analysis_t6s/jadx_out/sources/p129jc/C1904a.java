package p129jc;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller$CallMode;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller$Origin;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d;
import p000a.a;
import p000a.b;

/* JADX INFO: renamed from: jc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1904a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f33584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f33585b;
    public final AnnotationConstructorCaller$CallMode c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f33587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f33588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f33589g;

    public C1904a(Class jClass, ArrayList arrayList, AnnotationConstructorCaller$CallMode callMode, AnnotationConstructorCaller$Origin origin, List methods) {
        h.g(jClass, "jClass");
        h.g(callMode, "callMode");
        h.g(origin, "origin");
        h.g(methods, "methods");
        this.f33584a = jClass;
        this.f33585b = arrayList;
        this.c = callMode;
        this.f33586d = methods;
        ArrayList arrayList2 = new ArrayList(u.h0(methods));
        Iterator it = methods.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.f33587e = arrayList2;
        List list = this.f33586d;
        ArrayList arrayList3 = new ArrayList(u.h0(list));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            h.d(returnType);
            List list2 = d.f34101a;
            Class<?> cls = (Class) d.c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList3.add(returnType);
        }
        this.f33588f = arrayList3;
        List list3 = this.f33586d;
        ArrayList arrayList4 = new ArrayList(u.h0(list3));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.f33589g = arrayList4;
        if (this.c == AnnotationConstructorCaller$CallMode.POSITIONAL_CALL && origin == AnnotationConstructorCaller$Origin.JAVA && !s.N0(TmpConstant.PROPERTY_VALUE, this.f33585b).isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // p129jc.f
    public final List a() {
        return this.f33587e;
    }

    @Override // p129jc.f
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    @Override // p129jc.f
    public final Object call(Object[] args) {
        String strV;
        h.g(args, "args");
        b.q(this, args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i3 = 0;
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.f33585b;
            if (i3 >= length) {
                return a.y(this.f33584a, E.S(s.l1(arrayList2, arrayList)), this.f33586d);
            }
            Object array = args[i3];
            int i11 = i10 + 1;
            ArrayList arrayList3 = this.f33588f;
            if (array == null && this.c == AnnotationConstructorCaller$CallMode.CALL_BY_NAME) {
                array = this.f33589g.get(i10);
            } else {
                Class cls = (Class) arrayList3.get(i10);
                if (array instanceof Class) {
                    array = null;
                } else {
                    if (array instanceof InterfaceC1944d) {
                        array = ve.a.C((InterfaceC1944d) array);
                    } else if (array instanceof Object[]) {
                        Object[] objArr = (Object[]) array;
                        if (objArr instanceof Class[]) {
                            array = null;
                        } else if (objArr instanceof InterfaceC1944d[]) {
                            InterfaceC1944d[] interfaceC1944dArr = (InterfaceC1944d[]) array;
                            ArrayList arrayList4 = new ArrayList(interfaceC1944dArr.length);
                            for (InterfaceC1944d interfaceC1944d : interfaceC1944dArr) {
                                arrayList4.add(ve.a.C(interfaceC1944d));
                            }
                            array = arrayList4.toArray(new Class[0]);
                        } else {
                            array = objArr;
                        }
                    }
                    if (!cls.isInstance(array)) {
                        array = null;
                    }
                }
            }
            if (array == null) {
                String str = (String) arrayList2.get(i10);
                Class cls2 = (Class) arrayList3.get(i10);
                InterfaceC1944d interfaceC1944dB = h.b(cls2, Class.class) ? k.f33897a.b(InterfaceC1944d.class) : (cls2.isArray() && h.b(cls2.getComponentType(), Class.class)) ? k.f33897a.b(InterfaceC1944d[].class) : ve.a.F(cls2);
                if (h.b(interfaceC1944dB.v(), k.f33897a.b(Object[].class).v())) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(interfaceC1944dB.v());
                    sb2.append('<');
                    Class<?> componentType = ve.a.C(interfaceC1944dB).getComponentType();
                    h.f(componentType, "getComponentType(...)");
                    sb2.append(ve.a.F(componentType).v());
                    sb2.append('>');
                    strV = sb2.toString();
                } else {
                    strV = interfaceC1944dB.v();
                }
                throw new IllegalArgumentException("Argument #" + i10 + ' ' + str + " is not of the required type " + strV);
            }
            arrayList.add(array);
            i3++;
            i10 = i11;
        }
    }

    @Override // p129jc.f
    public final Type getReturnType() {
        return this.f33584a;
    }

    public /* synthetic */ C1904a(Class cls, ArrayList arrayList, AnnotationConstructorCaller$CallMode annotationConstructorCaller$CallMode, AnnotationConstructorCaller$Origin annotationConstructorCaller$Origin) {
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        this(cls, arrayList, annotationConstructorCaller$CallMode, annotationConstructorCaller$Origin, arrayList2);
    }
}
