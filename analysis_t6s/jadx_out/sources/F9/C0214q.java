package F9;

import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.commonui.view.ShapeTextView;
import io.mimi.sdk.ux.widget.StyledTextView;

/* JADX INFO: renamed from: F9.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0214q implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2001a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f2002b;
    public final ConstraintLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f2003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f2004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f2006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f2007h;

    public C0214q(ConstraintLayout constraintLayout, ImageView imageView, Eb.b bVar, TextView textView, ShapeTextView shapeTextView, TextView textView2, ViewStub viewStub) {
        this.c = constraintLayout;
        this.f2004e = imageView;
        this.f2005f = bVar;
        this.f2002b = textView;
        this.f2006g = shapeTextView;
        this.f2003d = textView2;
        this.f2007h = viewStub;
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f2001a) {
            case 0:
                return this.c;
            default:
                return this.f2004e;
        }
    }

    public C0214q(View view, StyledTextView styledTextView, CardView cardView, CheckBox checkBox, TextView textView, ConstraintLayout constraintLayout, StyledTextView styledTextView2, CardView cardView2, CheckBox checkBox2, TextView textView2, ConstraintLayout constraintLayout2) {
        this.f2004e = view;
        this.f2005f = checkBox;
        this.f2002b = textView;
        this.c = constraintLayout;
        this.f2006g = checkBox2;
        this.f2003d = textView2;
        this.f2007h = constraintLayout2;
    }
}
