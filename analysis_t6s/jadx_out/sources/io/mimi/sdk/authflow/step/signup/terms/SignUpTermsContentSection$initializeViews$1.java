package io.mimi.sdk.authflow.step.signup.terms;

import androidx.cardview.widget.CardView;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpTermsContentSection$initializeViews$1 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpTermsContentSection$initializeViews$1(Object obj) {
        super(0, obj, SignUpTermsContentSection.class, "onErrorClicked", "onErrorClicked()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m556invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m556invoke() {
        SignUpTermsContentSection signUpTermsContentSection = (SignUpTermsContentSection) this.receiver;
        Eb.b bVar = signUpTermsContentSection.f31303i;
        if (bVar == null) {
            h.n("errorBinding");
            throw null;
        }
        CardView cardView = (CardView) bVar.f1359d;
        if (cardView.getAlpha() == 1.0f) {
            io.mimi.sdk.authflow.util.b.a(cardView, CropImageView.DEFAULT_ASPECT_RATIO);
        }
        p051dc.a aVar = signUpTermsContentSection.f31298d;
        if (aVar != null) {
            aVar.invoke();
        } else {
            h.n("errorBannerClicked");
            throw null;
        }
    }
}
