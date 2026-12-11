package p049da;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayoutCompat f30116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f30117b;
    public final TextView c;

    public a(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, TextView textView) {
        this.f30116a = linearLayoutCompat;
        this.f30117b = appCompatImageView;
        this.c = textView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f30116a;
    }
}
