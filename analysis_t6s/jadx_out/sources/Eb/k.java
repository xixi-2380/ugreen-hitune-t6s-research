package Eb;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UPageTitleLayout;
import com.ugreen.uikit.widget.UTitleBar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1397a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f1398b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f1400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f1401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f1402g;

    public k(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, RadioButton radioButton) {
        this.f1398b = constraintLayout;
        this.f1401f = imageView;
        this.f1400e = constraintLayout2;
        this.c = textView;
        this.f1399d = textView2;
        this.f1402g = radioButton;
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1397a) {
            case 0:
                return (ConstraintLayout) this.f1398b;
            case 1:
                return (ConstraintLayout) this.f1398b;
            default:
                return (UPageTitleLayout) this.f1398b;
        }
    }

    public k(UPageTitleLayout uPageTitleLayout, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, UTitleBar uTitleBar, TextView textView) {
        this.f1398b = uPageTitleLayout;
        this.f1400e = appBarLayout;
        this.f1401f = collapsingToolbarLayout;
        this.f1399d = coordinatorLayout;
        this.f1402g = uTitleBar;
        this.c = textView;
    }

    public k(ConstraintLayout constraintLayout, ImageButton imageButton, UButton uButton, UButton uButton2, TextView textView, TextView textView2) {
        this.f1398b = constraintLayout;
        this.f1400e = imageButton;
        this.f1401f = uButton;
        this.f1402g = uButton2;
        this.c = textView;
        this.f1399d = textView2;
    }
}
