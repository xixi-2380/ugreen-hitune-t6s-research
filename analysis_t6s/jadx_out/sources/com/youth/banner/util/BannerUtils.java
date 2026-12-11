package com.youth.banner.util;

import android.content.res.Resources;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BannerUtils {
    public static int dp2px(float f10) {
        return (int) TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
    }

    public static int getRealPosition(boolean z10, int i3, int i10) {
        if (!z10) {
            return i3;
        }
        if (i3 == 0) {
            return i10 - 1;
        }
        if (i3 == i10 + 1) {
            return 0;
        }
        return i3 - 1;
    }

    public static View getView(ViewGroup viewGroup, int i3) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i3, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        if (layoutParams.height == -1 && layoutParams.width == -1) {
            return viewInflate;
        }
        layoutParams.height = -1;
        layoutParams.width = -1;
        viewInflate.setLayoutParams(layoutParams);
        return viewInflate;
    }

    public static void setBannerRound(View view, final float f10) {
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.youth.banner.util.BannerUtils.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f10);
            }
        });
        view.setClipToOutline(true);
    }
}
