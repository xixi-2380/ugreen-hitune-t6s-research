package com.ugreen.iot.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.data.ProductsBean;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.ManuallyAddDevActivity;
import com.ugreen.iot.ui.user.C1602w;
import com.ugreen.uikit.widget.UListItemView;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f28231b;
    public Object c;

    public D(ManuallyAddDevActivity manuallyAddDevActivity, List itemList) {
        this.f28230a = 0;
        kotlin.jvm.internal.h.g(itemList, "itemList");
        this.f28231b = itemList;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        switch (this.f28230a) {
            case 0:
                return this.f28231b.size() + 1;
            default:
                return this.f28231b.size();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public int getItemViewType(int i3) {
        switch (this.f28230a) {
            case 0:
                return i3 == this.f28231b.size() ? 1 : 0;
            default:
                return super.getItemViewType(i3);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 holder, final int i3) {
        switch (this.f28230a) {
            case 0:
                List list = this.f28231b;
                kotlin.jvm.internal.h.g(holder, "holder");
                if (holder instanceof B) {
                    B b10 = (B) holder;
                    b10.f28226a.setText(((ProductsBean) list.get(i3)).getProductName());
                    ImageView imageView = b10.f28227b;
                    String image = ((ProductsBean) list.get(i3)).getImage();
                    coil.g gVarA = coil.a.a(imageView.getContext());
                    coil.request.h hVar = new coil.request.h(imageView.getContext());
                    hVar.c = image;
                    hVar.b(imageView);
                    ((coil.i) gVarA).b(hVar.a());
                    b10.c.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.adapter.z
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            D d10 = this.f28335a;
                            p056e1.h hVar2 = (p056e1.h) d10.c;
                            if (hVar2 != null) {
                                ProductsBean productsBean = (ProductsBean) d10.f28231b.get(i3);
                                kotlin.jvm.internal.h.g(productsBean, "productsBean");
                                Intent intent = new Intent();
                                intent.putExtra("localDeviceName", productsBean.getProductName());
                                ManuallyAddDevActivity manuallyAddDevActivity = (ManuallyAddDevActivity) hVar2.f30184b;
                                manuallyAddDevActivity.setResult(-1, intent);
                                manuallyAddDevActivity.finish();
                            }
                        }
                    });
                }
                break;
            default:
                final C1602w holder2 = (C1602w) holder;
                kotlin.jvm.internal.h.g(holder2, "holder");
                final String suggestion = (String) this.f28231b.get(i3);
                boolean z10 = i3 < kotlin.collections.t.a0(this.f28231b);
                kotlin.jvm.internal.h.g(suggestion, "suggestion");
                UListItemView uListItemView = holder2.f29048a;
                uListItemView.setTitle(suggestion);
                uListItemView.setDividerShow(z10);
                uListItemView.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.ui.user.v
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        holder2.f29049b.invoke(suggestion);
                    }
                });
                break;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        switch (this.f28230a) {
            case 0:
                kotlin.jvm.internal.h.g(parent, "parent");
                if (i3 != 0) {
                    View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_text_tip, parent, false);
                    kotlin.jvm.internal.h.f(viewInflate, "inflate(...)");
                    return new A(viewInflate);
                }
                View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_manually_dev, parent, false);
                kotlin.jvm.internal.h.f(viewInflate2, "inflate(...)");
                B b10 = new B(viewInflate2);
                View viewFindViewById = viewInflate2.findViewById(R.id.tv_dev_name);
                kotlin.jvm.internal.h.f(viewFindViewById, "findViewById(...)");
                b10.f28226a = (TextView) viewFindViewById;
                View viewFindViewById2 = viewInflate2.findViewById(R.id.iv_device);
                kotlin.jvm.internal.h.f(viewFindViewById2, "findViewById(...)");
                b10.f28227b = (ImageView) viewFindViewById2;
                View viewFindViewById3 = viewInflate2.findViewById(R.id.ll_item_device);
                kotlin.jvm.internal.h.f(viewFindViewById3, "findViewById(...)");
                b10.c = (LinearLayout) viewFindViewById3;
                return b10;
            default:
                kotlin.jvm.internal.h.g(parent, "parent");
                View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_email_suffix_suggestion, parent, false);
                kotlin.jvm.internal.h.e(viewInflate3, "null cannot be cast to non-null type com.ugreen.uikit.widget.UListItemView");
                return new C1602w((UListItemView) viewInflate3, (Function1) this.c);
        }
    }

    public D(Function1 function1) {
        this.f28230a = 1;
        this.c = function1;
        this.f28231b = EmptyList.INSTANCE;
    }
}
