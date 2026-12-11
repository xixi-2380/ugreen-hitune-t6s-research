package io.mimi.sdk.authflow.fragment.connectdevice;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class ScanCodeFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final ScanCodeFragment$binding$2 INSTANCE = new ScanCodeFragment$binding$2();

    public ScanCodeFragment$binding$2() {
        super(1, Ka.d.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/authflow/databinding/MimiFragmentConnectdeviceScanCodeBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Ka.d invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id._textView1;
        TextView textView = (TextView) p095h3.d.t(R.id._textView1, p3);
        if (textView != null) {
            i3 = R.id._textView1_text;
            TextView textView2 = (TextView) p095h3.d.t(R.id._textView1_text, p3);
            if (textView2 != null) {
                i3 = R.id._textView2;
                TextView textView3 = (TextView) p095h3.d.t(R.id._textView2, p3);
                if (textView3 != null) {
                    i3 = R.id._textView2_text;
                    TextView textView4 = (TextView) p095h3.d.t(R.id._textView2_text, p3);
                    if (textView4 != null) {
                        i3 = R.id._textView3;
                        TextView textView5 = (TextView) p095h3.d.t(R.id._textView3, p3);
                        if (textView5 != null) {
                            i3 = R.id._textView3_text;
                            TextView textView6 = (TextView) p095h3.d.t(R.id._textView3_text, p3);
                            if (textView6 != null) {
                                i3 = R.id._view1_line;
                                View viewT = p095h3.d.t(R.id._view1_line, p3);
                                if (viewT != null) {
                                    i3 = R.id._view2_line;
                                    View viewT2 = p095h3.d.t(R.id._view2_line, p3);
                                    if (viewT2 != null) {
                                        i3 = R.id.activityIndicator;
                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.activityIndicator, p3);
                                        if (lottieAnimationView != null) {
                                            i3 = R.id.decoratedBarcodeView;
                                            DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) p095h3.d.t(R.id.decoratedBarcodeView, p3);
                                            if (decoratedBarcodeView != null) {
                                                i3 = R.id.scanSteps;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.scanSteps, p3);
                                                if (constraintLayout != null) {
                                                    i3 = R.id.titleTv;
                                                    TextView textView7 = (TextView) p095h3.d.t(R.id.titleTv, p3);
                                                    if (textView7 != null) {
                                                        return new Ka.d((RelativeLayout) p3, textView, textView2, textView3, textView4, textView5, textView6, viewT, viewT2, lottieAnimationView, decoratedBarcodeView, constraintLayout, textView7);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
