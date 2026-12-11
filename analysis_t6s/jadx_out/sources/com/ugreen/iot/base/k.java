package com.ugreen.iot.base;

import F9.f0;
import F9.g0;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.ConnectHelpActivity;
import com.ugreen.uikit.widget.UPageTitleLayout;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f28365l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f28366m;

    public k(int i3) {
        this.f28365l = i3;
        switch (i3) {
            case 1:
                this.f28366m = kotlin.d.b(new j(this, 2));
                break;
            default:
                this.f28366m = kotlin.d.b(new j(this, 0));
                break;
        }
    }

    @Override // com.ugreen.iot.base.o
    public final UPageTitleLayout A() {
        switch (this.f28365l) {
            case 0:
                break;
        }
        return (UPageTitleLayout) this.f28366m.getValue();
    }

    public void F(String str, p051dc.a aVar) {
        ((g0) y()).f1921d.setVisibility(0);
        ((g0) y()).f1921d.setText(str);
        ((g0) y()).f1921d.setOnClickListener(new m(aVar, 1));
    }

    public boolean G() {
        return this instanceof ConnectHelpActivity;
    }

    @Override // com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        switch (this.f28365l) {
            case 0:
                super.onCreate(bundle);
                ((f0) y()).f1910b.addView(B().getRoot());
                if (G()) {
                    A().setTitleCollapsible(true);
                }
                break;
            default:
                super.onCreate(bundle);
                ((g0) y()).f1920b.addView(B().getRoot());
                break;
        }
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a w() {
        switch (this.f28365l) {
            case 0:
                View viewInflate = getLayoutInflater().inflate(R.layout.layout_common_action_container, (ViewGroup) null, false);
                FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.container, viewInflate);
                if (frameLayout == null) {
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.container)));
                }
                UPageTitleLayout uPageTitleLayout = (UPageTitleLayout) viewInflate;
                return new f0(uPageTitleLayout, frameLayout, uPageTitleLayout);
            default:
                return g0.a(getLayoutInflater());
        }
    }
}
