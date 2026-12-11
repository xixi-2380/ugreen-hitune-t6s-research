package io.mimi.sdk.profile.cards;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class LogoutCardFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final LogoutCardFragment$binding$2 INSTANCE = new LogoutCardFragment$binding$2();

    public LogoutCardFragment$binding$2() {
        super(1, p186ob.h.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentLogoutCardBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p186ob.h invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id.logOutBtn;
        TextView textView = (TextView) p095h3.d.t(R.id.logOutBtn, p3);
        if (textView != null) {
            i3 = R.id.logOutIcon;
            ImageView imageView = (ImageView) p095h3.d.t(R.id.logOutIcon, p3);
            if (imageView != null) {
                return new p186ob.h((ConstraintLayout) p3, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
