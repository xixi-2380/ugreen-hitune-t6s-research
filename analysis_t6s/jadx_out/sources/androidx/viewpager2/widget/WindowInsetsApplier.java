package androidx.viewpager2.widget;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.view.View;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.B;
import androidx.core.view.L0;
import androidx.core.view.W;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsApplier implements B {
    private WindowInsetsApplier() {
    }

    private L0 consumeAllInsets(L0 l3) {
        L0 l10 = L0.f12714b;
        return l10.f() != null ? l10 : l3.f12715a.c().f12715a.b();
    }

    public static boolean install(ViewPager2 viewPager2) {
        ApplicationInfo applicationInfo = viewPager2.getContext().getApplicationInfo();
        if (Build.VERSION.SDK_INT >= 30 && applicationInfo.targetSdkVersion >= 30) {
            return false;
        }
        WindowInsetsApplier windowInsetsApplier = new WindowInsetsApplier();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(viewPager2, windowInsetsApplier);
        return true;
    }

    @Override // androidx.core.view.B
    public L0 onApplyWindowInsets(View view, L0 l3) {
        ViewPager2 viewPager2 = (ViewPager2) view;
        L0 l0J = AbstractC0872f0.j(viewPager2, l3);
        if (l0J.f12715a.o()) {
            return l0J;
        }
        RecyclerView recyclerView = viewPager2.mRecyclerView;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            AbstractC0872f0.b(recyclerView.getChildAt(i3), new L0(l0J));
        }
        return consumeAllInsets(l0J);
    }
}
