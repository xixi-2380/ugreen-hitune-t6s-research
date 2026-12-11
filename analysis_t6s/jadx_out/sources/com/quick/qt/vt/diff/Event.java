package com.quick.qt.vt.diff;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.quick.qt.analytics.b;
import com.quick.qt.analytics.vshelper.PageNameMonitor;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Event {
    private static final int MAX_PROPERTY_LENGTH = 128;

    private static void callOnEvent(Context context, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        if (map == null) {
            Log.e("AlitrackerAgent", "vt.Event.callOnEvent: map is null!");
        } else {
            try {
                b.b().a(context, str, map, -1L, map2, map3, null);
            } catch (Throwable unused) {
            }
        }
    }

    public static void commit(Context context, View view, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Boolean bool) {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "release:事件名: " + str);
        callOnEvent(context, str, map, map2, map3);
    }

    public static String getActivityName(View view) {
        Context context;
        if (view == null || (context = view.getContext()) == null) {
            return null;
        }
        if (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return context.getClass().getCanonicalName();
        }
        return null;
    }

    public static String getPageName(View view) {
        String pageName = getPageName();
        if (pageName != null && !pageName.equals("") && !pageName.equals("VT")) {
            return pageName;
        }
        String activityName = getActivityName(view);
        return (activityName == null || activityName.equals("")) ? "VT" : activityName;
    }

    private static String textPropertyFromView(View view) {
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            if (text != null) {
                return text.toString();
            }
            return null;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        boolean z10 = false;
        for (int i3 = 0; i3 < childCount && sb2.length() < 128; i3++) {
            String strTextPropertyFromView = textPropertyFromView(viewGroup.getChildAt(i3));
            if (strTextPropertyFromView != null && strTextPropertyFromView.length() > 0) {
                if (z10) {
                    sb2.append(", ");
                }
                sb2.append(strTextPropertyFromView);
                z10 = true;
            }
        }
        if (sb2.length() > 128) {
            return sb2.substring(0, 128);
        }
        if (z10) {
            return sb2.toString();
        }
        return null;
    }

    public static String getPageName() {
        String currenPageName = PageNameMonitor.getInstance().getCurrenPageName();
        return TextUtils.isEmpty(currenPageName) ? "" : currenPageName;
    }

    public static void openDebug(String str) {
    }

    public static void init(Context context, String str, String str2, int i3, String str3) {
    }
}
