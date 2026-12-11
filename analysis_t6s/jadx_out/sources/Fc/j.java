package Fc;

import androidx.appcompat.widget.d1;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2002h f2085a;

    static {
        C2002h c2002h = new C2002h();
        c2002h.a(Ec.e.f1412a);
        c2002h.a(Ec.e.f1413b);
        c2002h.a(Ec.e.c);
        c2002h.a(Ec.e.f1414d);
        c2002h.a(Ec.e.f1415e);
        c2002h.a(Ec.e.f1416f);
        c2002h.a(Ec.e.f1417g);
        c2002h.a(Ec.e.f1418h);
        c2002h.a(Ec.e.f1419i);
        c2002h.a(Ec.e.j);
        c2002h.a(Ec.e.k);
        c2002h.a(Ec.e.f1420l);
        c2002h.a(Ec.e.f1421m);
        c2002h.a(Ec.e.f1422n);
        f2085a = c2002h;
    }

    public static e a(ProtoBuf$Constructor protoBuf$Constructor, Dc.f nameResolver, G1.d typeTable) {
        String strI0;
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(typeTable, "typeTable");
        p constructorSignature = Ec.e.f1412a;
        kotlin.jvm.internal.h.f(constructorSignature, "constructorSignature");
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature = (JvmProtoBuf$JvmMethodSignature) Dc.i.a(protoBuf$Constructor, constructorSignature);
        String string = (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasName()) ? "<init>" : nameResolver.getString(jvmProtoBuf$JvmMethodSignature.getName());
        if (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasDesc()) {
            List<ProtoBuf$ValueParameter> valueParameterList = protoBuf$Constructor.getValueParameterList();
            kotlin.jvm.internal.h.f(valueParameterList, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(u.h0(valueParameterList));
            for (ProtoBuf$ValueParameter protoBuf$ValueParameter : valueParameterList) {
                kotlin.jvm.internal.h.d(protoBuf$ValueParameter);
                String strE = e(Dc.j.e(protoBuf$ValueParameter, typeTable), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strI0 = s.I0(arrayList, "", "(", ")V", null, 56);
        } else {
            strI0 = nameResolver.getString(jvmProtoBuf$JvmMethodSignature.getDesc());
        }
        return new e(string, strI0);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v2 java.lang.String, still in use, count: 2, list:
          (r3v2 java.lang.String) from 0x005b: IF  (r3v2 java.lang.String) == (null java.lang.String)  -> B:23:0x005d A[HIDDEN] (LINE:92)
          (r3v2 java.lang.String) from 0x005e: PHI (r3 I:??) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:22:0x005b, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static Fc.d b(kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property r3, Dc.f r4, G1.d r5, boolean r6) {
        /*
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.h.g(r3, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.h.g(r4, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.h.g(r5, r0)
            kotlin.reflect.jvm.internal.impl.protobuf.p r0 = Ec.e.f1414d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.h.f(r0, r1)
            java.lang.Object r0 = Dc.i.a(r3, r0)
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature r0 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L5d
        L20:
            boolean r2 = r0.hasField()
            if (r2 == 0) goto L2b
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature r0 = r0.getField()
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 != 0) goto L31
            if (r6 == 0) goto L31
            goto L5d
        L31:
            if (r0 == 0) goto L3e
            boolean r6 = r0.hasName()
            if (r6 == 0) goto L3e
            int r6 = r0.getName()
            goto L42
        L3e:
            int r6 = r3.getName()
        L42:
            if (r0 == 0) goto L53
            boolean r2 = r0.hasDesc()
            if (r2 == 0) goto L53
            int r3 = r0.getDesc()
            java.lang.String r3 = r4.getString(r3)
            goto L5e
        L53:
            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type r3 = Dc.j.d(r3, r5)
            java.lang.String r3 = e(r3, r4)
            if (r3 != 0) goto L5e
        L5d:
            return r1
        L5e:
            Fc.d r5 = new Fc.d
            java.lang.String r4 = r4.getString(r6)
            r5.<init>(r4, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Fc.j.b(kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property, Dc.f, G1.d, boolean):Fc.d");
    }

    public static e c(ProtoBuf$Function protoBuf$Function, Dc.f nameResolver, G1.d typeTable) {
        String strP;
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(typeTable, "typeTable");
        p methodSignature = Ec.e.f1413b;
        kotlin.jvm.internal.h.f(methodSignature, "methodSignature");
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature = (JvmProtoBuf$JvmMethodSignature) Dc.i.a(protoBuf$Function, methodSignature);
        int name = (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasName()) ? protoBuf$Function.getName() : jvmProtoBuf$JvmMethodSignature.getName();
        if (jvmProtoBuf$JvmMethodSignature == null || !jvmProtoBuf$JvmMethodSignature.hasDesc()) {
            List listC0 = t.c0(Dc.j.b(protoBuf$Function, typeTable));
            List<ProtoBuf$ValueParameter> valueParameterList = protoBuf$Function.getValueParameterList();
            kotlin.jvm.internal.h.f(valueParameterList, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(u.h0(valueParameterList));
            for (ProtoBuf$ValueParameter protoBuf$ValueParameter : valueParameterList) {
                kotlin.jvm.internal.h.d(protoBuf$ValueParameter);
                arrayList.add(Dc.j.e(protoBuf$ValueParameter, typeTable));
            }
            ArrayList arrayListP0 = s.P0(arrayList, listC0);
            ArrayList arrayList2 = new ArrayList(u.h0(arrayListP0));
            Iterator it = arrayListP0.iterator();
            while (it.hasNext()) {
                String strE = e((ProtoBuf$Type) it.next(), nameResolver);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(Dc.j.c(protoBuf$Function, typeTable), nameResolver);
            if (strE2 == null) {
                return null;
            }
            strP = d1.p(s.I0(arrayList2, "", "(", ")", null, 56), strE2, new StringBuilder());
        } else {
            strP = nameResolver.getString(jvmProtoBuf$JvmMethodSignature.getDesc());
        }
        return new e(nameResolver.getString(name), strP);
    }

    public static final boolean d(ProtoBuf$Property proto) {
        kotlin.jvm.internal.h.g(proto, "proto");
        Dc.b bVar = c.f2073a;
        Object extension = proto.getExtension(Ec.e.f1415e);
        kotlin.jvm.internal.h.f(extension, "getExtension(...)");
        return bVar.g(((Number) extension).intValue()).booleanValue();
    }

    public static String e(ProtoBuf$Type protoBuf$Type, Dc.f fVar) {
        if (protoBuf$Type.hasClassName()) {
            return b.b(fVar.b(protoBuf$Type.getClassName()));
        }
        return null;
    }

    public static final Pair f(String[] strArr, String[] strings) {
        kotlin.jvm.internal.h.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(strArr));
        return new Pair(g(byteArrayInputStream, strings), ProtoBuf$Class.parseFrom(byteArrayInputStream, f2085a));
    }

    public static g g(ByteArrayInputStream byteArrayInputStream, String[] strings) throws IOException {
        JvmProtoBuf$StringTableTypes delimitedFrom = JvmProtoBuf$StringTableTypes.parseDelimitedFrom(byteArrayInputStream, f2085a);
        kotlin.jvm.internal.h.f(delimitedFrom, "parseDelimitedFrom(...)");
        kotlin.jvm.internal.h.g(strings, "strings");
        List<Integer> localNameList = delimitedFrom.getLocalNameList();
        Set setJ1 = localNameList.isEmpty() ? EmptySet.INSTANCE : s.j1(localNameList);
        List<JvmProtoBuf$StringTableTypes.Record> recordList = delimitedFrom.getRecordList();
        kotlin.jvm.internal.h.f(recordList, "getRecordList(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(recordList.size());
        for (JvmProtoBuf$StringTableTypes.Record record : recordList) {
            int range = record.getRange();
            for (int i3 = 0; i3 < range; i3++) {
                arrayList.add(record);
            }
        }
        arrayList.trimToSize();
        return new g(strings, setJ1, arrayList);
    }

    public static final Pair h(String[] data, String[] strings) {
        kotlin.jvm.internal.h.g(data, "data");
        kotlin.jvm.internal.h.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(data));
        return new Pair(g(byteArrayInputStream, strings), ProtoBuf$Package.parseFrom(byteArrayInputStream, f2085a));
    }
}
