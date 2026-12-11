package com.quick.qt.analytics.autotrack;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TabHost;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f23825a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f23826b = null;
    private static Class c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class f23827d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class<?> f23828e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f23829f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f23830g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f23831h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f23832i = false;
    private static final String j = "/MainWindow";
    private static final String k = "/DialogWindow";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f23833l = "/PopupWindow";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f23834m = "/CustomWindow";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Comparator<View> f23835n = new Comparator<View>() { // from class: com.quick.qt.analytics.autotrack.w.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            int iHashCode = view.hashCode();
            int iHashCode2 = view2.hashCode();
            int iD = d.a().d();
            if (iHashCode == iD) {
                return -1;
            }
            if (iHashCode2 == iD) {
                return 1;
            }
            return (view2.getHeight() * view2.getWidth()) - (view.getHeight() * view.getWidth());
        }
    };

    public static void a() {
        if (f23830g) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            f23826b = cls.getDeclaredField("mViews");
            Field declaredField = cls.getDeclaredField("sDefaultWindowManager");
            f23826b.setAccessible(true);
            if (f23826b.getType() == ArrayList.class) {
                f23831h = true;
            } else if (f23826b.getType() == View[].class) {
                f23832i = true;
            }
            declaredField.setAccessible(true);
            f23825a = declaredField.get(null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
        try {
            f23828e = Class.forName("com.android.internal.view.menu.ListMenuItemView");
            f23829f = Class.forName("com.android.internal.view.menu.MenuView$ItemView").getDeclaredMethod("getItemData", null);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
        }
        try {
            try {
                c = Class.forName("com.android.internal.policy.PhoneWindow$DecorView");
            } catch (ClassNotFoundException unused3) {
            }
        } catch (ClassNotFoundException unused4) {
            c = Class.forName("com.android.internal.policy.DecorView");
        }
        try {
            f23827d = Class.forName("android.widget.PopupWindow$PopupDecorView");
        } catch (ClassNotFoundException unused5) {
        }
        f23830g = true;
    }

    public static View[] b() {
        View[] viewArrD = d();
        if (viewArrD.length <= 1) {
            return viewArrD;
        }
        View[] viewArr = (View[]) Arrays.copyOf(viewArrD, viewArrD.length);
        Arrays.sort(viewArr, f23835n);
        return viewArr;
    }

    private static Object c(View view) throws IllegalAccessException, InvocationTargetException {
        if (view.getClass() == f23828e) {
            return f23829f.invoke(view, null);
        }
        if (u.b((Object) view) || u.a((Object) view) || u.c((Object) view)) {
            return u.a(view);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static View[] d() {
        View[] viewArr = new View[0];
        Object obj = f23825a;
        Object decorView = null;
        if (obj == null) {
            Activity activityB = d.a().b();
            if (activityB != null) {
                Window window = activityB.getWindow();
                if (window.isActive()) {
                    decorView = window.getDecorView();
                }
            }
            return activityB != null ? new View[]{decorView} : viewArr;
        }
        try {
            if (f23831h) {
                decorView = (View[]) ((ArrayList) f23826b.get(obj)).toArray(viewArr);
            } else if (f23832i) {
                decorView = (View[]) f23826b.get(obj);
            }
            if (decorView != null) {
                viewArr = decorView;
            }
        } catch (Exception unused) {
        }
        return a(viewArr);
    }

    private static String e(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof WindowManager.LayoutParams)) {
            int i3 = ((WindowManager.LayoutParams) layoutParams).type;
            if (i3 == 1) {
                return j;
            }
            if (i3 < 99 && view.getClass() == c) {
                return k;
            }
            if (i3 < 1999 && view.getClass() == f23827d) {
                return f23833l;
            }
            if (i3 < 2999) {
                return f23834m;
            }
        }
        Class<?> cls = view.getClass();
        if (cls == c) {
            return k;
        }
        return cls == f23827d ? f23833l : f23834m;
    }

    public static boolean b(View view) {
        String strE = e(view);
        return TextUtils.equals(k, strE) || TextUtils.equals(f23833l, strE);
    }

    public static String c() {
        return j;
    }

    private static String d(View view) {
        if (view instanceof TabHost) {
            return (String) p.a(view, "getCurrentTabTag", new Object[0]);
        }
        return null;
    }

    private static View[] a(View[] viewArr) {
        ArrayList arrayList = new ArrayList(viewArr.length);
        System.currentTimeMillis();
        for (View view : viewArr) {
            if (view != null) {
                arrayList.add(view);
            }
        }
        View[] viewArr2 = new View[arrayList.size()];
        arrayList.toArray(viewArr2);
        return viewArr2;
    }

    public static boolean a(Class cls) {
        if (!f23830g) {
            a();
        }
        return cls == c || cls == f23827d;
    }

    private static View a(View view, MenuItem menuItem) throws IllegalAccessException, InvocationTargetException {
        View view2;
        if ((u.d(menuItem) && menuItem.getItemId() == 16908332 && u.e(view.getParent()) && (view instanceof ImageButton) && (view2 = (View) p.a(new String[]{"androidx.appcompat.widget.Toolbar", "android.support.v7.widget.Toolbar", "android.widget.Toolbar"}, view.getParent(), "mNavButtonView")) != null && view2 == view) || c(view) == menuItem) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        int i3 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i3 >= viewGroup.getChildCount()) {
                return null;
            }
            View viewA = a(viewGroup.getChildAt(i3), menuItem);
            if (viewA != null) {
                return viewA;
            }
            i3++;
        }
    }

    public static View a(MenuItem menuItem) {
        View viewA;
        View viewA2;
        if (menuItem == null) {
            return null;
        }
        a();
        View[] viewArrD = d();
        try {
            for (View view : viewArrD) {
                if (view.getClass() == f23827d && (viewA2 = a(view, menuItem)) != null) {
                    return viewA2;
                }
            }
            for (View view2 : viewArrD) {
                if (view2.getClass() != f23827d && (viewA = a(view2, menuItem)) != null) {
                    return viewA;
                }
            }
        } catch (IllegalAccessException | InvocationTargetException | Exception unused) {
        }
        return null;
    }

    public static View a(String str) {
        View viewA;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a();
        for (View view : d()) {
            try {
                if (view.getClass() != f23827d && (viewA = a(view, str)) != null) {
                    return viewA;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static View a(View view, String str) {
        int i3 = 0;
        if (TextUtils.equals(str, d(view))) {
            return (View) p.a(view, "getCurrentTabView", new Object[0]);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i3 >= viewGroup.getChildCount()) {
                return null;
            }
            View viewA = a(viewGroup.getChildAt(i3), str);
            if (viewA != null) {
                return viewA;
            }
            i3++;
        }
    }

    public static boolean a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return (layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 1;
    }
}
