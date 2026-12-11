package com.baidu.bbalbscesium.b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.bbalbscesium.h;
import java.util.Comparator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static Comparator<a> c = new com.baidu.bbalbscesium.b.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected C0080a f15763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.baidu.bbalbscesium.f.a.C0082a f15764b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f15765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f15766e;

    /* JADX INFO: renamed from: com.baidu.bbalbscesium.b.a$a, reason: collision with other inner class name */
    public static class C0080a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f15767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.baidu.bbalbscesium.f.a f15768b;
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.baidu.bbalbscesium.f.a.C0082a f15769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15770b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f15771d = true;

        public b(com.baidu.bbalbscesium.f.a.C0082a c0082a, String str) {
            this.f15769a = c0082a;
            this.f15770b = str;
            this.c = "target-pkg-" + Base64.encodeToString(str.getBytes(), 3);
        }

        public abstract void a(JSONObject jSONObject);

        public void a(boolean z10) {
            this.f15771d = z10;
        }

        public abstract void b(JSONObject jSONObject);

        public boolean b() {
            if (this.f15771d) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    b(jSONObject);
                    this.f15769a.a(this.c, jSONObject.toString(), true);
                    a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public boolean a() {
            String strA = this.f15769a.a(this.c, true);
            if (!TextUtils.isEmpty(strA)) {
                try {
                    a(new JSONObject(strA));
                    a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    public static class c {
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15772a;
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h.a f15773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15774b;
        public Exception c;

        public e(int i3, h.a aVar, Exception exc) {
            this.f15774b = i3;
            this.f15773a = aVar;
            this.c = exc;
        }

        public static e a(int i3) {
            return new e(i3, null, null);
        }

        public static e b() {
            return new e(-1, null, null);
        }

        public static e a(h.a aVar) {
            return new e(0, aVar, null);
        }

        public boolean a() {
            return this.f15774b == 0;
        }
    }

    public a(String str, long j) {
        this.f15765d = str;
        this.f15766e = j;
    }

    public abstract e a(String str, d dVar);

    public String a() {
        return this.f15765d;
    }

    public abstract void a(c cVar);

    public long b() {
        return this.f15766e;
    }

    public final void a(C0080a c0080a) {
        this.f15763a = c0080a;
        this.f15764b = c0080a.f15768b.b().a("cs");
    }
}
