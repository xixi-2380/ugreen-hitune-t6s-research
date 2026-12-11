package com.ugreen.rnmodule.rn;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RNHostConfigActivity f29632b;

    public /* synthetic */ d(RNHostConfigActivity rNHostConfigActivity, int i3) {
        this.f29631a = i3;
        this.f29632b = rNHostConfigActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable p3) {
        switch (this.f29631a) {
            case 0:
                String strValueOf = String.valueOf(p3);
                RNHostConfigActivity rNHostConfigActivity = this.f29632b;
                rNHostConfigActivity.f29620b = strValueOf;
                RNHostConfigActivity.f(rNHostConfigActivity);
                break;
            case 1:
                String strValueOf2 = String.valueOf(p3);
                RNHostConfigActivity rNHostConfigActivity2 = this.f29632b;
                rNHostConfigActivity2.c = strValueOf2;
                RNHostConfigActivity.f(rNHostConfigActivity2);
                break;
            default:
                kotlin.jvm.internal.h.g(p3, "p0");
                this.f29632b.f29621d = p3.toString();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
        int i12 = this.f29631a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i10, int i11) {
        int i12 = this.f29631a;
    }

    private final void a(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void b(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void c(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void d(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void e(int i3, int i10, int i11, CharSequence charSequence) {
    }

    private final void f(int i3, int i10, int i11, CharSequence charSequence) {
    }
}
