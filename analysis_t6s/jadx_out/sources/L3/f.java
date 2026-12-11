package L3;

import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.C1006t0;
import androidx.recyclerview.widget.M0;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PdfRenderer f3179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ParcelFileDescriptor f3180b;
    public final /* synthetic */ i c;

    public f(i iVar) {
        this.c = iVar;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        PdfRenderer pdfRenderer = this.f3179a;
        if (pdfRenderer == null) {
            return 0;
        }
        return this.c.f3192n ? Math.min(pdfRenderer.getPageCount(), 1) : pdfRenderer.getPageCount();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        e eVar = (e) m2;
        if (this.f3179a == null) {
            return;
        }
        eVar.b(this.c.f3184d.f3171a, i3);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(-1);
        imageView.setLayoutParams(new C1006t0(-1, 0));
        return new e(this, imageView);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onViewAttachedToWindow(M0 m2) {
        e eVar = (e) m2;
        super.onViewAttachedToWindow(eVar);
        d dVar = eVar.f3177a;
        f fVar = eVar.f3178b;
        if (dVar != null) {
            ((HashSet) fVar.c.f3184d.f3172b).remove(dVar);
            eVar.f3177a = null;
        }
        d dVar2 = new d(eVar);
        eVar.f3177a = dVar2;
        ((HashSet) fVar.c.f3184d.f3172b).add(dVar2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onViewDetachedFromWindow(M0 m2) {
        e eVar = (e) m2;
        super.onViewDetachedFromWindow(eVar);
        d dVar = eVar.f3177a;
        if (dVar != null) {
            ((HashSet) eVar.f3178b.c.f3184d.f3172b).remove(dVar);
            eVar.f3177a = null;
        }
    }
}
