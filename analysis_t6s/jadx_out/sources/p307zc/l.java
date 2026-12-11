package p307zc;

import S8.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.A;
import kotlin.collections.B;
import kotlin.collections.E;
import kotlin.collections.r;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f39635b = new ArrayList();
    public Pair c = new Pair("V", null);

    public l(z zVar, String str, String str2) {
        this.f39634a = str2;
    }

    public final void a(String type, d... dVarArr) {
        m mVar;
        h.g(type, "type");
        if (dVarArr.length == 0) {
            mVar = null;
        } else {
            r rVar = new r(new a(dVarArr, 20), 6);
            int iM = E.M(u.h0(rVar));
            if (iM < 16) {
                iM = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
            Iterator it = rVar.iterator();
            while (true) {
                B b10 = (B) it;
                if (!b10.f33829b.hasNext()) {
                    break;
                }
                A a2 = (A) b10.next();
                linkedHashMap.put(Integer.valueOf(a2.f33826a), (d) a2.f33827b);
            }
            mVar = new m(linkedHashMap);
        }
        this.f39635b.add(new Pair(type, mVar));
    }

    public final void b(String type, d... dVarArr) {
        h.g(type, "type");
        r rVar = new r(new a(dVarArr, 20), 6);
        int iM = E.M(u.h0(rVar));
        if (iM < 16) {
            iM = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        Iterator it = rVar.iterator();
        while (true) {
            B b10 = (B) it;
            if (!b10.f33829b.hasNext()) {
                this.c = new Pair(type, new m(linkedHashMap));
                return;
            } else {
                A a2 = (A) b10.next();
                linkedHashMap.put(Integer.valueOf(a2.f33826a), (d) a2.f33827b);
            }
        }
    }

    public final void c(JvmPrimitiveType type) {
        h.g(type, "type");
        String desc = type.getDesc();
        h.f(desc, "getDesc(...)");
        this.c = new Pair(desc, null);
    }
}
