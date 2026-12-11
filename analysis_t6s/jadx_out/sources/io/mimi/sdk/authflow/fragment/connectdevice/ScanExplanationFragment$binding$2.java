package io.mimi.sdk.authflow.fragment.connectdevice;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class ScanExplanationFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final ScanExplanationFragment$binding$2 INSTANCE = new ScanExplanationFragment$binding$2();

    public ScanExplanationFragment$binding$2() {
        super(1, Ka.c.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/authflow/databinding/MimiFragmentConnectdeviceExplanationBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Ka.c invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id.connectionIv;
        if (((ImageView) p095h3.d.t(R.id.connectionIv, p3)) != null) {
            i3 = R.id.continueBtn;
            Button button = (Button) p095h3.d.t(R.id.continueBtn, p3);
            if (button != null) {
                return new Ka.c((RelativeLayout) p3, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
