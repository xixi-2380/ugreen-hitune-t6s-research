package Q4;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.h;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends p058e3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4206b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, int i3) {
        this.f4206b = i3;
        this.c = obj;
    }

    @Override // p058e3.a
    public final void u(int i3) {
        switch (this.f4206b) {
            case 0:
                break;
            default:
                K3.b bVar = (K3.b) this.c;
                bVar.c = true;
                h hVar = (h) ((WeakReference) bVar.f3058f).get();
                if (hVar != null) {
                    hVar.a();
                }
                break;
        }
    }

    @Override // p058e3.a
    public final void v(Typeface typeface, boolean z10) {
        switch (this.f4206b) {
            case 0:
                Chip chip = (Chip) this.c;
                d dVar = chip.f21136e;
                chip.setText(dVar.f4213C1 ? dVar.f4216F : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z10) {
                    K3.b bVar = (K3.b) this.c;
                    bVar.c = true;
                    h hVar = (h) ((WeakReference) bVar.f3058f).get();
                    if (hVar != null) {
                        hVar.a();
                    }
                    break;
                }
                break;
        }
    }

    private final void J(int i3) {
    }
}
