package kotlin.reflect.jvm.internal;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f33982b;

    public /* synthetic */ e0(k0 k0Var, int i3) {
        this.f33981a = i3;
        this.f33982b = k0Var;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x017a  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c5  */
    @Override // p051dc.a
    public final Object invoke() {
        p201pc.r rVarC0;
        boolean zM;
        Class<?> enclosingClass;
        int i3 = this.f33981a;
        int i10 = 2;
        k0 k0Var = this.f33982b;
        boolean z10 = true;
        switch (i3) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.b bVar = y0.f34972a;
                kotlin.reflect.jvm.internal.impl.descriptors.J jG = k0Var.g();
                D d10 = k0Var.f34911g;
                com.facebook.imagepipeline.nativecode.b bVarB = y0.b(jG);
                if (bVarB instanceof C2041m) {
                    C2041m c2041m = (C2041m) bVarB;
                    ProtoBuf$Property protoBuf$Property = c2041m.c;
                    kotlin.reflect.jvm.internal.impl.descriptors.J j = c2041m.f34918b;
                    C2002h c2002h = Fc.j.f2085a;
                    Fc.d dVarB = Fc.j.b(protoBuf$Property, c2041m.f34920e, c2041m.f34921f, true);
                    if (dVarB != null) {
                        if (j.getKind() != CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
                            InterfaceC1969j interfaceC1969jG = j.g();
                            if (interfaceC1969jG == null) {
                                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "companionObject", "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil", "isClassCompanionObjectWithBackingFieldsInOuter"));
                            }
                            if (Gc.e.l(interfaceC1969jG)) {
                                InterfaceC1969j interfaceC1969jG2 = interfaceC1969jG.g();
                                if (Gc.e.n(interfaceC1969jG2, ClassKind.CLASS) || Gc.e.n(interfaceC1969jG2, ClassKind.ENUM_CLASS)) {
                                    LinkedHashSet linkedHashSet = p152lc.d.f35681a;
                                    if (p000a.b.L((InterfaceC1964e) interfaceC1969jG)) {
                                        if (Gc.e.l(j.g())) {
                                            rVarC0 = j.C0();
                                            if (rVarC0 == null && rVarC0.getAnnotations().m(kotlin.reflect.jvm.internal.impl.load.java.u.f34297a)) {
                                                zM = true;
                                            } else {
                                                zM = j.getAnnotations().m(kotlin.reflect.jvm.internal.impl.load.java.u.f34297a);
                                            }
                                            if (!zM) {
                                                z10 = false;
                                            }
                                        } else {
                                            z10 = false;
                                        }
                                    }
                                } else if (Gc.e.l(j.g())) {
                                    z10 = false;
                                } else {
                                    rVarC0 = j.C0();
                                    if (rVarC0 == null) {
                                        zM = j.getAnnotations().m(kotlin.reflect.jvm.internal.impl.load.java.u.f34297a);
                                    } else {
                                        zM = j.getAnnotations().m(kotlin.reflect.jvm.internal.impl.load.java.u.f34297a);
                                    }
                                    if (!zM) {
                                        z10 = false;
                                    }
                                }
                            } else if (Gc.e.l(j.g())) {
                                z10 = false;
                            } else {
                                rVarC0 = j.C0();
                                if (rVarC0 == null) {
                                    zM = j.getAnnotations().m(kotlin.reflect.jvm.internal.impl.load.java.u.f34297a);
                                } else {
                                    zM = j.getAnnotations().m(kotlin.reflect.jvm.internal.impl.load.java.u.f34297a);
                                }
                                if (!zM) {
                                    z10 = false;
                                }
                            }
                        } else {
                            z10 = false;
                        }
                        if (z10 || Fc.j.d(protoBuf$Property)) {
                            enclosingClass = d10.a().getEnclosingClass();
                        } else {
                            InterfaceC1969j interfaceC1969jG3 = j.g();
                            enclosingClass = interfaceC1969jG3 instanceof InterfaceC1964e ? A0.k((InterfaceC1964e) interfaceC1969jG3) : d10.a();
                        }
                        if (enclosingClass != null) {
                            try {
                                return enclosingClass.getDeclaredField(dVarB.f2074d);
                            } catch (NoSuchFieldException unused) {
                            }
                        }
                    }
                } else {
                    if (bVarB instanceof C2039k) {
                        return ((C2039k) bVarB).f34909b;
                    }
                    if (!(bVarB instanceof C2040l) && !(bVarB instanceof C2042n)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return null;
            default:
                D d11 = k0Var.f34911g;
                String name = k0Var.f34912h;
                String signature = k0Var.f34913i;
                d11.getClass();
                kotlin.jvm.internal.h.g(name, "name");
                kotlin.jvm.internal.h.g(signature, "signature");
                kotlin.text.m mVarMatchEntire = D.f33925a.matchEntire(signature);
                if (mVarMatchEntire != null) {
                    String str = (String) ((kotlin.collections.G) ((kotlin.text.n) mVarMatchEntire).a()).get(1);
                    kotlin.reflect.jvm.internal.impl.descriptors.J jH = d11.h(Integer.parseInt(str));
                    if (jH != null) {
                        return jH;
                    }
                    StringBuilder sbS = D0.c.s("Local property #", str, " not found in ");
                    sbS.append(d11.a());
                    throw new KotlinReflectionInternalError(sbS.toString());
                }
                Collection collectionK = d11.k(kotlin.reflect.jvm.internal.impl.name.h.e(name));
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionK) {
                    if (kotlin.jvm.internal.h.b(y0.b((kotlin.reflect.jvm.internal.impl.descriptors.J) obj).h(), signature)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sbO = androidx.media3.common.d.o("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                    sbO.append(d11);
                    throw new KotlinReflectionInternalError(sbO.toString());
                }
                if (arrayList.size() == 1) {
                    return (kotlin.reflect.jvm.internal.impl.descriptors.J) kotlin.collections.s.T0(arrayList);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList) {
                    C1972m visibility = ((kotlin.reflect.jvm.internal.impl.descriptors.J) obj2).getVisibility();
                    Object arrayList2 = linkedHashMap.get(visibility);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(visibility, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                TreeMap treeMap = new TreeMap(new C1955e(i10));
                treeMap.putAll(linkedHashMap);
                Collection collectionValues = treeMap.values();
                kotlin.jvm.internal.h.f(collectionValues, "<get-values>(...)");
                List list = (List) kotlin.collections.s.J0(collectionValues);
                if (list.size() == 1) {
                    return (kotlin.reflect.jvm.internal.impl.descriptors.J) kotlin.collections.s.C0(list);
                }
                String strI0 = kotlin.collections.s.I0(d11.k(kotlin.reflect.jvm.internal.impl.name.h.e(name)), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, C1951b.f33968f, 30);
                StringBuilder sbO2 = androidx.media3.common.d.o("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                sbO2.append(d11);
                sbO2.append(':');
                sbO2.append(strI0.length() == 0 ? " no members found" : ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE.concat(strI0));
                throw new KotlinReflectionInternalError(sbO2.toString());
        }
    }
}
