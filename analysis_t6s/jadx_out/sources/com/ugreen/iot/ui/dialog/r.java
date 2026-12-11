package com.ugreen.iot.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1547k;
import com.ugreen.iot.adapter.C1552p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/dialog/r;", "Landroidx/fragment/app/w;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends DialogInterfaceOnCancelListenerC0938w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f28643b = EmptyList.INSTANCE;
    public com.ugreen.iot.ui.fragment.home.i c;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Collection stringArrayList = arguments != null ? arguments.getStringArrayList("action_ids") : null;
        if (stringArrayList == null) {
            stringArrayList = EmptyList.INSTANCE;
        }
        Bundle arguments2 = getArguments();
        List integerArrayList = arguments2 != null ? arguments2.getIntegerArrayList("action_icons") : null;
        if (integerArrayList == null) {
            integerArrayList = EmptyList.INSTANCE;
        }
        Bundle arguments3 = getArguments();
        List stringArrayList2 = arguments3 != null ? arguments3.getStringArrayList("action_texts") : null;
        if (stringArrayList2 == null) {
            stringArrayList2 = EmptyList.INSTANCE;
        }
        if (!this.f28643b.isEmpty() || stringArrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(stringArrayList));
        int i3 = 0;
        for (Object obj : stringArrayList) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            String str = (String) obj;
            kotlin.jvm.internal.h.d(str);
            Integer num = (Integer) kotlin.collections.s.F0(i3, integerArrayList);
            int iIntValue = num != null ? num.intValue() : 0;
            String str2 = (String) kotlin.collections.s.F0(i3, stringArrayList2);
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(new C1547k(iIntValue, new E9.a(19), str, str2));
            i3 = i10;
        }
        this.f28643b = arrayList;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        kotlin.jvm.internal.h.f(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_device_action_more, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rvMoreActions);
        requireContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        recyclerView.setAdapter(new C1552p(contextRequireContext, this.f28643b, new K5.d(this, 18)));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawableResource(android.R.color.transparent);
        window.setLayout(-2, -2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388693;
        attributes.y = ((int) (83 * requireContext().getResources().getDisplayMetrics().density)) + 8;
        attributes.x = 16;
        window.setAttributes(attributes);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
    }
}
