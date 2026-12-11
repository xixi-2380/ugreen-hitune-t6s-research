package p152lc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedArrayType;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedType;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.U;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f35764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f35765b;
    public static final HashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f35766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedHashSet f35767e;

    static {
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList.add(unsignedType.getTypeName());
        }
        f35764a = s.j1(arrayList);
        UnsignedArrayType[] unsignedArrayTypeArrValues = UnsignedArrayType.values();
        ArrayList arrayList2 = new ArrayList(unsignedArrayTypeArrValues.length);
        for (UnsignedArrayType unsignedArrayType : unsignedArrayTypeArrValues) {
            arrayList2.add(unsignedArrayType.getTypeName());
        }
        f35765b = s.j1(arrayList2);
        c = new HashMap();
        f35766d = new HashMap();
        E.L(new Pair(UnsignedArrayType.UBYTEARRAY, h.e("ubyteArrayOf")), new Pair(UnsignedArrayType.USHORTARRAY, h.e("ushortArrayOf")), new Pair(UnsignedArrayType.UINTARRAY, h.e("uintArrayOf")), new Pair(UnsignedArrayType.ULONGARRAY, h.e("ulongArrayOf")));
        UnsignedType[] unsignedTypeArrValues2 = UnsignedType.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType unsignedType2 : unsignedTypeArrValues2) {
            linkedHashSet.add(unsignedType2.getArrayClassId().f());
        }
        f35767e = linkedHashSet;
        for (UnsignedType unsignedType3 : UnsignedType.values()) {
            c.put(unsignedType3.getArrayClassId(), unsignedType3.getClassId());
            f35766d.put(unsignedType3.getClassId(), unsignedType3.getArrayClassId());
        }
    }

    public static final boolean a(AbstractC2037w abstractC2037w) {
        InterfaceC1966g interfaceC1966gA;
        if (U.l(abstractC2037w) || (interfaceC1966gA = abstractC2037w.s().a()) == null) {
            return false;
        }
        InterfaceC1969j interfaceC1969jG = interfaceC1966gA.g();
        return (interfaceC1969jG instanceof C) && kotlin.jvm.internal.h.b(((B) ((C) interfaceC1969jG)).f37178f, o.f35757l) && f35764a.contains(interfaceC1966gA.getName());
    }
}
