package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.io.BufferedReader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f26740e = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f26741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f26742b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26743d;

    public r(Context context, boolean z10) {
        this.f26741a = context;
        this.f26743d = z10;
    }

    private static void b(List<UserInfoBean> list, List<UserInfoBean> list2) {
        Iterator<UserInfoBean> it = list.iterator();
        while (it.hasNext()) {
            UserInfoBean next = it.next();
            if (next.f26248f != -1) {
                it.remove();
                if (next.f26247e < ap.b()) {
                    list2.add(next);
                }
            }
        }
    }

    public final void a(int i3, boolean z10) {
        ac acVarA = ac.a();
        if (acVarA != null && !acVarA.c().f26267g && i3 != 1 && i3 != 3) {
            al.e("UserInfo is disable", new Object[0]);
            return;
        }
        if (i3 == 1 || i3 == 3) {
            this.c++;
        }
        aa aaVarA = aa.a(this.f26741a);
        UserInfoBean userInfoBean = new UserInfoBean();
        userInfoBean.f26245b = i3;
        userInfoBean.c = aaVarA.f26395d;
        userInfoBean.f26246d = aaVarA.f();
        userInfoBean.f26247e = System.currentTimeMillis();
        userInfoBean.f26248f = -1L;
        userInfoBean.f26254n = aaVarA.f26404o;
        userInfoBean.f26255o = i3 == 1 ? 1 : 0;
        userInfoBean.f26252l = aaVarA.a();
        userInfoBean.f26253m = aaVarA.f26412y;
        userInfoBean.f26249g = aaVarA.f26413z;
        userInfoBean.f26250h = aaVarA.f26366A;
        userInfoBean.f26251i = aaVarA.f26367B;
        userInfoBean.k = aaVarA.f26368C;
        userInfoBean.f26258r = aaVarA.t();
        userInfoBean.f26259s = aaVarA.y();
        userInfoBean.f26256p = aaVarA.z();
        userInfoBean.f26257q = aaVarA.x;
        ak.a().a(new J4.c(this, 1, userInfoBean, z10), 0L);
    }

    public final void b() {
        ak akVarA = ak.a();
        if (akVarA != null) {
            akVarA.a(new d0(this, 0));
        }
    }

    private static void b(List<UserInfoBean> list) {
        if (list.size() == 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i3 = 0; i3 < list.size() && i3 < 50; i3++) {
            UserInfoBean userInfoBean = list.get(i3);
            sb2.append(" or _id = ");
            sb2.append(userInfoBean.f26244a);
        }
        String string = sb2.toString();
        if (string.length() > 0) {
            string = string.substring(4);
        }
        sb2.setLength(0);
        try {
            al.c("[Database] deleted %s data %d", "t_ui", Integer.valueOf(C1428w.a().a("t_ui", string)));
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private static ContentValues b(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j = userInfoBean.f26244a;
            if (j > 0) {
                contentValues.put(com.quick.qt.analytics.pro.bd.f24126d, Long.valueOf(j));
            }
            contentValues.put("_tm", Long.valueOf(userInfoBean.f26247e));
            contentValues.put("_ut", Long.valueOf(userInfoBean.f26248f));
            contentValues.put(com.quick.qt.analytics.pro.bd.f24127e, Integer.valueOf(userInfoBean.f26245b));
            contentValues.put("_pc", userInfoBean.c);
            contentValues.put("_dt", ap.a(userInfoBean));
            return contentValues;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public final void a(long j) {
        ak.a().a(new e0(j, 0, this), j);
    }

    public final void a() {
        this.f26742b = ap.b() + 86400000;
        ak.a().a(new d0(this, 1), (this.f26742b - System.currentTimeMillis()) + 5000);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r1
  0x0074: PHI (r1v2 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:25:0x006a, B:36:0x0087] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    private boolean b(boolean z10) {
        boolean z11 = true;
        if (!f26740e) {
            return true;
        }
        File file = new File(this.f26741a.getFilesDir(), "bugly_last_us_up_tm");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z10) {
            am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
            return true;
        }
        if (!file.exists()) {
            am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
        } else {
            BufferedReader bufferedReaderA = ap.a(file);
            if (bufferedReaderA != null) {
                try {
                    long jLongValue = Long.valueOf(bufferedReaderA.readLine().trim()).longValue();
                    if (jCurrentTimeMillis < jLongValue || jCurrentTimeMillis - jLongValue > 86400000 || jCurrentTimeMillis - jLongValue >= 300000) {
                        am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
                    } else {
                        z11 = false;
                    }
                    if (bufferedReaderA != null) {
                    }
                } catch (Throwable th) {
                    try {
                        al.b(th);
                        am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
                    } finally {
                        try {
                            bufferedReaderA.close();
                        } catch (Exception e10) {
                            al.a(e10);
                        }
                    }
                }
            } else if (bufferedReaderA != null) {
            }
        }
        return z11;
    }

    private static void a(List<UserInfoBean> list, List<UserInfoBean> list2) {
        int size = list.size() - 20;
        if (size > 0) {
            int i3 = 0;
            while (i3 < list.size() - 1) {
                int i10 = i3 + 1;
                for (int i11 = i10; i11 < list.size(); i11++) {
                    if (list.get(i3).f26247e > list.get(i11).f26247e) {
                        UserInfoBean userInfoBean = list.get(i3);
                        list.set(i3, list.get(i11));
                        list.set(i11, userInfoBean);
                    }
                }
                i3 = i10;
            }
            for (int i12 = 0; i12 < size; i12++) {
                list2.add(list.get(i12));
            }
        }
    }

    private static int a(List<UserInfoBean> list) {
        int i3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = 0;
        for (UserInfoBean userInfoBean : list) {
            if (userInfoBean.f26247e > jCurrentTimeMillis - 600000 && ((i3 = userInfoBean.f26245b) == 1 || i3 == 4 || i3 == 3)) {
                i10++;
            }
        }
        return i10;
    }

    private void a(List<UserInfoBean> list, boolean z10) {
        aa aaVarB;
        if (!b(z10)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (UserInfoBean userInfoBean : list) {
                userInfoBean.f26248f = jCurrentTimeMillis;
                a(userInfoBean, true);
            }
            al.d("uploadCheck failed", new Object[0]);
            return;
        }
        int i3 = this.c == 1 ? 1 : 2;
        bv bvVar = null;
        if (list != null && list.size() != 0 && (aaVarB = aa.b()) != null) {
            aaVarB.o();
            bv bvVar2 = new bv();
            bvVar2.f26690b = aaVarB.f26395d;
            bvVar2.c = aaVarB.g();
            ArrayList<bu> arrayList = new ArrayList<>();
            Iterator<UserInfoBean> it = list.iterator();
            while (it.hasNext()) {
                bu buVarA = ae.a(it.next());
                if (buVarA != null) {
                    arrayList.add(buVarA);
                }
            }
            bvVar2.f26691d = arrayList;
            HashMap map = new HashMap();
            bvVar2.f26692e = map;
            map.put("A7", "");
            bvVar2.f26692e.put("A6", aa.n());
            bvVar2.f26692e.put("A5", aaVarB.m());
            Map<String, String> map2 = bvVar2.f26692e;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aaVarB.k());
            map2.put("A2", sb2.toString());
            Map<String, String> map3 = bvVar2.f26692e;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(aaVarB.k());
            map3.put("A1", sb3.toString());
            bvVar2.f26692e.put("A24", aaVarB.k);
            Map<String, String> map4 = bvVar2.f26692e;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(aaVarB.l());
            map4.put("A17", sb4.toString());
            bvVar2.f26692e.put("A15", aaVarB.q());
            Map<String, String> map5 = bvVar2.f26692e;
            StringBuilder sb5 = new StringBuilder();
            sb5.append(aaVarB.r());
            map5.put("A13", sb5.toString());
            bvVar2.f26692e.put("F08", aaVarB.f26370E);
            bvVar2.f26692e.put("F09", aaVarB.f26371F);
            Map<String, String> mapY = aaVarB.y();
            if (mapY != null && mapY.size() > 0) {
                for (Map.Entry<String, String> entry : mapY.entrySet()) {
                    bvVar2.f26692e.put("C04_" + entry.getKey(), entry.getValue());
                }
            }
            if (i3 == 1) {
                bvVar2.f26689a = (byte) 1;
            } else if (i3 != 2) {
                al.e("unknown up type %d ", Integer.valueOf(i3));
            } else {
                bvVar2.f26689a = (byte) 2;
            }
            bvVar = bvVar2;
        }
        if (bvVar == null) {
            al.d("[UserInfo] Failed to create UserInfoPackage.", new Object[0]);
            return;
        }
        byte[] bArrA = ae.a((AbstractC1419m) bvVar);
        if (bArrA == null) {
            al.d("[UserInfo] Failed to encode data.", new Object[0]);
            return;
        }
        bq bqVarA = ae.a(this.f26741a, 840, bArrA);
        if (bqVarA == null) {
            al.d("[UserInfo] Request package is null.", new Object[0]);
            return;
        }
        ai.a().a(1001, bqVarA, ac.a().c().f26275q, StrategyBean.f26262a, new com.bumptech.glide.load.resource.bitmap.y(this, 11, list, false), this.c == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(UserInfoBean userInfoBean, boolean z10) {
        List<UserInfoBean> listA;
        if (userInfoBean == null) {
            return;
        }
        if (!z10 && userInfoBean.f26245b != 1 && (listA = a(aa.a(this.f26741a).f26395d)) != null && listA.size() >= 20) {
            al.a("[UserInfo] There are too many user info in local: %d", Integer.valueOf(listA.size()));
            return;
        }
        long jA = C1428w.a().a("t_ui", b(userInfoBean), (InterfaceC1427v) null);
        if (jA >= 0) {
            al.c("[Database] insert %s success with ID: %d", "t_ui", Long.valueOf(jA));
            userInfoBean.f26244a = jA;
        }
    }

    public static List<UserInfoBean> a(String str) {
        Cursor cursorA;
        String str2;
        try {
            if (ap.b(str)) {
                str2 = null;
            } else {
                str2 = "_pc = '" + str + "'";
            }
            cursorA = C1428w.a().a("t_ui", (String[]) null, str2);
            if (cursorA == null) {
                if (cursorA != null) {
                    cursorA.close();
                }
                return null;
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                while (cursorA.moveToNext()) {
                    UserInfoBean userInfoBeanA = a(cursorA);
                    if (userInfoBeanA != null) {
                        arrayList.add(userInfoBeanA);
                    } else {
                        try {
                            long j = cursorA.getLong(cursorA.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
                            sb2.append(" or _id = ");
                            sb2.append(j);
                        } catch (Throwable unused) {
                            al.d("[Database] unknown id.", new Object[0]);
                        }
                    }
                }
                String string = sb2.toString();
                if (string.length() > 0) {
                    al.d("[Database] deleted %s error data %d", "t_ui", Integer.valueOf(C1428w.a().a("t_ui", string.substring(4))));
                }
                cursorA.close();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                try {
                    if (!al.a(th)) {
                        th.printStackTrace();
                    }
                    return null;
                } finally {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorA = null;
        }
    }

    private static UserInfoBean a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
            UserInfoBean userInfoBean = (UserInfoBean) ap.a(blob, UserInfoBean.CREATOR);
            if (userInfoBean == null) {
                return userInfoBean;
            }
            userInfoBean.f26244a = j;
            return userInfoBean;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z10) {
        ai aiVarA;
        ac acVarA;
        if (this.f26743d && (aiVarA = ai.a()) != null && (acVarA = ac.a()) != null && (!acVarA.b() || aiVarA.b(1001))) {
            String str = aa.a(this.f26741a).f26395d;
            ArrayList arrayList = new ArrayList();
            List<UserInfoBean> listA = a(str);
            boolean z11 = true;
            if (listA != null) {
                a(listA, arrayList);
                b(listA, arrayList);
                int iA = a(listA);
                if (iA > 15) {
                    al.d("[UserInfo] Upload user info too many times in 10 min: %d", Integer.valueOf(iA));
                    z11 = false;
                }
            } else {
                listA = new ArrayList<>();
            }
            if (arrayList.size() > 0) {
                b(arrayList);
            }
            if (z11 && listA.size() != 0) {
                al.c("[UserInfo] Upload user info(size: %d)", Integer.valueOf(listA.size()));
                a(listA, z10);
                return;
            }
            al.c("[UserInfo] There is no user info in local database.", new Object[0]);
        }
    }

    public static /* synthetic */ void a(UserInfoBean userInfoBean) {
        aa aaVarB;
        if (userInfoBean == null || (aaVarB = aa.b()) == null) {
            return;
        }
        userInfoBean.j = aaVarB.d();
    }
}
