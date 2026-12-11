package F9;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: F9.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0222z implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f2066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f2067b;
    public final RecyclerView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewStub f2068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatTextView f2069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f2070f;

    public C0222z(LinearLayout linearLayout, AppCompatImageView appCompatImageView, RecyclerView recyclerView, ViewStub viewStub, AppCompatTextView appCompatTextView, TextView textView) {
        this.f2066a = linearLayout;
        this.f2067b = appCompatImageView;
        this.c = recyclerView;
        this.f2068d = viewStub;
        this.f2069e = appCompatTextView;
        this.f2070f = textView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2066a;
    }
}
