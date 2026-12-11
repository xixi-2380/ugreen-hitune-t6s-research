package p049da;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.ugreen.uikit.widget.UButton;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f30118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UButton f30119b;
    public final UButton c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f30120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f30121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f30122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f30123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f30124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Space f30125i;
    public final TextView j;

    public b(FrameLayout frameLayout, UButton uButton, UButton uButton2, FrameLayout frameLayout2, FrameLayout frameLayout3, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, Space space, TextView textView) {
        this.f30118a = frameLayout;
        this.f30119b = uButton;
        this.c = uButton2;
        this.f30120d = frameLayout2;
        this.f30121e = frameLayout3;
        this.f30122f = imageView;
        this.f30123g = linearLayout;
        this.f30124h = linearLayout2;
        this.f30125i = space;
        this.j = textView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f30118a;
    }
}
