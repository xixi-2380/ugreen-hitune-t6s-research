package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0997o0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.ui.dev.ScanDeviceActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends AbstractC0997o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21181a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21182b;

    public j(MaterialCalendar materialCalendar) {
        this.f21182b = materialCalendar;
        w.c(null);
        w.c(null);
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public void getItemOffsets(Rect outRect, View view, RecyclerView recyclerView, I0 state) {
        switch (this.f21181a) {
            case 1:
                kotlin.jvm.internal.h.g(outRect, "outRect");
                kotlin.jvm.internal.h.g(state, "state");
                ScanDeviceActivity scanDeviceActivity = (ScanDeviceActivity) this.f21182b;
                if (scanDeviceActivity.f28513t.f27552a.size() != 1) {
                    int iK = scanDeviceActivity.k(6);
                    if (recyclerView.getChildAdapterPosition(view) != 0) {
                        outRect.left = iK;
                    } else {
                        outRect.right = iK;
                    }
                    break;
                }
                break;
            default:
                super.getItemOffsets(outRect, view, recyclerView, state);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public void onDraw(Canvas canvas, RecyclerView recyclerView, I0 i3) {
        switch (this.f21181a) {
            case 0:
                if ((recyclerView.getAdapter() instanceof y) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                    ((MaterialCalendar) this.f21182b).getClass();
                    throw null;
                }
                return;
            default:
                super.onDraw(canvas, recyclerView, i3);
                return;
        }
    }

    public j(ScanDeviceActivity scanDeviceActivity) {
        this.f21182b = scanDeviceActivity;
    }
}
