package androidx.activity;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L {
    public static M a(int i3, int i10) {
        SystemBarStyle$Companion$auto$1 detectDarkMode = new Function1() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Resources resources) {
                kotlin.jvm.internal.h.g(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }
        };
        kotlin.jvm.internal.h.g(detectDarkMode, "detectDarkMode");
        return new M(i3, i10, detectDarkMode);
    }
}
