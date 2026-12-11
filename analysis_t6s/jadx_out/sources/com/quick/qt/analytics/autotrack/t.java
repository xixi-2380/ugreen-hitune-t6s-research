package com.quick.qt.analytics.autotrack;

import android.app.Activity;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class t implements ViewTreeObserver.OnGlobalFocusChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile t f23810a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f23811b = "QT.ViewTreeStatusObservable";
    private Runnable c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray<s> f23812d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<String, s> f23813e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap<String, s> f23814f = new HashMap<>();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            UMRTLog.i(t.f23811b, "start traverse...");
            t.this.e();
            UMRTLog.i(t.f23811b, "stop traverse...");
        }
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sbW = androidx.compose.foundation.text.o.w(str);
        if (!TextUtils.isEmpty(str2)) {
            sbW.append(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sbW.append(str3);
        }
        return sbW.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        b(null);
    }

    public void b() {
        try {
            f.a().a(this.c, 100L);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void c() {
        try {
            HashMap<String, s> map = this.f23814f;
            if (map != null) {
                map.clear();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public List<View> d() {
        try {
            if (this.f23814f.size() == 0) {
                e();
            }
            if (this.f23814f.size() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<s> it = this.f23814f.values().iterator();
            while (it.hasNext()) {
                WeakReference<View> weakReferenceG = it.next().g();
                if (weakReferenceG != null && weakReferenceG.get() != null) {
                    arrayList.add(weakReferenceG.get());
                }
            }
            return arrayList;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        UMRTLog.i(f23811b, "onGlobalFocusChanged");
        b();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        UMRTLog.i(f23811b, "onGlobalLayout");
        b();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        UMRTLog.i(f23811b, "onScrollChanged");
        b();
    }

    private void b(View view) {
        try {
            SparseArray<s> sparseArray = new SparseArray<>();
            HashMap<String, s> map = new HashMap<>();
            HashMap<String, s> map2 = new HashMap<>();
            if (view != null) {
                a(view, sparseArray, map, map2);
            } else {
                for (View view2 : w.b()) {
                    a(view2, sparseArray, map, map2);
                }
            }
            this.f23813e.clear();
            this.f23812d.clear();
            this.f23814f.clear();
            this.f23813e = map;
            this.f23812d = sparseArray;
            this.f23814f = map2;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static t a() {
        if (f23810a == null) {
            synchronized (t.class) {
                try {
                    if (f23810a == null) {
                        f23810a = new t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23810a;
    }

    public s a(View view) {
        s sVarE = null;
        try {
            s sVar = this.f23812d.get(view.hashCode());
            if (sVar != null) {
                return sVar;
            }
            try {
                sVarE = u.e(view);
                if (sVarE == null) {
                    return sVarE;
                }
                this.f23812d.put(view.hashCode(), sVarE);
                return sVarE;
            } catch (Exception e10) {
                e = e10;
                sVarE = sVar;
            }
        } catch (Exception e11) {
            e = e11;
        }
        e.printStackTrace();
        return sVarE;
    }

    public s a(WeakReference<View> weakReference, String str, String str2, String str3) {
        Activity activityB;
        s sVar = null;
        rootView = null;
        View rootView = null;
        try {
            s sVar2 = this.f23813e.get(a(str, str2, str3));
            if (sVar2 != null) {
                return sVar2;
            }
            if (weakReference != null) {
                try {
                    if (weakReference.get() != null) {
                        rootView = weakReference.get().getRootView();
                    }
                } catch (Exception e10) {
                    e = e10;
                    sVar = sVar2;
                    e.printStackTrace();
                    return sVar;
                }
            }
            if (rootView == null && (activityB = d.a().b()) != null && activityB.getWindow() != null && activityB.getWindow().isActive()) {
                rootView = activityB.getWindow().getDecorView();
            }
            if (rootView != null) {
                b(rootView);
            }
            return this.f23813e.get(a(str, str2, str3));
        } catch (Exception e11) {
            e = e11;
        }
    }

    public s a(String str) {
        s sVar = null;
        decorView = null;
        decorView = null;
        View decorView = null;
        try {
            s sVar2 = this.f23814f.get(str);
            if (sVar2 != null) {
                try {
                    if (sVar2.g() != null && sVar2.g().get() != null) {
                        return sVar2;
                    }
                } catch (Exception e10) {
                    e = e10;
                    sVar = sVar2;
                    e.printStackTrace();
                    return sVar;
                }
            }
            Activity activityB = d.a().b();
            if (activityB != null && activityB.getWindow() != null && activityB.getWindow().isActive()) {
                decorView = activityB.getWindow().getDecorView();
            }
            if (decorView != null) {
                b(decorView);
            }
            return this.f23814f.get(str);
        } catch (Exception e11) {
            e = e11;
        }
    }

    private void a(View view, SparseArray<s> sparseArray, HashMap<String, s> map, HashMap<String, s> map2) {
        JSONObject jSONObjectD;
        if (view == null) {
            return;
        }
        try {
            s sVarA = u.a(view, true);
            if (sVarA != null) {
                sparseArray.put(view.hashCode(), sVarA);
                if (!TextUtils.isEmpty(sVarA.c()) && (jSONObjectD = u.d(view)) != null) {
                    String strOptString = jSONObjectD.optString(b.f23758m);
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (!TextUtils.isEmpty(sVarA.d())) {
                            map.put(a(sVarA.c(), sVarA.a(), strOptString), sVarA);
                        }
                        if (u.f((Object) view)) {
                            map2.put(sVarA.c() + strOptString, sVarA);
                        }
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (childAt != null) {
                        a(childAt, sparseArray, map, map2);
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
