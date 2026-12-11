package com.quick.qt.analytics.pro;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ba implements bk<ba, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f24078A = 2;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f24079B = 3;
    public static final Map<e, bw> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f24080l = 420342210744516016L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final co f24081m = new co("UMEnvelope");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ce f24082n = new ce("version", (byte) 11, 1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final ce f24083o = new ce("address", (byte) 11, 2);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final ce f24084p = new ce("signature", (byte) 11, 3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ce f24085q = new ce("serial_num", (byte) 8, 4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ce f24086r = new ce("ts_secs", (byte) 8, 5);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ce f24087s = new ce("length", (byte) 8, 6);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ce f24088t = new ce("entity", (byte) 11, 7);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ce f24089u = new ce("guid", (byte) 11, 8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ce f24090v = new ce("checksum", (byte) 11, 9);
    private static final ce w = new ce("codex", (byte) 8, 10);
    private static final Map<Class<? extends cr>, cs> x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f24091y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f24092z = 1;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private byte f24093C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private e[] f24094D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24096b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f24100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f24101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f24102i;
    public int j;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends ct<ba> {
        private a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, ba baVar) throws bq {
            cjVar.j();
            while (true) {
                ce ceVarL = cjVar.l();
                byte b10 = ceVarL.f24216b;
                if (b10 == 0) {
                    cjVar.k();
                    if (!baVar.m()) {
                        throw new ck("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    }
                    if (!baVar.p()) {
                        throw new ck("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    if (!baVar.s()) {
                        throw new ck("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                    baVar.G();
                    return;
                }
                switch (ceVarL.c) {
                    case 1:
                        if (b10 != 11) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24095a = cjVar.z();
                            baVar.a(true);
                        }
                        break;
                    case 2:
                        if (b10 != 11) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24096b = cjVar.z();
                            baVar.b(true);
                        }
                        break;
                    case 3:
                        if (b10 != 11) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.c = cjVar.z();
                            baVar.c(true);
                        }
                        break;
                    case 4:
                        if (b10 != 8) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24097d = cjVar.w();
                            baVar.d(true);
                        }
                        break;
                    case 5:
                        if (b10 != 8) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24098e = cjVar.w();
                            baVar.e(true);
                        }
                        break;
                    case 6:
                        if (b10 != 8) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24099f = cjVar.w();
                            baVar.f(true);
                        }
                        break;
                    case 7:
                        if (b10 != 11) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24100g = cjVar.A();
                            baVar.g(true);
                        }
                        break;
                    case 8:
                        if (b10 != 11) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24101h = cjVar.z();
                            baVar.h(true);
                        }
                        break;
                    case 9:
                        if (b10 != 11) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.f24102i = cjVar.z();
                            baVar.i(true);
                        }
                        break;
                    case 10:
                        if (b10 != 8) {
                            cm.a(cjVar, b10);
                        } else {
                            baVar.j = cjVar.w();
                            baVar.j(true);
                        }
                        break;
                    default:
                        cm.a(cjVar, b10);
                        break;
                }
                cjVar.m();
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, ba baVar) throws bq {
            baVar.G();
            cjVar.a(ba.f24081m);
            if (baVar.f24095a != null) {
                cjVar.a(ba.f24082n);
                cjVar.a(baVar.f24095a);
                cjVar.c();
            }
            if (baVar.f24096b != null) {
                cjVar.a(ba.f24083o);
                cjVar.a(baVar.f24096b);
                cjVar.c();
            }
            if (baVar.c != null) {
                cjVar.a(ba.f24084p);
                cjVar.a(baVar.c);
                cjVar.c();
            }
            cjVar.a(ba.f24085q);
            cjVar.a(baVar.f24097d);
            cjVar.c();
            cjVar.a(ba.f24086r);
            cjVar.a(baVar.f24098e);
            cjVar.c();
            cjVar.a(ba.f24087s);
            cjVar.a(baVar.f24099f);
            cjVar.c();
            if (baVar.f24100g != null) {
                cjVar.a(ba.f24088t);
                cjVar.a(baVar.f24100g);
                cjVar.c();
            }
            if (baVar.f24101h != null) {
                cjVar.a(ba.f24089u);
                cjVar.a(baVar.f24101h);
                cjVar.c();
            }
            if (baVar.f24102i != null) {
                cjVar.a(ba.f24090v);
                cjVar.a(baVar.f24102i);
                cjVar.c();
            }
            if (baVar.F()) {
                cjVar.a(ba.w);
                cjVar.a(baVar.j);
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
    public static class c extends cu<ba> {
        private c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void a(cj cjVar, ba baVar) throws bq {
            cp cpVar = (cp) cjVar;
            cpVar.a(baVar.f24095a);
            cpVar.a(baVar.f24096b);
            cpVar.a(baVar.c);
            cpVar.a(baVar.f24097d);
            cpVar.a(baVar.f24098e);
            cpVar.a(baVar.f24099f);
            cpVar.a(baVar.f24100g);
            cpVar.a(baVar.f24101h);
            cpVar.a(baVar.f24102i);
            BitSet bitSet = new BitSet();
            if (baVar.F()) {
                bitSet.set(0);
            }
            cpVar.a(bitSet, 1);
            if (baVar.F()) {
                cpVar.a(baVar.j);
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void b(cj cjVar, ba baVar) throws bq {
            cp cpVar = (cp) cjVar;
            baVar.f24095a = cpVar.z();
            baVar.a(true);
            baVar.f24096b = cpVar.z();
            baVar.b(true);
            baVar.c = cpVar.z();
            baVar.c(true);
            baVar.f24097d = cpVar.w();
            baVar.d(true);
            baVar.f24098e = cpVar.w();
            baVar.e(true);
            baVar.f24099f = cpVar.w();
            baVar.f(true);
            baVar.f24100g = cpVar.A();
            baVar.g(true);
            baVar.f24101h = cpVar.z();
            baVar.h(true);
            baVar.f24102i = cpVar.z();
            baVar.i(true);
            if (cpVar.b(1).get(0)) {
                baVar.j = cpVar.w();
                baVar.j(true);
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
        x = map;
        map.put(ct.class, new b());
        map.put(cu.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VERSION, new bw("version", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.ADDRESS, new bw("address", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.SIGNATURE, new bw("signature", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.SERIAL_NUM, new bw("serial_num", (byte) 1, new bx((byte) 8)));
        enumMap.put(e.TS_SECS, new bw("ts_secs", (byte) 1, new bx((byte) 8)));
        enumMap.put(e.LENGTH, new bw("length", (byte) 1, new bx((byte) 8)));
        enumMap.put(e.ENTITY, new bw("entity", (byte) 1, new bx((byte) 11, true)));
        enumMap.put(e.GUID, new bw("guid", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.CHECKSUM, new bw("checksum", (byte) 1, new bx((byte) 11)));
        enumMap.put(e.CODEX, new bw("codex", (byte) 2, new bx((byte) 8)));
        Map<e, bw> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        k = mapUnmodifiableMap;
        bw.a(ba.class, mapUnmodifiableMap);
    }

    public ba() {
        this.f24093C = (byte) 0;
        this.f24094D = new e[]{e.CODEX};
    }

    public String A() {
        return this.f24102i;
    }

    public void B() {
        this.f24102i = null;
    }

    public boolean C() {
        return this.f24102i != null;
    }

    public int D() {
        return this.j;
    }

    public void E() {
        this.f24093C = bh.b(this.f24093C, 3);
    }

    public boolean F() {
        return bh.a(this.f24093C, 3);
    }

    public void G() throws bq {
        if (this.f24095a == null) {
            throw new ck("Required field 'version' was not present! Struct: " + toString());
        }
        if (this.f24096b == null) {
            throw new ck("Required field 'address' was not present! Struct: " + toString());
        }
        if (this.c == null) {
            throw new ck("Required field 'signature' was not present! Struct: " + toString());
        }
        if (this.f24100g == null) {
            throw new ck("Required field 'entity' was not present! Struct: " + toString());
        }
        if (this.f24101h == null) {
            throw new ck("Required field 'guid' was not present! Struct: " + toString());
        }
        if (this.f24102i != null) {
            return;
        }
        throw new ck("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ba deepCopy() {
        return new ba(this);
    }

    public String b() {
        return this.f24095a;
    }

    public void c() {
        this.f24095a = null;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void clear() {
        this.f24095a = null;
        this.f24096b = null;
        this.c = null;
        d(false);
        this.f24097d = 0;
        e(false);
        this.f24098e = 0;
        f(false);
        this.f24099f = 0;
        this.f24100g = null;
        this.f24101h = null;
        this.f24102i = null;
        j(false);
        this.j = 0;
    }

    public boolean d() {
        return this.f24095a != null;
    }

    public String e() {
        return this.f24096b;
    }

    public void f() {
        this.f24096b = null;
    }

    public boolean g() {
        return this.f24096b != null;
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

    public int k() {
        return this.f24097d;
    }

    public void l() {
        this.f24093C = bh.b(this.f24093C, 0);
    }

    public boolean m() {
        return bh.a(this.f24093C, 0);
    }

    public int n() {
        return this.f24098e;
    }

    public void o() {
        this.f24093C = bh.b(this.f24093C, 1);
    }

    public boolean p() {
        return bh.a(this.f24093C, 1);
    }

    public int q() {
        return this.f24099f;
    }

    public void r() {
        this.f24093C = bh.b(this.f24093C, 2);
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        x.get(cjVar.D()).b().b(cjVar, this);
    }

    public boolean s() {
        return bh.a(this.f24093C, 2);
    }

    public byte[] t() {
        a(bl.c(this.f24100g));
        ByteBuffer byteBuffer = this.f24100g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UMEnvelope(");
        sb2.append("version:");
        String str = this.f24095a;
        if (str == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("address:");
        String str2 = this.f24096b;
        if (str2 == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("signature:");
        String str3 = this.c;
        if (str3 == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("serial_num:");
        sb2.append(this.f24097d);
        sb2.append(", ");
        sb2.append("ts_secs:");
        sb2.append(this.f24098e);
        sb2.append(", ");
        sb2.append("length:");
        sb2.append(this.f24099f);
        sb2.append(", ");
        sb2.append("entity:");
        ByteBuffer byteBuffer = this.f24100g;
        if (byteBuffer == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            bl.a(byteBuffer, sb2);
        }
        sb2.append(", ");
        sb2.append("guid:");
        String str4 = this.f24101h;
        if (str4 == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str4);
        }
        sb2.append(", ");
        sb2.append("checksum:");
        String str5 = this.f24102i;
        if (str5 == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            sb2.append(str5);
        }
        if (F()) {
            sb2.append(", ");
            sb2.append("codex:");
            sb2.append(this.j);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public ByteBuffer u() {
        return this.f24100g;
    }

    public void v() {
        this.f24100g = null;
    }

    public boolean w() {
        return this.f24100g != null;
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        x.get(cjVar.D()).b().a(cjVar, this);
    }

    public String x() {
        return this.f24101h;
    }

    public void y() {
        this.f24101h = null;
    }

    public boolean z() {
        return this.f24101h != null;
    }

    public ba a(String str) {
        this.f24095a = str;
        return this;
    }

    public ba b(String str) {
        this.f24096b = str;
        return this;
    }

    public ba c(String str) {
        this.c = str;
        return this;
    }

    public void d(boolean z10) {
        this.f24093C = bh.a(this.f24093C, 0, z10);
    }

    public void e(boolean z10) {
        this.f24093C = bh.a(this.f24093C, 1, z10);
    }

    public void f(boolean z10) {
        this.f24093C = bh.a(this.f24093C, 2, z10);
    }

    public void g(boolean z10) {
        if (z10) {
            return;
        }
        this.f24100g = null;
    }

    public void h(boolean z10) {
        if (z10) {
            return;
        }
        this.f24101h = null;
    }

    public void i(boolean z10) {
        if (z10) {
            return;
        }
        this.f24102i = null;
    }

    public void j(boolean z10) {
        this.f24093C = bh.a(this.f24093C, 3, z10);
    }

    public void a(boolean z10) {
        if (z10) {
            return;
        }
        this.f24095a = null;
    }

    public void b(boolean z10) {
        if (z10) {
            return;
        }
        this.f24096b = null;
    }

    public void c(boolean z10) {
        if (z10) {
            return;
        }
        this.c = null;
    }

    public ba d(String str) {
        this.f24101h = str;
        return this;
    }

    public ba e(String str) {
        this.f24102i = str;
        return this;
    }

    public ba(String str, String str2, String str3, int i3, int i10, int i11, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f24095a = str;
        this.f24096b = str2;
        this.c = str3;
        this.f24097d = i3;
        d(true);
        this.f24098e = i10;
        e(true);
        this.f24099f = i11;
        f(true);
        this.f24100g = byteBuffer;
        this.f24101h = str4;
        this.f24102i = str5;
    }

    public ba a(int i3) {
        this.f24097d = i3;
        d(true);
        return this;
    }

    public ba b(int i3) {
        this.f24098e = i3;
        e(true);
        return this;
    }

    public ba c(int i3) {
        this.f24099f = i3;
        f(true);
        return this;
    }

    public ba d(int i3) {
        this.j = i3;
        j(true);
        return this;
    }

    @Override // com.quick.qt.analytics.pro.bk
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    public ba a(byte[] bArr) {
        a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    public ba a(ByteBuffer byteBuffer) {
        this.f24100g = byteBuffer;
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cd(new cv(objectOutputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum e implements br {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, "signature"),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");

        private static final Map<String, e> k = new HashMap();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final short f24112l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f24113m;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                k.put(eVar.b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f24112l = s10;
            this.f24113m = str;
        }

        public static e a(int i3) {
            switch (i3) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(d1.m(i3, "Field ", " doesn't exist!"));
        }

        @Override // com.quick.qt.analytics.pro.br
        public String b() {
            return this.f24113m;
        }

        public static e a(String str) {
            return k.get(str);
        }

        @Override // com.quick.qt.analytics.pro.br
        public short a() {
            return this.f24112l;
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f24093C = (byte) 0;
            read(new cd(new cv(objectInputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public ba(ba baVar) {
        this.f24093C = (byte) 0;
        this.f24094D = new e[]{e.CODEX};
        this.f24093C = baVar.f24093C;
        if (baVar.d()) {
            this.f24095a = baVar.f24095a;
        }
        if (baVar.g()) {
            this.f24096b = baVar.f24096b;
        }
        if (baVar.j()) {
            this.c = baVar.c;
        }
        this.f24097d = baVar.f24097d;
        this.f24098e = baVar.f24098e;
        this.f24099f = baVar.f24099f;
        if (baVar.w()) {
            this.f24100g = bl.d(baVar.f24100g);
        }
        if (baVar.z()) {
            this.f24101h = baVar.f24101h;
        }
        if (baVar.C()) {
            this.f24102i = baVar.f24102i;
        }
        this.j = baVar.j;
    }
}
