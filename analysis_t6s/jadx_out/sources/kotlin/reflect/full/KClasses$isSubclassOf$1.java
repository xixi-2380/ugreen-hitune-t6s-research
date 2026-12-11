package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1945e;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.jvm.internal.o0;
import kotlin.reflect.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class KClasses$isSubclassOf$1 extends PropertyReference1 {
    public static final KClasses$isSubclassOf$1 INSTANCE = new KClasses$isSubclassOf$1();

    @Override // kotlin.jvm.internal.PropertyReference1, kotlin.reflect.v
    public Object get(Object obj) {
        InterfaceC1944d interfaceC1944d = (InterfaceC1944d) obj;
        h.g(interfaceC1944d, "<this>");
        List listR = interfaceC1944d.r();
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            InterfaceC1945e interfaceC1945eC = ((o0) ((z) it.next())).c();
            InterfaceC1944d interfaceC1944d2 = interfaceC1945eC instanceof InterfaceC1944d ? (InterfaceC1944d) interfaceC1945eC : null;
            if (interfaceC1944d2 != null) {
                arrayList.add(interfaceC1944d2);
            }
        }
        return arrayList;
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC1943c
    public String getName() {
        return "superclasses";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC1946f getOwner() {
        return k.f33897a.c(a.class, "kotlin-reflection");
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getSignature() {
        return "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;";
    }
}
