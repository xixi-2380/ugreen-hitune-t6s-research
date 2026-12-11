package Y4;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z0.b f6182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6183b;
    public final /* synthetic */ View c;

    public /* synthetic */ c(int i3, View view) {
        this.f6183b = i3;
        this.c = view;
    }

    public final void a(Drawable drawable) {
        switch (this.f6183b) {
            case 0:
                d dVar = (d) this.c;
                dVar.setIndeterminate(false);
                dVar.a(dVar.f6185b);
                break;
            case 1:
                d dVar2 = (d) this.c;
                if (!dVar2.f6188f) {
                    dVar2.setVisibility(dVar2.f6189g);
                }
                break;
            default:
                ColorStateList colorStateList = ((P4.b) this.c).f4022o;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
                break;
        }
    }

    public void b(Drawable drawable) {
        switch (this.f6183b) {
            case 2:
                P4.b bVar = (P4.b) this.c;
                ColorStateList colorStateList = bVar.f4022o;
                if (colorStateList != null) {
                    drawable.setTint(colorStateList.getColorForState(bVar.f4026s, colorStateList.getDefaultColor()));
                }
                break;
        }
    }

    public final void c(Drawable drawable) {
    }
}
