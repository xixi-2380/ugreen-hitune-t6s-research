package androidx.fragment.app;

import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K0 {
    public static SpecialEffectsController$Operation$State a(View view) {
        kotlin.jvm.internal.h.g(view, "<this>");
        return (view.getAlpha() == CropImageView.DEFAULT_ASPECT_RATIO && view.getVisibility() == 0) ? SpecialEffectsController$Operation$State.INVISIBLE : b(view.getVisibility());
    }

    public static SpecialEffectsController$Operation$State b(int i3) {
        if (i3 == 0) {
            return SpecialEffectsController$Operation$State.VISIBLE;
        }
        if (i3 == 4) {
            return SpecialEffectsController$Operation$State.INVISIBLE;
        }
        if (i3 == 8) {
            return SpecialEffectsController$Operation$State.GONE;
        }
        throw new IllegalArgumentException(p167n.B.b(i3, "Unknown visibility "));
    }
}
