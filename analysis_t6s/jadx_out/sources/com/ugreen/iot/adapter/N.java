package com.ugreen.iot.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.M0;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends com.ugreen.iot.base.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f28260g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(com.ugreen.iot.base.f fVar, int i3) {
        super(fVar);
        this.f28260g = i3;
    }

    @Override // com.ugreen.iot.base.h
    public final void a(M0 m2, Object obj) {
        switch (this.f28260g) {
            case 0:
                M holder = (M) m2;
                DeviceBean e10 = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(holder, "holder");
                ImageView imageView = holder.c;
                kotlin.jvm.internal.h.g(e10, "e");
                holder.f28258a.setText(e10.getName());
                if (p174n9.a.d()) {
                    holder.f28259b.setText(e10.getMac());
                }
                String shortImageSrc = e10.getShortImageSrc();
                kotlin.jvm.internal.h.d(shortImageSrc);
                if (!kotlin.text.q.N0(shortImageSrc)) {
                    String shortImageSrc2 = e10.getShortImageSrc();
                    coil.g gVarA = coil.a.a(imageView.getContext());
                    coil.request.h hVar = new coil.request.h(imageView.getContext());
                    hVar.c = shortImageSrc2;
                    hVar.b(imageView);
                    ((coil.i) gVarA).b(hVar.a());
                } else {
                    String imageLocal = e10.getImageLocal();
                    coil.g gVarA2 = coil.a.a(imageView.getContext());
                    coil.request.h hVar2 = new coil.request.h(imageView.getContext());
                    hVar2.c = imageLocal;
                    hVar2.b(imageView);
                    ((coil.i) gVarA2).b(hVar2.a());
                }
                break;
            default:
                O holder2 = (O) m2;
                DeviceBean e11 = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(holder2, "holder");
                ImageView imageView2 = holder2.c;
                kotlin.jvm.internal.h.g(e11, "e");
                holder2.f28261a.setText(e11.getName());
                TextView textView = holder2.f28262b;
                textView.setVisibility(p174n9.a.d() ? 0 : 8);
                textView.setText(p174n9.a.d() ? e11.getMac() : "");
                String shortImageSrc3 = e11.getShortImageSrc();
                String str = shortImageSrc3 != null ? shortImageSrc3 : "";
                if (!kotlin.text.q.N0(str)) {
                    coil.g gVarA3 = coil.a.a(imageView2.getContext());
                    coil.request.h hVar3 = new coil.request.h(imageView2.getContext());
                    hVar3.c = str;
                    hVar3.b(imageView2);
                    ((coil.i) gVarA3).b(hVar3.a());
                } else {
                    String imageLocal2 = e11.getImageLocal();
                    coil.g gVarA4 = coil.a.a(imageView2.getContext());
                    coil.request.h hVar4 = new coil.request.h(imageView2.getContext());
                    hVar4.c = imageLocal2;
                    hVar4.b(imageView2);
                    ((coil.i) gVarA4).b(hVar4.a());
                }
                break;
        }
    }

    @Override // com.ugreen.iot.base.h
    public final int b() {
        switch (this.f28260g) {
            case 0:
                return R.layout.item_scandev_dev;
            default:
                return R.layout.item_scan_device_old;
        }
    }

    @Override // com.ugreen.iot.base.h
    public final M0 c(View view) {
        switch (this.f28260g) {
            case 0:
                M m2 = new M(view);
                View viewFindViewById = view.findViewById(R.id.tv_name);
                kotlin.jvm.internal.h.f(viewFindViewById, "findViewById(...)");
                m2.f28258a = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R.id.tv_add);
                kotlin.jvm.internal.h.f(viewFindViewById2, "findViewById(...)");
                m2.f28259b = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(R.id.iv_dev);
                kotlin.jvm.internal.h.f(viewFindViewById3, "findViewById(...)");
                m2.c = (ImageView) viewFindViewById3;
                return m2;
            default:
                return new O(view);
        }
    }
}
