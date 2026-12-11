package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import com.aliyun.alink.linksdk.alcs.api.utils.ErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f26496a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<Integer, Pair<String, String>> f26497h = new HashMap<Integer, Pair<String, String>>() { // from class: com.tencent.bugly.proguard.as.1
        {
            put(3, new Pair("203", "103"));
            put(7, new Pair("208", "108"));
            put(0, new Pair(ErrorCode.UNKNOWN_SUCCESS_CODE, "100"));
            put(1, new Pair("201", "101"));
            put(2, new Pair("202", "102"));
            put(4, new Pair("204", "104"));
            put(6, new Pair("206", "106"));
            put(5, new Pair("207", "107"));
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ArrayList<P> f26498i = new ArrayList<P>() { // from class: com.tencent.bugly.proguard.as.2
        {
            add(new Q(3));
            add(new S(7));
            add(new T(2));
            add(new U(0));
            add(new X(1));
            add(new Y(4));
            add(new V(5));
            add(new W(6));
        }
    };
    private static final Map<Integer, Integer> j = new HashMap<Integer, Integer>() { // from class: com.tencent.bugly.proguard.as.3
        {
            put(3, 4);
            put(7, 7);
            put(2, 1);
            put(0, 0);
            put(1, 2);
            put(4, 3);
            put(5, 5);
            put(6, 6);
        }
    };
    private static final Map<Integer, String> k = new HashMap<Integer, String>() { // from class: com.tencent.bugly.proguard.as.4
        {
            put(3, "BuglyAnrCrash");
            put(0, "BuglyJavaCrash");
            put(1, "BuglyNativeCrash");
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map<Integer, String> f26499l = new HashMap<Integer, String>() { // from class: com.tencent.bugly.proguard.as.5
        {
            put(3, "BuglyAnrCrashReport");
            put(0, "BuglyJavaCrashReport");
            put(1, "BuglyNativeCrashReport");
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f26500b;
    protected final ai c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final C1428w f26501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ac f26502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected aw f26503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected BuglyStrategy.a f26504g;

    public as(Context context, ai aiVar, C1428w c1428w, ac acVar, BuglyStrategy.a aVar) {
        f26496a = 1004;
        this.f26500b = context;
        this.c = aiVar;
        this.f26501d = c1428w;
        this.f26502e = acVar;
        this.f26504g = aVar;
        this.f26503f = null;
    }

    private static List<ar> a(List<ar> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (ar arVar : list) {
            if (arVar.f26493d && arVar.f26492b <= jCurrentTimeMillis - 86400000) {
                arrayList.add(arVar);
            }
        }
        return arrayList;
    }

    private static void b(CrashDetailBean crashDetailBean, List<ar> list) {
        StringBuilder sb2 = new StringBuilder(64);
        for (ar arVar : list) {
            if (!arVar.f26494e && !arVar.f26493d) {
                String str = crashDetailBean.f26321s;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(arVar.f26492b);
                if (!str.contains(sb3.toString())) {
                    crashDetailBean.f26322t++;
                    sb2.append(arVar.f26492b);
                    sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
            }
        }
        crashDetailBean.f26321s += sb2.toString();
    }

    private static ContentValues c(CrashDetailBean crashDetailBean) {
        if (crashDetailBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j2 = crashDetailBean.f26306a;
            if (j2 > 0) {
                contentValues.put(com.quick.qt.analytics.pro.bd.f24126d, Long.valueOf(j2));
            }
            contentValues.put("_tm", Long.valueOf(crashDetailBean.f26320r));
            contentValues.put("_s1", crashDetailBean.f26323u);
            contentValues.put("_up", Integer.valueOf(crashDetailBean.f26308d ? 1 : 0));
            contentValues.put("_me", Integer.valueOf(crashDetailBean.j ? 1 : 0));
            contentValues.put("_uc", Integer.valueOf(crashDetailBean.f26314l));
            contentValues.put("_dt", ap.a(crashDetailBean));
            return contentValues;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static void d(List<ar> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w("_id in (");
        Iterator<ar> it = list.iterator();
        while (it.hasNext()) {
            sbW.append(it.next().f26491a);
            sbW.append(",");
        }
        StringBuilder sb2 = new StringBuilder(sbW.substring(0, sbW.lastIndexOf(",")));
        sb2.append(")");
        String string = sb2.toString();
        sb2.setLength(0);
        try {
            al.c("deleted %s data %d", "t_cr", Integer.valueOf(C1428w.a().a("t_cr", string)));
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private static void e(List<CrashDetailBean> list) {
        try {
            if (list.size() == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (CrashDetailBean crashDetailBean : list) {
                sb2.append(" or _id = ");
                sb2.append(crashDetailBean.f26306a);
            }
            String string = sb2.toString();
            if (string.length() > 0) {
                string = string.substring(4);
            }
            sb2.setLength(0);
            al.c("deleted %s data %d", "t_cr", Integer.valueOf(C1428w.a().a("t_cr", string)));
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private static void b(List<ar> list) {
        List<CrashDetailBean> listC = c(list);
        if (listC == null || listC.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (CrashDetailBean crashDetailBean : listC) {
            String str = f26499l.get(Integer.valueOf(crashDetailBean.f26307b));
            if (!TextUtils.isEmpty(str)) {
                al.c("find expired data,crashId:%s eventType:%s", crashDetailBean.c, str);
                arrayList.add(new ag.c(crashDetailBean.c, str, crashDetailBean.f26320r, false, 0L, "expired", null));
            }
        }
        ag.a.f26429a.a(arrayList);
    }

    private static CrashDetailBean a(List<ar> list, CrashDetailBean crashDetailBean) {
        CrashDetailBean crashDetailBean2;
        List<CrashDetailBean> listC;
        if (list.isEmpty()) {
            return crashDetailBean;
        }
        ArrayList arrayList = new ArrayList(10);
        for (ar arVar : list) {
            if (arVar.f26494e) {
                arrayList.add(arVar);
            }
        }
        if (arrayList.isEmpty() || (listC = c(arrayList)) == null || listC.isEmpty()) {
            crashDetailBean2 = null;
        } else {
            Collections.sort(listC);
            crashDetailBean2 = listC.get(0);
            a(crashDetailBean2, listC);
        }
        if (crashDetailBean2 == null) {
            crashDetailBean.j = true;
            crashDetailBean.f26322t = 0;
            crashDetailBean.f26321s = "";
            crashDetailBean2 = crashDetailBean;
        }
        b(crashDetailBean2, list);
        if (crashDetailBean2.f26320r != crashDetailBean.f26320r) {
            String str = crashDetailBean2.f26321s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.f26320r);
            if (!str.contains(sb2.toString())) {
                crashDetailBean2.f26322t++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(crashDetailBean2.f26321s);
                crashDetailBean2.f26321s = D0.c.n(sb3, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, crashDetailBean.f26320r);
            }
        }
        return crashDetailBean2;
    }

    private static List<CrashDetailBean> c(List<ar> list) {
        Cursor cursorA;
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w("_id in (");
        Iterator<ar> it = list.iterator();
        while (it.hasNext()) {
            sbW.append(it.next().f26491a);
            sbW.append(",");
        }
        if (sbW.toString().contains(",")) {
            sbW = new StringBuilder(sbW.substring(0, sbW.lastIndexOf(",")));
        }
        sbW.append(")");
        String string = sbW.toString();
        sbW.setLength(0);
        try {
            cursorA = C1428w.a().a("t_cr", (String[]) null, string);
            if (cursorA == null) {
                if (cursorA != null) {
                    cursorA.close();
                }
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                sbW.append("_id in (");
                int i3 = 0;
                while (cursorA.moveToNext()) {
                    CrashDetailBean crashDetailBeanA = a(cursorA);
                    if (crashDetailBeanA != null) {
                        arrayList.add(crashDetailBeanA);
                    } else {
                        try {
                            sbW.append(cursorA.getLong(cursorA.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d)));
                            sbW.append(",");
                            i3++;
                        } catch (Throwable unused) {
                            al.d("unknown id!", new Object[0]);
                        }
                    }
                }
                if (sbW.toString().contains(",")) {
                    sbW = new StringBuilder(sbW.substring(0, sbW.lastIndexOf(",")));
                }
                sbW.append(")");
                String string2 = sbW.toString();
                if (i3 > 0) {
                    al.d("deleted %s illegal data %d", "t_cr", Integer.valueOf(C1428w.a().a("t_cr", string2)));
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

    private static String e(CrashDetailBean crashDetailBean) {
        try {
            Pair<String, String> pair = f26497h.get(Integer.valueOf(crashDetailBean.f26307b));
            if (pair == null) {
                al.e("crash type error! %d", Integer.valueOf(crashDetailBean.f26307b));
                return "";
            }
            if (crashDetailBean.j) {
                return (String) pair.first;
            }
            return (String) pair.second;
        } catch (Exception e10) {
            al.a(e10);
            return "";
        }
    }

    private boolean d(CrashDetailBean crashDetailBean) {
        String absolutePath;
        try {
            al.c("save eup logs", new Object[0]);
            aa aaVarB = aa.b();
            String str = "#--------\npackage:" + aaVarB.e() + "\nversion:" + aaVarB.f26404o + "\nsdk:" + aaVarB.f26399h + "\nprocess:" + crashDetailBean.f26281A + "\ndate:" + ap.a(new Date(crashDetailBean.f26320r)) + "\ntype:" + crashDetailBean.f26316n + "\nmessage:" + crashDetailBean.f26317o + "\nstack:\n" + crashDetailBean.f26319q + "\neupID:" + crashDetailBean.c + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
            if (at.f26515m == null) {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Tencent/" + this.f26500b.getPackageName();
                } else {
                    absolutePath = null;
                }
            } else {
                File file = new File(at.f26515m);
                if (file.isFile()) {
                    file = file.getParentFile();
                }
                absolutePath = file.getAbsolutePath();
            }
            am.a(absolutePath + "/euplog.txt", str, at.f26516n);
            return true;
        } catch (Throwable th) {
            al.d("rqdp{  save error} %s", th.toString());
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public final void b(CrashDetailBean crashDetailBean, boolean z10) {
        if (at.f26517o) {
            al.a("try to upload right now", new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(crashDetailBean);
            a(arrayList, 3000L, z10, crashDetailBean.f26307b == 7, z10);
            return;
        }
        al.a("do not upload spot crash right now, crash would be uploaded when app next start", new Object[0]);
    }

    public final void b(CrashDetailBean crashDetailBean) {
        if (crashDetailBean == null) {
            return;
        }
        ContentValues contentValuesC = c(crashDetailBean);
        if (contentValuesC != null) {
            long jA = C1428w.a().a("t_cr", contentValuesC, (InterfaceC1427v) null);
            if (jA >= 0) {
                al.c("insert %s success!", "t_cr");
                crashDetailBean.f26306a = jA;
            }
        }
        if (at.f26514l) {
            d(crashDetailBean);
        }
    }

    private static ar b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            ar arVar = new ar();
            arVar.f26491a = cursor.getLong(cursor.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
            arVar.f26492b = cursor.getLong(cursor.getColumnIndex("_tm"));
            arVar.c = cursor.getString(cursor.getColumnIndex("_s1"));
            arVar.f26493d = cursor.getInt(cursor.getColumnIndex("_up")) == 1;
            arVar.f26494e = cursor.getInt(cursor.getColumnIndex("_me")) == 1;
            arVar.f26495f = cursor.getInt(cursor.getColumnIndex("_uc"));
            return arVar;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static void a(CrashDetailBean crashDetailBean, List<CrashDetailBean> list) {
        String[] strArrSplit;
        StringBuilder sb2 = new StringBuilder(128);
        for (int i3 = 1; i3 < list.size(); i3++) {
            String str = list.get(i3).f26321s;
            if (str != null && (strArrSplit = str.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE)) != null) {
                for (String str2 : strArrSplit) {
                    if (!crashDetailBean.f26321s.contains(str2)) {
                        crashDetailBean.f26322t++;
                        sb2.append(str2);
                        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    }
                }
            }
        }
        crashDetailBean.f26321s += sb2.toString();
    }

    private static List<ar> b() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorA = C1428w.a().a("t_cr", new String[]{com.quick.qt.analytics.pro.bd.f24126d, "_tm", "_s1", "_up", "_me", "_uc"}, (String) null);
            if (cursorA == null) {
                if (cursorA != null) {
                    cursorA.close();
                }
                return null;
            }
            try {
                if (cursorA.getCount() <= 0) {
                    cursorA.close();
                    return arrayList;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("_id in (");
                int i3 = 0;
                while (cursorA.moveToNext()) {
                    ar arVarB = b(cursorA);
                    if (arVarB != null) {
                        arrayList.add(arVarB);
                    } else {
                        try {
                            sb2.append(cursorA.getLong(cursorA.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d)));
                            sb2.append(",");
                            i3++;
                        } catch (Throwable unused) {
                            al.d("unknown id!", new Object[0]);
                        }
                    }
                }
                if (sb2.toString().contains(",")) {
                    sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf(",")));
                }
                sb2.append(")");
                String string = sb2.toString();
                sb2.setLength(0);
                if (i3 > 0) {
                    al.d("deleted %s illegal data %d", "t_cr", Integer.valueOf(C1428w.a().a("t_cr", string)));
                }
                cursorA.close();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursor = cursorA;
                try {
                    if (!al.a(th)) {
                        th.printStackTrace();
                    }
                    return arrayList;
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0235, code lost:
    
        if (b(r19, r6, r7) != false) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.tencent.bugly.crashreport.crash.CrashDetailBean r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.as.a(com.tencent.bugly.crashreport.crash.CrashDetailBean, boolean):boolean");
    }

    private static void c(ArrayList<bn> arrayList, String str) {
        if (ap.b(str)) {
            return;
        }
        try {
            bn bnVar = new bn((byte) 1, "crashInfos.txt", str.getBytes("utf-8"));
            al.c("attach crash infos", new Object[0]);
            arrayList.add(bnVar);
        } catch (Exception e10) {
            e10.printStackTrace();
            al.a(e10);
        }
    }

    private static void b(ArrayList<bn> arrayList, String str) {
        if (str != null) {
            try {
                arrayList.add(new bn((byte) 1, "jniLog.txt", str.getBytes("utf-8")));
            } catch (Exception e10) {
                e10.printStackTrace();
                al.a(e10);
            }
        }
    }

    private static void b(ArrayList<bn> arrayList, CrashDetailBean crashDetailBean, Context context) {
        String str;
        if (crashDetailBean.f26307b == 1 && (str = crashDetailBean.f26324v) != null) {
            try {
                bn bnVarA = a("tomb.zip", context, str);
                if (bnVarA != null) {
                    al.c("attach tombs", new Object[0]);
                    arrayList.add(bnVarA);
                }
            } catch (Exception e10) {
                al.a(e10);
            }
        }
    }

    private static void b(ArrayList<bn> arrayList, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            arrayList.add(new bn((byte) 1, "userExtraByteData", bArr));
            al.c("attach extraData", new Object[0]);
        } catch (Exception e10) {
            al.a(e10);
        }
    }

    private boolean b(CrashDetailBean crashDetailBean, List<ar> list, List<ar> list2) {
        boolean z10;
        int i3 = crashDetailBean.f26307b;
        boolean z11 = i3 == 0 || i3 == 1;
        boolean z12 = i3 == 3;
        if (C1422p.c) {
            z10 = false;
        } else {
            z10 = (z12 || z11) ? at.f26509e : true;
        }
        if (!z10) {
            return false;
        }
        ArrayList<ar> arrayList = new ArrayList(10);
        if (!a(crashDetailBean, list, arrayList)) {
            try {
                if (arrayList.size() >= at.f26508d) {
                }
            } catch (Exception e10) {
                al.a(e10);
                al.d("Failed to merge crash.", new Object[0]);
            }
            return false;
        }
        al.a("same crash occur too much do merged!", new Object[0]);
        CrashDetailBean crashDetailBeanA = a((List<ar>) arrayList, crashDetailBean);
        for (ar arVar : arrayList) {
            if (arVar.f26491a != crashDetailBeanA.f26306a) {
                list2.add(arVar);
            }
        }
        b(crashDetailBeanA);
        d(list2);
        al.b("[crash] save crash success. For this device crash many times, it will not upload crashes immediately", new Object[0]);
        return true;
    }

    private static boolean a(String str) {
        String str2 = at.f26520r;
        if (str2 != null && !str2.isEmpty()) {
            try {
                al.c("Crash regular filter for crash stack is: %s", at.f26520r);
                if (Pattern.compile(at.f26520r).matcher(str).find()) {
                    al.d("This crash matches the regular filter string set. It will not be record and upload.", new Object[0]);
                    return true;
                }
            } catch (Exception e10) {
                al.a(e10);
                al.d("Failed to compile " + at.f26520r, new Object[0]);
            }
        }
        return false;
    }

    private static boolean a(CrashDetailBean crashDetailBean, List<ar> list, List<ar> list2) {
        boolean z10 = false;
        for (ar arVar : list) {
            if (crashDetailBean.f26323u.equals(arVar.c)) {
                if (arVar.f26494e) {
                    z10 = true;
                }
                list2.add(arVar);
            }
        }
        return z10;
    }

    public static List<CrashDetailBean> a() {
        StrategyBean strategyBeanC = ac.a().c();
        if (strategyBeanC == null) {
            al.d("have not synced remote!", new Object[0]);
            return null;
        }
        if (!strategyBeanC.f26266f) {
            al.d("Crashreport remote closed, please check your APP ID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            al.b("[init] WARNING! Crashreport closed by server, please check your APP ID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = ap.b();
        List<ar> listB = b();
        al.c("Size of crash list loaded from DB: %s", Integer.valueOf(listB.size()));
        if (listB.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(a(listB));
        listB.removeAll(arrayList);
        Iterator<ar> it = listB.iterator();
        while (it.hasNext()) {
            ar next = it.next();
            long j2 = next.f26492b;
            if (j2 < jB - at.j) {
                arrayList2.add(next);
                it.remove();
                arrayList.add(next);
            } else if (next.f26493d) {
                if (j2 >= jCurrentTimeMillis - 86400000) {
                    it.remove();
                } else if (!next.f26494e) {
                    it.remove();
                    arrayList.add(next);
                }
            } else if (next.f26495f >= 3 && j2 < jCurrentTimeMillis - 86400000) {
                it.remove();
                arrayList.add(next);
            }
        }
        b(arrayList2);
        if (arrayList.size() > 0) {
            d(arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        List<CrashDetailBean> listC = c(listB);
        if (listC != null && listC.size() > 0) {
            String str = aa.b().f26404o;
            Iterator<CrashDetailBean> it2 = listC.iterator();
            while (it2.hasNext()) {
                CrashDetailBean next2 = it2.next();
                if (!str.equals(next2.f26310f)) {
                    it2.remove();
                    arrayList3.add(next2);
                }
            }
        }
        if (arrayList3.size() > 0) {
            e(arrayList3);
        }
        return listC;
    }

    public final void a(CrashDetailBean crashDetailBean) {
        int i3 = crashDetailBean.f26307b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 3 && !at.a().k()) {
                    return;
                }
            } else if (!at.a().j()) {
                return;
            }
        } else if (!at.a().j()) {
            return;
        }
        if (this.f26503f != null) {
            al.c("Calling 'onCrashHandleEnd' of RQD crash listener.", new Object[0]);
        }
    }

    public final void a(List<CrashDetailBean> list, long j2, boolean z10, boolean z11, boolean z12) {
        if (!aa.a(this.f26500b).f26397f) {
            al.d("warn: not upload process", new Object[0]);
            return;
        }
        ai aiVar = this.c;
        if (aiVar == null) {
            al.d("warn: upload manager is null", new Object[0]);
            return;
        }
        if (!z12 && !aiVar.b(at.f26506a)) {
            al.d("warn: not crashHappen or not should upload", new Object[0]);
            return;
        }
        StrategyBean strategyBeanC = this.f26502e.c();
        if (!strategyBeanC.f26266f) {
            al.d("remote report is disable!", new Object[0]);
            al.b("[crash] server closed bugly in this app. please check your appid if is correct, and re-install it", new Object[0]);
            return;
        }
        if (list != null && list.size() != 0) {
            try {
                String str = strategyBeanC.f26276r;
                String str2 = StrategyBean.f26263b;
                bp bpVarA = a(this.f26500b, list, aa.b());
                if (bpVarA == null) {
                    al.d("create eupPkg fail!", new Object[0]);
                    return;
                }
                byte[] bArrA = ae.a((AbstractC1419m) bpVarA);
                if (bArrA == null) {
                    al.d("send encode fail!", new Object[0]);
                    return;
                }
                bq bqVarA = ae.a(this.f26500b, 830, bArrA);
                if (bqVarA == null) {
                    al.d("request package is null.", new Object[0]);
                    return;
                }
                O o3 = new O(System.currentTimeMillis(), list, z10);
                if (z10) {
                    this.c.a(f26496a, bqVarA, str, str2, o3, j2, z11);
                    return;
                } else {
                    this.c.a(f26496a, bqVarA, str, str2, o3, false);
                    return;
                }
            } catch (Throwable th) {
                al.e("req cr error %s", th.toString());
                if (al.b(th)) {
                    return;
                }
                th.printStackTrace();
                return;
            }
        }
        al.d("warn: crashList is null or crashList num is 0", new Object[0]);
    }

    public static void a(boolean z10, List<CrashDetailBean> list) {
        if (list != null && list.size() > 0) {
            al.c("up finish update state %b", Boolean.valueOf(z10));
            for (CrashDetailBean crashDetailBean : list) {
                al.c("pre uid:%s uc:%d re:%b me:%b", crashDetailBean.c, Integer.valueOf(crashDetailBean.f26314l), Boolean.valueOf(crashDetailBean.f26308d), Boolean.valueOf(crashDetailBean.j));
                int i3 = crashDetailBean.f26314l + 1;
                crashDetailBean.f26314l = i3;
                crashDetailBean.f26308d = z10;
                al.c("set uid:%s uc:%d re:%b me:%b", crashDetailBean.c, Integer.valueOf(i3), Boolean.valueOf(crashDetailBean.f26308d), Boolean.valueOf(crashDetailBean.j));
            }
            Iterator<CrashDetailBean> it = list.iterator();
            while (it.hasNext()) {
                at.a().a(it.next());
            }
            al.c("update state size %d", Integer.valueOf(list.size()));
        }
        if (z10) {
            return;
        }
        al.b("[crash] upload fail.", new Object[0]);
    }

    private static CrashDetailBean a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j2 = cursor.getLong(cursor.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
            CrashDetailBean crashDetailBean = (CrashDetailBean) ap.a(blob, CrashDetailBean.CREATOR);
            if (crashDetailBean == null) {
                return crashDetailBean;
            }
            crashDetailBean.f26306a = j2;
            return crashDetailBean;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static bo a(Context context, CrashDetailBean crashDetailBean, aa aaVar) {
        ArrayList<bl> arrayList = null;
        if (context != null && crashDetailBean != null && aaVar != null) {
            bo boVar = new bo();
            boVar.f26616a = e(crashDetailBean);
            boVar.f26617b = crashDetailBean.f26320r;
            boVar.c = crashDetailBean.f26316n;
            boVar.f26618d = crashDetailBean.f26317o;
            boVar.f26619e = crashDetailBean.f26318p;
            boVar.f26621g = crashDetailBean.f26319q;
            boVar.f26622h = crashDetailBean.f26326z;
            boVar.f26623i = crashDetailBean.c;
            boVar.j = null;
            boVar.f26624l = crashDetailBean.f26315m;
            boVar.f26625m = crashDetailBean.f26309e;
            boVar.f26620f = crashDetailBean.f26282B;
            boVar.f26626n = null;
            Map<String, PlugInBean> map = crashDetailBean.f26312h;
            if (map != null && !map.isEmpty()) {
                arrayList = new ArrayList<>(crashDetailBean.f26312h.size());
                for (Map.Entry<String, PlugInBean> entry : crashDetailBean.f26312h.entrySet()) {
                    bl blVar = new bl();
                    blVar.f26601a = entry.getValue().f26260a;
                    blVar.c = entry.getValue().c;
                    blVar.f26604e = entry.getValue().f26261b;
                    arrayList.add(blVar);
                }
            }
            boVar.f26628p = arrayList;
            al.c("libInfo %s", boVar.f26627o);
            ArrayList<bn> arrayList2 = new ArrayList<>(20);
            a(arrayList2, crashDetailBean);
            a(arrayList2, crashDetailBean.w);
            b(arrayList2, crashDetailBean.x);
            c(arrayList2, crashDetailBean.f26305Z);
            a(arrayList2, crashDetailBean.aa, context);
            a(arrayList2, crashDetailBean.f26325y);
            a(arrayList2, crashDetailBean, context);
            b(arrayList2, crashDetailBean, context);
            a(arrayList2, aaVar.f26377L);
            b(arrayList2, crashDetailBean.f26304Y);
            boVar.f26629q = arrayList2;
            if (crashDetailBean.j) {
                boVar.k = crashDetailBean.f26322t;
            }
            boVar.f26630r = a(crashDetailBean, aaVar);
            boVar.f26631s = new HashMap();
            Map<String, String> map2 = crashDetailBean.f26299S;
            if (map2 != null && map2.size() > 0) {
                boVar.f26631s.putAll(crashDetailBean.f26299S);
                al.a("setted message size %d", Integer.valueOf(boVar.f26631s.size()));
            }
            Map<String, String> map3 = boVar.f26631s;
            al.c("pss:" + crashDetailBean.f26289I + " vss:" + crashDetailBean.f26290J + " javaHeap:" + crashDetailBean.f26291K, new Object[0]);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.f26289I);
            map3.put("SDK_UPLOAD_U1", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(crashDetailBean.f26290J);
            map3.put("SDK_UPLOAD_U2", sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(crashDetailBean.f26291K);
            map3.put("SDK_UPLOAD_U3", sb4.toString());
            al.c("%s rid:%s sess:%s ls:%ds isR:%b isF:%b isM:%b isN:%b mc:%d ,%s ,isUp:%b ,vm:%d", crashDetailBean.f26316n, crashDetailBean.c, aaVar.d(), Long.valueOf((crashDetailBean.f26320r - crashDetailBean.f26297Q) / 1000), Boolean.valueOf(crashDetailBean.k), Boolean.valueOf(crashDetailBean.f26298R), Boolean.valueOf(crashDetailBean.j), Boolean.valueOf(crashDetailBean.f26307b == 1), Integer.valueOf(crashDetailBean.f26322t), crashDetailBean.f26321s, Boolean.valueOf(crashDetailBean.f26308d), Integer.valueOf(boVar.f26630r.size()));
            return boVar;
        }
        al.d("enExp args == null", new Object[0]);
        return null;
    }

    private static bp a(Context context, List<CrashDetailBean> list, aa aaVar) {
        if (context != null && list != null && list.size() != 0 && aaVar != null) {
            bp bpVar = new bp();
            bpVar.f26635a = new ArrayList<>();
            Iterator<CrashDetailBean> it = list.iterator();
            while (it.hasNext()) {
                bpVar.f26635a.add(a(context, it.next(), aaVar));
            }
            return bpVar;
        }
        al.d("enEXPPkg args == null!", new Object[0]);
        return null;
    }

    private static bn a(String str, Context context, String str2) {
        FileInputStream fileInputStream;
        if (str2 != null && context != null) {
            al.c("zip %s", str2);
            File file = new File(str2);
            File file2 = new File(context.getCacheDir(), str);
            if (!ap.a(file, file2)) {
                al.d("zip fail!", new Object[0]);
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i3);
                        byteArrayOutputStream.flush();
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    al.c("read bytes :%d", Integer.valueOf(byteArray.length));
                    bn bnVar = new bn((byte) 2, file2.getName(), byteArray);
                    try {
                        fileInputStream.close();
                    } catch (IOException e10) {
                        if (!al.a(e10)) {
                            e10.printStackTrace();
                        }
                    }
                    if (file2.exists()) {
                        al.c("del tmp", new Object[0]);
                        file2.delete();
                    }
                    return bnVar;
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (!al.a(th)) {
                            th.printStackTrace();
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                if (!al.a(e11)) {
                                    e11.printStackTrace();
                                }
                            }
                        }
                        if (file2.exists()) {
                            al.c("del tmp", new Object[0]);
                        }
                        return null;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e12) {
                                if (!al.a(e12)) {
                                    e12.printStackTrace();
                                }
                            }
                        }
                        if (file2.exists()) {
                            al.c("del tmp", new Object[0]);
                            file2.delete();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } else {
            al.d("rqdp{  createZipAttachment sourcePath == null || context == null ,pls check}", new Object[0]);
            return null;
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5, CrashDetailBean crashDetailBean) {
        String str6;
        aa aaVarB = aa.b();
        if (aaVarB == null) {
            return;
        }
        al.e("#++++++++++Record By Bugly++++++++++#", new Object[0]);
        al.e("# You can use Bugly(http:\\\\bugly.qq.com) to get more Crash Detail!", new Object[0]);
        al.e("# PKG NAME: %s", aaVarB.c);
        al.e("# APP VER: %s", aaVarB.f26404o);
        al.e("# SDK VER: %s", aaVarB.f26399h);
        al.e("# LAUNCH TIME: %s", ap.a(new Date(aa.b().f26390a)));
        al.e("# CRASH TYPE: %s", str);
        al.e("# CRASH TIME: %s", str2);
        al.e("# CRASH PROCESS: %s", str3);
        al.e("# CRASH FOREGROUND: %s", Boolean.valueOf(aaVarB.a()));
        al.e("# CRASH THREAD: %s", str4);
        if (crashDetailBean != null) {
            al.e("# REPORT ID: %s", crashDetailBean.c);
            al.e("# CRASH DEVICE: %s %s", aaVarB.h(), aaVarB.r().booleanValue() ? "ROOTED" : "UNROOT");
            al.e("# RUNTIME AVAIL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.f26283C), Long.valueOf(crashDetailBean.f26284D), Long.valueOf(crashDetailBean.f26285E));
            al.e("# RUNTIME TOTAL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.f26286F), Long.valueOf(crashDetailBean.f26287G), Long.valueOf(crashDetailBean.f26288H));
            if (!ap.b(crashDetailBean.f26295O)) {
                al.e("# EXCEPTION FIRED BY %s %s", crashDetailBean.f26295O, crashDetailBean.f26294N);
            } else if (crashDetailBean.f26307b == 3) {
                if (crashDetailBean.f26300T == null) {
                    str6 = TmpConstant.GROUP_ROLE_UNKNOWN;
                } else {
                    str6 = crashDetailBean.f26300T.get("BUGLY_CR_01");
                }
                al.e("# EXCEPTION ANR MESSAGE:\n %s", str6);
            }
        }
        if (!ap.b(str5)) {
            al.e("# CRASH STACK: ", new Object[0]);
            al.e(str5, new Object[0]);
        }
        al.e("#++++++++++++++++++++++++++++++++++++++++++#", new Object[0]);
    }

    private static void a(CrashDetailBean crashDetailBean, Map<String, String> map) {
        String value;
        if (map != null && !map.isEmpty()) {
            crashDetailBean.f26299S = new LinkedHashMap(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!ap.b(entry.getKey())) {
                    String key = entry.getKey();
                    if (key.length() > 100) {
                        key = key.substring(0, 100);
                        al.d("setted key length is over limit %d substring to %s", 100, key);
                    }
                    if (!ap.b(entry.getValue()) && entry.getValue().length() > 100000) {
                        value = entry.getValue().substring(entry.getValue().length() - BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH);
                        al.d("setted %s value length is over limit %d substring", key, Integer.valueOf(BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH));
                    } else {
                        value = entry.getValue();
                    }
                    crashDetailBean.f26299S.put(key, value);
                    al.a("add setted key %s value size:%d", key, Integer.valueOf(value.length()));
                }
            }
            return;
        }
        al.d("extra map is empty. CrashBean won't have userDatas.", new Object[0]);
    }

    private static void a(ArrayList<bn> arrayList, CrashDetailBean crashDetailBean) {
        String str;
        if (crashDetailBean.j && (str = crashDetailBean.f26321s) != null && str.length() > 0) {
            try {
                arrayList.add(new bn((byte) 1, "alltimes.txt", crashDetailBean.f26321s.getBytes("utf-8")));
            } catch (Exception e10) {
                e10.printStackTrace();
                al.a(e10);
            }
        }
    }

    private static void a(ArrayList<bn> arrayList, String str) {
        if (str != null) {
            try {
                arrayList.add(new bn((byte) 1, "log.txt", str.getBytes("utf-8")));
            } catch (Exception e10) {
                e10.printStackTrace();
                al.a(e10);
            }
        }
    }

    private static void a(ArrayList<bn> arrayList, String str, Context context) {
        if (str != null) {
            try {
                bn bnVarA = a("backupRecord.zip", context, str);
                if (bnVarA != null) {
                    al.c("attach backup record", new Object[0]);
                    arrayList.add(bnVarA);
                }
            } catch (Exception e10) {
                al.a(e10);
            }
        }
    }

    private static void a(ArrayList<bn> arrayList, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            bn bnVar = new bn((byte) 2, "buglylog.zip", bArr);
            al.c("attach user log", new Object[0]);
            arrayList.add(bnVar);
        } catch (Exception e10) {
            al.a(e10);
        }
    }

    private static void a(ArrayList<bn> arrayList, CrashDetailBean crashDetailBean, Context context) {
        bn bnVarA;
        if (crashDetailBean.f26307b != 3) {
            return;
        }
        al.c("crashBean.anrMessages:%s", crashDetailBean.f26300T);
        try {
            Map<String, String> map = crashDetailBean.f26300T;
            if (map != null && map.containsKey("BUGLY_CR_01")) {
                if (!TextUtils.isEmpty(crashDetailBean.f26300T.get("BUGLY_CR_01"))) {
                    arrayList.add(new bn((byte) 1, "anrMessage.txt", crashDetailBean.f26300T.get("BUGLY_CR_01").getBytes("utf-8")));
                    al.c("attach anr message", new Object[0]);
                }
                crashDetailBean.f26300T.remove("BUGLY_CR_01");
            }
            String str = crashDetailBean.f26324v;
            if (str == null || (bnVarA = a("trace.zip", context, str)) == null) {
                return;
            }
            al.c("attach traces", new Object[0]);
            arrayList.add(bnVarA);
        } catch (Exception e10) {
            e10.printStackTrace();
            al.a(e10);
        }
    }

    private static void a(ArrayList<bn> arrayList, List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
        }
        try {
            arrayList.add(new bn((byte) 1, "martianlog.txt", sb2.toString().getBytes("utf-8")));
            al.c("attach pageTracingList", new Object[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static Map<String, String> a(CrashDetailBean crashDetailBean, aa aaVar) {
        HashMap map = new HashMap(30);
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.f26283C);
            map.put("A9", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(crashDetailBean.f26284D);
            map.put("A11", sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(crashDetailBean.f26285E);
            map.put("A10", sb4.toString());
            map.put("A23", crashDetailBean.f26310f);
            aaVar.getClass();
            map.put("A7", "");
            map.put("A6", aa.n());
            map.put("A5", aaVar.m());
            map.put("A22", aaVar.g());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(crashDetailBean.f26287G);
            map.put("A2", sb5.toString());
            StringBuilder sb6 = new StringBuilder();
            sb6.append(crashDetailBean.f26286F);
            map.put("A1", sb6.toString());
            map.put("A24", aaVar.k);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(crashDetailBean.f26288H);
            map.put("A17", sb7.toString());
            map.put("A25", aaVar.g());
            map.put("A15", aaVar.q());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(aaVar.r());
            map.put("A13", sb8.toString());
            map.put("A34", crashDetailBean.f26281A);
            if (aaVar.f26372G != null) {
                map.put("productIdentify", aaVar.f26372G);
            }
            map.put("A26", URLEncoder.encode(crashDetailBean.f26292L, "utf-8"));
            if (crashDetailBean.f26307b == 1) {
                map.put("A27", crashDetailBean.f26295O);
                map.put("A28", crashDetailBean.f26294N);
                StringBuilder sb9 = new StringBuilder();
                sb9.append(crashDetailBean.k);
                map.put("A29", sb9.toString());
            }
            map.put("A30", crashDetailBean.f26296P);
            StringBuilder sb10 = new StringBuilder();
            sb10.append(crashDetailBean.f26297Q);
            map.put("A18", sb10.toString());
            StringBuilder sb11 = new StringBuilder();
            sb11.append(true ^ crashDetailBean.f26298R);
            map.put("A36", sb11.toString());
            StringBuilder sb12 = new StringBuilder();
            sb12.append(aaVar.f26413z);
            map.put("F02", sb12.toString());
            StringBuilder sb13 = new StringBuilder();
            sb13.append(aaVar.f26366A);
            map.put("F03", sb13.toString());
            map.put("F04", aaVar.d());
            StringBuilder sb14 = new StringBuilder();
            sb14.append(aaVar.f26367B);
            map.put("F05", sb14.toString());
            map.put("F06", aaVar.f26412y);
            map.put("F08", aaVar.f26370E);
            map.put("F09", aaVar.f26371F);
            StringBuilder sb15 = new StringBuilder();
            sb15.append(aaVar.f26368C);
            map.put("F10", sb15.toString());
            a(map, crashDetailBean);
            return map;
        } catch (Exception e10) {
            e10.printStackTrace();
            al.a(e10);
            return map;
        }
    }

    private static void a(Map<String, String> map, CrashDetailBean crashDetailBean) {
        if (crashDetailBean.f26301U >= 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.f26301U);
            map.put("C01", sb2.toString());
        }
        if (crashDetailBean.V >= 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(crashDetailBean.V);
            map.put("C02", sb3.toString());
        }
        Map<String, String> map2 = crashDetailBean.f26302W;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, String> entry : crashDetailBean.f26302W.entrySet()) {
                map.put("C03_" + entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map3 = crashDetailBean.f26303X;
        if (map3 == null || map3.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry2 : crashDetailBean.f26303X.entrySet()) {
            map.put("C04_" + entry2.getKey(), entry2.getValue());
        }
    }

    public static /* synthetic */ void a(List list, boolean z10, long j2, String str, String str2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CrashDetailBean crashDetailBean = (CrashDetailBean) it.next();
            String str3 = f26499l.get(Integer.valueOf(crashDetailBean.f26307b));
            if (!TextUtils.isEmpty(str3)) {
                arrayList.add(new ag.c(crashDetailBean.c, str3, crashDetailBean.f26320r, z10, j2, str, str2));
            }
        }
        ag.a.f26429a.a(arrayList);
    }
}
