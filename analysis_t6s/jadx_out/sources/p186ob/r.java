package p186ob;

import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import io.mimi.sdk.profile.results.mt.personalization.SoundLevelBarsView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f36379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SoundLevelBarsView f36380b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f36381d;

    public r(CardView cardView, SoundLevelBarsView soundLevelBarsView, TextView textView, TextView textView2) {
        this.f36379a = cardView;
        this.f36380b = soundLevelBarsView;
        this.c = textView;
        this.f36381d = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36379a;
    }
}
