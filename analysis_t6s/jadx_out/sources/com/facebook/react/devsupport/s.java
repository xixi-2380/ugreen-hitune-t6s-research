package com.facebook.react.devsupport;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RedBoxContentView f20296b;

    public /* synthetic */ s(RedBoxContentView redBoxContentView, int i3) {
        this.f20295a = i3;
        this.f20296b = redBoxContentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f20295a) {
            case 0:
                RedBoxContentView.reportButtonOnClickListener$lambda$0(this.f20296b, view);
                break;
            case 1:
                RedBoxContentView.init$lambda$2(this.f20296b, view);
                break;
            default:
                RedBoxContentView.init$lambda$3(this.f20296b, view);
                break;
        }
    }
}
