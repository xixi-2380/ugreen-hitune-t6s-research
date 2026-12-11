package Lb;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f3227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f3228b;
    public final FrameLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f3229d;

    public a(RelativeLayout relativeLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.f3227a = relativeLayout;
        this.f3228b = frameLayout;
        this.c = frameLayout2;
        this.f3229d = frameLayout3;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f3227a;
    }
}
