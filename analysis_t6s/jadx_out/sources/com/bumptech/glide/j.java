package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.ugreen.iot.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p028c2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p028c2.c f19301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f19302b;

    public j(ImageView imageView) {
        this.f19302b = imageView;
        this.f19301a = new p028c2.c(imageView);
    }

    @Override // p028c2.e
    public final void a(com.bumptech.glide.request.g gVar) {
        this.f19301a.f13975b.remove(gVar);
    }

    @Override // p028c2.e
    public final void c(com.bumptech.glide.request.g gVar) throws Throwable {
        p028c2.c cVar = this.f19301a;
        ArrayList arrayList = cVar.f13975b;
        ImageView imageView = cVar.f13974a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iA = cVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        int iA2 = cVar.a(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            gVar.j(iA, iA2);
            return;
        }
        if (!arrayList.contains(gVar)) {
            arrayList.add(gVar);
        }
        if (cVar.c == null) {
            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
            p028c2.b bVar = new p028c2.b(cVar);
            cVar.c = bVar;
            viewTreeObserver.addOnPreDrawListener(bVar);
        }
    }

    @Override // p028c2.e
    public final void e(Drawable drawable) {
        p028c2.c cVar = this.f19301a;
        ViewTreeObserver viewTreeObserver = cVar.f13974a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(cVar.c);
        }
        cVar.c = null;
        cVar.f13975b.clear();
    }

    @Override // p028c2.e
    public final void g(com.bumptech.glide.request.c cVar) {
        this.f19302b.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    @Override // p028c2.e
    public final com.bumptech.glide.request.c getRequest() {
        Object tag = this.f19302b.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof com.bumptech.glide.request.c) {
            return (com.bumptech.glide.request.c) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    public final String toString() {
        return "Target for: " + this.f19302b;
    }

    @Override // Z1.h
    public final void onDestroy() {
    }

    @Override // Z1.h
    public final void onStart() {
    }

    @Override // Z1.h
    public final void onStop() {
    }

    @Override // p028c2.e
    public final void b(Object obj) {
    }

    @Override // p028c2.e
    public final void d(Drawable drawable) {
    }

    @Override // p028c2.e
    public final void h(Drawable drawable) {
    }
}
