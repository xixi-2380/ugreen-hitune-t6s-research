package p186ob;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f36332b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f36333d;

    public f(CardView cardView, TextView textView, TextView textView2, Button button) {
        this.f36331a = cardView;
        this.f36332b = textView;
        this.c = textView2;
        this.f36333d = button;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36331a;
    }
}
