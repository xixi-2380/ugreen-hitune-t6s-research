package com.quick.qt.commonsdk.statistics.proto;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b implements bk<b, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, bw> f24967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f24968e = -6496538196005191531L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final co f24969f = new co("IdSnapshot");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ce f24970g = new ce("identity", (byte) 11, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ce f24971h = new ce("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ce f24972i = new ce("version", (byte) 8, 3);
    private static final Map<Class<? extends cr>, cs> j;
    private static final int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f24973l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24975b;
    public int c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte f24976m;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends ct<b> {
        private a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, b bVar) throws bq {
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
                        } else if (b10 == 8) {
                            bVar.c = cjVar.w();
                            bVar.c(true);
                        } else {
                            cm.a(cjVar, b10);
                        }
                    } else if (b10 == 10) {
                        bVar.f24975b = cjVar.x();
                        bVar.b(true);
                    } else {
                        cm.a(cjVar, b10);
                    }
                } else if (b10 == 11) {
                    bVar.f24974a = cjVar.z();
                    bVar.a(true);
                } else {
                    cm.a(cjVar, b10);
                }
                cjVar.m();
            }
            cjVar.k();
            if (!bVar.g()) {
                throw new ck("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
            if (bVar.j()) {
                bVar.k();
            } else {
                throw new ck("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, b bVar) throws bq {
            bVar.k();
            cjVar.a(b.f24969f);
            if (bVar.f24974a != null) {
                cjVar.a(b.f24970g);
                cjVar.a(bVar.f24974a);
                cjVar.c();
            }
            cjVar.a(b.f24971h);
            cjVar.a(bVar.f24975b);
            cjVar.c();
            cjVar.a(b.f24972i);
            cjVar.a(bVar.c);
            cjVar.c();
            cjVar.d();
            cjVar.b();
        }
    }

    /* JADX INFO: renamed from: com.quick.qt.commonsdk.statistics.proto.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0133b implements cs {
        private C0133b() {
        }

        @Override // com.quick.qt.analytics.pro.cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c extends cu<b> {
        private c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void a(cj cjVar, b bVar) throws bq {
            cp cpVar = (cp) cjVar;
            cpVar.a(bVar.f24974a);
            cpVar.a(bVar.f24975b);
            cpVar.a(bVar.c);
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void b(cj cjVar, b bVar) throws bq {
            cp cpVar = (cp) cjVar;
            bVar.f24974a = cpVar.z();
            bVar.a(true);
            bVar.f24975b = cpVar.x();
            bVar.b(true);
            bVar.c = cpVar.w();
            bVar.c(true);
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
        j = map;
        map.put(ct.class, new C0133b());
        map.put(cu.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.IDENTITY, new bw("identity", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.TS, new bw("ts", (byte) 1, new bx((byte) 10)));
        enumMap.put(e.VERSION, new bw("version", (byte) 1, new bx((byte) 8)));
        Map<e, bw> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f24967d = mapUnmodifiableMap;
        bw.a(b.class, mapUnmodifiableMap);
    }

    public b() {
        this.f24976m = (byte) 0;
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b deepCopy() {
        return new b(this);
    }

    public String b() {
        return this.f24974a;
    }

    public void c() {
        this.f24974a = null;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void clear() {
        this.f24974a = null;
        b(false);
        this.f24975b = 0L;
        c(false);
        this.c = 0;
    }

    public boolean d() {
        return this.f24974a != null;
    }

    public long e() {
        return this.f24975b;
    }

    public void f() {
        this.f24976m = bh.b(this.f24976m, 0);
    }

    public boolean g() {
        return bh.a(this.f24976m, 0);
    }

    public int h() {
        return this.c;
    }

    public void i() {
        this.f24976m = bh.b(this.f24976m, 1);
    }

    public boolean j() {
        return bh.a(this.f24976m, 1);
    }

    public void k() throws bq {
        if (this.f24974a != null) {
            return;
        }
        throw new ck("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        j.get(cjVar.D()).b().b(cjVar, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdSnapshot(identity:");
        String str = this.f24974a;
        if (str == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("ts:");
        sb2.append(this.f24975b);
        sb2.append(", ");
        sb2.append("version:");
        return o.p(sb2, this.c, ")");
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        j.get(cjVar.D()).b().a(cjVar, this);
    }

    public b a(String str) {
        this.f24974a = str;
        return this;
    }

    public void b(boolean z10) {
        this.f24976m = bh.a(this.f24976m, 0, z10);
    }

    public void c(boolean z10) {
        this.f24976m = bh.a(this.f24976m, 1, z10);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum e implements br {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f24979d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f24981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f24982f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f24979d.put(eVar.b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f24981e = s10;
            this.f24982f = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return IDENTITY;
            }
            if (i3 == 2) {
                return TS;
            }
            if (i3 != 3) {
                return null;
            }
            return VERSION;
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(d1.m(i3, "Field ", " doesn't exist!"));
        }

        public static e a(String str) {
            return f24979d.get(str);
        }

        @Override // com.quick.qt.analytics.pro.br
        public short a() {
            return this.f24981e;
        }

        @Override // com.quick.qt.analytics.pro.br
        public String b() {
            return this.f24982f;
        }
    }

    public b(String str, long j2, int i3) {
        this();
        this.f24974a = str;
        this.f24975b = j2;
        b(true);
        this.c = i3;
        c(true);
    }

    public void a(boolean z10) {
        if (z10) {
            return;
        }
        this.f24974a = null;
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    public b a(long j2) {
        this.f24975b = j2;
        b(true);
        return this;
    }

    public b a(int i3) {
        this.c = i3;
        c(true);
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cd(new cv(objectOutputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public b(b bVar) {
        this.f24976m = (byte) 0;
        this.f24976m = bVar.f24976m;
        if (bVar.d()) {
            this.f24974a = bVar.f24974a;
        }
        this.f24975b = bVar.f24975b;
        this.c = bVar.c;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f24976m = (byte) 0;
            read(new cd(new cv(objectInputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }
}
