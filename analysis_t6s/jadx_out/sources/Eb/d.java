package Eb;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NestedScrollView f1362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f1363b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RecyclerView f1365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f1367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConstraintLayout f1368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RadioButton f1369i;
    public final c j;

    public d(NestedScrollView nestedScrollView, TextView textView, TextView textView2, TextView textView3, RecyclerView recyclerView, TextView textView4, f fVar, ConstraintLayout constraintLayout, RadioButton radioButton, c cVar) {
        this.f1362a = nestedScrollView;
        this.f1363b = textView;
        this.c = textView2;
        this.f1364d = textView3;
        this.f1365e = recyclerView;
        this.f1366f = textView4;
        this.f1367g = fVar;
        this.f1368h = constraintLayout;
        this.f1369i = radioButton;
        this.j = cVar;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1362a;
    }
}
