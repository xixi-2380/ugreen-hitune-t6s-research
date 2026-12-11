package com.baidu.bbalbscesium.a;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class h extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f15752f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Class<?> f15753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f15754b;
        private Method c;

        private a() {
            a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object b() {
            return this.f15753a.newInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long a(Object obj) throws e.a {
            try {
                return ((Long) this.c.invoke(obj, null)).longValue();
            } catch (Exception unused) {
                throw new e.a("");
            }
        }

        private void a() {
            try {
                this.f15753a = Class.forName(e.a(d.a()), true, Object.class.getClassLoader());
                String strA = e.a(d.b());
                Class<?> cls = this.f15753a;
                Class cls2 = Integer.TYPE;
                this.f15754b = e.a(cls, strA, new Class[]{byte[].class, cls2, cls2});
                this.c = e.a(this.f15753a, e.a(d.c()), null);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Object obj, byte[] bArr, int i3, int i10) throws e.a {
            try {
                this.f15754b.invoke(obj, bArr, Integer.valueOf(i3), Integer.valueOf(i10));
            } catch (Exception unused) {
                throw new e.a("");
            }
        }
    }

    public h(int i3, int i10) {
        this.f15748a = 1099511627775L;
        this.f15749b = 4;
        this.c = 32;
        this.f15750d = i3;
        this.f15751e = i10;
        this.f15752f = new a();
    }

    @Override // com.baidu.bbalbscesium.a.g
    public b a(byte[] bArr, int i3, int i10) {
        long jA;
        try {
            Object objB = this.f15752f.b();
            this.f15752f.a(objB, bArr, i3, i10);
            jA = this.f15752f.a(objB);
        } catch (Exception unused) {
            jA = 4294967295L;
        }
        return b.a(new long[]{jA});
    }
}
