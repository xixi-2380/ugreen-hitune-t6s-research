package F9;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.ugreen.uikit.widget.UStateInputView;
import com.ugreen.uikit.widget.UTermsView;
import io.mimi.sdk.profile.results.mt.personalization.OptimalSoundLineView;
import io.mimi.sdk.profile.results.mt.personalization.SoundLevelBarsView;

/* JADX INFO: renamed from: F9.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0209l implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1942a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1943b;
    public final View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f1945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f1948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f1949i;
    public final View j;
    public final View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f1950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f1951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final View f1952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View f1953o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final View f1954p;

    public C0209l(NestedScrollView nestedScrollView, View view, View view2, View view3, View view4, View view5, View view6, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, Button button, OptimalSoundLineView optimalSoundLineView, SoundLevelBarsView soundLevelBarsView) {
        this.f1948h = nestedScrollView;
        this.f1943b = view;
        this.c = view2;
        this.f1949i = view3;
        this.j = view4;
        this.k = view5;
        this.f1950l = view6;
        this.f1944d = textView;
        this.f1945e = textView2;
        this.f1946f = textView3;
        this.f1947g = textView4;
        this.f1951m = textView5;
        this.f1952n = textView6;
        this.f1953o = optimalSoundLineView;
        this.f1954p = soundLevelBarsView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1942a) {
            case 0:
                return (ScrollView) this.f1948h;
            default:
                return (NestedScrollView) this.f1948h;
        }
    }

    public C0209l(ScrollView scrollView, ImageButton imageButton, UStateInputView uStateInputView, View view, View view2, LinearLayout linearLayout, UStateInputView uStateInputView2, UStateInputView uStateInputView3, RecyclerView recyclerView, TabLayout tabLayout, UTermsView uTermsView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f1948h = scrollView;
        this.f1949i = imageButton;
        this.j = uStateInputView;
        this.f1943b = view;
        this.c = view2;
        this.f1951m = linearLayout;
        this.k = uStateInputView2;
        this.f1950l = uStateInputView3;
        this.f1952n = recyclerView;
        this.f1953o = tabLayout;
        this.f1954p = uTermsView;
        this.f1944d = textView;
        this.f1945e = textView2;
        this.f1946f = textView3;
        this.f1947g = textView4;
    }
}
