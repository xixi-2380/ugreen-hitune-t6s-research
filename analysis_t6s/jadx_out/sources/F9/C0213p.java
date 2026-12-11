package F9;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: F9.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0213p implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f1996b;
    public final FrameLayout c;

    public C0213p(ConstraintLayout constraintLayout, ImageView imageView, FrameLayout frameLayout) {
        this.f1995a = constraintLayout;
        this.f1996b = imageView;
        this.c = frameLayout;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1995a;
    }
}
