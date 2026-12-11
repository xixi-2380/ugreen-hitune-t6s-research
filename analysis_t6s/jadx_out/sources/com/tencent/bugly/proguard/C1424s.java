package com.tencent.bugly.proguard;

import android.app.Application;
import android.content.Context;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.List;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class C1424s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f26744a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static r f26745b = null;
    private static int c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f26746d = 300000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f26747e = 30000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f26748f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f26749g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f26750h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f26751i = 0;
    private static long j = 0;
    private static Application.ActivityLifecycleCallbacks k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Class<?> f26752l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f26753m = true;

    public static void a(Context context, BuglyStrategy buglyStrategy) {
        long appReportDelay;
        if (f26744a) {
            return;
        }
        boolean z10 = aa.a(context).f26397f;
        f26753m = z10;
        f26745b = new r(context, z10);
        f26744a = true;
        if (buglyStrategy != null) {
            f26752l = buglyStrategy.getUserInfoActivity();
            appReportDelay = buglyStrategy.getAppReportDelay();
        } else {
            appReportDelay = 0;
        }
        if (appReportDelay <= 0) {
            c(context, buglyStrategy);
        } else {
            ak.a().a(new Ba.m(context, 8, buglyStrategy, false), appReportDelay);
        }
    }

    public static /* synthetic */ int g() {
        int i3 = f26749g;
        f26749g = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, BuglyStrategy buglyStrategy) {
        boolean zIsEnableUserInfo;
        boolean zRecordUserInfoOnceADay;
        if (buglyStrategy != null) {
            zRecordUserInfoOnceADay = buglyStrategy.recordUserInfoOnceADay();
            zIsEnableUserInfo = buglyStrategy.isEnableUserInfo();
        } else {
            zIsEnableUserInfo = true;
            zRecordUserInfoOnceADay = false;
        }
        if (zRecordUserInfoOnceADay) {
            aa aaVarA = aa.a(context);
            List<UserInfoBean> listA = r.a(aaVarA.f26395d);
            if (listA != null) {
                for (int i3 = 0; i3 < listA.size(); i3++) {
                    UserInfoBean userInfoBean = listA.get(i3);
                    if (userInfoBean.f26254n.equals(aaVarA.f26404o) && userInfoBean.f26245b == 1) {
                        long jB = ap.b();
                        if (jB <= 0) {
                            break;
                        }
                        if (userInfoBean.f26247e >= jB) {
                            if (userInfoBean.f26248f <= 0) {
                                f26745b.b();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            zIsEnableUserInfo = false;
        }
        aa aaVarB = aa.b();
        if (aaVarB != null && C1431z.a()) {
            aaVarB.a(0, true);
        }
        if (zIsEnableUserInfo) {
            Application application = context.getApplicationContext() instanceof Application ? (Application) context.getApplicationContext() : null;
            if (application != null) {
                try {
                    if (k == null) {
                        k = new f0();
                    }
                    application.registerActivityLifecycleCallbacks(k);
                } catch (Exception e10) {
                    if (!al.a(e10)) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        if (f26753m) {
            f26751i = System.currentTimeMillis();
            f26745b.a(1, false);
            al.a("[session] launch app, new start", new Object[0]);
            f26745b.a();
            f26745b.a(21600000L);
        }
    }

    public static void a(long j2) {
        if (j2 < 0) {
            j2 = ac.a().c().f26274p;
        }
        f26748f = j2;
    }

    public static void a(StrategyBean strategyBean, boolean z10) {
        r rVar = f26745b;
        if (rVar != null && !z10) {
            rVar.b();
        }
        if (strategyBean == null) {
            return;
        }
        long j2 = strategyBean.f26274p;
        if (j2 > 0) {
            f26747e = j2;
        }
        int i3 = strategyBean.f26279u;
        if (i3 > 0) {
            c = i3;
        }
        long j3 = strategyBean.f26280v;
        if (j3 > 0) {
            f26746d = j3;
        }
    }

    public static void a() {
        r rVar = f26745b;
        if (rVar != null) {
            rVar.a(2, false);
        }
    }

    public static void a(Context context) {
        if (!f26744a || context == null) {
            return;
        }
        Application application = context.getApplicationContext() instanceof Application ? (Application) context.getApplicationContext() : null;
        if (application != null) {
            try {
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = k;
                if (activityLifecycleCallbacks != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
            } catch (Exception e10) {
                if (!al.a(e10)) {
                    e10.printStackTrace();
                }
            }
        }
        f26744a = false;
    }

    public static /* synthetic */ String a(String str, String str2) {
        return ap.a() + "  " + str + "  " + str2 + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
    }
}
