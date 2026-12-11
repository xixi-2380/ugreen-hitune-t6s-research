package com.quick.qt.analytics.autotrack;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.SwitchCompat;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23767a = "QT.AopUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList<String> f23768b = new ArrayList<String>() { // from class: com.quick.qt.analytics.autotrack.c.1
        {
            add("android##widget");
            add("android##support##v7##widget");
            add("android##support##design##widget");
            add("android##support##text##emoji##widget");
            add("androidx##appcompat##widget");
            add("androidx##emoji##widget");
            add("androidx##cardview##widget");
            add("com##google##android##material");
        }
    };

    private static boolean a(int i3) {
        return (i3 == -1 || ((-16777216) & i3) == 0 || (i3 & 16711680) == 0) ? false : true;
    }

    public static String b(View view) {
        String str = null;
        try {
            String str2 = (String) view.getTag(R.id.qt_analytics_tag_view_id);
            try {
                return (TextUtils.isEmpty(str2) && a(view.getId())) ? view.getContext().getResources().getResourceEntryName(view.getId()) : str2;
            } catch (Exception e10) {
                e = e10;
                str = str2;
                e.printStackTrace();
                return str;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static String c(View view) {
        try {
            return (String) (((CompoundButton) view).isChecked() ? view.getClass().getMethod("getTextOn", null) : view.getClass().getMethod("getTextOff", null)).invoke(view, null);
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static Object d(View view) {
        return a(view, (Activity) null);
    }

    public static String e(View view) {
        Class<?> cls;
        if (view instanceof EditText) {
            return "";
        }
        CharSequence contentDescription = null;
        try {
            cls = Class.forName("android.support.v7.widget.SwitchCompat");
        } catch (Exception unused) {
            cls = null;
        }
        if (cls == null) {
            try {
                int i3 = SwitchCompat.f7726a;
                cls = SwitchCompat.class;
            } catch (Exception unused2) {
            }
        }
        try {
            if (view instanceof CheckBox) {
                contentDescription = ((CheckBox) view).getText();
            } else if (cls != null && cls.isInstance(view)) {
                contentDescription = (String) (((CompoundButton) view).isChecked() ? view.getClass().getMethod("getTextOn", null) : view.getClass().getMethod("getTextOff", null)).invoke(view, null);
            } else if (view instanceof RadioButton) {
                contentDescription = ((RadioButton) view).getText();
            } else if (view instanceof ToggleButton) {
                ToggleButton toggleButton = (ToggleButton) view;
                contentDescription = toggleButton.isChecked() ? toggleButton.getTextOn() : toggleButton.getTextOff();
            } else if (view instanceof Button) {
                contentDescription = ((Button) view).getText();
            } else if (view instanceof CheckedTextView) {
                contentDescription = ((CheckedTextView) view).getText();
            } else if (view instanceof TextView) {
                contentDescription = ((TextView) view).getText();
            } else if (view instanceof ImageView) {
                ImageView imageView = (ImageView) view;
                if (!TextUtils.isEmpty(imageView.getContentDescription())) {
                    contentDescription = imageView.getContentDescription().toString();
                }
            } else {
                contentDescription = view.getContentDescription();
            }
            if (TextUtils.isEmpty(contentDescription) && (view instanceof TextView)) {
                contentDescription = ((TextView) view).getHint();
            }
            if (contentDescription != null && !TextUtils.isEmpty(contentDescription)) {
                return contentDescription.toString();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return "";
    }

    public static String f(View view) {
        String canonicalName = view.getClass().getCanonicalName();
        Class<?> clsB = b("android.support.v7.widget.CardView");
        if (clsB != null && clsB.isInstance(view)) {
            return a(canonicalName, "CardView");
        }
        Class<?> clsB2 = b("androidx.cardview.widget.CardView");
        if (clsB2 != null && clsB2.isInstance(view)) {
            return a(canonicalName, "CardView");
        }
        Class<?> clsB3 = b("android.support.design.widget.NavigationView");
        if (clsB3 != null && clsB3.isInstance(view)) {
            return a(canonicalName, "NavigationView");
        }
        Class<?> clsB4 = b("com.google.android.material.navigation.NavigationView");
        return (clsB4 == null || !clsB4.isInstance(view)) ? canonicalName : a(canonicalName, "NavigationView");
    }

    public static String g(View view) {
        String canonicalName = view.getClass().getCanonicalName();
        Class<?> clsB = b("android.widget.Switch");
        if (clsB != null && clsB.isInstance(view)) {
            return a(canonicalName, "Switch");
        }
        Class<?> clsB2 = b("android.support.v7.widget.SwitchCompat");
        if (clsB2 != null && clsB2.isInstance(view)) {
            return a(canonicalName, "SwitchCompat");
        }
        Class<?> clsB3 = b("androidx.appcompat.widget.SwitchCompat");
        return (clsB3 == null || !clsB3.isInstance(view)) ? canonicalName : a(canonicalName, "SwitchCompat");
    }

    private static String h(View view) {
        try {
            String str = null;
            for (ViewParent parent = view.getParent(); TextUtils.isEmpty(str) && (parent instanceof View); parent = parent.getParent()) {
                str = (String) ((View) parent).getTag(R.id.qt_analytics_tag_view_fragment_name);
            }
            return str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static Activity a(Context context, View view) {
        Activity activity;
        Object tag;
        Activity activity2 = null;
        if (context != null) {
            try {
                if (!(context instanceof Activity)) {
                    if (context instanceof ContextWrapper) {
                        while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        }
                    }
                    return (activity2 == null || view == null || (tag = view.getTag(R.id.qt_analytics_tag_view_activity)) == null || !(tag instanceof Activity)) ? activity2 : (Activity) tag;
                }
                activity = (Activity) context;
                activity2 = activity;
                if (activity2 == null) {
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return activity2;
    }

    public static String b(Activity activity) {
        Object objInvoke;
        CharSequence charSequence;
        try {
            if ("com.tencent.connect.common.AssistActivity".equals(activity.getClass().getCanonicalName())) {
                if (TextUtils.isEmpty(activity.getTitle())) {
                    return null;
                }
                return activity.getTitle().toString();
            }
            ActionBar actionBar = activity.getActionBar();
            if (actionBar != null) {
                if (!TextUtils.isEmpty(actionBar.getTitle())) {
                    return actionBar.getTitle().toString();
                }
            } else {
                try {
                    Class<?> clsA = a();
                    if (clsA != null && clsA.isInstance(activity) && (objInvoke = activity.getClass().getMethod("getSupportActionBar", null).invoke(activity, null)) != null && (charSequence = (CharSequence) objInvoke.getClass().getMethod("getTitle", null).invoke(objInvoke, null)) != null) {
                        return charSequence.toString();
                    }
                } catch (Exception unused) {
                }
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String c(Activity activity) {
        PackageManager packageManager;
        if (activity != null) {
            try {
                String strB = b(activity);
                if (TextUtils.isEmpty(strB)) {
                    strB = null;
                }
                if (TextUtils.isEmpty(strB)) {
                    strB = activity.getTitle().toString();
                }
                if (TextUtils.isEmpty(strB) && (packageManager = activity.getPackageManager()) != null) {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(activity.getComponentName(), 0);
                    if (!TextUtils.isEmpty(activityInfo.loadLabel(packageManager))) {
                        return activityInfo.loadLabel(packageManager).toString();
                    }
                }
                return strB;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean a(Class cls) {
        if (cls == null) {
            return true;
        }
        try {
            List<Class> ignoredViewTypeList = AutoTrackManager.getInstance().getIgnoredViewTypeList();
            if (ignoredViewTypeList.isEmpty()) {
                return false;
            }
            Iterator<Class> it = ignoredViewTypeList.iterator();
            while (it.hasNext()) {
                if (it.next().isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean a(View view) {
        if (view == null) {
            return true;
        }
        try {
            List<Class> ignoredViewTypeList = AutoTrackManager.getInstance().getIgnoredViewTypeList();
            if (ignoredViewTypeList != null) {
                Iterator<Class> it = ignoredViewTypeList.iterator();
                while (it.hasNext()) {
                    if (it.next().isAssignableFrom(view.getClass())) {
                        return true;
                    }
                }
            }
            return "1".equals(view.getTag(R.id.qt_analytics_tag_view_ignored));
        } catch (Exception e10) {
            e10.printStackTrace();
            return true;
        }
    }

    private static Class<?> b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static boolean a(View view, JSONObject jSONObject, boolean z10) {
        if (view != null && jSONObject != null) {
            try {
                if (!u.b(view, z10)) {
                    return false;
                }
                Context context = view.getContext();
                JSONObject jSONObject2 = new JSONObject();
                Activity activityA = a(context, view);
                String strB = b(view);
                if (!TextUtils.isEmpty(strB)) {
                    jSONObject2.put(b.f23752e, strB);
                }
                s sVarG = u.g(view);
                String strD = sVarG.d();
                if (!TextUtils.isEmpty(strD)) {
                    jSONObject2.put(b.f23754g, strD);
                }
                jSONObject2.put(b.f23753f, sVarG.e());
                if (activityA != null) {
                    a(a(activityA), jSONObject2);
                }
                Object objA = a(view, activityA);
                if (objA != null) {
                    a(jSONObject2, objA, activityA);
                }
                o.a(jSONObject2, jSONObject);
                return true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static Object a(View view, Activity activity) {
        Window window;
        if (view == null) {
            return null;
        }
        try {
            String strH = (String) view.getTag(R.id.qt_analytics_tag_view_fragment_name);
            if (TextUtils.isEmpty(strH)) {
                if (activity == null) {
                    activity = a(view.getContext(), view);
                }
                if (activity != null && (window = activity.getWindow()) != null && window.isActive() && window.getDecorView().getRootView().getTag(R.id.qt_analytics_tag_view_fragment_name) != null) {
                    strH = h(view);
                }
            }
            return h.a(strH);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if ((obj instanceof Date) && !"$time".equals(next)) {
                    jSONObject2.put(next, r.a((Date) obj, Locale.CHINA));
                } else {
                    jSONObject2.put(next, obj);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject a(Activity activity) {
        JSONObject jSONObject = new JSONObject();
        try {
            String[] strArrE = e.e();
            jSONObject.put(b.f23758m, strArrE[0]);
            jSONObject.put(b.f23760o, activity.getClass().getCanonicalName());
            String strC = c(activity);
            if (!TextUtils.isEmpty(strC)) {
                jSONObject.put(b.f23762q, strC);
            }
            jSONObject.put(b.f23759n, strArrE[1]);
            if (activity instanceof PageAutoTracker) {
                PageAutoTracker pageAutoTracker = (PageAutoTracker) activity;
                String pageName = pageAutoTracker.getPageName();
                String refPageName = pageAutoTracker.getRefPageName();
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(pageName)) {
                    jSONObject2.put(b.f23758m, pageName);
                }
                if (!TextUtils.isEmpty(refPageName)) {
                    jSONObject2.put(b.f23759n, refPageName);
                }
                a(jSONObject2, jSONObject);
            }
            return jSONObject;
        } catch (Exception e10) {
            e10.printStackTrace();
            return new JSONObject();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    public static void a(JSONObject jSONObject, Object obj, Activity activity) {
        String strOptString;
        String strOptString2;
        String str;
        try {
            String[] strArrE = e.e();
            String str2 = null;
            if (obj instanceof PageAutoTracker) {
                PageAutoTracker pageAutoTracker = (PageAutoTracker) obj;
                String pageName = pageAutoTracker.getPageName();
                String refPageName = pageAutoTracker.getRefPageName();
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(pageName)) {
                    jSONObject2.put(b.f23758m, pageName);
                }
                if (!TextUtils.isEmpty(refPageName)) {
                    jSONObject2.put(b.f23759n, refPageName);
                }
                strOptString = jSONObject2.has(b.f23758m) ? jSONObject2.optString(b.f23758m) : null;
                strOptString2 = jSONObject2.has(b.f23759n) ? jSONObject2.optString(b.f23759n) : null;
                a(jSONObject2, jSONObject);
            } else {
                strOptString = null;
                strOptString2 = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(null);
            boolean zIsEmpty2 = TextUtils.isEmpty(strOptString);
            boolean zIsEmpty3 = TextUtils.isEmpty(strOptString2);
            boolean zIsEmpty4 = TextUtils.isEmpty(null);
            if (zIsEmpty || zIsEmpty2 || zIsEmpty3) {
                if (activity == null) {
                    activity = a(obj);
                }
                if (activity != null) {
                    String strC = zIsEmpty ? c(activity) : null;
                    if (zIsEmpty2) {
                        strOptString = strArrE[0];
                    }
                    if (zIsEmpty4) {
                        Locale locale = Locale.CHINA;
                        str2 = activity.getClass().getCanonicalName() + "|" + obj.getClass().getCanonicalName();
                    }
                    if (zIsEmpty3) {
                        strOptString2 = strArrE[1];
                    }
                    str = str2;
                    str2 = strC;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(b.f23762q, str2);
            }
            if (!TextUtils.isEmpty(strOptString)) {
                jSONObject.put(b.f23758m, strOptString);
            } else {
                jSONObject.put(b.f23758m, "");
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                jSONObject.put(b.f23759n, strOptString2);
            } else {
                jSONObject.put(b.f23759n, "");
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(b.f23760o, str);
            } else {
                jSONObject.put(b.f23760o, "");
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static Activity a(Object obj) {
        try {
            Method method = obj.getClass().getMethod("getActivity", null);
            if (method != null) {
                return (Activity) method.invoke(obj, null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static Class<?> a() {
        Class<?> cls;
        try {
            cls = Class.forName("android.support.v7.app.AppCompatActivity");
        } catch (Exception unused) {
            cls = null;
        }
        if (cls != null) {
            return cls;
        }
        try {
            int i3 = AbstractActivityC1757j.f30962a;
            return AbstractActivityC1757j.class;
        } catch (Exception unused2) {
            return cls;
        }
    }

    public static String a(StringBuilder sb2, ViewGroup viewGroup) {
        if (sb2 == null) {
            try {
                sb2 = new StringBuilder();
            } catch (Throwable th) {
                UMRTLog.d(f23767a, th.getMessage());
                return sb2 != null ? sb2.toString() : "";
            }
        }
        if (viewGroup == null) {
            return sb2.toString();
        }
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt != null && childAt.getVisibility() == 0) {
                if (childAt instanceof ViewGroup) {
                    a(sb2, (ViewGroup) childAt);
                } else if (!a(childAt)) {
                    String strE = e(childAt);
                    if (!TextUtils.isEmpty(strE)) {
                        sb2.append(strE);
                        sb2.append("-");
                    }
                }
            }
        }
        return sb2.toString();
    }

    private static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplace = str.replace(".", "##");
        Iterator<String> it = f23768b.iterator();
        while (it.hasNext()) {
            if (strReplace.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static String a(String str, String str2) {
        return (!TextUtils.isEmpty(str) && (TextUtils.isEmpty(str2) || !a(str))) ? str : str2;
    }

    public static s a(Activity activity, View view, JSONObject jSONObject) {
        if (view == null || activity == null) {
            return null;
        }
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        String strF = u.f(view);
        if (!TextUtils.isEmpty(strF)) {
            jSONObject.put(b.f23756i, strF);
        }
        s sVarA = t.a().a(view);
        if (sVarA != null) {
            if (!TextUtils.isEmpty(sVarA.c())) {
                jSONObject.put(b.j, sVarA.c());
            }
            if (!TextUtils.isEmpty(sVarA.a())) {
                jSONObject.put(b.f23755h, sVarA.a());
            }
            return sVarA;
        }
        return null;
    }
}
