package io.mimi.sdk.testflow.steps.setup.headphones;

import Eb.k;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p011lifecycle.N;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.ViewOnClickListenerC1559x;
import io.mimi.sdk.core.model.headphones.Headphone;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f32396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f32397b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f32398d = EmptyList.INSTANCE;

    public b(N n6, p051dc.a aVar, Function1 function1) {
        this.f32396a = n6;
        this.f32397b = aVar;
        this.c = function1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        List list = this.f32398d;
        if (list != null) {
            return list.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        Headphone headphone;
        Headphone headphone2;
        a holder = (a) m2;
        h.g(holder, "holder");
        Headphone headphone3 = (Headphone) this.f32396a.d();
        String id2 = headphone3 != null ? headphone3.getId() : null;
        List list = this.f32398d;
        boolean zB = h.b(id2, (list == null || (headphone2 = (Headphone) list.get(i3)) == null) ? null : headphone2.getId());
        k kVar = holder.f32392a;
        ((ConstraintLayout) kVar.f1400e).setSelected(zB);
        ((RadioButton) kVar.f1402g).setChecked(zB);
        List list2 = this.f32398d;
        if (list2 == null || (headphone = (Headphone) list2.get(i3)) == null) {
            holder.a(null);
        } else {
            holder.a(headphone);
        }
        ((ConstraintLayout) kVar.f1400e).setOnClickListener(new ViewOnClickListenerC1559x(kVar, this, i3, 2));
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        h.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.mimi_select_headphone_item_view, parent, false);
        int i10 = R.id.headphoneImg;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.headphoneImg, viewInflate);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            i10 = R.id.headphoneManufacturerName;
            TextView textView = (TextView) p095h3.d.t(R.id.headphoneManufacturerName, viewInflate);
            if (textView != null) {
                i10 = R.id.headphoneModelName;
                TextView textView2 = (TextView) p095h3.d.t(R.id.headphoneModelName, viewInflate);
                if (textView2 != null) {
                    i10 = R.id.headphoneRB;
                    RadioButton radioButton = (RadioButton) p095h3.d.t(R.id.headphoneRB, viewInflate);
                    if (radioButton != null) {
                        return new a(new k(constraintLayout, imageView, constraintLayout, textView, textView2, radioButton));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
