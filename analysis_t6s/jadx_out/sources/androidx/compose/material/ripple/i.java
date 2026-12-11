package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import com.ugreen.iot.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9758b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f9759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9760e;

    public i(Context context) {
        super(context);
        this.f9757a = 5;
        ArrayList arrayList = new ArrayList();
        this.f9758b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        this.f9759d = new j();
        setClipChildren(false);
        k kVar = new k(context);
        addView(kVar);
        arrayList.add(kVar);
        arrayList2.add(kVar);
        this.f9760e = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
    }
}
