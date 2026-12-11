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
public class e implements bk<e, EnumC0136e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<EnumC0136e, bw> f25012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f25013e = 7501688097813630241L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final co f25014f = new co("ImprintValue");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ce f25015g = new ce(TmpConstant.PROPERTY_VALUE, (byte) 11, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ce f25016h = new ce("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ce f25017i = new ce("guid", (byte) 11, 3);
    private static final Map<Class<? extends cr>, cs> j;
    private static final int k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f25019b;
    public String c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f25020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private EnumC0136e[] f25021m;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends ct<e> {
        private a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, e eVar) throws bq {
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
                            eVar.c = cjVar.z();
                            eVar.c(true);
                        } else {
                            cm.a(cjVar, b10);
                        }
                    } else if (b10 == 10) {
                        eVar.f25019b = cjVar.x();
                        eVar.b(true);
                    } else {
                        cm.a(cjVar, b10);
                    }
                } else if (b10 == 11) {
                    eVar.f25018a = cjVar.z();
                    eVar.a(true);
                } else {
                    cm.a(cjVar, b10);
                }
                cjVar.m();
            }
            cjVar.k();
            if (eVar.g()) {
                eVar.k();
            } else {
                throw new ck("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, e eVar) throws bq {
            eVar.k();
            cjVar.a(e.f25014f);
            if (eVar.f25018a != null && eVar.d()) {
                cjVar.a(e.f25015g);
                cjVar.a(eVar.f25018a);
                cjVar.c();
            }
            cjVar.a(e.f25016h);
            cjVar.a(eVar.f25019b);
            cjVar.c();
            if (eVar.c != null) {
                cjVar.a(e.f25017i);
                cjVar.a(eVar.c);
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
    public static class c extends cu<e> {
        private c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void a(cj cjVar, e eVar) throws bq {
            cp cpVar = (cp) cjVar;
            cpVar.a(eVar.f25019b);
            cpVar.a(eVar.c);
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            cpVar.a(bitSet, 1);
            if (eVar.d()) {
                cpVar.a(eVar.f25018a);
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void b(cj cjVar, e eVar) throws bq {
            cp cpVar = (cp) cjVar;
            eVar.f25019b = cpVar.x();
            eVar.b(true);
            eVar.c = cpVar.z();
            eVar.c(true);
            if (cpVar.b(1).get(0)) {
                eVar.f25018a = cpVar.z();
                eVar.a(true);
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
        j = map;
        map.put(ct.class, new b());
        map.put(cu.class, new d());
        EnumMap enumMap = new EnumMap(EnumC0136e.class);
        enumMap.put(EnumC0136e.VALUE, new bw(TmpConstant.PROPERTY_VALUE, (byte) 2, new bx((byte) 11)));
        enumMap.put(EnumC0136e.TS, new bw("ts", (byte) 1, new bx((byte) 10)));
        enumMap.put(EnumC0136e.GUID, new bw("guid", (byte) 1, new bx((byte) 11)));
        Map<EnumC0136e, bw> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f25012d = mapUnmodifiableMap;
        bw.a(e.class, mapUnmodifiableMap);
    }

    public e() {
        this.f25020l = (byte) 0;
        this.f25021m = new EnumC0136e[]{EnumC0136e.VALUE};
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e deepCopy() {
        return new e(this);
    }

    public String b() {
        return this.f25018a;
    }

    public void c() {
        this.f25018a = null;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void clear() {
        this.f25018a = null;
        b(false);
        this.f25019b = 0L;
        this.c = null;
    }

    public boolean d() {
        return this.f25018a != null;
    }

    public long e() {
        return this.f25019b;
    }

    public void f() {
        this.f25020l = bh.b(this.f25020l, 0);
    }

    public boolean g() {
        return bh.a(this.f25020l, 0);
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

    public void k() throws bq {
        if (this.c != null) {
            return;
        }
        throw new ck("Required field 'guid' was not present! Struct: " + toString());
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        j.get(cjVar.D()).b().b(cjVar, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ImprintValue(");
        if (d()) {
            sb2.append("value:");
            String str = this.f25018a;
            if (str == null) {
                sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            } else {
                sb2.append(str);
            }
            sb2.append(", ");
        }
        sb2.append("ts:");
        sb2.append(this.f25019b);
        sb2.append(", ");
        sb2.append("guid:");
        String str2 = this.c;
        if (str2 == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str2);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        j.get(cjVar.D()).b().a(cjVar, this);
    }

    public e a(String str) {
        this.f25018a = str;
        return this;
    }

    public void b(boolean z10) {
        this.f25020l = bh.a(this.f25020l, 0, z10);
    }

    public void c(boolean z10) {
        if (z10) {
            return;
        }
        this.c = null;
    }

    /* JADX INFO: renamed from: com.quick.qt.commonsdk.statistics.proto.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum EnumC0136e implements br {
        VALUE(1, TmpConstant.PROPERTY_VALUE),
        TS(2, "ts"),
        GUID(3, "guid");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, EnumC0136e> f25024d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f25026e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f25027f;

        static {
            for (EnumC0136e enumC0136e : EnumSet.allOf(EnumC0136e.class)) {
                f25024d.put(enumC0136e.b(), enumC0136e);
            }
        }

        EnumC0136e(short s10, String str) {
            this.f25026e = s10;
            this.f25027f = str;
        }

        public static EnumC0136e a(int i3) {
            if (i3 == 1) {
                return VALUE;
            }
            if (i3 == 2) {
                return TS;
            }
            if (i3 != 3) {
                return null;
            }
            return GUID;
        }

        public static EnumC0136e b(int i3) {
            EnumC0136e enumC0136eA = a(i3);
            if (enumC0136eA != null) {
                return enumC0136eA;
            }
            throw new IllegalArgumentException(d1.m(i3, "Field ", " doesn't exist!"));
        }

        public static EnumC0136e a(String str) {
            return f25024d.get(str);
        }

        @Override // com.quick.qt.analytics.pro.br
        public short a() {
            return this.f25026e;
        }

        @Override // com.quick.qt.analytics.pro.br
        public String b() {
            return this.f25027f;
        }
    }

    public void a(boolean z10) {
        if (z10) {
            return;
        }
        this.f25018a = null;
    }

    public e b(String str) {
        this.c = str;
        return this;
    }

    public e(long j2, String str) {
        this();
        this.f25019b = j2;
        b(true);
        this.c = str;
    }

    public e a(long j2) {
        this.f25019b = j2;
        b(true);
        return this;
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnumC0136e fieldForId(int i3) {
        return EnumC0136e.a(i3);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cd(new cv(objectOutputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public e(e eVar) {
        this.f25020l = (byte) 0;
        this.f25021m = new EnumC0136e[]{EnumC0136e.VALUE};
        this.f25020l = eVar.f25020l;
        if (eVar.d()) {
            this.f25018a = eVar.f25018a;
        }
        this.f25019b = eVar.f25019b;
        if (eVar.j()) {
            this.c = eVar.c;
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f25020l = (byte) 0;
            read(new cd(new cv(objectInputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }
}
