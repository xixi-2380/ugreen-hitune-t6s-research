package J7;

import android.view.ViewGroup;
import com.facebook.react.uimanager.ThemedReactContext;
import com.swmansion.rnscreens.C1395n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2946b;
    public d c;

    public e(ThemedReactContext reactContext, C1395n c1395n) {
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        a aVar = new a(reactContext, this.f2946b);
        aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        aVar.setOnClickListener(new b(c1395n, 0));
        this.f2945a = aVar;
        this.f2946b = 0.3f;
    }
}
