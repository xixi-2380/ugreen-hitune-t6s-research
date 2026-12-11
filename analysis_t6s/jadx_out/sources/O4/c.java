package O4;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.AbstractC0997o0;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC0997o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f3886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3887b;

    public c() {
        Paint paint = new Paint();
        this.f3886a = paint;
        this.f3887b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, I0 i3) {
        Canvas canvas2;
        super.onDrawOver(canvas, recyclerView, i3);
        float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
        Paint paint = this.f3886a;
        paint.setStrokeWidth(dimension);
        Iterator it = this.f3887b.iterator();
        while (it.hasNext()) {
            ((e) it.next()).getClass();
            paint.setColor(p093h0.b.c(-65281, CropImageView.DEFAULT_ASPECT_RATIO, -16776961));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).d()) {
                canvas2 = canvas;
                canvas2.drawLine(CropImageView.DEFAULT_ASPECT_RATIO, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f21134b.i(), CropImageView.DEFAULT_ASPECT_RATIO, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f21134b.c(), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).f21134b.d(), CropImageView.DEFAULT_ASPECT_RATIO, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f21134b.f(), CropImageView.DEFAULT_ASPECT_RATIO, paint);
            }
            canvas = canvas2;
        }
    }
}
