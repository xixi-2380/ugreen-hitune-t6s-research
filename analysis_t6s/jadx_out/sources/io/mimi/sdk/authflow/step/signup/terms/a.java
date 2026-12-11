package io.mimi.sdk.authflow.step.signup.terms;

import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31305b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f31304a = i3;
        this.f31305b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f31304a) {
            case 0:
                SignUpTermsContentSection this$0 = (SignUpTermsContentSection) this.f31305b;
                h.g(this$0, "this$0");
                this$0.f();
                break;
            case 1:
                SignUpTermsContentSection this$1 = (SignUpTermsContentSection) this.f31305b;
                h.g(this$1, "this$0");
                this$1.f();
                break;
            default:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) this.f31305b).f21140i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
                }
                break;
        }
    }
}
