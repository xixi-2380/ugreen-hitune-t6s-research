package com.baidu.bbalbscesium.b;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.bbalbscesium.h;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.baidu.bbalbscesium.b.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.baidu.bbalbscesium.f.a.C0082a f15777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f15778e;

    public class a {
        private long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h.a f15781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f15782e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f15784g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.baidu.bbalbscesium.g.b f15780b = new com.baidu.bbalbscesium.g.b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f15783f = true;

        public a() {
        }

        public long a() {
            return this.c;
        }

        public h.a b() {
            return this.f15781d;
        }

        public boolean a(PackageInfo packageInfo) {
            String strA = d.this.f15777d.a(new File(packageInfo.applicationInfo.dataDir)).a("pub.dat", true);
            this.f15783f = false;
            return a(strA);
        }

        private boolean a(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.c = jSONObject.getLong("pub_lst_ts");
                    this.f15781d = h.a(jSONObject.getString("pub_info"));
                    this.f15784g = jSONObject.getInt("d_form_ver");
                    this.f15782e = false;
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    public class b extends com.baidu.bbalbscesium.b.a.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15786b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f15787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f15788e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f15789f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private h.a f15790g;

        public b(String str) {
            super(d.this.f15777d, str);
        }

        public void a(a aVar) {
            a(aVar.b());
            b(aVar.a());
        }

        @Override // com.baidu.bbalbscesium.b.a.b
        public void b(JSONObject jSONObject) throws JSONException {
            jSONObject.put("pkg", this.c);
            jSONObject.put("last_fe_ts", this.f15787d);
            jSONObject.put("tar_pkg_lst_pub_ts", this.f15788e);
            jSONObject.put("info", this.f15790g.a());
            jSONObject.put("tar_pkg_lst_up_ts", this.f15789f);
            jSONObject.put("d_form_ver", 1);
        }

        public String c() {
            return this.c;
        }

        public h.a d() {
            return this.f15790g;
        }

        public long e() {
            return this.f15789f;
        }

        @Override // com.baidu.bbalbscesium.b.a.b
        public void a(JSONObject jSONObject) {
            this.c = jSONObject.getString("pkg");
            this.f15788e = jSONObject.getInt("tar_pkg_lst_pub_ts");
            this.f15787d = jSONObject.getLong("last_fe_ts");
            this.f15790g = h.a(jSONObject.getString("info"));
            this.f15789f = jSONObject.getLong("tar_pkg_lst_up_ts");
            this.f15786b = jSONObject.getInt("d_form_ver");
        }

        public boolean b(long j) {
            if (this.f15788e == j) {
                return false;
            }
            this.f15788e = j;
            a(true);
            return true;
        }

        public boolean c(long j) {
            if (this.f15789f == j) {
                return false;
            }
            this.f15789f = j;
            a(true);
            return true;
        }

        public boolean a(long j) {
            if (this.f15787d == j) {
                return false;
            }
            this.f15787d = j;
            a(true);
            return true;
        }

        public boolean a(h.a aVar) {
            if (aVar.equals(this.f15790g)) {
                return false;
            }
            this.f15790g = aVar;
            a(true);
            return true;
        }

        public boolean a(String str) {
            if (str.equals(this.c)) {
                return false;
            }
            this.c = str;
            a(true);
            return true;
        }
    }

    public d() {
        super("isc", 8000000L);
        this.f15778e = new a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[PHI: r2
  0x0041: PHI (r2v1 com.baidu.bbalbscesium.b.d$b) = (r2v0 com.baidu.bbalbscesium.b.d$b), (r2v2 com.baidu.bbalbscesium.b.d$b), (r2v2 com.baidu.bbalbscesium.b.d$b) binds: [B:11:0x001a, B:13:0x002c, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    @Override // com.baidu.bbalbscesium.b.a
    public com.baidu.bbalbscesium.b.a.e a(String str, com.baidu.bbalbscesium.b.a.d dVar) {
        PackageInfo packageInfo;
        a aVar;
        h.a aVarB;
        b bVar = null;
        try {
            packageInfo = this.f15763a.f15767a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return com.baidu.bbalbscesium.b.a.e.a(-2);
        }
        if (dVar.f15772a) {
            bVar = new b(str);
            bVar.a();
            if (str.equals(bVar.c()) && packageInfo.lastUpdateTime == bVar.e()) {
                aVarB = bVar.d();
            } else {
                aVar = new a();
                if (!aVar.a(packageInfo)) {
                    return com.baidu.bbalbscesium.b.a.e.a(-2);
                }
                if (dVar.f15772a && bVar != null) {
                    bVar.a(aVar);
                    bVar.a(System.currentTimeMillis());
                    bVar.c(packageInfo.lastUpdateTime);
                    bVar.a(str);
                    bVar.b();
                }
                aVarB = aVar.b();
            }
        } else {
            aVar = new a();
            if (!aVar.a(packageInfo)) {
                return com.baidu.bbalbscesium.b.a.e.a(-2);
            }
            if (dVar.f15772a) {
                bVar.a(aVar);
                bVar.a(System.currentTimeMillis());
                bVar.c(packageInfo.lastUpdateTime);
                bVar.a(str);
                bVar.b();
            }
            aVarB = aVar.b();
        }
        return com.baidu.bbalbscesium.b.a.e.a(aVarB);
    }

    @Override // com.baidu.bbalbscesium.b.a
    public void a(com.baidu.bbalbscesium.b.a.c cVar) {
        this.f15777d = this.f15764b.a("isc");
    }
}
