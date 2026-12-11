package p186ob;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f36321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Button f36322b;
    public final TextView c;

    public c(LinearLayout linearLayout, Button button, TextView textView, RecyclerView recyclerView) {
        this.f36321a = linearLayout;
        this.f36322b = button;
        this.c = textView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36321a;
    }
}
