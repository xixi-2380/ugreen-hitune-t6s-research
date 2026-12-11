package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;
import androidx.core.view.U;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.common.UiModeUtils;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000b\"\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0014\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013\"$\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lkotlin/m;", "setEdgeToEdgeFeatureFlagOn", "()V", "Landroid/view/Window;", "", "isTranslucent", "setStatusBarTranslucency", "(Landroid/view/Window;Z)V", "isHidden", "setStatusBarVisibility", "statusBarHide", "(Landroid/view/Window;)V", "statusBarShow", "enableEdgeToEdge", "disableEdgeToEdge", "", "LightNavigationBarColor", "I", "getLightNavigationBarColor", "()I", "DarkNavigationBarColor", "getDarkNavigationBarColor", TmpConstant.PROPERTY_VALUE, "isEdgeToEdgeFeatureFlagOn", "Z", "()Z", "ReactAndroid_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WindowUtilKt {
    private static boolean isEdgeToEdgeFeatureFlagOn;
    private static final int LightNavigationBarColor = Color.argb(230, 255, 255, 255);
    private static final int DarkNavigationBarColor = Color.argb(128, 27, 27, 27);

    public static final void disableEdgeToEdge(Window window) {
        h.g(window, "<this>");
        AbstractC0880j0.k(window, true);
    }

    public static final void enableEdgeToEdge(Window window) {
        AbstractC0880j0 n6;
        h.g(window, "<this>");
        int i3 = 0;
        AbstractC0880j0.k(window, false);
        Context context = window.getContext();
        h.f(context, "getContext(...)");
        boolean zIsDarkMode = UiModeUtils.isDarkMode(context);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(true);
        }
        window.setStatusBarColor(0);
        if (i10 < 29) {
            i3 = (i10 < 26 || zIsDarkMode) ? DarkNavigationBarColor : LightNavigationBarColor;
        }
        window.setNavigationBarColor(i3);
        G1.b bVar = new G1.b(window.getDecorView());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35) {
            n6 = new P0(window, bVar);
        } else if (i11 >= 30) {
            n6 = new O0(window, bVar);
        } else {
            n6 = i11 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
        }
        n6.i(!zIsDarkMode);
        if (i10 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = i10 >= 30 ? 3 : 1;
        }
    }

    public static final int getDarkNavigationBarColor() {
        return DarkNavigationBarColor;
    }

    public static final int getLightNavigationBarColor() {
        return LightNavigationBarColor;
    }

    public static final boolean isEdgeToEdgeFeatureFlagOn() {
        return isEdgeToEdgeFeatureFlagOn;
    }

    public static final void setEdgeToEdgeFeatureFlagOn() {
        isEdgeToEdgeFeatureFlagOn = true;
    }

    public static final void setStatusBarTranslucency(Window window, boolean z10) {
        h.g(window, "<this>");
        if (z10) {
            window.getDecorView().setOnApplyWindowInsetsListener(new b());
        } else {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
        }
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        U.c(decorView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets setStatusBarTranslucency$lambda$0(View v3, WindowInsets insets) {
        h.g(v3, "v");
        h.g(insets, "insets");
        WindowInsets windowInsetsOnApplyWindowInsets = v3.onApplyWindowInsets(insets);
        return windowInsetsOnApplyWindowInsets.replaceSystemWindowInsets(windowInsetsOnApplyWindowInsets.getSystemWindowInsetLeft(), 0, windowInsetsOnApplyWindowInsets.getSystemWindowInsetRight(), windowInsetsOnApplyWindowInsets.getSystemWindowInsetBottom());
    }

    public static final void setStatusBarVisibility(Window window, boolean z10) {
        h.g(window, "<this>");
        if (z10) {
            statusBarHide(window);
        } else {
            statusBarShow(window);
        }
    }

    private static final void statusBarHide(Window window) {
        AbstractC0880j0 n6;
        if (!isEdgeToEdgeFeatureFlagOn) {
            if (Build.VERSION.SDK_INT >= 30) {
                window.getAttributes().layoutInDisplayCutoutMode = 1;
                window.setDecorFitsSystemWindows(false);
            }
            window.addFlags(1024);
            window.clearFlags(2048);
            return;
        }
        G1.b bVar = new G1.b(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            n6 = new P0(window, bVar);
        } else if (i3 >= 30) {
            n6 = new O0(window, bVar);
        } else {
            n6 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
        }
        n6.l();
        n6.e(1);
    }

    private static final void statusBarShow(Window window) {
        AbstractC0880j0 n6;
        if (!isEdgeToEdgeFeatureFlagOn) {
            if (Build.VERSION.SDK_INT >= 30) {
                window.getAttributes().layoutInDisplayCutoutMode = 0;
                window.setDecorFitsSystemWindows(true);
            }
            window.addFlags(2048);
            window.clearFlags(1024);
            return;
        }
        G1.b bVar = new G1.b(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            n6 = new P0(window, bVar);
        } else if (i3 >= 30) {
            n6 = new O0(window, bVar);
        } else {
            n6 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
        }
        n6.l();
        n6.m(1);
    }
}
