package com.quick.qt.commonsdk.statistics.proto;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.bh;
import com.quick.qt.analytics.pro.bk;
import com.quick.qt.analytics.pro.bq;
import com.quick.qt.analytics.pro.br;
import com.quick.qt.analytics.pro.bw;
import com.quick.qt.analytics.pro.bx;
import com.quick.qt.analytics.pro.cd;
import com.quick.qt.analytics.pro.ce;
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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a implements bk<a, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<e, bw> f24948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f24949f = 9132678615281394583L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final co f24950g = new co("IdJournal");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ce f24951h = new ce("domain", (byte) 11, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ce f24952i = new ce("old_id", (byte) 11, 2);
    private static final ce j = new ce("new_id", (byte) 11, 3);
    private static final ce k = new ce("ts", (byte) 10, 4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map<Class<? extends cr>, cs> f24953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f24954m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24956b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24957d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f24958n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e[] f24959o;

    /* JADX INFO: renamed from: com.quick.qt.commonsdk.statistics.proto.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0132a extends ct<a> {
        private C0132a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, a aVar) throws bq {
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
                            if (s10 != 4) {
                                cm.a(cjVar, b10);
                            } else if (b10 == 10) {
                                aVar.f24957d = cjVar.x();
                                aVar.d(true);
                            } else {
                                cm.a(cjVar, b10);
                            }
                        } else if (b10 == 11) {
                            aVar.c = cjVar.z();
                            aVar.c(true);
                        } else {
                            cm.a(cjVar, b10);
                        }
                    } else if (b10 == 11) {
                        aVar.f24956b = cjVar.z();
                        aVar.b(true);
                    } else {
                        cm.a(cjVar, b10);
                    }
                } else if (b10 == 11) {
                    aVar.f24955a = cjVar.z();
                    aVar.a(true);
                } else {
                    cm.a(cjVar, b10);
                }
                cjVar.m();
            }
            cjVar.k();
            if (aVar.m()) {
                aVar.n();
            } else {
                throw new ck("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, a aVar) throws bq {
            aVar.n();
            cjVar.a(a.f24950g);
            if (aVar.f24955a != null) {
                cjVar.a(a.f24951h);
                cjVar.a(aVar.f24955a);
                cjVar.c();
            }
            if (aVar.f24956b != null && aVar.g()) {
                cjVar.a(a.f24952i);
                cjVar.a(aVar.f24956b);
                cjVar.c();
            }
            if (aVar.c != null) {
                cjVar.a(a.j);
                cjVar.a(aVar.c);
                cjVar.c();
            }
            cjVar.a(a.k);
            cjVar.a(aVar.f24957d);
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
        public C0132a b() {
            return new C0132a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c extends cu<a> {
        private c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void a(cj cjVar, a aVar) throws bq {
            cp cpVar = (cp) cjVar;
            cpVar.a(aVar.f24955a);
            cpVar.a(aVar.c);
            cpVar.a(aVar.f24957d);
            BitSet bitSet = new BitSet();
            if (aVar.g()) {
                bitSet.set(0);
            }
            cpVar.a(bitSet, 1);
            if (aVar.g()) {
                cpVar.a(aVar.f24956b);
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void b(cj cjVar, a aVar) throws bq {
            cp cpVar = (cp) cjVar;
            aVar.f24955a = cpVar.z();
            aVar.a(true);
            aVar.c = cpVar.z();
            aVar.c(true);
            aVar.f24957d = cpVar.x();
            aVar.d(true);
            if (cpVar.b(1).get(0)) {
                aVar.f24956b = cpVar.z();
                aVar.b(true);
            }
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
        f24953l = map;
        map.put(ct.class, new b());
        map.put(cu.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.DOMAIN, new bw("domain", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.OLD_ID, new bw("old_id", (byte) 2, new bx((byte) 11)));
        enumMap.put(e.NEW_ID, new bw("new_id", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.TS, new bw("ts", (byte) 1, new bx((byte) 10)));
        Map<e, bw> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f24948e = mapUnmodifiableMap;
        bw.a(a.class, mapUnmodifiableMap);
    }

    public a() {
        this.f24958n = (byte) 0;
        this.f24959o = new e[]{e.OLD_ID};
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a deepCopy() {
        return new a(this);
    }

    public String b() {
        return this.f24955a;
    }

    public void c() {
        this.f24955a = null;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void clear() {
        this.f24955a = null;
        this.f24956b = null;
        this.c = null;
        d(false);
        this.f24957d = 0L;
    }

    public boolean d() {
        return this.f24955a != null;
    }

    public String e() {
        return this.f24956b;
    }

    public void f() {
        this.f24956b = null;
    }

    public boolean g() {
        return this.f24956b != null;
    }

    public String h() {
        return this.c;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public long k() {
        return this.f24957d;
    }

    public void l() {
        this.f24958n = bh.b(this.f24958n, 0);
    }

    public boolean m() {
        return bh.a(this.f24958n, 0);
    }

    public void n() throws bq {
        if (this.f24955a == null) {
            throw new ck("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.c != null) {
            return;
        }
        throw new ck("Required field 'new_id' was not present! Struct: " + toString());
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        f24953l.get(cjVar.D()).b().b(cjVar, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdJournal(domain:");
        String str = this.f24955a;
        if (str == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str);
        }
        if (g()) {
            sb2.append(", ");
            sb2.append("old_id:");
            String str2 = this.f24956b;
            if (str2 == null) {
                sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            } else {
                sb2.append(str2);
            }
        }
        sb2.append(", ");
        sb2.append("new_id:");
        String str3 = this.c;
        if (str3 == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("ts:");
        return D0.c.n(sb2, ")", this.f24957d);
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        f24953l.get(cjVar.D()).b().a(cjVar, this);
    }

    public a a(String str) {
        this.f24955a = str;
        return this;
    }

    public a b(String str) {
        this.f24956b = str;
        return this;
    }

    public a c(String str) {
        this.c = str;
        return this;
    }

    public void d(boolean z10) {
        this.f24958n = bh.a(this.f24958n, 0, z10);
    }

    public void a(boolean z10) {
        if (z10) {
            return;
        }
        this.f24955a = null;
    }

    public void b(boolean z10) {
        if (z10) {
            return;
        }
        this.f24956b = null;
    }

    public void c(boolean z10) {
        if (z10) {
            return;
        }
        this.c = null;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum e implements br {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, e> f24963e = new HashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final short f24965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f24966g;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f24963e.put(eVar.b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f24965f = s10;
            this.f24966g = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return DOMAIN;
            }
            if (i3 == 2) {
                return OLD_ID;
            }
            if (i3 == 3) {
                return NEW_ID;
            }
            if (i3 != 4) {
                return null;
            }
            return TS;
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(d1.m(i3, "Field ", " doesn't exist!"));
        }

        public static e a(String str) {
            return f24963e.get(str);
        }

        @Override // com.quick.qt.analytics.pro.br
        public short a() {
            return this.f24965f;
        }

        @Override // com.quick.qt.analytics.pro.br
        public String b() {
            return this.f24966g;
        }
    }

    public a(String str, String str2, long j2) {
        this();
        this.f24955a = str;
        this.c = str2;
        this.f24957d = j2;
        d(true);
    }

    public a a(long j2) {
        this.f24957d = j2;
        d(true);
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

    public a(a aVar) {
        this.f24958n = (byte) 0;
        this.f24959o = new e[]{e.OLD_ID};
        this.f24958n = aVar.f24958n;
        if (aVar.d()) {
            this.f24955a = aVar.f24955a;
        }
        if (aVar.g()) {
            this.f24956b = aVar.f24956b;
        }
        if (aVar.j()) {
            this.c = aVar.c;
        }
        this.f24957d = aVar.f24957d;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f24958n = (byte) 0;
            read(new cd(new cv(objectInputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }
}
