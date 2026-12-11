package p028c2;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.request.c;
import com.bumptech.glide.request.g;
import com.ugreen.iot.R;
import java.util.ArrayList;
import p071f2.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f13968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f13969b;
    public Animatable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13970d;

    public a(ImageView imageView, int i3) {
        this.f13970d = i3;
        f.c(imageView, "Argument must not be null");
        this.f13968a = imageView;
        this.f13969b = new f(imageView);
    }

    @Override // p028c2.e
    public final void a(g gVar) {
        this.f13969b.f13978b.remove(gVar);
    }

    @Override // p028c2.e
    public final void b(Object obj) {
        f(obj);
        if (!(obj instanceof Animatable)) {
            this.c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.c = animatable;
        animatable.start();
    }

    @Override // p028c2.e
    public final void c(g gVar) throws Throwable {
        f fVar = this.f13969b;
        ArrayList arrayList = fVar.f13978b;
        View view = fVar.f13977a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = fVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = fVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            gVar.j(iA, iA2);
            return;
        }
        if (!arrayList.contains(gVar)) {
            arrayList.add(gVar);
        }
        if (fVar.c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            b bVar = new b(fVar);
            fVar.c = bVar;
            viewTreeObserver.addOnPreDrawListener(bVar);
        }
    }

    @Override // p028c2.e
    public final void d(Drawable drawable) {
        f(null);
        this.c = null;
        this.f13968a.setImageDrawable(drawable);
    }

    @Override // p028c2.e
    public final void e(Drawable drawable) {
        f fVar = this.f13969b;
        ViewTreeObserver viewTreeObserver = fVar.f13977a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(fVar.c);
        }
        fVar.c = null;
        fVar.f13978b.clear();
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
        f(null);
        this.c = null;
        this.f13968a.setImageDrawable(drawable);
    }

    public final void f(Object obj) {
        switch (this.f13970d) {
            case 0:
                this.f13968a.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f13968a.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // p028c2.e
    public final void g(c cVar) {
        this.f13968a.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    @Override // p028c2.e
    public final c getRequest() {
        Object tag = this.f13968a.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof c) {
            return (c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p028c2.e
    public final void h(Drawable drawable) {
        f(null);
        this.c = null;
        this.f13968a.setImageDrawable(drawable);
    }

    @Override // Z1.h
    public final void onStart() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // Z1.h
    public final void onStop() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.f13968a;
    }

    @Override // Z1.h
    public final void onDestroy() {
    }
}
