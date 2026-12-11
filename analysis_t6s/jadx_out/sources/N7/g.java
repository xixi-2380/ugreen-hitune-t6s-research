package N7;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        String message = androidx.compose.foundation.text.o.q(androidx.media3.common.d.l(i3, i10, "BottomNavigationView layout changed {", ", ", "} {"), i11 - i3, ", ", i12 - i10, "}");
        kotlin.jvm.internal.h.g(message, "message");
    }
}
