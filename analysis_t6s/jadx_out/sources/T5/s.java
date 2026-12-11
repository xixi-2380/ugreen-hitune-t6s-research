package T5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static s f4913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f4914h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f4916b;
    public final Boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DisplayMetrics f4917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f4919f;

    public s(Context context) {
        String str;
        Integer numValueOf;
        Method method;
        Boolean bool;
        Boolean bool2;
        this.f4915a = context;
        PackageManager packageManager = context.getPackageManager();
        Boolean bool3 = null;
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            str = packageInfo.versionName;
            try {
                numValueOf = Integer.valueOf(packageInfo.versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.SysInfo", "System information constructed with a context that apparently doesn't exist.");
                numValueOf = null;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            str = null;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i3 = applicationInfo.labelRes;
        this.f4918e = str;
        this.f4919f = numValueOf;
        if (i3 == 0) {
            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
            if (charSequence != null) {
                charSequence.toString();
            }
        } else {
            context.getString(i3);
        }
        try {
            method = packageManager.getClass().getMethod("hasSystemFeature", String.class);
        } catch (NoSuchMethodException unused3) {
            method = null;
        }
        if (method != null) {
            try {
                bool = (Boolean) method.invoke(packageManager, "android.hardware.nfc");
                try {
                    bool2 = (Boolean) method.invoke(packageManager, "android.hardware.telephony");
                } catch (IllegalAccessException unused4) {
                    com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.SysInfo", "System version appeared to support PackageManager.hasSystemFeature, but we were unable to call it.");
                    bool2 = null;
                } catch (InvocationTargetException unused5) {
                    com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.SysInfo", "System version appeared to support PackageManager.hasSystemFeature, but we were unable to call it.");
                    bool2 = null;
                }
            } catch (IllegalAccessException unused6) {
                bool = null;
            } catch (InvocationTargetException unused7) {
                bool = null;
            }
            bool3 = bool;
        } else {
            bool2 = null;
        }
        this.f4916b = bool3;
        this.c = bool2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f4917d = displayMetrics;
        ((WindowManager) this.f4915a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
    }
}
