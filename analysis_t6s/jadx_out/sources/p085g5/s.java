package p085g5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;
import p093h0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f30571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f30572b;
    public final /* synthetic */ t c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Context context, int i3, String[] strArr) {
        super(context, i3, strArr);
        this.c = tVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        t tVar = this.c;
        ColorStateList colorStateList2 = tVar.f30578l;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f30572b = colorStateList;
        if (tVar.k != 0 && tVar.f30578l != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{b.g(tVar.f30578l.getColorForState(iArr3, 0), tVar.k), b.g(tVar.f30578l.getColorForState(iArr2, 0), tVar.k), tVar.k});
        }
        this.f30571a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i3, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            t tVar = this.c;
            Drawable rippleDrawable = null;
            if (tVar.getText().toString().contentEquals(textView.getText()) && tVar.k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(tVar.k);
                if (this.f30572b != null) {
                    colorDrawable.setTintList(this.f30571a);
                    rippleDrawable = new RippleDrawable(this.f30572b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
