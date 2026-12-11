package com.quick.qt.analytics.autotrack;

import android.os.Bundle;
import android.view.View;
import com.quick.qt.commonsdk.debug.UMRTLog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class FragmentTracker {
    private static final Set<n> FRAGMENT_CALLBACKS = new HashSet();
    private static final String TAG = "QT.FragmentTracker";

    public static void addFragmentCallbacks(n nVar) {
        FRAGMENT_CALLBACKS.add(nVar);
    }

    public static void onFragmentViewCreated(Object obj, View view, Bundle bundle) {
        UMRTLog.i(TAG, "onFragmentViewCreated");
        if (j.d(obj)) {
            Iterator<n> it = FRAGMENT_CALLBACKS.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(obj, view, bundle);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public static void removeFragmentCallbacks(n nVar) {
        FRAGMENT_CALLBACKS.remove(nVar);
    }

    public static void trackFragmentPause(Object obj) {
        if (j.d(obj)) {
            Iterator<n> it = FRAGMENT_CALLBACKS.iterator();
            while (it.hasNext()) {
                try {
                    it.next().d(obj);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public static void trackFragmentResume(Object obj) {
        if (j.d(obj)) {
            Iterator<n> it = FRAGMENT_CALLBACKS.iterator();
            while (it.hasNext()) {
                try {
                    it.next().c(obj);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public static void trackFragmentSetUserVisibleHint(Object obj, boolean z10) {
        if (j.d(obj)) {
            Iterator<n> it = FRAGMENT_CALLBACKS.iterator();
            while (it.hasNext()) {
                try {
                    it.next().b(obj, z10);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public static void trackOnHiddenChanged(Object obj, boolean z10) {
        if (j.d(obj)) {
            Iterator<n> it = FRAGMENT_CALLBACKS.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(obj, z10);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }
}
