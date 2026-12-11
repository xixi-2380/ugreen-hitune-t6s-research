package com.jieli.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ToastUtil {
    private static WeakReference<Context> contextWeakReference;
    private static Toast mToast;

    public static void init(Context context) {
        contextWeakReference = new WeakReference<>(context);
    }

    @SuppressLint({"ShowToast"})
    public static void showToast(String str, int i3) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null || TextUtils.isEmpty(str) || i3 < 0) {
            return;
        }
        Toast toast = mToast;
        if (toast == null) {
            mToast = Toast.makeText(contextWeakReference.get(), str, i3);
        } else {
            toast.setText(str);
            mToast.setDuration(i3);
        }
        mToast.show();
    }

    public static void showToastLong(String str) {
        showToast(str, 1);
    }

    public static void showToastShort(String str) {
        showToast(str, 0);
    }

    @SuppressLint({"ShowToast"})
    public static void showToastTop(String str, int i3) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null || TextUtils.isEmpty(str) || i3 < 0) {
            return;
        }
        Toast toast = mToast;
        if (toast == null) {
            mToast = Toast.makeText(contextWeakReference.get(), str, i3);
        } else {
            toast.setText(str);
            mToast.setDuration(i3);
        }
        mToast.show();
    }

    public static void showToastLong(int i3) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null) {
            return;
        }
        showToastLong(contextWeakReference.get().getResources().getString(i3));
    }

    public static void showToastShort(int i3) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            throw new RuntimeException("u have not init toast utils");
        }
        if (weakReference.get() == null) {
            return;
        }
        showToastShort(contextWeakReference.get().getResources().getString(i3));
    }
}
