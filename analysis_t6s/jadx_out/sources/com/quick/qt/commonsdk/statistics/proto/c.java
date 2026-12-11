package com.quick.qt.commonsdk.statistics.proto;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.bk;
import com.quick.qt.analytics.pro.bq;
import com.quick.qt.analytics.pro.br;
import com.quick.qt.analytics.pro.bw;
import com.quick.qt.analytics.pro.bx;
import com.quick.qt.analytics.pro.by;
import com.quick.qt.analytics.pro.bz;
import com.quick.qt.analytics.pro.cb;
import com.quick.qt.analytics.pro.cd;
import com.quick.qt.analytics.pro.ce;
import com.quick.qt.analytics.pro.cf;
import com.quick.qt.analytics.pro.cg;
import com.quick.qt.analytics.pro.cj;
import com.quick.qt.analytics.pro.ck;
import com.quick.qt.analytics.pro.cm;
import com.quick.qt.analytics.pro.co;
import com.quick.qt.analytics.pro.cp;
import com.quick.qt.analytics.pro.cr;
import com.quick.qt.analytics.pro.cs;
import com.quick.qt.analytics.pro.ct;
import com.quick.qt.analytics.pro.cu;
import com.quick.qt.analytics.pro.cv;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c implements bk<c, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, bw> f24983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f24984e = -5764118265293965743L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final co f24985f = new co("IdTracking");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ce f24986g = new ce("snapshots", (byte) 13, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ce f24987h = new ce("journals", (byte) 15, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ce f24988i = new ce("checksum", (byte) 11, 3);
    private static final Map<Class<? extends cr>, cs> j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.quick.qt.commonsdk.statistics.proto.b> f24989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<com.quick.qt.commonsdk.statistics.proto.a> f24990b;
    public String c;
    private e[] k;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends ct<c> {
        private a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, c cVar) throws bq {
            cjVar.j();
            while (true) {
                ce ceVarL = cjVar.l();
                byte b10 = ceVarL.f24216b;
                if (b10 == 0) {
                    cjVar.k();
                    cVar.n();
                    return;
                }
                short s10 = ceVarL.c;
                int i3 = 0;
                if (s10 != 1) {
                    if (s10 != 2) {
                        if (s10 != 3) {
                            cm.a(cjVar, b10);
                        } else if (b10 == 11) {
                            cVar.c = cjVar.z();
                            cVar.c(true);
                        } else {
                            cm.a(cjVar, b10);
                        }
                    } else if (b10 == 15) {
                        cf cfVarP = cjVar.p();
                        cVar.f24990b = new ArrayList(cfVarP.f24218b);
                        while (i3 < cfVarP.f24218b) {
                            com.quick.qt.commonsdk.statistics.proto.a aVar = new com.quick.qt.commonsdk.statistics.proto.a();
                            aVar.read(cjVar);
                            cVar.f24990b.add(aVar);
                            i3++;
                        }
                        cjVar.q();
                        cVar.b(true);
                    } else {
                        cm.a(cjVar, b10);
                    }
                } else if (b10 == 13) {
                    cg cgVarN = cjVar.n();
                    cVar.f24989a = new HashMap(cgVarN.c * 2);
                    while (i3 < cgVarN.c) {
                        String strZ = cjVar.z();
                        com.quick.qt.commonsdk.statistics.proto.b bVar = new com.quick.qt.commonsdk.statistics.proto.b();
                        bVar.read(cjVar);
                        cVar.f24989a.put(strZ, bVar);
                        i3++;
                    }
                    cjVar.o();
                    cVar.a(true);
                } else {
                    cm.a(cjVar, b10);
                }
                cjVar.m();
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, c cVar) throws bq {
            cVar.n();
            cjVar.a(c.f24985f);
            if (cVar.f24989a != null) {
                cjVar.a(c.f24986g);
                cjVar.a(new cg((byte) 11, (byte) 12, cVar.f24989a.size()));
                for (Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.b> entry : cVar.f24989a.entrySet()) {
                    cjVar.a(entry.getKey());
                    entry.getValue().write(cjVar);
                }
                cjVar.e();
                cjVar.c();
            }
            if (cVar.f24990b != null && cVar.j()) {
                cjVar.a(c.f24987h);
                cjVar.a(new cf((byte) 12, cVar.f24990b.size()));
                Iterator<com.quick.qt.commonsdk.statistics.proto.a> it = cVar.f24990b.iterator();
                while (it.hasNext()) {
                    it.next().write(cjVar);
                }
                cjVar.f();
                cjVar.c();
            }
            if (cVar.c != null && cVar.m()) {
                cjVar.a(c.f24988i);
                cjVar.a(cVar.c);
                cjVar.c();
            }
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

    /* JADX INFO: renamed from: com.quick.qt.commonsdk.statistics.proto.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0134c extends cu<c> {
        private C0134c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void a(cj cjVar, c cVar) throws bq {
            cp cpVar = (cp) cjVar;
            cpVar.a(cVar.f24989a.size());
            for (Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.b> entry : cVar.f24989a.entrySet()) {
                cpVar.a(entry.getKey());
                entry.getValue().write(cpVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.j()) {
                bitSet.set(0);
            }
            if (cVar.m()) {
                bitSet.set(1);
            }
            cpVar.a(bitSet, 2);
            if (cVar.j()) {
                cpVar.a(cVar.f24990b.size());
                Iterator<com.quick.qt.commonsdk.statistics.proto.a> it = cVar.f24990b.iterator();
                while (it.hasNext()) {
                    it.next().write(cpVar);
                }
            }
            if (cVar.m()) {
                cpVar.a(cVar.c);
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void b(cj cjVar, c cVar) throws bq {
            cp cpVar = (cp) cjVar;
            cg cgVar = new cg((byte) 11, (byte) 12, cpVar.w());
            cVar.f24989a = new HashMap(cgVar.c * 2);
            for (int i3 = 0; i3 < cgVar.c; i3++) {
                String strZ = cpVar.z();
                com.quick.qt.commonsdk.statistics.proto.b bVar = new com.quick.qt.commonsdk.statistics.proto.b();
                bVar.read(cpVar);
                cVar.f24989a.put(strZ, bVar);
            }
            cVar.a(true);
            BitSet bitSetB = cpVar.b(2);
            if (bitSetB.get(0)) {
                cf cfVar = new cf((byte) 12, cpVar.w());
                cVar.f24990b = new ArrayList(cfVar.f24218b);
                for (int i10 = 0; i10 < cfVar.f24218b; i10++) {
                    com.quick.qt.commonsdk.statistics.proto.a aVar = new com.quick.qt.commonsdk.statistics.proto.a();
                    aVar.read(cpVar);
                    cVar.f24990b.add(aVar);
                }
                cVar.b(true);
            }
            if (bitSetB.get(1)) {
                cVar.c = cpVar.z();
                cVar.c(true);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d implements cs {
        private d() {
        }

        @Override // com.quick.qt.analytics.pro.cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0134c b() {
            return new C0134c();
        }
    }

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(ct.class, new b());
        map.put(cu.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.SNAPSHOTS, new bw("snapshots", (byte) 1, new bz((byte) 13, new bx((byte) 11), new cb((byte) 12, com.quick.qt.commonsdk.statistics.proto.b.class))));
        enumMap.put(e.JOURNALS, new bw("journals", (byte) 2, new by((byte) 15, new cb((byte) 12, com.quick.qt.commonsdk.statistics.proto.a.class))));
        enumMap.put(e.CHECKSUM, new bw("checksum", (byte) 2, new bx((byte) 11)));
        Map<e, bw> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f24983d = mapUnmodifiableMap;
        bw.a(c.class, mapUnmodifiableMap);
    }

    public c() {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c deepCopy() {
        return new c(this);
    }

    public int b() {
        Map<String, com.quick.qt.commonsdk.statistics.proto.b> map = this.f24989a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.quick.qt.commonsdk.statistics.proto.b> c() {
        return this.f24989a;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void clear() {
        this.f24989a = null;
        this.f24990b = null;
        this.c = null;
    }

    public void d() {
        this.f24989a = null;
    }

    public boolean e() {
        return this.f24989a != null;
    }

    public int f() {
        List<com.quick.qt.commonsdk.statistics.proto.a> list = this.f24990b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Iterator<com.quick.qt.commonsdk.statistics.proto.a> g() {
        List<com.quick.qt.commonsdk.statistics.proto.a> list = this.f24990b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    public List<com.quick.qt.commonsdk.statistics.proto.a> h() {
        return this.f24990b;
    }

    public void i() {
        this.f24990b = null;
    }

    public boolean j() {
        return this.f24990b != null;
    }

    public String k() {
        return this.c;
    }

    public void l() {
        this.c = null;
    }

    public boolean m() {
        return this.c != null;
    }

    public void n() throws bq {
        if (this.f24989a != null) {
            return;
        }
        throw new ck("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        j.get(cjVar.D()).b().b(cjVar, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdTracking(snapshots:");
        Map<String, com.quick.qt.commonsdk.statistics.proto.b> map = this.f24989a;
        if (map == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(map);
        }
        if (j()) {
            sb2.append(", ");
            sb2.append("journals:");
            List<com.quick.qt.commonsdk.statistics.proto.a> list = this.f24990b;
            if (list == null) {
                sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            } else {
                sb2.append(list);
            }
        }
        if (m()) {
            sb2.append(", ");
            sb2.append("checksum:");
            String str = this.c;
            if (str == null) {
                sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            } else {
                sb2.append(str);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        j.get(cjVar.D()).b().a(cjVar, this);
    }

    public void a(String str, com.quick.qt.commonsdk.statistics.proto.b bVar) {
        if (this.f24989a == null) {
            this.f24989a = new HashMap();
        }
        this.f24989a.put(str, bVar);
    }

    public void b(boolean z10) {
        if (z10) {
            return;
        }
        this.f24990b = null;
    }

    public void c(boolean z10) {
        if (z10) {
            return;
        }
        this.c = null;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum e implements br {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f24993d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f24995e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f24996f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f24993d.put(eVar.b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f24995e = s10;
            this.f24996f = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return SNAPSHOTS;
            }
            if (i3 == 2) {
                return JOURNALS;
            }
            if (i3 != 3) {
                return null;
            }
            return CHECKSUM;
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(d1.m(i3, "Field ", " doesn't exist!"));
        }

        public static e a(String str) {
            return f24993d.get(str);
        }

        @Override // com.quick.qt.analytics.pro.br
        public short a() {
            return this.f24995e;
        }

        @Override // com.quick.qt.analytics.pro.br
        public String b() {
            return this.f24996f;
        }
    }

    public c(Map<String, com.quick.qt.commonsdk.statistics.proto.b> map) {
        this();
        this.f24989a = map;
    }

    public c(c cVar) {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (cVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.b> entry : cVar.f24989a.entrySet()) {
                map.put(entry.getKey(), new com.quick.qt.commonsdk.statistics.proto.b(entry.getValue()));
            }
            this.f24989a = map;
        }
        if (cVar.j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.quick.qt.commonsdk.statistics.proto.a> it = cVar.f24990b.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.quick.qt.commonsdk.statistics.proto.a(it.next()));
            }
            this.f24990b = arrayList;
        }
        if (cVar.m()) {
            this.c = cVar.c;
        }
    }

    public c a(Map<String, com.quick.qt.commonsdk.statistics.proto.b> map) {
        this.f24989a = map;
        return this;
    }

    public void a(boolean z10) {
        if (z10) {
            return;
        }
        this.f24989a = null;
    }

    public void a(com.quick.qt.commonsdk.statistics.proto.a aVar) {
        if (this.f24990b == null) {
            this.f24990b = new ArrayList();
        }
        this.f24990b.add(aVar);
    }

    public c a(List<com.quick.qt.commonsdk.statistics.proto.a> list) {
        this.f24990b = list;
        return this;
    }

    public c a(String str) {
        this.c = str;
        return this;
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cd(new cv(objectOutputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new cd(new cv(objectInputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }
}
