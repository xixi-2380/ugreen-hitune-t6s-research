package com.ugreen.iot.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.google.android.exoplayer2.P;
import com.ugreen.iot.data.ManualScanStatus;
import com.ugreen.iot.ui.dev.ManualScanDeviceActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f28358b = new ArrayList();
    public g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public P f28359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f28361f;

    public h(f fVar) {
        this.f28357a = fVar;
    }

    public abstract void a(M0 m2, Object obj);

    public abstract int b();

    public abstract M0 c(View view);

    public final void d(List list) {
        ArrayList arrayList = this.f28358b;
        arrayList.clear();
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        notifyDataSetChanged();
        P p3 = this.f28359d;
        if (p3 == null || arrayList.size() <= 0) {
            return;
        }
        ManualScanDeviceActivity manualScanDeviceActivity = (ManualScanDeviceActivity) p3.f20693b;
        ManualScanStatus manualScanStatus = ManualScanStatus.SCAN_FOUND_DEVICE;
        int i3 = ManualScanDeviceActivity.f28486q;
        manualScanDeviceActivity.z(manualScanStatus);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        return this.f28358b.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 holder, int i3) {
        kotlin.jvm.internal.h.g(holder, "holder");
        ArrayList arrayList = this.f28358b;
        if (arrayList.size() > 0) {
            Object obj = arrayList.get(i3);
            if (this.c != null) {
                holder.itemView.setOnClickListener(new Y5.j(this, holder, obj, i3));
            }
            a(holder, obj);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        kotlin.jvm.internal.h.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f28357a).inflate(b(), parent, false);
        kotlin.jvm.internal.h.d(viewInflate);
        return c(viewInflate);
    }
}
