package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.StaticLayout;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements p {
    @Override // androidx.compose.ui.text.android.p
    public StaticLayout a(q qVar) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(qVar.f12194a, 0, qVar.f12195b, qVar.c, qVar.f12196d);
        builderObtain.setTextDirection(qVar.f12197e);
        builderObtain.setAlignment(qVar.f12198f);
        builderObtain.setMaxLines(qVar.f12199g);
        builderObtain.setEllipsize(qVar.f12200h);
        builderObtain.setEllipsizedWidth(qVar.f12201i);
        builderObtain.setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        builderObtain.setIncludePad(qVar.k);
        builderObtain.setBreakStrategy(qVar.f12202l);
        builderObtain.setHyphenationFrequency(qVar.f12205o);
        builderObtain.setIndents(null, null);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            l.a(builderObtain, qVar.j);
        }
        if (i3 >= 28) {
            m.a(builderObtain, true);
        }
        if (i3 >= 33) {
            n.b(builderObtain, qVar.f12203m, qVar.f12204n);
        }
        return builderObtain.build();
    }
}
