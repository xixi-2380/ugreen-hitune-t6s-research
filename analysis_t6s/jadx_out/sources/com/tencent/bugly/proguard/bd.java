package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bd implements NativeExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final as f26584b;
    private final aa c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ac f26585d;

    public bd(Context context, aa aaVar, as asVar, ac acVar) {
        this.f26583a = context;
        this.f26584b = asVar;
        this.c = aaVar;
        this.f26585d = acVar;
    }

    private static Map<String, String> a(String[] strArr) {
        HashMap map = new HashMap(strArr == null ? 1 : strArr.length);
        if (strArr == null) {
            al.c("not found extraMsg", new Object[0]);
            return map;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (str != null) {
                al.a("Extra message[%d]: %s", Integer.valueOf(i3), str);
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                } else {
                    al.d("bad extraMsg %s", str);
                }
            }
        }
        return map;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final boolean getAndUpdateAnrState() {
        if (ay.a() == null) {
            return false;
        }
        ay ayVarA = ay.a();
        if (ayVarA.f26556a.get()) {
            al.c("anr is processing, return", new Object[0]);
            return false;
        }
        ActivityManager activityManager = ayVarA.f26557b;
        if (C1431z.a(activityManager) || az.a(activityManager, 0L) == null) {
            al.c("proc is not in anr, wait next check", new Object[0]);
            return false;
        }
        if (ayVarA.a(System.currentTimeMillis())) {
            return false;
        }
        return ayVarA.a(true);
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException(int i3, int i10, long j, long j2, String str, String str2, String str3, String str4, int i11, String str5, int i12, int i13, int i14, String str6, String str7) {
        al.a("Native Crash Happen v1", new Object[0]);
        handleNativeException2(i3, i10, j, j2, str, str2, str3, str4, i11, str5, i12, i13, i14, str6, str7, null);
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException2(int i3, int i10, long j, long j2, String str, String str2, String str3, String str4, int i11, String str5, int i12, int i13, int i14, String str6, String str7, String[] strArr) {
        String str8;
        String string;
        boolean z10;
        String str9;
        al.a("Native Crash Happen v2", new Object[0]);
        if (i11 > 0) {
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("(");
                str8 = str5;
                sb2.append(str8);
                sb2.append(")");
                string = sb2.toString();
            } catch (Throwable th) {
                if (al.a(th)) {
                    return;
                }
                th.printStackTrace();
                return;
            }
        } else {
            string = str;
            str8 = str5;
        }
        String strA = be.a(str3);
        Map<String, String> mapA = a(strArr);
        String str10 = mapA.get("HasPendingException");
        if (str10 == null || !str10.equals("true")) {
            z10 = false;
        } else {
            al.a("Native crash happened with a Java pending exception.", new Object[0]);
            z10 = true;
        }
        aa aaVar = this.c;
        String str11 = mapA.get("ExceptionProcessName");
        if (str11 == null || str11.length() == 0) {
            str11 = aaVar.f26395d;
        } else {
            al.c("Name of crash process: %s", str11);
        }
        String str12 = mapA.get("ExceptionThreadName");
        al.c("crash thread name:%s tid:%s", str12, Integer.valueOf(i10));
        if (TextUtils.isEmpty(str12)) {
            str9 = Thread.currentThread().getName() + "(" + i10 + ")";
        } else {
            str9 = str12 + "(" + i10 + ")";
        }
        long j3 = (j * 1000) + (j2 / 1000);
        String str13 = mapA.get("SysLogPath");
        String str14 = mapA.get("JniLogPath");
        if (!this.f26585d.b()) {
            al.d("no remote but still store!", new Object[0]);
        }
        if (!this.f26585d.c().f26266f && this.f26585d.b()) {
            al.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
            as.a("NATIVE_CRASH", ap.a(), str11, str9, string + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2 + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + strA, null);
            ap.c(str4);
            return;
        }
        if (i11 > 0) {
            str8 = "KERNEL";
        }
        String str15 = str8;
        String strA2 = "UNKNOWN";
        if (i11 <= 0) {
            strA2 = i12 > 0 ? C1431z.a(i12) : "UNKNOWN";
            if (!strA2.equals(String.valueOf(i12))) {
                strA2 = strA2 + "(" + i12 + ")";
            }
        }
        String str16 = str9;
        String str17 = str11;
        CrashDetailBean crashDetailBeanPackageCrashDatas = packageCrashDatas(str17, str16, j3, string, str2, strA, str15, strA2, str4, str13, str14, str7, null, null, true, z10);
        if (crashDetailBeanPackageCrashDatas == null) {
            al.e("pkg crash datas fail!", new Object[0]);
            return;
        }
        as.a("NATIVE_CRASH", ap.a(), str17, str16, string + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2 + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + strA, crashDetailBeanPackageCrashDatas);
        as asVar = this.f26584b;
        if (asVar == null) {
            al.d("crashHandler is null. Won't upload native crash.", new Object[0]);
            return;
        }
        boolean zA = asVar.a(crashDetailBeanPackageCrashDatas, true);
        be.a(true, NativeCrashHandler.getInstance() != null ? NativeCrashHandler.getDumpFilePath() : null);
        if (!zA) {
            this.f26584b.b(crashDetailBeanPackageCrashDatas, true);
        }
        this.f26584b.a(crashDetailBeanPackageCrashDatas);
        at.a().f26525t.b();
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final CrashDetailBean packageCrashDatas(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, byte[] bArr, Map<String, String> map, boolean z10, boolean z11) {
        int i3;
        String str12;
        int iIndexOf;
        boolean zI = at.a().i();
        if (zI) {
            al.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f26307b = 1;
        crashDetailBean.f26309e = this.c.g();
        aa aaVar = this.c;
        crashDetailBean.f26310f = aaVar.f26404o;
        crashDetailBean.f26311g = aaVar.q();
        crashDetailBean.f26315m = this.c.f();
        crashDetailBean.f26316n = str3;
        crashDetailBean.f26317o = zI ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        crashDetailBean.f26318p = str4;
        String str13 = str5 != null ? str5 : "";
        crashDetailBean.f26319q = str13;
        crashDetailBean.f26320r = j;
        crashDetailBean.f26323u = ap.c(str13.getBytes());
        crashDetailBean.f26281A = str;
        crashDetailBean.f26282B = str2;
        crashDetailBean.f26292L = this.c.s();
        crashDetailBean.f26312h = this.c.p();
        crashDetailBean.f26313i = this.c.A();
        crashDetailBean.f26324v = str8;
        String dumpFilePath = NativeCrashHandler.getInstance() != null ? NativeCrashHandler.getDumpFilePath() : null;
        String strA = be.a(dumpFilePath, str8);
        if (!ap.b(strA)) {
            crashDetailBean.f26305Z = strA;
        }
        crashDetailBean.aa = be.b(dumpFilePath);
        crashDetailBean.w = be.a(str9, at.f26510f, at.k, at.f26518p);
        crashDetailBean.x = be.a(str10, at.f26510f, null, true);
        crashDetailBean.f26294N = str7;
        crashDetailBean.f26295O = str6;
        crashDetailBean.f26296P = str11;
        crashDetailBean.f26286F = this.c.k();
        crashDetailBean.f26287G = this.c.j();
        crashDetailBean.f26288H = this.c.l();
        crashDetailBean.f26289I = ab.b(this.f26583a);
        crashDetailBean.f26290J = ab.g();
        crashDetailBean.f26291K = ab.h();
        if (!z10) {
            crashDetailBean.f26283C = -1L;
            crashDetailBean.f26284D = -1L;
            crashDetailBean.f26285E = -1L;
            if (crashDetailBean.w == null) {
                crashDetailBean.w = "This crash occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
            }
            crashDetailBean.f26297Q = -1L;
            crashDetailBean.f26301U = -1;
            crashDetailBean.V = -1;
            crashDetailBean.f26302W = map;
            crashDetailBean.f26303X = this.c.y();
            crashDetailBean.f26326z = null;
            if (str == null) {
                crashDetailBean.f26281A = "unknown(record)";
            }
            if (bArr != null) {
                crashDetailBean.f26325y = bArr;
            }
            return crashDetailBean;
        }
        crashDetailBean.f26283C = ab.j();
        crashDetailBean.f26284D = ab.f();
        crashDetailBean.f26285E = ab.l();
        crashDetailBean.f26325y = ao.a();
        aa aaVar2 = this.c;
        crashDetailBean.f26297Q = aaVar2.f26390a;
        crashDetailBean.f26298R = aaVar2.a();
        crashDetailBean.f26326z = ap.a(this.c.f26382Q, at.f26512h);
        int iIndexOf2 = crashDetailBean.f26319q.indexOf("java:\n");
        if (iIndexOf2 > 0 && (i3 = iIndexOf2 + 6) < crashDetailBean.f26319q.length()) {
            String strL = AbstractC1141j.l(1, i3, crashDetailBean.f26319q);
            if (strL.length() > 0 && crashDetailBean.f26326z.containsKey(crashDetailBean.f26282B) && (iIndexOf = (str12 = crashDetailBean.f26326z.get(crashDetailBean.f26282B)).indexOf(strL)) > 0) {
                String strSubstring = str12.substring(iIndexOf);
                crashDetailBean.f26326z.put(crashDetailBean.f26282B, strSubstring);
                crashDetailBean.f26319q = crashDetailBean.f26319q.substring(0, i3);
                crashDetailBean.f26319q = d1.p(crashDetailBean.f26319q, strSubstring, new StringBuilder());
            }
        }
        if (str == null) {
            crashDetailBean.f26281A = this.c.f26395d;
        }
        crashDetailBean.f26301U = this.c.z();
        aa aaVar3 = this.c;
        crashDetailBean.V = aaVar3.x;
        crashDetailBean.f26302W = aaVar3.t();
        crashDetailBean.f26303X = this.c.y();
        return crashDetailBean;
    }
}
