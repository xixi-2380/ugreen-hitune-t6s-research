package F9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f1776b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1777d;

    public A(LinearLayout linearLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.f1775a = linearLayout;
        this.f1776b = recyclerView;
        this.c = textView;
        this.f1777d = textView2;
    }

    public static A a(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_checkbox_view, (ViewGroup) frameLayout, false);
        int i3 = R.id.rv_check_list;
        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rv_check_list, viewInflate);
        if (recyclerView != null) {
            i3 = R.id.tv_cancel;
            TextView textView = (TextView) p095h3.d.t(R.id.tv_cancel, viewInflate);
            if (textView != null) {
                i3 = R.id.tv_confirm;
                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_confirm, viewInflate);
                if (textView2 != null) {
                    return new A((LinearLayout) viewInflate, recyclerView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1775a;
    }
}
