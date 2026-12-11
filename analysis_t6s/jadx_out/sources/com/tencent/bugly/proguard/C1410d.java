package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class C1410d extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected HashMap<String, byte[]> f26697e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<String, Object> f26699g = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    C1417k f26698f = new C1417k();

    private void c(String str, Object obj) {
        this.f26699g.put(str, obj);
    }

    public final void a(String str) {
        this.c = str;
    }

    public void b() {
        this.f26697e = new HashMap<>();
    }

    @Override // com.tencent.bugly.proguard.c0
    public <T> void a(String str, T t3) {
        if (this.f26697e == null) {
            super.a(str, t3);
            return;
        }
        if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        }
        if (t3 == null) {
            throw new IllegalArgumentException("put value can not is null");
        }
        if (t3 instanceof Set) {
            throw new IllegalArgumentException("can not support Set");
        }
        C1418l c1418l = new C1418l();
        c1418l.a(this.c);
        c1418l.a(t3, 0);
        this.f26697e.put(str, C1420n.a(c1418l.f26731a));
    }

    public final <T> T b(String str, T t3) throws C1408b {
        HashMap<String, byte[]> map = this.f26697e;
        if (map != null) {
            if (!map.containsKey(str)) {
                return null;
            }
            if (this.f26699g.containsKey(str)) {
                return (T) this.f26699g.get(str);
            }
            try {
                this.f26698f.a(this.f26697e.get(str));
                this.f26698f.a(this.c);
                T t8 = (T) this.f26698f.a((Object) t3, 0, true);
                if (t8 == null) {
                    return t8;
                }
                c(str, t8);
                return t8;
            } catch (Exception e10) {
                throw new C1408b(e10);
            }
        }
        if (!this.f26693a.containsKey(str)) {
            return null;
        }
        if (this.f26699g.containsKey(str)) {
            return (T) this.f26699g.get(str);
        }
        byte[] value = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.f26693a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            next.getKey();
            value = next.getValue();
        }
        try {
            this.f26698f.a(value);
            this.f26698f.a(this.c);
            T t10 = (T) this.f26698f.a((Object) t3, 0, true);
            c(str, t10);
            return t10;
        } catch (Exception e11) {
            throw new C1408b(e11);
        }
    }

    public byte[] a() {
        if (this.f26697e != null) {
            C1418l c1418l = new C1418l(0);
            c1418l.a(this.c);
            c1418l.a((Map) this.f26697e, 0);
            return C1420n.a(c1418l.f26731a);
        }
        C1418l c1418l2 = new C1418l(0);
        c1418l2.a(this.c);
        c1418l2.a((Map) this.f26693a, 0);
        return C1420n.a(c1418l2.f26731a);
    }

    @Override // com.tencent.bugly.proguard.c0
    public void a(byte[] bArr) {
        try {
            super.a(bArr);
        } catch (Exception unused) {
            this.f26698f.a(bArr);
            this.f26698f.a(this.c);
            HashMap map = new HashMap(1);
            map.put("", new byte[0]);
            this.f26697e = this.f26698f.a((Map) map, 0, false);
        }
    }
}
