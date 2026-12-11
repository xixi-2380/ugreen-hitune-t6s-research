package com.facebook.react.views.switchview;

import android.widget.CompoundButton;
import com.ugreen.rnmodule.rn.RNHostConfigActivity;
import com.ugreen.rnmodule.rn.k;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20391a;

    public /* synthetic */ a(int i3) {
        this.f20391a = i3;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f20391a) {
            case 0:
                ReactSwitchManager.ON_CHECKED_CHANGE_LISTENER$lambda$2(compoundButton, z10);
                break;
            default:
                int i3 = RNHostConfigActivity.f29619g;
                h.g(compoundButton, "<unused var>");
                if (z10 != p289y3.a.f39308e) {
                    p289y3.a.f39308e = z10;
                    k.a("setJsServerEnable");
                    break;
                }
                break;
        }
    }
}
