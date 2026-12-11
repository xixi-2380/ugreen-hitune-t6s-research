package com.luck.picture.lib.immersive;

import android.annotation.TargetApi;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class LightStatusBarUtils {
    private static void initStatusBarStyle(Activity activity, boolean z10, boolean z11) {
        if (z10 && z11) {
            activity.getWindow().getDecorView().setSystemUiVisibility(256);
            return;
        }
        if (!z10 && !z11) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else {
            if (z10 || !z11) {
                return;
            }
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        }
    }

    @TargetApi(11)
    private static void setAndroidNativeLightStatusBar(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        try {
            if (!z12) {
                View decorView = activity.getWindow().getDecorView();
                if (z13) {
                    decorView.setSystemUiVisibility(8192);
                    return;
                } else {
                    decorView.setSystemUiVisibility(0);
                    return;
                }
            }
            Window window = activity.getWindow();
            if (z10 && z11) {
                if (z13) {
                    window.getDecorView().setSystemUiVisibility(8448);
                    return;
                } else {
                    window.getDecorView().setSystemUiVisibility(256);
                    return;
                }
            }
            if (!z10 && !z11) {
                if (z13) {
                    window.getDecorView().setSystemUiVisibility(9472);
                    return;
                } else {
                    window.getDecorView().setSystemUiVisibility(1280);
                    return;
                }
            }
            if (z10 || !z11) {
                return;
            }
            if (z13) {
                window.getDecorView().setSystemUiVisibility(9472);
            } else {
                window.getDecorView().setSystemUiVisibility(1280);
            }
        } catch (Exception unused) {
        }
    }

    private static boolean setFlymeLightStatusBar(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = false;
        if (activity != null) {
            initStatusBarStyle(activity, z10, z11);
            try {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i3 = declaredField.getInt(null);
                int i10 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z13 ? i3 | i10 : (~i3) & i10);
                activity.getWindow().setAttributes(attributes);
                try {
                    if (RomUtils.getFlymeVersion() < 7) {
                        return true;
                    }
                    setAndroidNativeLightStatusBar(activity, z10, z11, z12, z13);
                    return true;
                } catch (Exception unused) {
                    z14 = true;
                    setAndroidNativeLightStatusBar(activity, z10, z11, z12, z13);
                    return z14;
                }
            } catch (Exception unused2) {
            }
        }
        return z14;
    }

    public static void setLightStatusBar(Activity activity, boolean z10) {
        setLightStatusBar(activity, false, false, false, z10);
    }

    public static void setLightStatusBarAboveAPI23(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        setLightStatusBar(activity, z10, z11, z12, z13);
    }

    private static boolean setMIUILightStatusBar(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        initStatusBarStyle(activity, z10, z11);
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i3 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class cls3 = Integer.TYPE;
            cls.getMethod("setExtraFlags", cls3, cls3).invoke(activity.getWindow(), Integer.valueOf(z13 ? i3 : 0), Integer.valueOf(i3));
            return true;
        } catch (Exception unused) {
            setAndroidNativeLightStatusBar(activity, z10, z11, z12, z13);
            return false;
        }
    }

    public static void setLightStatusBar(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        int lightStatusBarAvailableRomType = RomUtils.getLightStatusBarAvailableRomType();
        if (lightStatusBarAvailableRomType == 1) {
            if (RomUtils.getMIUIVersionCode() >= 7) {
                setAndroidNativeLightStatusBar(activity, z10, z11, z12, z13);
                return;
            } else {
                setMIUILightStatusBar(activity, z10, z11, z12, z13);
                return;
            }
        }
        if (lightStatusBarAvailableRomType == 2) {
            setFlymeLightStatusBar(activity, z10, z11, z12, z13);
        } else {
            if (lightStatusBarAvailableRomType != 3) {
                return;
            }
            setAndroidNativeLightStatusBar(activity, z10, z11, z12, z13);
        }
    }
}
