package com.luck.picture.lib.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.M;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ActivityCompatHelper {
    private static final int MIN_FRAGMENT_COUNT = 1;

    public static boolean assertValidRequest(Context context) {
        boolean zIsDestroy;
        if (!(context instanceof Activity)) {
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext() instanceof Activity) {
                    zIsDestroy = isDestroy((Activity) contextWrapper.getBaseContext());
                }
            }
            return true;
        }
        zIsDestroy = isDestroy((Activity) context);
        return !zIsDestroy;
    }

    public static boolean checkFragmentNonExits(M m2, String str) {
        return !isDestroy(m2) && m2.getSupportFragmentManager().E(str) == null;
    }

    public static boolean checkRootFragment(M m2) {
        return !isDestroy(m2) && m2.getSupportFragmentManager().I() == 1;
    }

    public static boolean isDestroy(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }
}
