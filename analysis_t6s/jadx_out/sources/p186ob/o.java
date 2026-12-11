package p186ob;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import io.mimi.sdk.profile.personalized.MimiPlayerView;
import io.mimi.sdk.testflow.shared.ThumbColorableSeekBar;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageButton f36357b;
    public final ImageButton c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageButton f36358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f36359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ThumbColorableSeekBar f36360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MimiPlayerView f36361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SwitchCompat f36362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f36363i;
    public final LinearLayout j;
    public final CardView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f36364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f36365m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f36366n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f36367o;

    public o(CardView cardView, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, TextView textView, ThumbColorableSeekBar thumbColorableSeekBar, MimiPlayerView mimiPlayerView, SwitchCompat switchCompat, LinearLayout linearLayout, LinearLayout linearLayout2, CardView cardView2, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f36356a = cardView;
        this.f36357b = imageButton;
        this.c = imageButton2;
        this.f36358d = imageButton3;
        this.f36359e = textView;
        this.f36360f = thumbColorableSeekBar;
        this.f36361g = mimiPlayerView;
        this.f36362h = switchCompat;
        this.f36363i = linearLayout;
        this.j = linearLayout2;
        this.k = cardView2;
        this.f36364l = textView2;
        this.f36365m = textView3;
        this.f36366n = textView4;
        this.f36367o = textView5;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36356a;
    }
}
