package p186ob;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f36338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f36339b;
    public final ImageView c;

    public h(ConstraintLayout constraintLayout, TextView textView, ImageView imageView) {
        this.f36338a = constraintLayout;
        this.f36339b = textView;
        this.c = imageView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36338a;
    }
}
