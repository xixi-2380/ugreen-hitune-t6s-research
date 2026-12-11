package com.ugreen.iot.adapter;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.M0;
import com.ugreen.data.DeviceBean;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends com.ugreen.common.base.b {
    public final androidx.fragment.app.M c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.iot.ui.fragment.home.i f28236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.iot.ui.fragment.home.i f28237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public DeviceBean f28239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f28240h = new LinkedHashMap();

    public G(androidx.fragment.app.M m2, com.ugreen.iot.ui.fragment.home.i iVar, com.ugreen.iot.ui.fragment.home.i iVar2, com.ugreen.iot.ui.fragment.home.i iVar3) {
        this.c = m2;
        this.f28236d = iVar2;
        this.f28237e = iVar3;
        this.f27553b.add(new C1538b(NewHomeDeviceAdapter$earphonesItemBinder$1.INSTANCE, new C1541e(this, 3), 4));
    }

    public final void b(boolean z10) {
        if (this.f28238f == z10) {
            return;
        }
        this.f28238f = z10;
        if (!z10) {
            this.f28239g = null;
            LinkedHashMap linkedHashMap = this.f28240h;
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ((ObjectAnimator) it.next()).cancel();
            }
            linkedHashMap.clear();
        }
        notifyDataSetChanged();
    }

    public final void c(DeviceBean deviceBean) {
        DeviceBean deviceBean2 = this.f28239g;
        this.f28239g = deviceBean;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f27552a;
        if (copyOnWriteArrayList != null) {
            int i3 = 0;
            for (Object obj : copyOnWriteArrayList) {
                int i10 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.t.g0();
                    throw null;
                }
                if ((obj instanceof DeviceBean) && (obj.equals(deviceBean2) || obj.equals(deviceBean))) {
                    notifyItemChanged(i3);
                }
                i3 = i10;
            }
        }
    }

    public final void d(View view) {
        LinkedHashMap linkedHashMap = this.f28240h;
        ObjectAnimator objectAnimator = (ObjectAnimator) linkedHashMap.get(view);
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        linkedHashMap.remove(view);
        view.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onViewRecycled(M0 m2) {
        com.ugreen.common.base.a holder = (com.ugreen.common.base.a) m2;
        kotlin.jvm.internal.h.g(holder, "holder");
        super.onViewRecycled(holder);
        View view = holder.itemView;
        if (view != null) {
            d(view);
        }
    }
}
