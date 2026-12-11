package com.tencent.bugly.proguard;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1411e extends C1410d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static HashMap<String, byte[]> f26702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static HashMap<String, HashMap<String, byte[]>> f26703i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected C1413g f26704g;
    private int j;

    public C1411e() {
        C1413g c1413g = new C1413g();
        this.f26704g = c1413g;
        this.j = 0;
        c1413g.f26711a = (short) 2;
    }

    @Override // com.tencent.bugly.proguard.C1410d, com.tencent.bugly.proguard.c0
    public final <T> void a(String str, T t3) {
        if (str.startsWith(".")) {
            throw new IllegalArgumentException("put name can not startwith . , now is ".concat(str));
        }
        super.a(str, t3);
    }

    @Override // com.tencent.bugly.proguard.C1410d
    public final void b() {
        super.b();
        this.f26704g.f26711a = (short) 3;
    }

    public final void c(String str) {
        this.f26704g.f26715f = str;
    }

    public final void c() {
        this.f26704g.f26713d = 1;
    }

    public final void b(String str) {
        this.f26704g.f26714e = str;
    }

    @Override // com.tencent.bugly.proguard.C1410d
    public final byte[] a() {
        C1413g c1413g = this.f26704g;
        if (c1413g.f26711a == 2) {
            if (!c1413g.f26714e.equals("")) {
                if (this.f26704g.f26715f.equals("")) {
                    throw new IllegalArgumentException("funcName can not is null");
                }
            } else {
                throw new IllegalArgumentException("servantName can not is null");
            }
        } else {
            if (c1413g.f26714e == null) {
                c1413g.f26714e = "";
            }
            if (c1413g.f26715f == null) {
                c1413g.f26715f = "";
            }
        }
        C1418l c1418l = new C1418l(0);
        c1418l.a(this.c);
        if (this.f26704g.f26711a == 2) {
            c1418l.a((Map) this.f26693a, 0);
        } else {
            c1418l.a((Map) ((C1410d) this).f26697e, 0);
        }
        this.f26704g.f26716g = C1420n.a(c1418l.f26731a);
        C1418l c1418l2 = new C1418l(0);
        c1418l2.a(this.c);
        this.f26704g.a(c1418l2);
        byte[] bArrA = C1420n.a(c1418l2.f26731a);
        int length = bArrA.length + 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length).put(bArrA).flip();
        return byteBufferAllocate.array();
    }

    @Override // com.tencent.bugly.proguard.C1410d, com.tencent.bugly.proguard.c0
    public final void a(byte[] bArr) {
        if (bArr.length >= 4) {
            try {
                C1417k c1417k = new C1417k(bArr, (byte) 0);
                c1417k.a(this.c);
                this.f26704g.a(c1417k);
                C1413g c1413g = this.f26704g;
                if (c1413g.f26711a == 3) {
                    C1417k c1417k2 = new C1417k(c1413g.f26716g);
                    c1417k2.a(this.c);
                    if (f26702h == null) {
                        HashMap<String, byte[]> map = new HashMap<>();
                        f26702h = map;
                        map.put("", new byte[0]);
                    }
                    ((C1410d) this).f26697e = c1417k2.a((Map) f26702h, 0, false);
                    return;
                }
                C1417k c1417k3 = new C1417k(c1413g.f26716g);
                c1417k3.a(this.c);
                if (f26703i == null) {
                    f26703i = new HashMap<>();
                    HashMap<String, byte[]> map2 = new HashMap<>();
                    map2.put("", new byte[0]);
                    f26703i.put("", map2);
                }
                this.f26693a = c1417k3.a((Map) f26703i, 0, false);
                this.f26694b = new HashMap<>();
                return;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
        throw new IllegalArgumentException("decode package must include size head");
    }
}
