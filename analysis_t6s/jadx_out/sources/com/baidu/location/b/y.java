package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f16409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16410b = 0;
    private long c = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static y f16411a = new y();
    }

    public class b extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16414d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f16415e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f16412a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16413b = 0;

        public b() {
            this.k = new HashMap();
        }

        public void a(String str, long j) {
            if (this.f16414d) {
                return;
            }
            this.f16414d = true;
            this.f16415e = str;
            this.f16413b = j;
            ExecutorService executorServiceC = x.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, "https://ofloc.map.baidu.com/locnu");
            } else {
                e("https://ofloc.map.baidu.com/locnu");
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            String strC = com.baidu.location.e.b.a().c();
            if (strC != null) {
                StringBuilder sbR = D0.c.r(strC, "&gnsst=");
                sbR.append(this.f16413b);
                strC = sbR.toString();
            }
            String strA = n.a().a(strC);
            boolean zIsEmpty = TextUtils.isEmpty(strA);
            String strReplaceAll = TmpConstant.GROUP_ROLE_UNKNOWN;
            String strReplaceAll2 = !zIsEmpty ? strA.trim().replaceAll("\r|\n", "") : TmpConstant.GROUP_ROLE_UNKNOWN;
            String strA2 = n.a().a(this.f16415e);
            if (!TextUtils.isEmpty(strA2)) {
                strReplaceAll = strA2.trim().replaceAll("\r|\n", "");
            }
            try {
                this.k.put("info", URLEncoder.encode(strReplaceAll2, "utf-8"));
                this.k.put("enl", URLEncoder.encode(strReplaceAll, "utf-8"));
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            if (z10 && this.j != null) {
                try {
                    new JSONObject(this.j);
                    this.f16412a = true;
                } catch (Throwable unused) {
                }
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
            this.f16414d = false;
        }

        public boolean a() {
            return this.f16414d;
        }
    }

    public static y a() {
        return a.f16411a;
    }

    public void b() {
        ArrayList<String> arrayListB;
        if (this.f16410b == 0 || Math.abs(System.currentTimeMillis() - this.f16410b) >= 20000) {
            return;
        }
        if (this.f16409a == null) {
            this.f16409a = new b();
        }
        b bVar = this.f16409a;
        if (bVar == null || bVar.a() || (arrayListB = t.a().b()) == null || arrayListB.size() <= 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayListB.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            i3++;
            if (i3 != arrayListB.size()) {
                stringBuffer.append(";");
            }
        }
        this.f16409a.a(stringBuffer.toString(), this.c);
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j) {
        t.a().a(gnssNavigationMessage, j);
        this.f16410b = System.currentTimeMillis();
        this.c = j;
    }
}
