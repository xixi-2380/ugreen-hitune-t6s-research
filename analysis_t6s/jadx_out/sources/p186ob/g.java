package p186ob;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f36335b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f36336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Button f36337e;

    public g(CardView cardView, TextView textView, TextView textView2, Button button, Button button2) {
        this.f36334a = cardView;
        this.f36335b = textView;
        this.c = textView2;
        this.f36336d = button;
        this.f36337e = button2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36334a;
    }
}
