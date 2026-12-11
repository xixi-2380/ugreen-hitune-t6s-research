package com.th3rdwave.safeareacontext;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h {
    public static final c a(ViewGroup viewGroup, View view) {
        if (view.getParent() == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        try {
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            return new c(rect.left, rect.top, view.getWidth(), view.getHeight());
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0054  */
    public static final a b(View view) {
        a aVar;
        Insets insets;
        kotlin.jvm.internal.h.g(view, "view");
        if (view.getHeight() == 0) {
            return null;
        }
        View rootView = view.getRootView();
        kotlin.jvm.internal.h.d(rootView);
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsets rootWindowInsets = rootView.getRootWindowInsets();
            if (rootWindowInsets == null || (insets = rootWindowInsets.getInsets(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar())) == null) {
                aVar = null;
            } else {
                aVar = new a(insets.top, insets.right, insets.bottom, insets.left);
            }
        } else {
            WindowInsets rootWindowInsets2 = rootView.getRootWindowInsets();
            if (rootWindowInsets2 == null) {
                aVar = null;
            } else {
                aVar = new a(rootWindowInsets2.getSystemWindowInsetTop(), rootWindowInsets2.getSystemWindowInsetRight(), Math.min(rootWindowInsets2.getSystemWindowInsetBottom(), rootWindowInsets2.getStableInsetBottom()), rootWindowInsets2.getSystemWindowInsetLeft());
            }
        }
        if (aVar == null) {
            return null;
        }
        float width = rootView.getWidth();
        float height = rootView.getHeight();
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return new a(Math.max(aVar.f26785a - rect.top, CropImageView.DEFAULT_ASPECT_RATIO), Math.max(Math.min((view.getWidth() + rect.left) - width, CropImageView.DEFAULT_ASPECT_RATIO) + aVar.f26786b, CropImageView.DEFAULT_ASPECT_RATIO), Math.max(Math.min((view.getHeight() + rect.top) - height, CropImageView.DEFAULT_ASPECT_RATIO) + aVar.c, CropImageView.DEFAULT_ASPECT_RATIO), Math.max(aVar.f26787d - rect.left, CropImageView.DEFAULT_ASPECT_RATIO));
    }

    public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static void d(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
