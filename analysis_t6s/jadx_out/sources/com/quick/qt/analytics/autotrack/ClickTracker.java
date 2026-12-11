package com.quick.qt.analytics.autotrack;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.GridView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TabHost;
import com.google.android.material.tabs.TabLayout;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ClickTracker {
    private static final String TAG = "QT.ClickTracker";
    private static HashMap<Integer, Long> eventTimestamp = new HashMap<>();

    public static void autoTrackInternal(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("$$_ignore", "1");
        HashMap map2 = new HashMap();
        String strOptString = jSONObject.has(b.f23750b) ? jSONObject.optString(b.f23750b) : "unknown";
        if (jSONObject.has(b.f23749a)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(b.f23749a);
            jSONObject.remove(b.f23749a);
            o.a(jSONObjectOptJSONObject, map);
        }
        JSONObject jSONObject2 = new JSONObject();
        transferProtocolKey(jSONObject, jSONObject2);
        o.a(jSONObject2, map2);
        com.quick.qt.analytics.b.b().a(context, strOptString, map, -1L, map2, null, null);
    }

    private static JSONObject getExtraProperties(Object obj, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2 = new JSONObject();
        if (obj != null && (obj instanceof View)) {
            View view = (View) obj;
            try {
                String canonicalName = view.getClass().getCanonicalName();
                String strF = u.f(view);
                s sVarA = t.a().a(view);
                String strC = sVarA != null ? sVarA.c() : "";
                String strOptString = jSONObject.optString(b.f23760o);
                if (TextUtils.isEmpty(strOptString)) {
                    str = strC;
                } else {
                    str = strC + strOptString;
                }
                String strMD5 = HelperUtils.MD5(str);
                String str2 = (String) view.getTag(R.id.qt_analytics_tag_view_ekv_id);
                if (!TextUtils.isEmpty(str2)) {
                    strMD5 = str2;
                }
                String strC2 = e.c();
                jSONObject2.put(b.f23750b, strMD5);
                jSONObject2.put(b.c, Integer.toString(1));
                jSONObject2.put(b.f23751d, b.f23764s);
                jSONObject2.put(b.f23757l, canonicalName);
                jSONObject2.put(b.j, strC);
                jSONObject2.put(b.f23756i, strF);
                jSONObject2.put(b.f23761p, strC2);
                jSONObject2.put(b.k, "");
                if (TextUtils.isEmpty(jSONObject.optString(b.f23754g))) {
                    jSONObject2.put(b.f23754g, "");
                }
                if (TextUtils.isEmpty(jSONObject.optString(b.f23752e))) {
                    jSONObject2.put(b.f23752e, "");
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private static JSONObject getExtraPropertiesFromDialog(Object obj, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (obj != null && jSONObject != null && (obj instanceof Dialog)) {
            try {
                String canonicalName = ((Dialog) obj).getClass().getCanonicalName();
                String strOptString = jSONObject.optString(b.j);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = String.valueOf(System.currentTimeMillis());
                }
                String strOptString2 = jSONObject.optString(b.f23755h);
                String strOptString3 = jSONObject.optString(b.f23754g);
                String strOptString4 = jSONObject.optString(b.f23760o);
                if (!TextUtils.isEmpty(strOptString4)) {
                    strOptString = strOptString + strOptString4;
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    strOptString = strOptString + strOptString2;
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    strOptString = strOptString + strOptString3;
                }
                String strMD5 = HelperUtils.MD5(strOptString);
                String strC = e.c();
                jSONObject2.put(b.f23750b, strMD5);
                jSONObject2.put(b.c, Integer.toString(1));
                jSONObject2.put(b.f23751d, b.f23764s);
                if (!jSONObject.has(b.f23752e)) {
                    jSONObject2.put(b.f23752e, "");
                }
                jSONObject2.put(b.f23757l, canonicalName);
                if (!jSONObject.has(b.j)) {
                    jSONObject2.put(b.j, "");
                }
                if (!jSONObject.has(b.f23756i)) {
                    jSONObject2.put(b.f23756i, "");
                }
                jSONObject2.put(b.f23761p, strC);
                jSONObject2.put(b.k, "");
                if (TextUtils.isEmpty(strOptString3)) {
                    jSONObject2.put(b.f23754g, "");
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private static JSONObject getExtraPropertiesFromExpandableListView(Object obj, View view, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (obj != null && view != null && jSONObject != null && (obj instanceof ExpandableListView)) {
            try {
                String canonicalName = ((ExpandableListView) obj).getClass().getCanonicalName();
                String strOptString = jSONObject.optString(b.j);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = String.valueOf(System.currentTimeMillis());
                }
                String strOptString2 = jSONObject.optString(b.f23760o);
                if (!TextUtils.isEmpty(strOptString2)) {
                    strOptString = strOptString + strOptString2;
                }
                String strMD5 = HelperUtils.MD5(strOptString);
                String str = (String) view.getTag(R.id.qt_analytics_tag_view_ekv_id);
                if (!TextUtils.isEmpty(str)) {
                    strMD5 = str;
                }
                String strC = e.c();
                jSONObject2.put(b.f23750b, strMD5);
                jSONObject2.put(b.c, Integer.toString(1));
                jSONObject2.put(b.f23751d, b.f23764s);
                if (!jSONObject.has(b.f23752e)) {
                    jSONObject2.put(b.f23752e, "");
                }
                jSONObject2.put(b.f23757l, canonicalName);
                if (!jSONObject.has(b.j)) {
                    jSONObject2.put(b.j, "");
                }
                if (!jSONObject.has(b.f23756i)) {
                    jSONObject2.put(b.f23756i, "");
                }
                jSONObject2.put(b.f23761p, strC);
                jSONObject2.put(b.k, "");
                if (TextUtils.isEmpty(jSONObject.optString(b.f23754g))) {
                    jSONObject2.put(b.f23754g, "");
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private static JSONObject getExtraPropertiesFromListView(Object obj, View view, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (obj != null && view != null && jSONObject != null && (obj instanceof View)) {
            try {
                String canonicalName = ((View) obj).getClass().getCanonicalName();
                String strOptString = jSONObject.optString(b.j);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = String.valueOf(System.currentTimeMillis());
                }
                String strOptString2 = jSONObject.optString(b.f23755h);
                String strOptString3 = jSONObject.optString(b.f23760o);
                if (!TextUtils.isEmpty(strOptString3)) {
                    strOptString = strOptString + strOptString3;
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    strOptString = strOptString + strOptString2;
                }
                String strMD5 = HelperUtils.MD5(strOptString);
                String str = (String) view.getTag(R.id.qt_analytics_tag_view_ekv_id);
                if (!TextUtils.isEmpty(str)) {
                    strMD5 = str;
                }
                String strC = e.c();
                jSONObject2.put(b.f23750b, strMD5);
                jSONObject2.put(b.c, Integer.toString(1));
                jSONObject2.put(b.f23751d, b.f23764s);
                if (!jSONObject.has(b.f23752e)) {
                    jSONObject2.put(b.f23752e, "");
                }
                jSONObject2.put(b.f23757l, canonicalName);
                if (!jSONObject.has(b.j)) {
                    jSONObject2.put(b.j, "");
                }
                if (!jSONObject.has(b.f23756i)) {
                    jSONObject2.put(b.f23756i, "");
                }
                jSONObject2.put(b.f23761p, strC);
                jSONObject2.put(b.k, "");
                if (TextUtils.isEmpty(jSONObject.optString(b.f23754g))) {
                    jSONObject2.put(b.f23754g, "");
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject getExtraPropertiesFromMenuItem(Object obj, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (obj != null && jSONObject != null && (obj instanceof MenuItem)) {
            try {
                String canonicalName = ((MenuItem) obj).getClass().getCanonicalName();
                String strOptString = jSONObject.optString(b.j);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = String.valueOf(System.currentTimeMillis());
                }
                String strOptString2 = jSONObject.optString(b.f23755h);
                String strOptString3 = jSONObject.optString(b.f23760o);
                String strOptString4 = jSONObject.optString(b.f23754g);
                if (!TextUtils.isEmpty(strOptString3)) {
                    strOptString = strOptString + strOptString3;
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    strOptString = strOptString + strOptString2;
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    strOptString = strOptString + strOptString4;
                }
                String strMD5 = HelperUtils.MD5(strOptString);
                String strC = e.c();
                jSONObject2.put(b.f23750b, strMD5);
                jSONObject2.put(b.c, Integer.toString(1));
                jSONObject2.put(b.f23751d, b.f23764s);
                if (!jSONObject.has(b.f23752e)) {
                    jSONObject2.put(b.f23752e, "");
                }
                jSONObject2.put(b.f23757l, canonicalName);
                if (!jSONObject.has(b.j)) {
                    jSONObject2.put(b.j, "");
                }
                if (!jSONObject.has(b.f23756i)) {
                    jSONObject2.put(b.f23756i, "");
                }
                jSONObject2.put(b.f23761p, strC);
                jSONObject2.put(b.k, "");
                if (TextUtils.isEmpty(strOptString4)) {
                    jSONObject2.put(b.f23754g, "");
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject getExtraPropertiesFromTabHost(Object obj, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (obj != null && jSONObject != null && (obj instanceof View)) {
            View view = (View) obj;
            try {
                String canonicalName = view.getClass().getCanonicalName();
                String strOptString = jSONObject.optString(b.j);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = String.valueOf(System.currentTimeMillis());
                }
                String strOptString2 = jSONObject.optString(b.f23760o);
                if (!TextUtils.isEmpty(strOptString2)) {
                    strOptString = strOptString + strOptString2;
                }
                String strMD5 = HelperUtils.MD5(strOptString);
                String str = (String) view.getTag(R.id.qt_analytics_tag_view_ekv_id);
                if (!TextUtils.isEmpty(str)) {
                    strMD5 = str;
                }
                String strC = e.c();
                jSONObject2.put(b.f23750b, strMD5);
                jSONObject2.put(b.c, Integer.toString(1));
                jSONObject2.put(b.f23751d, b.f23764s);
                if (!jSONObject.has(b.f23752e)) {
                    jSONObject2.put(b.f23752e, "");
                }
                jSONObject2.put(b.f23757l, canonicalName);
                if (!jSONObject.has(b.j)) {
                    jSONObject2.put(b.j, "");
                }
                if (!jSONObject.has(b.f23756i)) {
                    jSONObject2.put(b.f23756i, "");
                }
                jSONObject2.put(b.f23761p, strC);
                jSONObject2.put(b.k, "");
                if (TextUtils.isEmpty(jSONObject.optString(b.f23754g))) {
                    jSONObject2.put(b.f23754g, "");
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private static JSONObject getExtraPropertiesFromTabLayout(Object obj, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (obj != null && jSONObject != null && (obj instanceof View)) {
            View view = (View) obj;
            try {
                String canonicalName = view.getClass().getCanonicalName();
                String strOptString = jSONObject.optString(b.j);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = String.valueOf(System.currentTimeMillis());
                }
                String strOptString2 = jSONObject.optString(b.f23760o);
                if (!TextUtils.isEmpty(strOptString2)) {
                    strOptString = strOptString + strOptString2;
                }
                String strMD5 = HelperUtils.MD5(strOptString);
                String str = (String) view.getTag(R.id.qt_analytics_tag_view_ekv_id);
                if (!TextUtils.isEmpty(str)) {
                    strMD5 = str;
                }
                String strC = e.c();
                jSONObject2.put(b.f23750b, strMD5);
                jSONObject2.put(b.c, Integer.toString(1));
                jSONObject2.put(b.f23751d, b.f23764s);
                if (!jSONObject.has(b.f23752e)) {
                    jSONObject2.put(b.f23752e, "");
                }
                jSONObject2.put(b.f23757l, canonicalName);
                if (!jSONObject.has(b.j)) {
                    jSONObject2.put(b.j, "");
                }
                if (!jSONObject.has(b.f23756i)) {
                    jSONObject2.put(b.f23756i, "");
                }
                jSONObject2.put(b.f23761p, strC);
                jSONObject2.put(b.k, "");
                if (TextUtils.isEmpty(jSONObject.optString(b.f23754g))) {
                    jSONObject2.put(b.f23754g, "");
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isDeBounceTrack(Object obj) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l3 = eventTimestamp.get(Integer.valueOf(obj.hashCode()));
        if (l3 != null && jElapsedRealtime - l3.longValue() < 500) {
            return true;
        }
        eventTimestamp.put(Integer.valueOf(obj.hashCode()), Long.valueOf(jElapsedRealtime));
        return false;
    }

    public static void track(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    new JSONObject(str2);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static void trackDialog(DialogInterface dialogInterface, int i3) {
        Class<?> cls;
        Class<DialogInterfaceC1755h> cls2;
        Button button;
        ListView listView;
        try {
            if (AutoTrackManager.getInstance().isAutoTrackEnabled()) {
                Dialog dialog = dialogInterface instanceof Dialog ? (Dialog) dialogInterface : null;
                if (dialog != null && !isDeBounceTrack(dialog)) {
                    Context context = dialog.getContext();
                    Activity activityA = c.a(context, (View) null);
                    if (activityA == null) {
                        activityA = dialog.getOwnerActivity();
                    }
                    if (c.a(Dialog.class)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Window window = dialog.getWindow();
                        if (window != null && window.isActive()) {
                            String str = (String) dialog.getWindow().getDecorView().getTag(R.id.qt_analytics_tag_view_id);
                            if (!TextUtils.isEmpty(str)) {
                                jSONObject.put(b.f23752e, str);
                            }
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    if (activityA != null) {
                        c.a(c.a(activityA), jSONObject);
                    }
                    jSONObject.put(b.f23753f, "Dialog");
                    try {
                        cls = Class.forName("android.support.v7.app.AlertDialog");
                    } catch (Exception unused) {
                        cls = null;
                    }
                    try {
                        cls2 = DialogInterfaceC1755h.class;
                        int i10 = DialogInterfaceC1755h.f30959g;
                    } catch (Exception unused2) {
                        cls2 = null;
                    }
                    if (cls == null && cls2 == null) {
                        return;
                    }
                    if (cls == null) {
                        cls = cls2;
                    }
                    if (dialog instanceof AlertDialog) {
                        AlertDialog alertDialog = (AlertDialog) dialog;
                        Button button2 = alertDialog.getButton(i3);
                        if (button2 != null) {
                            if (!TextUtils.isEmpty(button2.getText())) {
                                jSONObject.put(b.f23754g, button2.getText());
                            }
                            c.a(activityA, button2, jSONObject);
                        } else {
                            ListView listView2 = alertDialog.getListView();
                            if (listView2 != null) {
                                Object item = listView2.getAdapter().getItem(i3);
                                if (item != null && (item instanceof String)) {
                                    jSONObject.put(b.f23754g, item);
                                }
                                View childAt = listView2.getChildAt(i3);
                                if (childAt != null) {
                                    c.a(activityA, childAt, jSONObject);
                                }
                            }
                        }
                    } else if (cls.isInstance(dialog)) {
                        try {
                            Method method = dialog.getClass().getMethod("getButton", Integer.TYPE);
                            button = method != null ? (Button) method.invoke(dialog, Integer.valueOf(i3)) : null;
                        } catch (Exception unused3) {
                        }
                        if (button != null) {
                            if (!TextUtils.isEmpty(button.getText())) {
                                jSONObject.put(b.f23754g, button.getText());
                            }
                            c.a(activityA, button, jSONObject);
                        } else {
                            try {
                                Method method2 = dialog.getClass().getMethod("getListView", null);
                                if (method2 != null && (listView = (ListView) method2.invoke(dialog, null)) != null) {
                                    Object item2 = listView.getAdapter().getItem(i3);
                                    if (item2 != null && (item2 instanceof String)) {
                                        jSONObject.put(b.f23754g, item2);
                                    }
                                    View childAt2 = listView.getChildAt(i3);
                                    if (childAt2 != null) {
                                        c.a(activityA, childAt2, jSONObject);
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                        }
                    }
                    c.a(getExtraPropertiesFromDialog(dialog, jSONObject), jSONObject);
                    autoTrackInternal(context, jSONObject);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static void trackDrawerClosed(View view) {
        if (view == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(b.f23754g, "Close");
            AutoTrackManager.getInstance().setViewProperties(view, jSONObject);
            trackViewOnClick(view);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void trackDrawerOpened(View view) {
        if (view == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(b.f23754g, "Open");
            AutoTrackManager.getInstance().setViewProperties(view, jSONObject);
            trackViewOnClick(view);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void trackExpandableListViewOnChildClick(ExpandableListView expandableListView, View view, int i3, int i10) {
        Context context;
        String strE;
        JSONObject childItemTrackProperties;
        if (expandableListView == null || view == null) {
            return;
        }
        try {
            if (AutoTrackManager.getInstance().isAutoTrackEnabled() && (context = expandableListView.getContext()) != null) {
                Activity activityA = c.a(context, expandableListView);
                Object objA = c.a(expandableListView, activityA);
                if (!c.a(ExpandableListView.class) && !c.a((View) expandableListView) && !c.a(view)) {
                    JSONObject jSONObject = (JSONObject) view.getTag(R.id.qt_analytics_tag_view_properties);
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    ExpandableListAdapter expandableListAdapter = expandableListView.getExpandableListAdapter();
                    if (expandableListAdapter != null && (expandableListAdapter instanceof ExpandableListViewItemTrackProperties) && (childItemTrackProperties = ((ExpandableListViewItemTrackProperties) expandableListAdapter).getChildItemTrackProperties(i3, i10)) != null) {
                        c.a(childItemTrackProperties, jSONObject);
                    }
                    c.a(activityA, view, jSONObject);
                    if (activityA != null) {
                        c.a(c.a(activityA), jSONObject);
                    }
                    String strB = c.b(expandableListView);
                    if (!TextUtils.isEmpty(strB)) {
                        jSONObject.put(b.f23752e, strB);
                    }
                    jSONObject.put(b.f23753f, "ExpandableListView");
                    if (view instanceof ViewGroup) {
                        strE = null;
                        try {
                            strE = c.a(new StringBuilder(), (ViewGroup) view);
                            if (!TextUtils.isEmpty(strE)) {
                                strE = strE.substring(0, strE.length() - 1);
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        strE = c.e(view);
                    }
                    if (!TextUtils.isEmpty(strE)) {
                        jSONObject.put(b.f23754g, strE);
                    }
                    if (objA != null) {
                        c.a(jSONObject, objA, activityA);
                    }
                    JSONObject jSONObject2 = (JSONObject) view.getTag(R.id.qt_analytics_tag_view_properties);
                    if (jSONObject2 != null) {
                        c.a(jSONObject2, jSONObject);
                    }
                    c.a(getExtraPropertiesFromExpandableListView(expandableListView, view, jSONObject), jSONObject);
                    autoTrackInternal(context, jSONObject);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static void trackExpandableListViewOnGroupClick(ExpandableListView expandableListView, View view, int i3) {
        Context context;
        if (expandableListView == null || view == null) {
            return;
        }
        try {
            if (AutoTrackManager.getInstance().isAutoTrackEnabled() && (context = expandableListView.getContext()) != null) {
                String strA = null;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                Object objA = c.a(expandableListView, activity);
                if (!c.a(ExpandableListView.class) && !c.a((View) expandableListView)) {
                    JSONObject jSONObject = new JSONObject();
                    c.a(activity, view, jSONObject);
                    if (activity != null) {
                        c.a(c.a(activity), jSONObject);
                    }
                    String strB = c.b(expandableListView);
                    if (!TextUtils.isEmpty(strB)) {
                        jSONObject.put(b.f23752e, strB);
                    }
                    jSONObject.put(b.f23753f, "ExpandableListView");
                    if (view instanceof ViewGroup) {
                        try {
                            strA = c.a(new StringBuilder(), (ViewGroup) view);
                            if (!TextUtils.isEmpty(strA)) {
                                strA = strA.substring(0, strA.length() - 1);
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        strA = c.e(view);
                    }
                    if (!TextUtils.isEmpty(strA)) {
                        jSONObject.put(b.f23754g, strA);
                    }
                    if (objA != null) {
                        c.a(jSONObject, objA, activity);
                    }
                    JSONObject jSONObject2 = (JSONObject) view.getTag(R.id.qt_analytics_tag_view_properties);
                    if (jSONObject2 != null) {
                        c.a(jSONObject2, jSONObject);
                    }
                    ExpandableListAdapter expandableListAdapter = expandableListView.getExpandableListAdapter();
                    if (expandableListAdapter != null && (expandableListAdapter instanceof ExpandableListViewItemTrackProperties)) {
                        try {
                            JSONObject groupItemTrackProperties = ((ExpandableListViewItemTrackProperties) expandableListAdapter).getGroupItemTrackProperties(i3);
                            if (groupItemTrackProperties != null) {
                                c.a(groupItemTrackProperties, jSONObject);
                            }
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                    JSONObject extraPropertiesFromExpandableListView = getExtraPropertiesFromExpandableListView(expandableListView, view, jSONObject);
                    String string = extraPropertiesFromExpandableListView.getString(b.f23758m);
                    String string2 = extraPropertiesFromExpandableListView.getString(b.f23760o);
                    if (TextUtils.isEmpty(string)) {
                        extraPropertiesFromExpandableListView.put(b.f23758m, string2);
                    }
                    String string3 = extraPropertiesFromExpandableListView.getString(b.f23759n);
                    String string4 = extraPropertiesFromExpandableListView.getString(b.f23761p);
                    if (TextUtils.isEmpty(string3)) {
                        extraPropertiesFromExpandableListView.put(b.f23759n, string4);
                    }
                    c.a(extraPropertiesFromExpandableListView, jSONObject);
                    autoTrackInternal(context, jSONObject);
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static void trackListView(AdapterView<?> adapterView, View view, int i3) {
        Context context;
        String strE;
        if (view == null) {
            return;
        }
        try {
            if (AutoTrackManager.getInstance().isAutoTrackEnabled() && (context = view.getContext()) != null) {
                Activity activityA = c.a(context, view);
                Object objA = c.a(adapterView, activityA);
                if (c.a((View) adapterView)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                if (adapterView instanceof ListView) {
                    jSONObject.put(b.f23753f, "ListView");
                    if (c.a(ListView.class)) {
                        return;
                    }
                } else if (adapterView instanceof GridView) {
                    jSONObject.put(b.f23753f, "GridView");
                    if (c.a(GridView.class)) {
                        return;
                    }
                } else if (adapterView instanceof Spinner) {
                    jSONObject.put(b.f23753f, "Spinner");
                    if (c.a(Spinner.class)) {
                        return;
                    }
                }
                String strB = c.b(adapterView);
                if (!TextUtils.isEmpty(strB)) {
                    jSONObject.put(b.f23752e, strB);
                }
                Object adapter = adapterView.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                }
                if (adapter instanceof AdapterViewItemTrackProperties) {
                    try {
                        JSONObject itemTrackProperties = ((AdapterViewItemTrackProperties) adapter).getItemTrackProperties(i3);
                        if (itemTrackProperties != null) {
                            c.a(itemTrackProperties, jSONObject);
                        }
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
                c.a(activityA, view, jSONObject);
                if (activityA != null) {
                    c.a(c.a(activityA), jSONObject);
                }
                if (view instanceof ViewGroup) {
                    strE = null;
                    try {
                        strE = c.a(new StringBuilder(), (ViewGroup) view);
                        if (!TextUtils.isEmpty(strE)) {
                            strE = strE.substring(0, strE.length() - 1);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    strE = c.e(view);
                }
                if (!TextUtils.isEmpty(strE)) {
                    jSONObject.put(b.f23754g, strE);
                }
                if (objA != null) {
                    c.a(jSONObject, objA, activityA);
                }
                JSONObject jSONObject2 = (JSONObject) view.getTag(R.id.qt_analytics_tag_view_properties);
                if (jSONObject2 != null) {
                    c.a(jSONObject2, jSONObject);
                }
                c.a(getExtraPropertiesFromListView(adapterView, view, jSONObject), jSONObject);
                autoTrackInternal(context, jSONObject);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static void trackMenuItem(MenuItem menuItem) {
        trackMenuItem(null, menuItem);
    }

    public static void trackTabHost(final String str) {
        try {
            q.a().execute(new Runnable() { // from class: com.quick.qt.analytics.autotrack.ClickTracker.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    View view;
                    Context context;
                    try {
                        if (AutoTrackManager.getInstance().isAutoTrackEnabled() && !c.a(TabHost.class)) {
                            JSONObject jSONObject = new JSONObject();
                            View viewA = w.a(str);
                            String strD = null;
                            if (viewA != null) {
                                View view2 = viewA;
                                view = null;
                                while (view == null && view2 != null && view2.getParent() != null) {
                                    view2 = (View) view2.getParent();
                                    if (view2 instanceof TabHost) {
                                        view = view2;
                                    }
                                }
                                if (view != null && c.a(view)) {
                                    return;
                                }
                                if (view == null) {
                                    view = null;
                                }
                                context = viewA.getContext();
                                if (context == null) {
                                    return;
                                }
                                Activity activity = context instanceof Activity ? (Activity) context : null;
                                if (activity != null) {
                                    c.a(c.a(activity), jSONObject);
                                    Object objA = c.a(viewA, activity);
                                    if (objA != null) {
                                        if (AutoTrackManager.getInstance().isActivityAutoTrackAppClickIgnored(objA.getClass())) {
                                            return;
                                        } else {
                                            c.a(jSONObject, objA, activity);
                                        }
                                    }
                                    c.a(activity, viewA, jSONObject);
                                }
                                strD = u.g(viewA).d();
                            } else {
                                view = null;
                                context = null;
                            }
                            if (TextUtils.isEmpty(strD)) {
                                strD = str;
                            }
                            jSONObject.put(b.f23754g, strD);
                            jSONObject.put(b.f23753f, "TabHost");
                            c.a(ClickTracker.getExtraPropertiesFromTabHost(view, jSONObject), jSONObject);
                            ClickTracker.autoTrackInternal(context, jSONObject);
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void trackTabLayoutSelected(Object obj, Object obj2) {
        Class<?> cls;
        Class<TabLayout> cls2;
        View view;
        Activity activityA;
        boolean z10;
        Activity activityA2;
        Class<?> cls3;
        Method method;
        Field declaredField;
        View view2;
        View view3;
        Field declaredField2;
        JSONObject jSONObject;
        String strE;
        Object objInvoke;
        Object objA;
        if (obj2 == null) {
            return;
        }
        try {
            if (AutoTrackManager.getInstance().isAutoTrackEnabled()) {
                View view4 = null;
                try {
                    cls = Class.forName("android.support.design.widget.TabLayout");
                } catch (Exception unused) {
                    cls = null;
                }
                try {
                    cls2 = TabLayout.class;
                    androidx.core.util.e eVar = TabLayout.f21360N;
                } catch (Exception unused2) {
                    cls2 = null;
                }
                if (cls == null && cls2 == null) {
                    return;
                }
                if (cls != null) {
                    if (p.a(obj2, "android.support.design.widget.TabLayout$Tab")) {
                        view = (View) p.a(new String[]{"android.support.design.widget.TabLayout$Tab"}, obj2, "mParent");
                        if (view != null && p.a(view, "android.support.design.widget.TabLayout") && c.a(view)) {
                            return;
                        }
                    } else {
                        view = null;
                    }
                    if (c.a((Class) cls)) {
                        return;
                    }
                } else {
                    view = null;
                }
                if ((cls2 == null || ((!p.a(obj2, "com.google.android.material.tabs.TabLayout$Tab") || (view = (View) p.a(new String[]{"com.google.android.material.tabs.TabLayout$Tab"}, obj2, "parent")) == null || !p.a(view, "com.google.android.material.tabs.TabLayout") || !c.a(view)) && !c.a((Class) cls2))) && !isDeBounceTrack(obj2)) {
                    if (obj instanceof Context) {
                        activityA2 = c.a((Context) obj, (View) null);
                        z10 = false;
                    } else {
                        try {
                            Field[] declaredFields = obj.getClass().getDeclaredFields();
                            int length = declaredFields.length;
                            activityA = null;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length) {
                                    z10 = false;
                                    activityA2 = activityA;
                                    break;
                                }
                                try {
                                    Field field = declaredFields[i3];
                                    field.setAccessible(true);
                                    Object obj3 = field.get(obj);
                                    if (obj3 instanceof Activity) {
                                        z10 = false;
                                        activityA2 = (Activity) obj3;
                                        break;
                                    } else if (j.d(obj3)) {
                                        z10 = true;
                                        activityA2 = activityA;
                                        obj = obj3;
                                        break;
                                    } else {
                                        if (obj3 instanceof View) {
                                            activityA = c.a(((View) obj3).getContext(), (View) null);
                                        }
                                        i3++;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    e.printStackTrace();
                                    z10 = false;
                                    activityA2 = activityA;
                                    break;
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            activityA = null;
                        }
                    }
                    if (activityA2 == null && !z10 && view != null && (objA = c.a(view, (activityA2 = c.a(view.getContext(), (View) null)))) != null) {
                        z10 = true;
                        obj = objA;
                    }
                    Context applicationContext = activityA2 != null ? activityA2.getApplicationContext() : null;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(b.f23753f, "TabLayout");
                    if (z10) {
                        if (activityA2 == null) {
                            activityA2 = c.a(obj);
                        }
                        c.a(jSONObject2, obj, activityA2);
                    } else if (activityA2 != null) {
                        c.a(c.a(activityA2), jSONObject2);
                    }
                    try {
                        cls3 = Class.forName("android.support.design.widget.TabLayout$Tab");
                    } catch (Exception unused3) {
                        cls3 = null;
                    }
                    if (cls3 == null) {
                        cls3 = f5.f.class;
                    }
                    if (cls3 != null) {
                        try {
                            method = cls3.getMethod("getText", null);
                        } catch (NoSuchMethodException unused4) {
                            method = null;
                        }
                        if (method != null && (objInvoke = method.invoke(obj2, null)) != null) {
                            jSONObject2.put(b.f23754g, objInvoke);
                        }
                        if (activityA2 != null) {
                            try {
                                try {
                                    try {
                                        declaredField = cls3.getDeclaredField("mCustomView");
                                    } catch (NoSuchFieldException unused5) {
                                        declaredField = cls3.getDeclaredField("customView");
                                    }
                                } catch (NoSuchFieldException unused6) {
                                    declaredField = null;
                                }
                                if (declaredField != null) {
                                    declaredField.setAccessible(true);
                                    view2 = (View) declaredField.get(obj2);
                                    if (view2 != null) {
                                        try {
                                            StringBuilder sb2 = new StringBuilder();
                                            if (view2 instanceof ViewGroup) {
                                                strE = c.a(sb2, (ViewGroup) view2);
                                                if (!TextUtils.isEmpty(strE)) {
                                                    strE = strE.substring(0, strE.length() - 1);
                                                }
                                            } else {
                                                strE = c.e(view2);
                                            }
                                            if (!TextUtils.isEmpty(strE)) {
                                                jSONObject2.put(b.f23754g, strE);
                                            }
                                        } catch (Exception e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                } else {
                                    view2 = null;
                                }
                                try {
                                    Field declaredField3 = cls3.getDeclaredField("view");
                                    declaredField3.setAccessible(true);
                                    try {
                                        view3 = (View) declaredField3.get(obj2);
                                    } catch (IllegalAccessException e13) {
                                        e13.printStackTrace();
                                        view3 = null;
                                    }
                                } catch (NoSuchFieldException e14) {
                                    e14.printStackTrace();
                                }
                                if (view3 == null) {
                                    try {
                                        Field declaredField4 = cls3.getDeclaredField("mView");
                                        declaredField4.setAccessible(true);
                                        try {
                                            view3 = (View) declaredField4.get(obj2);
                                        } catch (IllegalAccessException e15) {
                                            e15.printStackTrace();
                                        }
                                    } catch (NoSuchFieldException e16) {
                                        e16.printStackTrace();
                                    }
                                }
                                if (view3 != null) {
                                    c.a(activityA2, view3, jSONObject2);
                                }
                                if (view2 == null || view2.getId() == -1) {
                                    try {
                                        declaredField2 = cls3.getDeclaredField("mParent");
                                    } catch (NoSuchFieldException unused7) {
                                        declaredField2 = cls3.getDeclaredField("parent");
                                    }
                                    declaredField2.setAccessible(true);
                                    view2 = (View) declaredField2.get(obj2);
                                }
                                if (view2 != null && view2.getId() != -1) {
                                    String resourceEntryName = activityA2.getResources().getResourceEntryName(view2.getId());
                                    if (!TextUtils.isEmpty(resourceEntryName)) {
                                        jSONObject2.put(b.f23752e, resourceEntryName);
                                    }
                                }
                                if (view2 != null && (jSONObject = (JSONObject) view2.getTag(R.id.qt_analytics_tag_view_properties)) != null) {
                                    c.a(jSONObject, jSONObject2);
                                }
                                view4 = view2;
                            } catch (Exception e17) {
                                e17.printStackTrace();
                            }
                        }
                    }
                    if (view4 == null || applicationContext == null) {
                        return;
                    }
                    c.a(getExtraPropertiesFromTabLayout(view4, jSONObject2), jSONObject2);
                    autoTrackInternal(applicationContext, jSONObject2);
                }
            }
        } catch (Exception e18) {
            e18.printStackTrace();
        }
    }

    public static void trackViewOnClick(View view) {
        if (view == null) {
            return;
        }
        trackViewOnClick(view, view.isPressed());
    }

    public static void transferProtocolKey(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(b.a(next), jSONObject.opt(next));
            }
        } catch (Throwable unused) {
        }
    }

    public static void trackMenuItem(final Object obj, final MenuItem menuItem) {
        try {
            q.a().execute(new Runnable() { // from class: com.quick.qt.analytics.autotrack.ClickTracker.2
                @Override // java.lang.Runnable
                public void run() {
                    String resourceEntryName;
                    try {
                        if (menuItem != null && AutoTrackManager.getInstance().isAutoTrackEnabled() && !c.a(MenuItem.class) && !ClickTracker.isDeBounceTrack(menuItem)) {
                            Object obj2 = obj;
                            Context context = (obj2 == null || !(obj2 instanceof Context)) ? null : (Context) obj2;
                            View viewA = w.a(menuItem);
                            if (context == null && viewA != null) {
                                context = viewA.getContext();
                            }
                            Activity activityA = context != null ? c.a(context, (View) null) : null;
                            if (context != null) {
                                try {
                                    resourceEntryName = context.getResources().getResourceEntryName(menuItem.getItemId());
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                    resourceEntryName = null;
                                }
                            } else {
                                resourceEntryName = null;
                            }
                            JSONObject jSONObject = new JSONObject();
                            if (activityA != null) {
                                c.a(c.a(activityA), jSONObject);
                            }
                            if (!TextUtils.isEmpty(resourceEntryName)) {
                                jSONObject.put(b.f23752e, resourceEntryName);
                            }
                            String string = TextUtils.isEmpty(menuItem.getTitle()) ? null : menuItem.getTitle().toString();
                            if (viewA != null) {
                                if (TextUtils.isEmpty(string)) {
                                    string = u.g(viewA).d();
                                }
                                c.a(activityA, viewA, jSONObject);
                            }
                            jSONObject.put(b.f23754g, string);
                            jSONObject.put(b.f23753f, "MenuItem");
                            c.a(ClickTracker.getExtraPropertiesFromMenuItem(menuItem, jSONObject), jSONObject);
                            ClickTracker.autoTrackInternal(context, jSONObject);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void trackViewOnClick(View view, boolean z10) {
        if (view == null) {
            return;
        }
        try {
            if (AutoTrackManager.getInstance().isAutoTrackEnabled()) {
                Context context = view.getContext();
                Object objA = c.a(view, c.a(context, view));
                if ((objA == null || !AutoTrackManager.getInstance().isActivityAutoTrackAppClickIgnored(objA.getClass())) && !c.a(view) && !u.h(view)) {
                    JSONObject jSONObject = new JSONObject();
                    if (c.a(view, jSONObject, z10)) {
                        JSONObject extraProperties = getExtraProperties(view, jSONObject);
                        JSONObject jSONObject2 = (JSONObject) view.getTag(R.id.qt_analytics_tag_view_properties);
                        if (jSONObject2 != null) {
                            extraProperties.put(b.f23749a, jSONObject2);
                        }
                        c.a(extraProperties, jSONObject);
                        autoTrackInternal(context, jSONObject);
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void trackRadioGroup(RadioGroup radioGroup, int i3) {
    }
}
