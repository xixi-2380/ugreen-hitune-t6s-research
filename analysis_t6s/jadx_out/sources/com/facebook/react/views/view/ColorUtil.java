package com.facebook.react.views.view;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/facebook/react/views/view/ColorUtil;", "", "<init>", "()V", "normalize", "", "r", "", "g", "b", az.av, "clamp255", TmpConstant.PROPERTY_VALUE, "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    private ColorUtil() {
    }

    private final int clamp255(double value) {
        return Math.max(0, Math.min(255, p078fc.b.W(value)));
    }

    public static final int normalize(double r3, double g3, double b10, double a2) {
        ColorUtil colorUtil = INSTANCE;
        return (colorUtil.clamp255(r3) << 16) | (colorUtil.clamp255(a2 * ((double) 255)) << 24) | (colorUtil.clamp255(g3) << 8) | colorUtil.clamp255(b10);
    }
}
