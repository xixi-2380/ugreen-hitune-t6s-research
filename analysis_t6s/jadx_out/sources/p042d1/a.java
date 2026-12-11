package p042d1;

import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import com.google.android.exoplayer2.P;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p056e1.i;
import p056e1.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static P a(WebSettings webSettings) {
        int i3 = 8;
        try {
            return new P((WebSettingsBoundaryInterface) ve.a.o(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) m.f30193a.f29885b).convertSettings(webSettings)), i3);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e10;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e10);
            return new i(null, i3);
        }
    }
}
