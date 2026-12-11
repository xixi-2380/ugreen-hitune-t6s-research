package com.luck.picture.lib.utils;

import T4.c;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.graphics.BlendModeCompat;
import com.bumptech.glide.d;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class StyleUtils {
    private static final int INVALID = 0;

    public static boolean checkArrayValidity(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    public static boolean checkSizeValidity(int i3) {
        return i3 > 0;
    }

    public static boolean checkStyleValidity(int i3) {
        return i3 != 0;
    }

    public static boolean checkTextValidity(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static ColorFilter getColorFilter(Context context, int i3) {
        int color = context.getColor(i3);
        BlendModeCompat blendModeCompat = BlendModeCompat.SRC_ATOP;
        if (Build.VERSION.SDK_INT >= 29) {
            Object objH = c.h(blendModeCompat);
            if (objH != null) {
                return c.b(color, objH);
            }
            return null;
        }
        PorterDuff.Mode modeT = d.T(blendModeCompat);
        if (modeT != null) {
            return new PorterDuffColorFilter(color, modeT);
        }
        return null;
    }

    public static int getFormatCount(String str) {
        int i3 = 0;
        while (Pattern.compile("%[^%]*\\d").matcher(str).find()) {
            i3++;
        }
        return i3;
    }
}
