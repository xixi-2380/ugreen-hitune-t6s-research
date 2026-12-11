package C7;

import Ra.f;
import androidx.compose.foundation.text.o;
import com.squareup.moshi.B;
import com.squareup.moshi.C;
import com.squareup.moshi.C1379a;
import com.squareup.moshi.C1380b;
import com.squareup.moshi.C1381c;
import com.squareup.moshi.g;
import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.k;
import com.squareup.moshi.z;
import io.mimi.sdk.core.api.personalization.PersonalizationVisualizationDto;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.internal.n;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1947g;
import kotlin.reflect.jvm.internal.A;
import kotlin.reflect.jvm.internal.C2051x;
import kotlin.reflect.jvm.internal.F;
import kotlin.reflect.jvm.internal.U;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.r;
import kotlin.reflect.jvm.internal.t0;
import kotlin.reflect.l;
import kotlin.reflect.p;
import kotlin.reflect.v;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f684a;

    public /* synthetic */ d(int i3) {
        this.f684a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:257:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:259:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:263:0x04f5 A[LOOP:3: B:261:0x04ef->B:263:0x04f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x0536  */
    /* JADX WARN: Code duplicated, block: B:276:0x055c  */
    /* JADX WARN: Code duplicated, block: B:278:0x0572  */
    /* JADX WARN: Code duplicated, block: B:279:0x0577  */
    /* JADX WARN: Code duplicated, block: B:282:0x057e  */
    /* JADX WARN: Code duplicated, block: B:288:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:302:0x060b  */
    /* JADX WARN: Code duplicated, block: B:305:0x0624  */
    /* JADX WARN: Code duplicated, block: B:311:0x0635  */
    /* JADX WARN: Code duplicated, block: B:313:0x0641  */
    /* JADX WARN: Code duplicated, block: B:316:0x064f  */
    /* JADX WARN: Code duplicated, block: B:322:0x0660  */
    /* JADX WARN: Code duplicated, block: B:325:0x0669  */
    /* JADX WARN: Code duplicated, block: B:328:0x0688  */
    /* JADX WARN: Code duplicated, block: B:330:0x069e  */
    /* JADX WARN: Code duplicated, block: B:333:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:335:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:337:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:345:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:356:0x072b A[LOOP:9: B:354:0x0725->B:356:0x072b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:360:0x0761  */
    /* JADX WARN: Code duplicated, block: B:366:0x077e A[LOOP:11: B:364:0x0778->B:366:0x077e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:369:0x0793  */
    /* JADX WARN: Code duplicated, block: B:370:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:413:0x06c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x0630 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x065b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x0767 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x075b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, kotlin.Lazy] */
    @Override // com.squareup.moshi.j
    public final k a(Type type, Set set, z zVar) {
        Object next;
        InterfaceC1947g interfaceC1947g;
        int iM;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        ArrayList<v> arrayList;
        ArrayList arrayList2;
        Iterator it;
        Iterator it2;
        int i3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it3;
        Object[] array;
        a aVar;
        p pVar;
        Field fieldA;
        int modifiers;
        ArrayList arrayListG1;
        Iterator it4;
        Object next2;
        h hVar;
        String name;
        String str;
        Type typeG;
        Object[] array2;
        String str2;
        int i10;
        String strName;
        U u3;
        Iterator it5;
        Object next3;
        r rVar;
        InterfaceC1947g interfaceC1947g2;
        C c1380b;
        Class clsD;
        Type[] actualTypeArguments;
        Type type2 = type;
        int i11 = this.f684a;
        Class cls = Integer.TYPE;
        Class cls2 = Float.TYPE;
        Class cls3 = Double.TYPE;
        int i12 = 0;
        Object obj = null;
        switch (i11) {
            case 0:
                kotlin.jvm.internal.h.h(type2, "type");
                if (set.isEmpty()) {
                    Class rawType = C.d(type2);
                    kotlin.jvm.internal.h.c(rawType, "rawType");
                    if (!rawType.isInterface() && !rawType.isEnum() && rawType.isAnnotationPresent(Metadata.class) && !B7.e.e(rawType)) {
                        try {
                            B7.a aVarC = B7.e.c(zVar, type2, rawType);
                            if (aVarC != null) {
                                return aVarC;
                            }
                        } catch (RuntimeException e10) {
                            if (!(e10.getCause() instanceof ClassNotFoundException)) {
                                throw e10;
                            }
                        }
                        if (rawType.isLocalClass()) {
                            throw new IllegalArgumentException("Cannot serialize local class or object expression ".concat(rawType.getName()).toString());
                        }
                        InterfaceC1944d interfaceC1944dF = ve.a.F(rawType);
                        if (interfaceC1944dF.isAbstract()) {
                            throw new IllegalArgumentException("Cannot serialize abstract class ".concat(rawType.getName()).toString());
                        }
                        if (interfaceC1944dF.e()) {
                            throw new IllegalArgumentException("Cannot serialize inner class ".concat(rawType.getName()).toString());
                        }
                        if (interfaceC1944dF.s() != null) {
                            throw new IllegalArgumentException("Cannot serialize object declaration ".concat(rawType.getName()).toString());
                        }
                        if (interfaceC1944dF.t()) {
                            throw new IllegalArgumentException(("Cannot reflectively serialize sealed class " + rawType.getName() + ". Please register an adapter.").toString());
                        }
                        ?? r3 = ((A) interfaceC1944dF).c;
                        t0 t0Var = ((C2051x) r3.getValue()).f34963f;
                        y yVar = C2051x.f34960o[4];
                        Object objInvoke = t0Var.invoke();
                        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
                        Iterator it6 = ((Collection) objInvoke).iterator();
                        do {
                            if (it6.hasNext()) {
                                next = it6.next();
                                interfaceC1947g2 = (InterfaceC1947g) next;
                                kotlin.jvm.internal.h.e(interfaceC1947g2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
                            } else {
                                next = null;
                            }
                            interfaceC1947g = (InterfaceC1947g) next;
                            if (interfaceC1947g != null) {
                                List parameters = interfaceC1947g.getParameters();
                                iM = E.M(u.h0(parameters));
                                if (iM < 16) {
                                    iM = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iM);
                                for (Object obj2 : parameters) {
                                    linkedHashMap.put(((U) ((p) obj2)).getName(), obj2);
                                }
                                kotlin.reflect.jvm.a.h(interfaceC1947g);
                                linkedHashMap2 = new LinkedHashMap();
                                t0 t0Var2 = ((C2051x) r3.getValue()).f34968m;
                                y yVar2 = C2051x.f34960o[13];
                                Object objInvoke2 = t0Var2.invoke();
                                kotlin.jvm.internal.h.f(objInvoke2, "getValue(...)");
                                arrayList = new ArrayList();
                                for (Object obj3 : (Collection) objInvoke2) {
                                    rVar = (r) obj3;
                                    if (rVar.g().V() == null && (rVar instanceof v)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                for (v vVar : arrayList) {
                                    pVar = (p) linkedHashMap.get(vVar.getName());
                                    fieldA = kotlin.reflect.jvm.a.a(vVar);
                                    if (fieldA != null) {
                                        modifiers = fieldA.getModifiers();
                                    } else {
                                        modifiers = 0;
                                    }
                                    if (!Modifier.isTransient(modifiers)) {
                                        if (pVar != null && !((U) pVar).c()) {
                                            throw new IllegalArgumentException(("No default value for transient constructor " + pVar).toString());
                                        }
                                    } else {
                                        if (pVar == null && !((U) pVar).b().equals(vVar.getReturnType())) {
                                            StringBuilder sb2 = new StringBuilder("'");
                                            sb2.append(vVar.getName());
                                            sb2.append("' has a constructor parameter of type ");
                                            if (pVar == null) {
                                                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
                                                kotlin.jvm.internal.h.l(kotlinNullPointerException, kotlin.jvm.internal.h.class.getName());
                                                throw kotlinNullPointerException;
                                            }
                                            sb2.append(((U) pVar).b());
                                            sb2.append(" but a property of type ");
                                            sb2.append(vVar.getReturnType());
                                            sb2.append('.');
                                            throw new IllegalArgumentException(sb2.toString().toString());
                                        }
                                        if ((vVar instanceof l) || pVar != null) {
                                            kotlin.reflect.jvm.a.h(vVar);
                                            arrayListG1 = s.g1(vVar.getAnnotations());
                                            it4 = vVar.getAnnotations().iterator();
                                            do {
                                                if (it4.hasNext()) {
                                                    next2 = it4.next();
                                                } else {
                                                    next2 = obj;
                                                }
                                                hVar = (h) next2;
                                                if (pVar != null) {
                                                    u3 = (U) pVar;
                                                    kotlin.collections.y.l0(u3.getAnnotations(), arrayListG1);
                                                    if (hVar == null) {
                                                        it5 = u3.getAnnotations().iterator();
                                                        do {
                                                            if (it5.hasNext()) {
                                                                next3 = it5.next();
                                                            } else {
                                                                next3 = obj;
                                                            }
                                                            hVar = (h) next3;
                                                        } while (!(((Annotation) next3) instanceof h));
                                                        hVar = (h) next3;
                                                    }
                                                }
                                                if (hVar != null || (name = hVar.name()) == null) {
                                                    name = vVar.getName();
                                                }
                                                str = name;
                                                typeG = B7.e.g(type2, rawType, kotlin.reflect.jvm.a.c(vVar.getReturnType()), new LinkedHashSet());
                                                array2 = arrayListG1.toArray(new Annotation[0]);
                                                if (array2 != null) {
                                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                                }
                                                k kVarB = zVar.b(typeG, B7.e.f((Annotation[]) array2), vVar.getName());
                                                String name2 = vVar.getName();
                                                if (hVar != null || (strName = hVar.name()) == null) {
                                                    str2 = str;
                                                } else {
                                                    str2 = strName;
                                                }
                                                if (pVar != null) {
                                                    i10 = ((U) pVar).f33953b;
                                                } else {
                                                    i10 = -1;
                                                }
                                                linkedHashMap2.put(name2, new a(str, str2, kVarB, vVar, pVar, i10));
                                            } while (!(((Annotation) next2) instanceof h));
                                            hVar = (h) next2;
                                            if (pVar != null) {
                                                u3 = (U) pVar;
                                                kotlin.collections.y.l0(u3.getAnnotations(), arrayListG1);
                                                if (hVar == null) {
                                                    it5 = u3.getAnnotations().iterator();
                                                    do {
                                                        if (it5.hasNext()) {
                                                            next3 = it5.next();
                                                        } else {
                                                            next3 = obj;
                                                        }
                                                        hVar = (h) next3;
                                                    } while (!(((Annotation) next3) instanceof h));
                                                    hVar = (h) next3;
                                                }
                                            }
                                            if (hVar != null) {
                                                name = vVar.getName();
                                            } else {
                                                name = vVar.getName();
                                            }
                                            str = name;
                                            typeG = B7.e.g(type2, rawType, kotlin.reflect.jvm.a.c(vVar.getReturnType()), new LinkedHashSet());
                                            array2 = arrayListG1.toArray(new Annotation[0]);
                                            if (array2 != null) {
                                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                            }
                                            k kVarB2 = zVar.b(typeG, B7.e.f((Annotation[]) array2), vVar.getName());
                                            String name3 = vVar.getName();
                                            if (hVar != null) {
                                                str2 = str;
                                            } else {
                                                str2 = str;
                                            }
                                            if (pVar != null) {
                                                i10 = ((U) pVar).f33953b;
                                            } else {
                                                i10 = -1;
                                            }
                                            linkedHashMap2.put(name3, new a(str, str2, kVarB2, vVar, pVar, i10));
                                        }
                                    }
                                    obj = null;
                                }
                                arrayList2 = new ArrayList();
                                it = interfaceC1947g.getParameters().iterator();
                                while (it.hasNext()) {
                                    U u5 = (U) ((p) it.next());
                                    aVar = (a) n.c(linkedHashMap2).remove(u5.getName());
                                    if (aVar != null && !u5.c()) {
                                        throw new IllegalArgumentException(("No property for required constructor " + u5).toString());
                                    }
                                    arrayList2.add(aVar);
                                }
                                int size = arrayList2.size();
                                it2 = linkedHashMap2.entrySet().iterator();
                                i3 = size;
                                while (it2.hasNext()) {
                                    a aVar2 = (a) ((Map.Entry) it2.next()).getValue();
                                    String name4 = aVar2.f674a;
                                    String str3 = aVar2.f675b;
                                    k kVar = aVar2.c;
                                    v vVar2 = aVar2.f676d;
                                    p pVar2 = aVar2.f677e;
                                    kotlin.jvm.internal.h.h(name4, "name");
                                    arrayList2.add(new a(name4, str3, kVar, vVar2, pVar2, i3));
                                    i3++;
                                }
                                arrayList3 = new ArrayList();
                                for (Object obj4 : arrayList2) {
                                    if (obj4 != null) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                arrayList4 = new ArrayList(u.h0(arrayList3));
                                it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(((a) it3.next()).f674a);
                                }
                                array = arrayList4.toArray(new String[0]);
                                if (array != null) {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                                String[] strArr = (String[]) array;
                                return new c(interfaceC1947g, arrayList2, arrayList3, com.airbnb.lottie.parser.moshi.a.b((String[]) Arrays.copyOf(strArr, strArr.length))).d();
                            }
                        } while (!((InterfaceC1968i) ((F) interfaceC1947g2).g()).j0());
                        interfaceC1947g = (InterfaceC1947g) next;
                        if (interfaceC1947g != null) {
                            List parameters2 = interfaceC1947g.getParameters();
                            iM = E.M(u.h0(parameters2));
                            if (iM < 16) {
                                iM = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iM);
                            while (r4.hasNext()) {
                                linkedHashMap.put(((U) ((p) obj2)).getName(), obj2);
                            }
                            kotlin.reflect.jvm.a.h(interfaceC1947g);
                            linkedHashMap2 = new LinkedHashMap();
                            t0 t0Var3 = ((C2051x) r3.getValue()).f34968m;
                            y yVar3 = C2051x.f34960o[13];
                            Object objInvoke3 = t0Var3.invoke();
                            kotlin.jvm.internal.h.f(objInvoke3, "getValue(...)");
                            arrayList = new ArrayList();
                            while (r0.hasNext()) {
                                rVar = (r) obj3;
                                if (rVar.g().V() == null) {
                                    arrayList.add(obj3);
                                }
                            }
                            while (r0.hasNext()) {
                                pVar = (p) linkedHashMap.get(vVar.getName());
                                fieldA = kotlin.reflect.jvm.a.a(vVar);
                                if (fieldA != null) {
                                    modifiers = fieldA.getModifiers();
                                } else {
                                    modifiers = 0;
                                }
                                if (!Modifier.isTransient(modifiers)) {
                                    if (pVar == null) {
                                    }
                                    if (vVar instanceof l) {
                                        kotlin.reflect.jvm.a.h(vVar);
                                        arrayListG1 = s.g1(vVar.getAnnotations());
                                        it4 = vVar.getAnnotations().iterator();
                                        do {
                                            if (it4.hasNext()) {
                                                next2 = it4.next();
                                            } else {
                                                next2 = obj;
                                            }
                                            hVar = (h) next2;
                                            if (pVar != null) {
                                                u3 = (U) pVar;
                                                kotlin.collections.y.l0(u3.getAnnotations(), arrayListG1);
                                                if (hVar == null) {
                                                    it5 = u3.getAnnotations().iterator();
                                                    do {
                                                        if (it5.hasNext()) {
                                                            next3 = it5.next();
                                                        } else {
                                                            next3 = obj;
                                                        }
                                                        hVar = (h) next3;
                                                    } while (!(((Annotation) next3) instanceof h));
                                                    hVar = (h) next3;
                                                }
                                            }
                                            if (hVar != null) {
                                                name = vVar.getName();
                                            } else {
                                                name = vVar.getName();
                                            }
                                            str = name;
                                            typeG = B7.e.g(type2, rawType, kotlin.reflect.jvm.a.c(vVar.getReturnType()), new LinkedHashSet());
                                            array2 = arrayListG1.toArray(new Annotation[0]);
                                            if (array2 != null) {
                                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                            }
                                            k kVarB3 = zVar.b(typeG, B7.e.f((Annotation[]) array2), vVar.getName());
                                            String name5 = vVar.getName();
                                            if (hVar != null) {
                                                str2 = str;
                                            } else {
                                                str2 = str;
                                            }
                                            if (pVar != null) {
                                                i10 = ((U) pVar).f33953b;
                                            } else {
                                                i10 = -1;
                                            }
                                            linkedHashMap2.put(name5, new a(str, str2, kVarB3, vVar, pVar, i10));
                                        } while (!(((Annotation) next2) instanceof h));
                                        hVar = (h) next2;
                                        if (pVar != null) {
                                            u3 = (U) pVar;
                                            kotlin.collections.y.l0(u3.getAnnotations(), arrayListG1);
                                            if (hVar == null) {
                                                it5 = u3.getAnnotations().iterator();
                                                do {
                                                    if (it5.hasNext()) {
                                                        next3 = it5.next();
                                                    } else {
                                                        next3 = obj;
                                                    }
                                                    hVar = (h) next3;
                                                } while (!(((Annotation) next3) instanceof h));
                                                hVar = (h) next3;
                                            }
                                        }
                                        if (hVar != null) {
                                            name = vVar.getName();
                                        } else {
                                            name = vVar.getName();
                                        }
                                        str = name;
                                        typeG = B7.e.g(type2, rawType, kotlin.reflect.jvm.a.c(vVar.getReturnType()), new LinkedHashSet());
                                        array2 = arrayListG1.toArray(new Annotation[0]);
                                        if (array2 != null) {
                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                        }
                                        k kVarB4 = zVar.b(typeG, B7.e.f((Annotation[]) array2), vVar.getName());
                                        String name6 = vVar.getName();
                                        if (hVar != null) {
                                            str2 = str;
                                        } else {
                                            str2 = str;
                                        }
                                        if (pVar != null) {
                                            i10 = ((U) pVar).f33953b;
                                        } else {
                                            i10 = -1;
                                        }
                                        linkedHashMap2.put(name6, new a(str, str2, kVarB4, vVar, pVar, i10));
                                    } else {
                                        kotlin.reflect.jvm.a.h(vVar);
                                        arrayListG1 = s.g1(vVar.getAnnotations());
                                        it4 = vVar.getAnnotations().iterator();
                                        do {
                                            if (it4.hasNext()) {
                                                next2 = it4.next();
                                            } else {
                                                next2 = obj;
                                            }
                                            hVar = (h) next2;
                                            if (pVar != null) {
                                                u3 = (U) pVar;
                                                kotlin.collections.y.l0(u3.getAnnotations(), arrayListG1);
                                                if (hVar == null) {
                                                    it5 = u3.getAnnotations().iterator();
                                                    do {
                                                        if (it5.hasNext()) {
                                                            next3 = it5.next();
                                                        } else {
                                                            next3 = obj;
                                                        }
                                                        hVar = (h) next3;
                                                    } while (!(((Annotation) next3) instanceof h));
                                                    hVar = (h) next3;
                                                }
                                            }
                                            if (hVar != null) {
                                                name = vVar.getName();
                                            } else {
                                                name = vVar.getName();
                                            }
                                            str = name;
                                            typeG = B7.e.g(type2, rawType, kotlin.reflect.jvm.a.c(vVar.getReturnType()), new LinkedHashSet());
                                            array2 = arrayListG1.toArray(new Annotation[0]);
                                            if (array2 != null) {
                                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                            }
                                            k kVarB5 = zVar.b(typeG, B7.e.f((Annotation[]) array2), vVar.getName());
                                            String name7 = vVar.getName();
                                            if (hVar != null) {
                                                str2 = str;
                                            } else {
                                                str2 = str;
                                            }
                                            if (pVar != null) {
                                                i10 = ((U) pVar).f33953b;
                                            } else {
                                                i10 = -1;
                                            }
                                            linkedHashMap2.put(name7, new a(str, str2, kVarB5, vVar, pVar, i10));
                                        } while (!(((Annotation) next2) instanceof h));
                                        hVar = (h) next2;
                                        if (pVar != null) {
                                            u3 = (U) pVar;
                                            kotlin.collections.y.l0(u3.getAnnotations(), arrayListG1);
                                            if (hVar == null) {
                                                it5 = u3.getAnnotations().iterator();
                                                do {
                                                    if (it5.hasNext()) {
                                                        next3 = it5.next();
                                                    } else {
                                                        next3 = obj;
                                                    }
                                                    hVar = (h) next3;
                                                } while (!(((Annotation) next3) instanceof h));
                                                hVar = (h) next3;
                                            }
                                        }
                                        if (hVar != null) {
                                            name = vVar.getName();
                                        } else {
                                            name = vVar.getName();
                                        }
                                        str = name;
                                        typeG = B7.e.g(type2, rawType, kotlin.reflect.jvm.a.c(vVar.getReturnType()), new LinkedHashSet());
                                        array2 = arrayListG1.toArray(new Annotation[0]);
                                        if (array2 != null) {
                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                        }
                                        k kVarB6 = zVar.b(typeG, B7.e.f((Annotation[]) array2), vVar.getName());
                                        String name8 = vVar.getName();
                                        if (hVar != null) {
                                            str2 = str;
                                        } else {
                                            str2 = str;
                                        }
                                        if (pVar != null) {
                                            i10 = ((U) pVar).f33953b;
                                        } else {
                                            i10 = -1;
                                        }
                                        linkedHashMap2.put(name8, new a(str, str2, kVarB6, vVar, pVar, i10));
                                    }
                                } else if (pVar != null) {
                                    continue;
                                }
                                obj = null;
                            }
                            arrayList2 = new ArrayList();
                            it = interfaceC1947g.getParameters().iterator();
                            while (it.hasNext()) {
                                U u9 = (U) ((p) it.next());
                                aVar = (a) n.c(linkedHashMap2).remove(u9.getName());
                                if (aVar != null) {
                                }
                                arrayList2.add(aVar);
                            }
                            int size2 = arrayList2.size();
                            it2 = linkedHashMap2.entrySet().iterator();
                            i3 = size2;
                            while (it2.hasNext()) {
                                a aVar3 = (a) ((Map.Entry) it2.next()).getValue();
                                String name9 = aVar3.f674a;
                                String str4 = aVar3.f675b;
                                k kVar2 = aVar3.c;
                                v vVar3 = aVar3.f676d;
                                p pVar3 = aVar3.f677e;
                                kotlin.jvm.internal.h.h(name9, "name");
                                arrayList2.add(new a(name9, str4, kVar2, vVar3, pVar3, i3));
                                i3++;
                            }
                            arrayList3 = new ArrayList();
                            while (r3.hasNext()) {
                                if (obj4 != null) {
                                    arrayList3.add(obj4);
                                }
                            }
                            arrayList4 = new ArrayList(u.h0(arrayList3));
                            it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(((a) it3.next()).f674a);
                            }
                            array = arrayList4.toArray(new String[0]);
                            if (array != null) {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            String[] strArr2 = (String[]) array;
                            return new c(interfaceC1947g, arrayList2, arrayList3, com.airbnb.lottie.parser.moshi.a.b((String[]) Arrays.copyOf(strArr2, strArr2.length))).d();
                        }
                    }
                }
                return null;
            case 1:
                kotlin.jvm.internal.h.g(type2, "type");
                Class clsD2 = C.d(type2);
                if (!clsD2.isEnum()) {
                    return null;
                }
                new A7.a(clsD2, false);
                return new A7.a(clsD2, true).d();
            case 2:
                kotlin.jvm.internal.h.g(type2, "type");
                if (type2 == PersonalizationVisualization.class) {
                    return new Ra.c(zVar.a(PersonalizationVisualizationDto.class), 0);
                }
                return null;
            case 3:
                kotlin.jvm.internal.h.g(type2, "type");
                if (type2 == cls3 || type2 == Double.class) {
                    return f.f4590a;
                }
                if (type2 == cls2 || type2 == Float.class) {
                    return f.f4591b;
                }
                return null;
            case 4:
                Type genericComponentType = type2 instanceof GenericArrayType ? ((GenericArrayType) type2).getGenericComponentType() : type2 instanceof Class ? ((Class) type2).getComponentType() : null;
                if (genericComponentType != null && set.isEmpty()) {
                    return new C1379a(C.d(genericComponentType), zVar.b(genericComponentType, B7.e.f345a, null)).d();
                }
                return null;
            case 5:
                if (!(type2 instanceof Class) && !(type2 instanceof ParameterizedType)) {
                    return null;
                }
                Class clsD3 = C.d(type2);
                if (clsD3.isInterface() || clsD3.isEnum() || !set.isEmpty()) {
                    return null;
                }
                if (B7.e.e(clsD3)) {
                    String strK = o.k(clsD3, "Platform ");
                    if (type2 instanceof ParameterizedType) {
                        strK = strK + " in " + type2;
                    }
                    throw new IllegalArgumentException(o.m(strK, " requires explicit JsonAdapter to be registered"));
                }
                if (clsD3.isAnonymousClass()) {
                    throw new IllegalArgumentException("Cannot serialize anonymous class ".concat(clsD3.getName()));
                }
                if (clsD3.isLocalClass()) {
                    throw new IllegalArgumentException("Cannot serialize local class ".concat(clsD3.getName()));
                }
                if (clsD3.getEnclosingClass() != null && !Modifier.isStatic(clsD3.getModifiers())) {
                    throw new IllegalArgumentException("Cannot serialize non-static nested class ".concat(clsD3.getName()));
                }
                if (Modifier.isAbstract(clsD3.getModifiers())) {
                    throw new IllegalArgumentException("Cannot serialize abstract class ".concat(clsD3.getName()));
                }
                Class<? extends Annotation> cls4 = B7.e.c;
                if (cls4 != null && clsD3.isAnnotationPresent(cls4)) {
                    throw new IllegalArgumentException("Cannot serialize Kotlin type " + clsD3.getName() + ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapter from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
                }
                try {
                    try {
                        try {
                            try {
                                Constructor declaredConstructor = clsD3.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                c1380b = new C1380b(declaredConstructor, clsD3);
                            } catch (NoSuchMethodException unused) {
                                Class<?> cls5 = Class.forName("sun.misc.Unsafe");
                                Field declaredField = cls5.getDeclaredField("theUnsafe");
                                declaredField.setAccessible(true);
                                c1380b = new C1381c(cls5.getMethod("allocateInstance", Class.class), declaredField.get(null), clsD3);
                            }
                        } catch (Exception unused2) {
                            throw new IllegalArgumentException("cannot construct instances of ".concat(clsD3.getName()));
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused3) {
                        Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                        declaredMethod.setAccessible(true);
                        int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                        Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, cls);
                        declaredMethod2.setAccessible(true);
                        c1380b = new com.squareup.moshi.d(declaredMethod2, clsD3, iIntValue);
                    } catch (IllegalAccessException unused4) {
                        throw new AssertionError();
                    }
                    break;
                } catch (IllegalAccessException unused5) {
                    throw new AssertionError();
                } catch (NoSuchMethodException unused6) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    c1380b = new C1380b(declaredMethod3, clsD3);
                    break;
                } catch (InvocationTargetException e11) {
                    B7.e.h(e11);
                    throw null;
                }
                TreeMap treeMap = new TreeMap();
                while (type2 != Object.class) {
                    Class clsD4 = C.d(type2);
                    boolean zE = B7.e.e(clsD4);
                    Field[] declaredFields = clsD4.getDeclaredFields();
                    int length = declaredFields.length;
                    for (int i13 = i12; i13 < length; i13++) {
                        Field field = declaredFields[i13];
                        int modifiers2 = field.getModifiers();
                        if (!Modifier.isStatic(modifiers2) && !Modifier.isTransient(modifiers2) && (Modifier.isPublic(modifiers2) || Modifier.isProtected(modifiers2) || !zE)) {
                            Type typeG2 = B7.e.g(type2, clsD4, field.getGenericType(), new LinkedHashSet());
                            Set setF = B7.e.f(field.getAnnotations());
                            String name10 = field.getName();
                            k kVarB7 = zVar.b(typeG2, setF, name10);
                            field.setAccessible(true);
                            h hVar2 = (h) field.getAnnotation(h.class);
                            if (hVar2 != null) {
                                name10 = hVar2.name();
                            }
                            com.squareup.moshi.e eVar = (com.squareup.moshi.e) treeMap.put(name10, new com.squareup.moshi.e(name10, field, kVarB7));
                            if (eVar != null) {
                                throw new IllegalArgumentException("Conflicting fields:\n    " + eVar.f25985b + "\n    " + field);
                            }
                        }
                    }
                    Class clsD5 = C.d(type2);
                    type2 = B7.e.g(type2, clsD5, clsD5.getGenericSuperclass(), new LinkedHashSet());
                    i12 = 0;
                }
                return new com.squareup.moshi.f(c1380b, treeMap).d();
            case 6:
                Class clsD6 = C.d(type2);
                if (!set.isEmpty()) {
                    return null;
                }
                if (clsD6 == List.class || clsD6 == Collection.class) {
                    return new g(zVar.b(C.a(type2), B7.e.f345a, null), 0).d();
                }
                if (clsD6 == Set.class) {
                    return new g(zVar.b(C.a(type2), B7.e.f345a, null), 1).d();
                }
                return null;
            case 7:
                if (!set.isEmpty() || (clsD = C.d(type2)) != Map.class) {
                    return null;
                }
                if (type2 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (!Map.class.isAssignableFrom(clsD)) {
                        throw new IllegalArgumentException();
                    }
                    Type typeG3 = B7.e.g(type2, clsD, B7.e.d(type2, clsD, Map.class), new LinkedHashSet());
                    actualTypeArguments = typeG3 instanceof ParameterizedType ? ((ParameterizedType) typeG3).getActualTypeArguments() : new Type[]{Object.class, Object.class};
                }
                return new C1379a(zVar, actualTypeArguments[0], actualTypeArguments[1]).d();
            default:
                if (!set.isEmpty()) {
                    return null;
                }
                Class cls6 = Boolean.TYPE;
                A7.e eVar2 = C.f25967b;
                if (type2 == cls6) {
                    return eVar2;
                }
                Class cls7 = Byte.TYPE;
                A7.e eVar3 = C.c;
                if (type2 == cls7) {
                    return eVar3;
                }
                Class cls8 = Character.TYPE;
                A7.e eVar4 = C.f25968d;
                if (type2 == cls8) {
                    return eVar4;
                }
                A7.e eVar5 = C.f25969e;
                if (type2 == cls3) {
                    return eVar5;
                }
                A7.e eVar6 = C.f25970f;
                if (type2 == cls2) {
                    return eVar6;
                }
                A7.e eVar7 = C.f25971g;
                if (type2 == cls) {
                    return eVar7;
                }
                Class cls9 = Long.TYPE;
                A7.e eVar8 = C.f25972h;
                if (type2 == cls9) {
                    return eVar8;
                }
                Class cls10 = Short.TYPE;
                A7.e eVar9 = C.f25973i;
                if (type2 == cls10) {
                    return eVar9;
                }
                if (type2 == Boolean.class) {
                    return eVar2.d();
                }
                if (type2 == Byte.class) {
                    return eVar3.d();
                }
                if (type2 == Character.class) {
                    return eVar4.d();
                }
                if (type2 == Double.class) {
                    return eVar5.d();
                }
                if (type2 == Float.class) {
                    return eVar6.d();
                }
                if (type2 == Integer.class) {
                    return eVar7.d();
                }
                if (type2 == Long.class) {
                    return eVar8.d();
                }
                if (type2 == Short.class) {
                    return eVar9.d();
                }
                if (type2 == String.class) {
                    return C.j.d();
                }
                if (type2 == Object.class) {
                    return new B(zVar).d();
                }
                Class clsD7 = C.d(type2);
                B7.a aVarC2 = B7.e.c(zVar, type2, clsD7);
                if (aVarC2 != null) {
                    return aVarC2;
                }
                if (clsD7.isEnum()) {
                    return new c(clsD7).d();
                }
                return null;
        }
    }
}
