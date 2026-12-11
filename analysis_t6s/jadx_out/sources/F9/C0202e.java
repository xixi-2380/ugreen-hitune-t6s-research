package F9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.commonui.view.ShapeTextView;

/* JADX INFO: renamed from: F9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0202e implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f1898b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ShapeTextView f1899d;

    public C0202e(ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, ShapeTextView shapeTextView) {
        this.f1897a = constraintLayout;
        this.f1898b = recyclerView;
        this.c = textView;
        this.f1899d = shapeTextView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1897a;
    }
}
