package io.mimi.sdk.testflow.steps.setup.headphones;

import android.widget.ImageView;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.ButtonFooterSection;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements io.mimi.sdk.testflow.util.g, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f32399a;

    public c(d dVar) {
        this.f32399a = dVar;
    }

    @Override // io.mimi.sdk.testflow.util.g
    public final void a(boolean z10) {
        d dVar = this.f32399a;
        if (z10) {
            ButtonFooterSection buttonFooterSection = dVar.f32408s;
            if (buttonFooterSection == null) {
                h.n("footerSection");
                throw null;
            }
            buttonFooterSection.f(io.mimi.sdk.ux.flow.view.d.f32605e);
            x0 x0Var = dVar.f32405p;
            if (x0Var != null) {
                x0Var.a(null);
            }
            dVar.f32405p = D.A(dVar, null, null, new SetUpHeadphonesCheckStep$enableNextButtonWhenAudioStreamIsReady$1(dVar, null), 3);
        } else {
            x0 x0Var2 = dVar.f32405p;
            if (x0Var2 != null) {
                x0Var2.a(null);
            }
            dVar.f32405p = null;
            ButtonFooterSection buttonFooterSection2 = dVar.f32408s;
            if (buttonFooterSection2 == null) {
                h.n("footerSection");
                throw null;
            }
            buttonFooterSection2.f(io.mimi.sdk.ux.flow.view.b.f32603e);
        }
        SetUpHeadphonesCheckContentSection setUpHeadphonesCheckContentSection = dVar.f32407r;
        if (setUpHeadphonesCheckContentSection == null) {
            h.n("contentSection");
            throw null;
        }
        Eb.b bVar = setUpHeadphonesCheckContentSection.c;
        if (bVar == null) {
            h.n("binding");
            throw null;
        }
        ((ImageView) bVar.f1359d).setImageResource(z10 ? R.drawable.mimi_ic_headset_connected : R.drawable.mimi_ic_headset_disconnect);
        ((TextView) bVar.c).setVisibility(z10 ? 0 : 4);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof io.mimi.sdk.testflow.util.g) && (obj instanceof kotlin.jvm.internal.e)) {
            return getFunctionDelegate().equals(((kotlin.jvm.internal.e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f32399a, d.class, "onHeadsetConnectivityChanged", "onHeadsetConnectivityChanged(Z)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
