package com.quick.qt.analytics.pro;

import com.quick.qt.analytics.pro.br;
import com.quick.qt.analytics.pro.bu;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class bu<T extends bu<?, ?>, F extends br> implements bk<T, F> {
    private static final Map<Class<? extends cr>, cs> c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f24159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected F f24160b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends ct<bu> {
        private a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, bu buVar) throws bq {
            buVar.f24160b = null;
            buVar.f24159a = null;
            cjVar.j();
            ce ceVarL = cjVar.l();
            Object objA = buVar.a(cjVar, ceVarL);
            buVar.f24159a = objA;
            if (objA != null) {
                buVar.f24160b = (F) buVar.a(ceVarL.c);
            }
            cjVar.m();
            cjVar.l();
            cjVar.k();
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, bu buVar) throws bq {
            if (buVar.a() == null || buVar.b() == null) {
                throw new ck("Cannot write a TUnion with no set value!");
            }
            cjVar.a(buVar.d());
            cjVar.a(buVar.c(buVar.f24160b));
            buVar.a(cjVar);
            cjVar.c();
            cjVar.d();
            cjVar.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b implements cs {
        private b() {
        }

        @Override // com.quick.qt.analytics.pro.cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c extends cu<bu> {
        private c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, bu buVar) throws bq {
            buVar.f24160b = null;
            buVar.f24159a = null;
            short sV = cjVar.v();
            Object objA = buVar.a(cjVar, sV);
            buVar.f24159a = objA;
            if (objA != null) {
                buVar.f24160b = (F) buVar.a(sV);
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, bu buVar) throws bq {
            if (buVar.a() == null || buVar.b() == null) {
                throw new ck("Cannot write a TUnion with no set value!");
            }
            cjVar.a(buVar.f24160b.a());
            buVar.b(cjVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d implements cs {
        private d() {
        }

        @Override // com.quick.qt.analytics.pro.cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        c = map;
        map.put(ct.class, new b());
        map.put(cu.class, new d());
    }

    public bu() {
        this.f24160b = null;
        this.f24159a = null;
    }

    private static Object a(Object obj) {
        if (obj instanceof bk) {
            return ((bk) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return bl.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    public abstract F a(short s10);

    public abstract Object a(cj cjVar, ce ceVar) throws bq;

    public abstract Object a(cj cjVar, short s10) throws bq;

    public abstract void a(cj cjVar) throws bq;

    public Object b() {
        return this.f24159a;
    }

    public abstract void b(F f10, Object obj) throws ClassCastException;

    public abstract void b(cj cjVar) throws bq;

    public abstract ce c(F f10);

    public boolean c() {
        return this.f24160b != null;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public final void clear() {
        this.f24160b = null;
        this.f24159a = null;
    }

    public abstract co d();

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        c.get(cjVar.D()).b().b(cjVar, this);
    }

    public String toString() {
        StringBuilder sbW = androidx.compose.foundation.text.o.w("<");
        sbW.append(getClass().getSimpleName());
        sbW.append(" ");
        if (a() != null) {
            Object objB = b();
            sbW.append(c(a()).f24215a);
            sbW.append(":");
            if (objB instanceof ByteBuffer) {
                bl.a((ByteBuffer) objB, sbW);
            } else {
                sbW.append(objB.toString());
            }
        }
        sbW.append(">");
        return sbW.toString();
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        c.get(cjVar.D()).b().a(cjVar, this);
    }

    public boolean b(F f10) {
        return this.f24160b == f10;
    }

    public boolean b(int i3) {
        return b(a((short) i3));
    }

    public bu(F f10, Object obj) {
        a(f10, obj);
    }

    public bu(bu<T, F> buVar) {
        if (buVar.getClass().equals(getClass())) {
            this.f24160b = buVar.f24160b;
            this.f24159a = a(buVar.f24159a);
            return;
        }
        throw new ClassCastException();
    }

    private static Map a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(a(entry.getKey()), a(entry.getValue()));
        }
        return map2;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.f24160b;
    }

    public Object a(F f10) {
        if (f10 == this.f24160b) {
            return b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f10 + " because union's set field is " + this.f24160b);
    }

    public Object a(int i3) {
        return a(a((short) i3));
    }

    public void a(F f10, Object obj) {
        b(f10, obj);
        this.f24160b = f10;
        this.f24159a = obj;
    }

    public void a(int i3, Object obj) {
        a(a((short) i3), obj);
    }
}
