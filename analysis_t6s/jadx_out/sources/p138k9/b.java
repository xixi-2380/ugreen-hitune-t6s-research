package p138k9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f33784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatEditText f33785b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f33786d;

    public b(LinearLayout linearLayout, AppCompatEditText appCompatEditText, TextView textView, TextView textView2) {
        this.f33784a = linearLayout;
        this.f33785b = appCompatEditText;
        this.c = textView;
        this.f33786d = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f33784a;
    }
}
