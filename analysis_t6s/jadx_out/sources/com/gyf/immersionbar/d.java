package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import com.ugreen.iot.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f22274d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f22275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application f22276b;
    public Boolean c;

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        ArrayList arrayList;
        int i3;
        int i10;
        super.onChange(z10);
        Application application = this.f22276b;
        if (application == null || application.getContentResolver() == null || (arrayList = this.f22275a) == null || arrayList.isEmpty()) {
            return;
        }
        int i11 = Settings.System.getInt(this.f22276b.getContentResolver(), "navigationbar_is_min", 0);
        NavigationBarType navigationBarType = NavigationBarType.CLASSIC;
        for (h hVar : this.f22275a) {
            boolean z11 = i11 == 0;
            g gVar = (g) hVar;
            View viewFindViewById = gVar.c.findViewById(R.id.immersion_navigation_bar_view);
            if (viewFindViewById != null) {
                gVar.f22286i = new a(gVar.f22279a);
                gVar.f22281d.getPaddingBottom();
                gVar.f22281d.getPaddingRight();
                if (z11) {
                    viewFindViewById.setVisibility(0);
                    if (!g.a(gVar.c.findViewById(android.R.id.content))) {
                        if (gVar.j == 0) {
                            gVar.j = gVar.f22286i.c;
                        }
                        if (gVar.k == 0) {
                            gVar.k = gVar.f22286i.f22258d;
                        }
                        gVar.f22285h.getClass();
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        if (gVar.f22286i.c()) {
                            layoutParams.gravity = 80;
                            layoutParams.height = gVar.j;
                            gVar.f22285h.getClass();
                            i10 = gVar.j;
                            i3 = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            layoutParams.width = gVar.k;
                            gVar.f22285h.getClass();
                            i3 = gVar.k;
                            i10 = 0;
                        }
                        viewFindViewById.setLayoutParams(layoutParams);
                    }
                    gVar.i(gVar.f22281d.getPaddingTop(), i3, i10);
                } else {
                    viewFindViewById.setVisibility(8);
                }
                i10 = 0;
                i3 = 0;
                gVar.i(gVar.f22281d.getPaddingTop(), i3, i10);
            }
        }
    }
}
