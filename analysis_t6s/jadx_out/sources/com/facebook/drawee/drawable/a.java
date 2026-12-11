package com.facebook.drawee.drawable;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f19936b;

    public a(e eVar, int i3) {
        this.f19936b = eVar;
        this.f19935a = i3;
    }

    @Override // com.facebook.drawee.drawable.c
    public final Drawable getDrawable() {
        return this.f19936b.c(this.f19935a);
    }

    @Override // com.facebook.drawee.drawable.c
    public final Drawable setDrawable(Drawable drawable) {
        return this.f19936b.d(drawable, this.f19935a);
    }
}
