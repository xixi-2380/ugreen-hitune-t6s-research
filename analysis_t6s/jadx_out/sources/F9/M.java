package F9;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f1837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f1838b;
    public final AppCompatTextView c;

    public M(CardView cardView, RecyclerView recyclerView, AppCompatTextView appCompatTextView) {
        this.f1837a = cardView;
        this.f1838b = recyclerView;
        this.c = appCompatTextView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1837a;
    }
}
