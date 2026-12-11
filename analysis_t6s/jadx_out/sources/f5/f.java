package f5;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f30323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30324b;
    public View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TabLayout f30325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f30326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30327f;

    public final void a() {
        TabLayout tabLayout = this.f30325d;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout.h(this);
    }
}
