package io.mimi.sdk.profile.cards;

import android.view.View;
import android.widget.TextView;
import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class ResultIssuesCardFragment$binding$2 extends FunctionReferenceImpl implements Function1 {
    public static final ResultIssuesCardFragment$binding$2 INSTANCE = new ResultIssuesCardFragment$binding$2();

    public ResultIssuesCardFragment$binding$2() {
        super(1, p186ob.k.class, "bind", "bind(Landroid/view/View;)Lio/mimi/sdk/profile/databinding/MimiFragmentProfileTestIssuesCardBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final p186ob.k invoke(View p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        int i3 = R.id.clearTv;
        TextView textView = (TextView) p095h3.d.t(R.id.clearTv, p3);
        if (textView != null) {
            i3 = R.id.profileWarnCard;
            View viewT = p095h3.d.t(R.id.profileWarnCard, p3);
            if (viewT != null) {
                p186ob.l lVarA = p186ob.l.a(viewT);
                TextView textView2 = (TextView) p095h3.d.t(R.id.testAgainTv, p3);
                if (textView2 != null) {
                    return new p186ob.k((SwipeRevealLayout) p3, textView, lVarA, textView2);
                }
                i3 = R.id.testAgainTv;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(i3)));
    }
}
