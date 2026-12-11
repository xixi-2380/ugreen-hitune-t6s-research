package com.quick.qt.analytics.autotrack;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.recyclerview.widget.RecyclerView;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f23816a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f23817b = b();
    private static Method c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class f23818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static LruCache<Class, String> f23819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static SparseArray f23820f;

    public static boolean a(Object obj) {
        return p.a(obj, "android.support.v7.view.menu.ListMenuItemView");
    }

    public static boolean b(Object obj) {
        return p.a(obj, "androidx.appcompat.view.menu.ListMenuItemView");
    }

    public static boolean c(Object obj) {
        return p.a(obj, "com.google.android.material.bottomnavigation.BottomNavigationItemView", "android.support.design.internal.NavigationMenuItemView");
    }

    public static boolean d(Object obj) {
        return p.a(obj, "androidx.appcompat.view.menu.ActionMenuItem");
    }

    public static boolean e(Object obj) {
        return p.a(obj, "androidx.appcompat.widget.Toolbar", "android.support.v7.widget.Toolbar", "android.widget.Toolbar");
    }

    public static boolean f(Object obj) {
        return (obj instanceof WebView) || g(obj) || m(obj);
    }

    public static boolean g(Object obj) {
        return p.a(obj, "com.tencent.smtt.sdk.WebView");
    }

    public static boolean h(Object obj) {
        Class cls;
        boolean zA = p.a(obj, "android.support.v7.widget.RecyclerView", "androidx.recyclerview.widget.RecyclerView");
        if (zA) {
            return zA;
        }
        return f23816a && obj != null && (cls = f23818d) != null && cls.isAssignableFrom(obj.getClass());
    }

    private static boolean i(Object obj) {
        return p.a(obj, "android.support.v4.widget.SwipeRefreshLayout", "androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
    }

    private static boolean j(Object obj) {
        return p.a(obj, "android.support.design.widget.NavigationView", "com.google.android.material.navigation.NavigationView");
    }

    private static boolean k(Object obj) {
        return p.a(obj, "android.support.v4.view.ViewPager");
    }

    private static boolean l(Object obj) {
        return p.a(obj, "androidx.viewpager.widget.ViewPager");
    }

    private static boolean m(Object obj) {
        return p.a(obj, "com.alipay.mobile.nebulauc.impl.UCWebView$WebViewEx");
    }

    private static String n(Object obj) {
        String string = null;
        try {
            Class<?> clsA = p.a(new String[]{"android.support.design.widget.TabLayout$Tab", "com.google.android.material.tabs.TabLayout$Tab"});
            if (clsA != null) {
                Object objA = p.a(obj, "getText", new Object[0]);
                string = objA != null ? objA.toString() : null;
                View view = (View) p.a(clsA, obj, "mCustomView", "customView");
                if (view != null) {
                    StringBuilder sb2 = new StringBuilder();
                    if (!(view instanceof ViewGroup)) {
                        return c.e(view);
                    }
                    String strA = c.a(sb2, (ViewGroup) view);
                    return !TextUtils.isEmpty(strA) ? strA.toString().substring(0, strA.length() - 1) : strA;
                }
            }
        } catch (Exception unused) {
        }
        return string;
    }

    private static String a(Class cls) {
        if (f23819e == null) {
            f23819e = new LruCache<>(100);
        }
        String str = f23819e.get(cls);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String canonicalName = cls.getCanonicalName();
        if (TextUtils.isEmpty(canonicalName)) {
            canonicalName = "Anonymous";
        }
        synchronized (u.class) {
            f23819e.put(cls, canonicalName);
        }
        a((Class<?>) cls, canonicalName);
        return canonicalName;
    }

    private static boolean b() {
        try {
            try {
                Class.forName("android.support.v7.widget.RecyclerView");
                return true;
            } catch (ClassNotFoundException unused) {
                int i3 = RecyclerView.HORIZONTAL;
                return true;
            }
        } catch (ClassNotFoundException unused2) {
            return false;
        }
    }

    public static boolean c(View view) {
        if (view == null || !b(view)) {
            return false;
        }
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            if (!b((View) parent) || (parent = parent.getParent()) == null) {
                return false;
            }
        }
        return true;
    }

    public static JSONObject d(View view) {
        if (view == null) {
            return null;
        }
        Activity activityA = c.a(view.getContext(), view);
        if (activityA == null) {
            activityA = d.a().b();
        }
        if (activityA == null || activityA.getWindow() == null || !activityA.getWindow().isActive()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Object objA = c.a(view, activityA);
        if (objA == null) {
            return c.a(activityA);
        }
        c.a(jSONObject, objA, activityA);
        return jSONObject;
    }

    public static s e(View view) {
        return a(view, false);
    }

    public static String f(View view) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        do {
            ViewParent parent = view.getParent();
            arrayList.add(view.getClass().getCanonicalName() + "[" + a(parent, view) + "]");
            z10 = parent instanceof ViewGroup;
            if (z10) {
                view = (ViewGroup) parent;
            }
        } while (z10);
        Collections.reverse(arrayList);
        StringBuilder sb2 = new StringBuilder();
        for (int i3 = 1; i3 < arrayList.size(); i3++) {
            sb2.append((String) arrayList.get(i3));
            if (i3 != arrayList.size() - 1) {
                sb2.append("/");
            }
        }
        return sb2.toString();
    }

    public static s g(View view) {
        return c(view, false);
    }

    private static Object i(View view) {
        try {
            Class<?> clsA = p.a(new String[]{"android.support.design.widget.TabLayout$TabView", "com.google.android.material.tabs.TabLayout$TabView"});
            if (clsA == null || !clsA.isAssignableFrom(view.getClass())) {
                return null;
            }
            return p.a(clsA, view, "mTab", "tab");
        } catch (Exception unused) {
            return null;
        }
    }

    private static int j(View view) {
        try {
            Object objInvoke = view.getClass().getMethod("getCurrentItem", null).invoke(view, null);
            if (objInvoke != null) {
                return ((Integer) objInvoke).intValue();
            }
            return -1;
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return -1;
        }
    }

    private static boolean k(View view) {
        return (view instanceof AdapterView) || h((Object) view) || l((Object) view) || k((Object) view);
    }

    private static void l(View view) {
        if (view.getLayerType() != 0) {
            view.invalidate();
        }
    }

    public static boolean h(View view) {
        if (view == null) {
            return false;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String str = (String) view.getTag(R.id.qt_analytics_tag_view_onclick_timestamp);
            if (!TextUtils.isEmpty(str) && jElapsedRealtime - Long.parseLong(str) < 500) {
                return true;
            }
            view.setTag(R.id.qt_analytics_tag_view_onclick_timestamp, String.valueOf(jElapsedRealtime));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }

    private static Class<?> b(Class<?> cls) {
        while (cls != null && !cls.equals(ViewGroup.class)) {
            try {
                c = cls.getDeclaredMethod("getChildAdapterPosition", View.class);
            } catch (NoSuchMethodException unused) {
            }
            if (c == null) {
                try {
                    c = cls.getDeclaredMethod("getChildPosition", View.class);
                } catch (NoSuchMethodException unused2) {
                }
            }
            if (c != null) {
                return cls;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01b7 A[PHI: r0 r2
  0x01b7: PHI (r0v9 java.lang.String) = 
  (r0v1 java.lang.String)
  (r0v1 java.lang.String)
  (r0v1 java.lang.String)
  (r0v1 java.lang.String)
  (r0v1 java.lang.String)
  (r0v1 java.lang.String)
  (r0v8 java.lang.String)
  (r0v10 java.lang.String)
 binds: [B:72:0x0186, B:58:0x014a, B:100:0x01b7, B:60:0x0156, B:62:0x0168, B:63:0x016a, B:31:0x00bc, B:26:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r2v13 java.lang.String) = 
  (r2v0 java.lang.String)
  (r2v0 java.lang.String)
  (r2v0 java.lang.String)
  (r2v0 java.lang.String)
  (r2v0 java.lang.String)
  (r2v6 java.lang.String)
  (r2v0 java.lang.String)
  (r2v0 java.lang.String)
 binds: [B:72:0x0186, B:58:0x014a, B:100:0x01b7, B:60:0x0156, B:62:0x0168, B:63:0x016a, B:31:0x00bc, B:26:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v40, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v45, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v50, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v56, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v60, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v64, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v68, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v69, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v71, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v75, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v76, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v77, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v89, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v91 */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r1v93 */
    /* JADX WARN: Type inference failed for: r1v94 */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    public static s c(View view, boolean z10) {
        ?? contentDescription;
        Exception e10;
        String canonicalName = view.getClass().getCanonicalName();
        if (view instanceof CheckBox) {
            canonicalName = c.a(canonicalName, "CheckBox");
            contentDescription = ((CheckBox) view).getText();
        } else if (view instanceof RadioButton) {
            canonicalName = c.a(canonicalName, "RadioButton");
            contentDescription = ((RadioButton) view).getText();
        } else if (view instanceof ToggleButton) {
            canonicalName = c.a(canonicalName, "ToggleButton");
            contentDescription = c.c(view);
        } else if (view instanceof CompoundButton) {
            canonicalName = c.g(view);
            contentDescription = c.c(view);
        } else if (view instanceof Button) {
            canonicalName = c.a(canonicalName, "Button");
            contentDescription = ((Button) view).getText();
        } else if (view instanceof CheckedTextView) {
            canonicalName = c.a(canonicalName, "CheckedTextView");
            contentDescription = ((CheckedTextView) view).getText();
        } else if (view instanceof TextView) {
            canonicalName = c.a(canonicalName, "TextView");
            contentDescription = ((TextView) view).getText();
        } else {
            String str = null;
            if (view instanceof ImageButton) {
                canonicalName = c.a(canonicalName, "ImageButton");
                ImageButton imageButton = (ImageButton) view;
                if (TextUtils.isEmpty(imageButton.getContentDescription())) {
                    contentDescription = str;
                } else {
                    contentDescription = imageButton.getContentDescription().toString();
                }
            } else if (view instanceof ImageView) {
                canonicalName = c.a(canonicalName, "ImageView");
                ImageView imageView = (ImageView) view;
                if (TextUtils.isEmpty(imageView.getContentDescription())) {
                    contentDescription = str;
                } else {
                    contentDescription = imageView.getContentDescription().toString();
                }
            } else if (view instanceof RatingBar) {
                canonicalName = c.a(canonicalName, "RatingBar");
                contentDescription = String.valueOf(((RatingBar) view).getRating());
            } else if (view instanceof SeekBar) {
                canonicalName = c.a(canonicalName, "SeekBar");
                contentDescription = String.valueOf(((SeekBar) view).getProgress());
            } else if (view instanceof Spinner) {
                canonicalName = c.a(canonicalName, "Spinner");
                try {
                    contentDescription = c.a(new StringBuilder(), (ViewGroup) view);
                    try {
                        if (!TextUtils.isEmpty(contentDescription)) {
                            contentDescription = contentDescription.toString().substring(0, contentDescription.length() - 1);
                        }
                    } catch (Exception e11) {
                        e10 = e11;
                        e10.printStackTrace();
                    }
                } catch (Exception e12) {
                    e10 = e12;
                    contentDescription = 0;
                }
            } else {
                Object objI = i(view);
                if (objI != null) {
                    contentDescription = n(objI);
                    canonicalName = c.a(canonicalName, "TabLayout");
                } else {
                    if (c((Object) view)) {
                        Object objA = a(view);
                        if (objA != null) {
                            try {
                                Class<?> clsA = p.a(new String[]{"androidx.appcompat.view.menu.MenuItemImpl"});
                                if (clsA != null) {
                                    String str2 = (String) p.a(clsA, objA, "mTitle");
                                    if (!TextUtils.isEmpty(str2)) {
                                        str = str2;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } else if (j((Object) view)) {
                        contentDescription = b(view) ? "Open" : "Close";
                        canonicalName = c.a(canonicalName, "NavigationView");
                    } else if (view instanceof ViewGroup) {
                        canonicalName = c.f(view);
                        contentDescription = view.getContentDescription();
                        if (TextUtils.isEmpty(contentDescription)) {
                            try {
                                contentDescription = c.a(new StringBuilder(), (ViewGroup) view);
                                if (!TextUtils.isEmpty(contentDescription)) {
                                    contentDescription = contentDescription.toString().substring(0, contentDescription.length() - 1);
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    contentDescription = str;
                }
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(contentDescription);
        ?? hint = contentDescription;
        if (zIsEmpty && (view instanceof TextView)) {
            hint = contentDescription;
            hint = ((TextView) view).getHint();
        }
        hint = contentDescription;
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        ?? contentDescription2 = hint;
        if (zIsEmpty2) {
            contentDescription2 = view.getContentDescription();
        }
        String str3 = "";
        ?? text = contentDescription2;
        if (view instanceof EditText) {
            text = z10 ? ((EditText) view).getText() : "";
        }
        ?? r3 = str3;
        if (!TextUtils.isEmpty(text)) {
            r3 = text;
        }
        return new s(r3.toString(), canonicalName);
    }

    private static int b(View view, View view2) {
        try {
            if (view.getClass() == f23818d) {
                return ((Integer) c.invoke(view, view2)).intValue();
            }
            return -1;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return -1;
        }
    }

    public static boolean b(View view) {
        if (view != null && view.getWindowVisibility() != 8) {
            if (w.a(view.getClass())) {
                return true;
            }
            if (view.getWidth() > 0 && view.getHeight() > 0 && view.getAlpha() > CropImageView.DEFAULT_ASPECT_RATIO && view.getLocalVisibleRect(new Rect())) {
                return !(view.getVisibility() == 0 || view.getAnimation() == null || !view.getAnimation().getFillAfter()) || view.getVisibility() == 0;
            }
        }
        return false;
    }

    private static Object a(View view, View view2) {
        Object objD = c.d(view);
        Object objD2 = c.d(view2);
        if (objD != null || objD2 == null) {
            return null;
        }
        return objD2;
    }

    private static int a(View view, ViewGroup viewGroup) {
        Object objInvoke;
        if (h((Object) viewGroup)) {
            try {
                c = viewGroup.getClass().getDeclaredMethod("getChildAdapterPosition", View.class);
            } catch (NoSuchMethodException unused) {
            }
            if (c == null) {
                try {
                    c = viewGroup.getClass().getDeclaredMethod("getChildPosition", View.class);
                } catch (NoSuchMethodException unused2) {
                }
            }
            try {
                Method method = c;
                if (method == null || (objInvoke = method.invoke(viewGroup, view)) == null) {
                    return -1;
                }
                return ((Integer) objInvoke).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused3) {
                return -1;
            }
        }
        if (f23816a) {
            return b(viewGroup, view);
        }
        return -1;
    }

    public static boolean b(View view, boolean z10) {
        if (view instanceof CheckBox) {
            return z10;
        }
        if (view instanceof RadioButton) {
            return z10;
        }
        if (view instanceof ToggleButton) {
            return z10;
        }
        return !(view instanceof CompoundButton) || z10;
    }

    public static Object a(View view) {
        try {
            return view.getClass().getMethod("getItemData", null).invoke(view, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static void a(Class<?> cls, String str) {
        if (f23817b || f23816a || str == null || !str.contains("RecyclerView")) {
            return;
        }
        try {
            if (b(cls) == null || c == null) {
                return;
            }
            f23818d = cls;
            f23816a = true;
        } catch (Exception unused) {
        }
    }

    public static void a(View[] viewArr) {
        for (View view : viewArr) {
            if (c(view) && view.isHardwareAccelerated()) {
                l(view);
                if (view instanceof ViewGroup) {
                    a((ViewGroup) view);
                }
            }
        }
    }

    private static void a(ViewGroup viewGroup) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (b(childAt)) {
                l(childAt);
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt);
                }
            }
        }
    }

    public static s a(View view, boolean z10) {
        int iIndexOf;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(view);
        for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            arrayList.add((ViewGroup) parent);
        }
        int size = arrayList.size();
        View view2 = (View) arrayList.get(size - 1);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        String strA = null;
        if (!(view2 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view2;
        String strD = null;
        for (int i3 = size - 2; i3 >= 0; i3--) {
            View view3 = (View) arrayList.get(i3);
            s sVarA = a(view3, viewGroup.indexOfChild(view3), z10);
            if (sVarA != null) {
                if (!TextUtils.isEmpty(sVarA.c()) && sVarA.c().contains("-") && !TextUtils.isEmpty(strA) && (iIndexOf = sb3.indexOf("-")) != -1) {
                    sb3.replace(iIndexOf, iIndexOf + 1, String.valueOf(strA));
                }
                sb2.append(sVarA.b());
                sb3.append(sVarA.c());
                strA = sVarA.a();
                strD = sVarA.d();
            }
            if (!(view3 instanceof ViewGroup)) {
                break;
            }
            viewGroup = (ViewGroup) view3;
        }
        return new s(view, strA, sb2.toString(), sb3.toString(), strD);
    }

    private static int a(View view, int i3) {
        int iA;
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (!l((Object) viewGroup) && !k((Object) viewGroup)) {
                if (viewGroup instanceof AdapterView) {
                    return ((AdapterView) viewGroup).getFirstVisiblePosition() + i3;
                }
                if (h((Object) viewGroup) && (iA = a(view, viewGroup)) >= 0) {
                    return iA;
                }
            } else {
                return j((View) viewGroup);
            }
        }
        return i3;
    }

    public static boolean a(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass.getCanonicalName() != null; superclass = superclass.getSuperclass()) {
            if (superclass.getCanonicalName().equals(str)) {
                return true;
            }
            if (superclass == Object.class) {
                return false;
            }
        }
        return false;
    }

    public static int a(ViewParent viewParent, View view) {
        try {
            if (!(viewParent instanceof ViewGroup)) {
                return -1;
            }
            ViewGroup viewGroup = (ViewGroup) viewParent;
            String strB = c.b(view);
            String canonicalName = view.getClass().getCanonicalName();
            int i3 = 0;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (a(childAt, canonicalName)) {
                    String strB2 = c.b(childAt);
                    if ((strB == null || strB.equals(strB2)) && childAt == view) {
                        return i3;
                    }
                    i3++;
                }
            }
            return -1;
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static s a(View view, int i3, boolean z10) {
        String str;
        boolean z11;
        boolean z12;
        int iA = a(view, i3);
        ViewParent parent = view.getParent();
        String str2 = null;
        if (parent == 0) {
            return null;
        }
        if ((w.a(view.getClass()) && !(parent instanceof View)) || !(parent instanceof View)) {
            return null;
        }
        View view2 = (View) parent;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        String strA = a((Class) view.getClass());
        Object parent2 = view2.getParent();
        if (parent2 instanceof View) {
            View view3 = (View) parent2;
            if (f23820f == null) {
                f23820f = new SparseArray();
            }
            String str3 = (String) f23820f.get(view3.hashCode());
            if (!TextUtils.isEmpty(str3)) {
                str2 = str3;
            }
        }
        if (view2 instanceof ExpandableListView) {
            ExpandableListView expandableListView = (ExpandableListView) view2;
            long expandableListPosition = expandableListView.getExpandableListPosition(iA);
            if (ExpandableListView.getPackedPositionType(expandableListPosition) != 2) {
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(expandableListPosition);
                int packedPositionChild = ExpandableListView.getPackedPositionChild(expandableListPosition);
                if (packedPositionChild != -1) {
                    str2 = String.format(Locale.CHINA, "%d:%d", Integer.valueOf(packedPositionGroup), Integer.valueOf(packedPositionChild));
                    sb3.append((CharSequence) sb2);
                    sb3.append("/ELVG[");
                    sb3.append(packedPositionGroup);
                    sb3.append("]/ELVC[-]/");
                    sb3.append(strA);
                    sb3.append("[0]");
                    sb2.append("/ELVG[");
                    androidx.media3.common.d.B(sb2, packedPositionGroup, "]/ELVC[", packedPositionChild, "]/");
                    sb2.append(strA);
                    sb2.append("[0]");
                } else {
                    String str4 = String.format(Locale.CHINA, "%d", Integer.valueOf(packedPositionGroup));
                    sb3.append((CharSequence) sb2);
                    sb3.append("/ELVG[-]/");
                    sb3.append(strA);
                    sb3.append("[0]");
                    sb2.append("/ELVG[");
                    sb2.append(packedPositionGroup);
                    sb2.append("]/");
                    sb2.append(strA);
                    sb2.append("[0]");
                    str2 = str4;
                }
                z12 = true;
            } else {
                if (iA < expandableListView.getHeaderViewsCount()) {
                    sb2.append("/ELH[");
                    sb2.append(iA);
                    sb2.append("]/");
                    sb2.append(strA);
                    sb2.append("[0]");
                    sb3.append("/ELH[");
                    sb3.append(iA);
                    androidx.compose.foundation.text.o.B(sb3, "]/", strA, "[0]");
                } else {
                    int count = iA - (expandableListView.getCount() - expandableListView.getFooterViewsCount());
                    sb2.append("/ELF[");
                    sb2.append(count);
                    androidx.compose.foundation.text.o.B(sb2, "]/", strA, "[0]");
                    sb3.append("/ELF[");
                    sb3.append(count);
                    sb3.append("]/");
                    sb3.append(strA);
                    sb3.append("[0]");
                }
                z12 = false;
            }
            str = str2;
            z11 = z12;
        } else if (k(view2)) {
            String str5 = String.format(Locale.CHINA, "%d", Integer.valueOf(iA));
            sb3.append((CharSequence) sb2);
            sb3.append("/");
            sb3.append(strA);
            sb3.append("[-]");
            D0.c.C(sb2, "/", strA, "[", str5);
            sb2.append("]");
            str = str5;
            z11 = true;
        } else {
            if (i((Object) view2)) {
                androidx.compose.foundation.text.o.B(sb2, "/", strA, "[0]");
                androidx.compose.foundation.text.o.B(sb3, "/", strA, "[0]");
            } else {
                Object objA = a(view2, view);
                if (objA != null) {
                    String strA2 = a((Class) objA.getClass());
                    androidx.compose.foundation.text.o.B(sb2, "/", strA2, "[0]");
                    androidx.compose.foundation.text.o.B(sb3, "/", strA2, "[0]");
                } else {
                    int iA2 = a(parent, view);
                    sb2.append("/");
                    sb2.append(strA);
                    sb2.append("[");
                    sb2.append(iA2);
                    sb2.append("]");
                    sb3.append("/");
                    sb3.append(strA);
                    sb3.append("[");
                    sb3.append(iA2);
                    sb3.append("]");
                }
            }
            str = str2;
            z11 = false;
        }
        if (w.a(view2.getClass())) {
            if (sb2.length() > 0) {
                sb2.deleteCharAt(0);
            }
            if (sb3.length() > 0) {
                sb3.deleteCharAt(0);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if (f23820f == null) {
                f23820f = new SparseArray();
            }
            f23820f.put(view2.hashCode(), str);
        }
        s sVarC = c(view, z10);
        return new s(view, str, sb2.toString(), sb3.toString(), sVarC.d(), sVarC.e(), z11);
    }

    public static void a() {
        SparseArray sparseArray = f23820f;
        if (sparseArray != null) {
            sparseArray.clear();
        }
    }

    public static Activity a(Context context, View view) {
        Activity activity;
        Object tag;
        Activity activity2 = null;
        if (context != null) {
            try {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    if (context instanceof ContextWrapper) {
                        while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        }
                    }
                    return (activity2 == null || view == null || (tag = view.getTag(R.id.qt_analytics_tag_view_id)) == null || !(tag instanceof Activity)) ? activity2 : (Activity) tag;
                }
                activity2 = activity;
                if (activity2 == null) {
                }
            } catch (Exception e10) {
                MLog.e(e10);
            }
        }
        return activity2;
    }
}
