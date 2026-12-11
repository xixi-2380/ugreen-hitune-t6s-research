package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import androidx.appcompat.widget.d1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SimpleDateFormat f26427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ad f26428b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ag f26429a = new ag(0);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f26430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f26431b;
        public String c;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SLAData{uuid='");
            sb2.append(this.f26430a);
            sb2.append("', time=");
            sb2.append(this.f26431b);
            sb2.append(", data='");
            return d1.p(this.c, "'}", sb2);
        }
    }

    public /* synthetic */ ag(byte b10) {
        this();
    }

    public static void c(List<b> list) {
        if (list == null || list.isEmpty()) {
            al.c("sla batch report data is empty", new Object[0]);
            return;
        }
        al.c("sla batch report list size:%s", Integer.valueOf(list.size()));
        if (list.size() > 30) {
            list = list.subList(0, 29);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c);
        }
        Pair<Integer, String> pairA = ad.a(arrayList);
        al.c("sla batch report result, rspCode:%s rspMsg:%s", pairA.first, pairA.second);
        if (((Integer) pairA.first).intValue() == 200) {
            d(list);
        }
    }

    public static void d(List<b> list) {
        if (list == null || list.isEmpty()) {
            al.c("sla batch delete list is null", new Object[0]);
            return;
        }
        al.c("sla batch delete list size:%s", Integer.valueOf(list.size()));
        try {
            String str = "_id in (" + a(",", list) + ")";
            al.c("sla batch delete where:%s", str);
            C1428w.a().a("t_sla", str);
        } catch (Throwable th) {
            al.b(th);
        }
    }

    private static void e(List<b> list) {
        for (b bVar : list) {
            al.c("sla save id:%s time:%s msg:%s", bVar.f26430a, Long.valueOf(bVar.f26431b), bVar.c);
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(com.quick.qt.analytics.pro.bd.f24126d, bVar.f26430a);
                contentValues.put("_tm", Long.valueOf(bVar.f26431b));
                contentValues.put("_dt", bVar.c);
                C1428w.a().a("t_sla", contentValues, (InterfaceC1427v) null);
            } catch (Throwable th) {
                al.b(th);
            }
        }
    }

    public final void a(List<c> list) {
        if (list == null || list.isEmpty()) {
            al.d("sla batch report event is null", new Object[0]);
            return;
        }
        al.c("sla batch report event size:%s", Integer.valueOf(list.size()));
        ArrayList arrayList = new ArrayList();
        Iterator<c> it = list.iterator();
        while (it.hasNext()) {
            b bVarB = b(it.next());
            if (bVarB != null) {
                arrayList.add(bVarB);
            }
        }
        e(arrayList);
        b(arrayList);
    }

    public final void b(List<b> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ak.a().a(new B4.z(list, 26));
        } else {
            c(list);
        }
    }

    private ag() {
        this.f26427a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.US);
        this.f26428b = new ad();
    }

    private b b(c cVar) {
        if (cVar != null && !TextUtils.isEmpty(cVar.f26433b)) {
            aa aaVarB = aa.b();
            if (aaVarB == null) {
                al.d("sla convert failed because ComInfoManager is null", new Object[0]);
                return null;
            }
            StringBuilder sb2 = new StringBuilder("&app_version=");
            sb2.append(aaVarB.f26404o);
            sb2.append("&app_name=");
            sb2.append(aaVarB.f26406q);
            sb2.append("&app_bundle_id=");
            sb2.append(aaVarB.c);
            sb2.append("&client_type=android&user_id=");
            sb2.append(aaVarB.f());
            sb2.append("&sdk_version=");
            sb2.append(aaVarB.f26399h);
            sb2.append("&event_code=");
            sb2.append(cVar.f26433b);
            sb2.append("&event_result=");
            sb2.append(cVar.f26434d ? 1 : 0);
            sb2.append("&event_time=");
            sb2.append(this.f26427a.format(new Date(cVar.c)));
            sb2.append("&event_cost=");
            sb2.append(cVar.f26435e);
            sb2.append("&device_id=");
            sb2.append(aaVarB.g());
            sb2.append("&debug=");
            sb2.append(aaVarB.f26369D ? 1 : 0);
            sb2.append("&param_0=");
            sb2.append(cVar.f26436f);
            sb2.append("&param_1=");
            sb2.append(cVar.f26432a);
            sb2.append("&param_2=");
            sb2.append(aaVarB.f26378M ? "rqd" : "ext");
            sb2.append("&param_4=");
            sb2.append(aaVarB.e());
            String string = sb2.toString();
            if (!TextUtils.isEmpty(cVar.f26437g)) {
                StringBuilder sbR = D0.c.r(string, "&param_3=");
                sbR.append(cVar.f26437g);
                string = sbR.toString();
            }
            al.c("sla convert eventId:%s eventType:%s, eventTime:%s success:%s cost:%s from:%s uploadMsg:", cVar.f26432a, cVar.f26433b, Long.valueOf(cVar.c), Boolean.valueOf(cVar.f26434d), Long.valueOf(cVar.f26435e), cVar.f26436f, cVar.f26437g);
            String str = cVar.f26432a + "-" + cVar.f26433b;
            b bVar = new b();
            bVar.f26430a = str;
            bVar.f26431b = cVar.c;
            bVar.c = string;
            return bVar;
        }
        al.d("sla convert event is null", new Object[0]);
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f26432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f26433b;
        long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f26434d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f26435e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f26436f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f26437g;

        public c(String str, String str2, long j, boolean z10, long j2, String str3, String str4) {
            this.f26432a = str;
            this.f26433b = str2;
            this.c = j;
            this.f26434d = z10;
            this.f26435e = j2;
            this.f26436f = str3;
            this.f26437g = str4;
        }

        public c() {
        }
    }

    private static String a(String str, Iterable<b> iterable) {
        Iterator<b> it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("'");
        sb2.append(it.next().f26430a);
        sb2.append("'");
        while (it.hasNext()) {
            sb2.append(str);
            sb2.append("'");
            sb2.append(it.next().f26430a);
            sb2.append("'");
        }
        return sb2.toString();
    }

    public static List<b> a() {
        Cursor cursorA = C1428w.a().a("t_sla", new String[]{com.quick.qt.analytics.pro.bd.f24126d, "_tm", "_dt"}, (String) null, "_tm", "30");
        if (cursorA == null) {
            return null;
        }
        if (cursorA.getCount() <= 0) {
            cursorA.close();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            try {
                b bVar = new b();
                bVar.f26430a = cursorA.getString(cursorA.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
                bVar.f26431b = cursorA.getLong(cursorA.getColumnIndex("_tm"));
                bVar.c = cursorA.getString(cursorA.getColumnIndex("_dt"));
                al.c(bVar.toString(), new Object[0]);
                arrayList.add(bVar);
            } catch (Throwable th) {
                try {
                    al.b(th);
                    return arrayList;
                } finally {
                    cursorA.close();
                }
            }
        }
        cursorA.close();
        return arrayList;
    }

    public final void a(c cVar) {
        if (TextUtils.isEmpty(cVar.f26433b)) {
            al.d("sla report event is null", new Object[0]);
        } else {
            al.c("sla report single event", new Object[0]);
            a(Collections.singletonList(cVar));
        }
    }
}
