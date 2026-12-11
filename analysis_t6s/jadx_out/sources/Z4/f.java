package Z4;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.text.font.C0851b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final C0851b a(Context context) {
        return new C0851b(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0);
    }

    public static Typeface b(Configuration configuration, Typeface typeface) {
        int i3;
        if (Build.VERSION.SDK_INT < 31 || (i3 = configuration.fontWeightAdjustment) == Integer.MAX_VALUE || i3 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, com.facebook.imagepipeline.nativecode.b.n(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }
}
