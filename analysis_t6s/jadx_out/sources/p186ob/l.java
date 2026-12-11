package p186ob;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.ugreen.iot.R;
import p015b1.a;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CardView f36348b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f36349d;

    public l(CardView cardView, CardView cardView2, ImageView imageView, TextView textView) {
        this.f36347a = cardView;
        this.f36348b = cardView2;
        this.c = imageView;
        this.f36349d = textView;
    }

    public static l a(View view) {
        CardView cardView = (CardView) view;
        int i3 = R.id.iconIv;
        ImageView imageView = (ImageView) d.t(R.id.iconIv, view);
        if (imageView != null) {
            i3 = R.id.messageTv;
            TextView textView = (TextView) d.t(R.id.messageTv, view);
            if (textView != null) {
                return new l(cardView, cardView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36347a;
    }
}
