package F9;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f1858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f1859b;
    public final TextView c;

    public U(CardView cardView, AppCompatImageView appCompatImageView, TextView textView) {
        this.f1858a = cardView;
        this.f1859b = appCompatImageView;
        this.c = textView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1858a;
    }
}
