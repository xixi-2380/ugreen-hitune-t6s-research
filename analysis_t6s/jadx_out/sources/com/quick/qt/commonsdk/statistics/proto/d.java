package com.quick.qt.commonsdk.statistics.proto;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.bh;
import com.quick.qt.analytics.pro.bk;
import com.quick.qt.analytics.pro.bq;
import com.quick.qt.analytics.pro.br;
import com.quick.qt.analytics.pro.bw;
import com.quick.qt.analytics.pro.bx;
import com.quick.qt.analytics.pro.bz;
import com.quick.qt.analytics.pro.cb;
import com.quick.qt.analytics.pro.cd;
import com.quick.qt.analytics.pro.ce;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class d implements bk<d, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, bw> f24997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f24998e = 2846460275012375038L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final co f24999f = new co("Imprint");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ce f25000g = new ce("property", (byte) 13, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ce f25001h = new ce("version", (byte) 8, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ce f25002i = new ce("checksum", (byte) 11, 3);
    private static final Map<Class<? extends cr>, cs> j;
    private static final int k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.quick.qt.commonsdk.statistics.proto.e> f25003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25004b;
    public String c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f25005l;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends ct<d> {
        private a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, d dVar) throws bq {
            cjVar.j();
            while (true) {
                ce ceVarL = cjVar.l();
                byte b10 = ceVarL.f24216b;
                if (b10 == 0) {
                    break;
                }
                short s10 = ceVarL.c;
                if (s10 != 1) {
                    if (s10 != 2) {
                        if (s10 != 3) {
                            cm.a(cjVar, b10);
                        } else if (b10 == 11) {
                            dVar.c = cjVar.z();
                            dVar.c(true);
                        } else {
                            cm.a(cjVar, b10);
                        }
                    } else if (b10 == 8) {
                        dVar.f25004b = cjVar.w();
                        dVar.b(true);
                    } else {
                        cm.a(cjVar, b10);
                    }
                } else if (b10 == 13) {
                    cg cgVarN = cjVar.n();
                    dVar.f25003a = new HashMap(cgVarN.c * 2);
                    for (int i3 = 0; i3 < cgVarN.c; i3++) {
                        String strZ = cjVar.z();
                        com.quick.qt.commonsdk.statistics.proto.e eVar = new com.quick.qt.commonsdk.statistics.proto.e();
                        eVar.read(cjVar);
                        dVar.f25003a.put(strZ, eVar);
                    }
                    cjVar.o();
                    dVar.a(true);
                } else {
                    cm.a(cjVar, b10);
                }
                cjVar.m();
            }
            cjVar.k();
            if (!dVar.h()) {
                throw new ck("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
            dVar.l();
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, d dVar) throws bq {
            dVar.l();
            cjVar.a(d.f24999f);
            if (dVar.f25003a != null) {
                cjVar.a(d.f25000g);
                cjVar.a(new cg((byte) 11, (byte) 12, dVar.f25003a.size()));
                for (Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.e> entry : dVar.f25003a.entrySet()) {
                    cjVar.a(entry.getKey());
                    entry.getValue().write(cjVar);
                }
                cjVar.e();
                cjVar.c();
            }
            cjVar.a(d.f25001h);
            cjVar.a(dVar.f25004b);
            cjVar.c();
            if (dVar.c != null) {
                cjVar.a(d.f25002i);
                cjVar.a(dVar.c);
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

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c extends cu<d> {
        private c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void a(cj cjVar, d dVar) throws bq {
            cp cpVar = (cp) cjVar;
            cpVar.a(dVar.f25003a.size());
            for (Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.e> entry : dVar.f25003a.entrySet()) {
                cpVar.a(entry.getKey());
                entry.getValue().write(cpVar);
            }
            cpVar.a(dVar.f25004b);
            cpVar.a(dVar.c);
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void b(cj cjVar, d dVar) throws bq {
            cp cpVar = (cp) cjVar;
            cg cgVar = new cg((byte) 11, (byte) 12, cpVar.w());
            dVar.f25003a = new HashMap(cgVar.c * 2);
            for (int i3 = 0; i3 < cgVar.c; i3++) {
                String strZ = cpVar.z();
                com.quick.qt.commonsdk.statistics.proto.e eVar = new com.quick.qt.commonsdk.statistics.proto.e();
                eVar.read(cpVar);
                dVar.f25003a.put(strZ, eVar);
            }
            dVar.a(true);
            dVar.f25004b = cpVar.w();
            dVar.b(true);
            dVar.c = cpVar.z();
            dVar.c(true);
        }
    }

    /* JADX INFO: renamed from: com.quick.qt.commonsdk.statistics.proto.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0135d implements cs {
        private C0135d() {
        }

        @Override // com.quick.qt.analytics.pro.cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(ct.class, new b());
        map.put(cu.class, new C0135d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.PROPERTY, new bw("property", (byte) 1, new bz((byte) 13, new bx((byte) 11), new cb((byte) 12, com.quick.qt.commonsdk.statistics.proto.e.class))));
        enumMap.put(e.VERSION, new bw("version", (byte) 1, new bx((byte) 8)));
        enumMap.put(e.CHECKSUM, new bw("checksum", (byte) 1, new bx((byte) 11)));
        Map<e, bw> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f24997d = mapUnmodifiableMap;
        bw.a(d.class, mapUnmodifiableMap);
    }

    public d() {
        this.f25005l = (byte) 0;
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d deepCopy() {
        return new d(this);
    }

    public int b() {
        Map<String, com.quick.qt.commonsdk.statistics.proto.e> map = this.f25003a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.quick.qt.commonsdk.statistics.proto.e> c() {
        return this.f25003a;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void clear() {
        this.f25003a = null;
        b(false);
        this.f25004b = 0;
        this.c = null;
    }

    public void d() {
        this.f25003a = null;
    }

    public boolean e() {
        return this.f25003a != null;
    }

    public int f() {
        return this.f25004b;
    }

    public void g() {
        this.f25005l = bh.b(this.f25005l, 0);
    }

    public boolean h() {
        return bh.a(this.f25005l, 0);
    }

    public String i() {
        return this.c;
    }

    public void j() {
        this.c = null;
    }

    public boolean k() {
        return this.c != null;
    }

    public void l() throws bq {
        if (this.f25003a == null) {
            throw new ck("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.c != null) {
            return;
        }
        throw new ck("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        j.get(cjVar.D()).b().b(cjVar, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Imprint(property:");
        Map<String, com.quick.qt.commonsdk.statistics.proto.e> map = this.f25003a;
        if (map == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(map);
        }
        sb2.append(", ");
        sb2.append("version:");
        sb2.append(this.f25004b);
        sb2.append(", ");
        sb2.append("checksum:");
        String str = this.c;
        if (str == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        j.get(cjVar.D()).b().a(cjVar, this);
    }

    public void a(String str, com.quick.qt.commonsdk.statistics.proto.e eVar) {
        if (this.f25003a == null) {
            this.f25003a = new HashMap();
        }
        this.f25003a.put(str, eVar);
    }

    public void b(boolean z10) {
        this.f25005l = bh.a(this.f25005l, 0, z10);
    }

    public void c(boolean z10) {
        if (z10) {
            return;
        }
        this.c = null;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum e implements br {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f25008d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f25010e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f25011f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f25008d.put(eVar.b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f25010e = s10;
            this.f25011f = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return PROPERTY;
            }
            if (i3 == 2) {
                return VERSION;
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
            return f25008d.get(str);
        }

        @Override // com.quick.qt.analytics.pro.br
        public short a() {
            return this.f25010e;
        }

        @Override // com.quick.qt.analytics.pro.br
        public String b() {
            return this.f25011f;
        }
    }

    public d(Map<String, com.quick.qt.commonsdk.statistics.proto.e> map, int i3, String str) {
        this();
        this.f25003a = map;
        this.f25004b = i3;
        b(true);
        this.c = str;
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    public d a(Map<String, com.quick.qt.commonsdk.statistics.proto.e> map) {
        this.f25003a = map;
        return this;
    }

    public void a(boolean z10) {
        if (z10) {
            return;
        }
        this.f25003a = null;
    }

    public d a(int i3) {
        this.f25004b = i3;
        b(true);
        return this;
    }

    public d(d dVar) {
        this.f25005l = (byte) 0;
        this.f25005l = dVar.f25005l;
        if (dVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.e> entry : dVar.f25003a.entrySet()) {
                map.put(entry.getKey(), new com.quick.qt.commonsdk.statistics.proto.e(entry.getValue()));
            }
            this.f25003a = map;
        }
        this.f25004b = dVar.f25004b;
        if (dVar.k()) {
            this.c = dVar.c;
        }
    }

    public d a(String str) {
        this.c = str;
        return this;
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
            this.f25005l = (byte) 0;
            read(new cd(new cv(objectInputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }
}
