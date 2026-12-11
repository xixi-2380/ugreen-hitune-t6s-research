package com.baidu.mshield.utility;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f18443a = {"On7h9W1_KIkIa50wk9Fnl1friw1cdOsubmr_O-Hrgss=", "73Ry_SRX9WDHPoeAkGWfJbuntGR7RQ3rde1s6KyyCoo=", "iQirV45vitYDQfzxgr68ylBY1DWLBKje2Pl428sE27Q=", "czwe2zUrt14MfnaeH474T5prOCIik3agOnBud_KwFa0=", "JzLix2JtXzSSsVkQFD0Cnf37028Rco5rGb7_-t_C8Qk=", "lUApGLCwwTIqYrpC4ZaqkVItjc8DeoJ5fB_pxizrjnc=", "6PzPHS4JINi0q8yUj180JTMbpq1Q44DuQggknxVmVPA=", "fCbyLrInjq1BOByP4wH4mUGBidquiIKIy6zcJCBuKtk=", "qEeaB7chq_oSIUyWhq_EwETFQIu3w3myIFyGD80p_u8=", "UNzyljxPfmKANfePasqvdfmpLS4aJ1v0S1Aj2BGl75o=", "8aRmj9NoeaLTFLe54rCmNLYIZoWE7hrVdjvM3xBfHQ4=", "WtGvBTWjt2PyMX5rQclkgiNR3aDxFtoBNe1UnNpbL1I="};

    public static Bundle a(Context context, String str, Bundle bundle) {
        return a(context, str, bundle, "mshield");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle a(Context context, String str, Bundle bundle, boolean z10, String str2, boolean z11) {
        ProviderInfo[] providerInfoArr;
        Bundle bundle2;
        String str3;
        Bundle bundle3;
        Bundle bundle4 = null;
        try {
            try {
                providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
            } catch (Throwable th) {
                a.a(th);
                providerInfoArr = null;
            }
            if (providerInfoArr == null || providerInfoArr.length <= 0) {
                return null;
            }
            String[] strArr = f18443a;
            int length = strArr.length;
            int i3 = 0;
            boolean z12 = false;
            while (i3 < length) {
                try {
                    str3 = new String(com.baidu.mshield.b.f.d.b(Base64.decode(strArr[i3], 10), "30212102dicudiab".getBytes()), "UTF-8");
                } catch (Throwable th2) {
                    a.a(th2);
                    str3 = bundle4;
                }
                if (TextUtils.isEmpty(str3)) {
                    bundle3 = bundle4;
                } else {
                    if ("mshield".equals(str3)) {
                        if (!z10) {
                            return bundle4;
                        }
                        z12 = true;
                    }
                    StringBuilder sb2 = new StringBuilder("content://");
                    sb2.append(context.getPackageName());
                    sb2.append(".");
                    sb2.append(str3);
                    sb2.append(".ac.provider");
                    String string = sb2.toString();
                    com.baidu.mshield.b.c.a.b("request targetUri=" + string);
                    int length2 = providerInfoArr.length;
                    int i10 = 0;
                    while (i10 < length2) {
                        String str4 = providerInfoArr[i10].authority;
                        com.baidu.mshield.b.c.a.b("request authority=" + str4);
                        if (string.contains(str4)) {
                            Bundle bundleA = a(context, str, bundle, Uri.parse(sb2.toString()));
                            if (!z11) {
                                return bundleA;
                            }
                            boolean z13 = bundleA.getBoolean("handle_flag");
                            bundle2 = bundle4;
                            try {
                                String string2 = bundleA.getString("server_version");
                                if (z13 && a(string2, str2)) {
                                    return bundleA;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            bundle2 = bundle4;
                        }
                        i10++;
                        bundle4 = bundle2;
                    }
                    bundle3 = bundle4;
                    if (z12) {
                        return bundle3;
                    }
                }
                i3++;
                bundle4 = bundle3;
            }
            return bundle4;
        } catch (Throwable th4) {
            th = th4;
            bundle2 = bundle4;
        }
        a.a(th);
        return bundle2;
    }

    public static Bundle a(Context context, String str, Bundle bundle, String str2) {
        try {
            context.getApplicationContext().getContentResolver();
            return a(context, str, bundle, Uri.parse("content://" + context.getPackageName() + "." + str2 + ".ac.provider"));
        } catch (Throwable th) {
            a.a(th);
            return null;
        }
    }

    public static Bundle a(Context context, String str, Bundle bundle, Uri uri) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = context.getApplicationContext().getContentResolver().acquireUnstableContentProviderClient(uri);
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, null, bundle);
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return bundleCall;
                } catch (Throwable th) {
                    th = th;
                    try {
                        a.a(th);
                        return null;
                    } finally {
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            }
        } catch (Throwable th3) {
            a.a(th3);
            return null;
        }
    }

    public static boolean a(String str, String str2) {
        try {
            if (str.equals(str2)) {
                return true;
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            for (int i3 = 0; i3 < strArrSplit.length && i3 < strArrSplit2.length; i3++) {
                int iIntValue = Integer.valueOf(strArrSplit[i3]).intValue() - Integer.valueOf(strArrSplit2[i3]).intValue();
                if (iIntValue != 0) {
                    return iIntValue > 0;
                }
            }
            if (strArrSplit.length > strArrSplit2.length) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
