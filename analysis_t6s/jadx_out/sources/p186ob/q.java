package p186ob;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f36373b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f36374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Button f36375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f36376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f36377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Group f36378h;

    public q(CardView cardView, TextView textView, TextView textView2, TextView textView3, Button button, TextView textView4, TextView textView5, Group group) {
        this.f36372a = cardView;
        this.f36373b = textView;
        this.c = textView2;
        this.f36374d = textView3;
        this.f36375e = button;
        this.f36376f = textView4;
        this.f36377g = textView5;
        this.f36378h = group;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36372a;
    }
}
