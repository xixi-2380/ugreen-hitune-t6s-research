package io.mimi.sdk.profile.results.issues;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.results.model.TestResultIssueUiData;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31939a;

    public b(List issues) {
        h.g(issues, "issues");
        this.f31939a = issues;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        return this.f31939a.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        a holder = (a) m2;
        h.g(holder, "holder");
        List list = this.f31939a;
        TestResultIssueUiData testResultIssueUiData = (TestResultIssueUiData) list.get(i3);
        View view = holder.itemView;
        h.f(view, "holder.itemView");
        int i10 = testResultIssueUiData.getIsError() ? R.attr.mimiErrorColor : R.attr.mimiWarningColor;
        Eb.a aVar = holder.f31938a;
        CardView cardView = (CardView) aVar.c;
        Context context = view.getContext();
        h.f(context, "vhView.context");
        cardView.setCardBackgroundColor(io.mimi.sdk.ux.util.f.a(i10, context));
        ((ImageView) aVar.f1356e).setImageResource(testResultIssueUiData.getIcon());
        ((TextView) aVar.f1355d).setText(testResultIssueUiData.getDescription());
        if (list.size() > 1) {
            io.mimi.sdk.ux.widget.adapter.b.a(view, i3, list.size());
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -1;
        view.setLayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        h.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.mimi_view_test_issue_card, parent, false);
        CardView cardView = (CardView) viewInflate;
        int i10 = R.id.descriptionTv;
        TextView textView = (TextView) p095h3.d.t(R.id.descriptionTv, viewInflate);
        if (textView != null) {
            i10 = R.id.iconIv;
            ImageView imageView = (ImageView) p095h3.d.t(R.id.iconIv, viewInflate);
            if (imageView != null) {
                return new a(new Eb.a(cardView, cardView, textView, imageView, 14));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
