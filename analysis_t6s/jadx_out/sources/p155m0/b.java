package p155m0;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.ugreen.iot.ui.SplashActivity;
import com.ugreen.unisdk.h6magic.utlis.f;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f {
    public final a c;

    public b(SplashActivity splashActivity) {
        super(splashActivity, 16);
        this.c = new a(this, splashActivity);
    }

    @Override // com.ugreen.unisdk.h6magic.utlis.f
    public final void j() {
        SplashActivity splashActivity = (SplashActivity) this.f29946b;
        Resources.Theme theme = splashActivity.getTheme();
        h.f(theme, "getTheme(...)");
        r(theme, new TypedValue());
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = splashActivity.getWindow().getDecorView();
            h.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.c);
        }
    }
}
