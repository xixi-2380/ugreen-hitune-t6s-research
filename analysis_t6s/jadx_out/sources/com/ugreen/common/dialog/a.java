package com.ugreen.common.dialog;

import android.os.Bundle;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseDialogFragment f27616b;

    public /* synthetic */ a(BaseDialogFragment baseDialogFragment, int i3) {
        this.f27615a = i3;
        this.f27616b = baseDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f27615a;
        BaseDialogFragment baseDialogFragment = this.f27616b;
        switch (i3) {
            case 0:
                j it = (j) obj;
                kotlin.jvm.internal.h.g(it, "it");
                boolean zA = ((c) baseDialogFragment.f27614h.getValue()).f27617b.a(it);
                boolean z10 = l.f27667a;
                Log.e("BaseDialogFragment", "updateTestFlow: " + zA);
                return m.f33901a;
            default:
                String it2 = (String) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                Bundle arguments = baseDialogFragment.getArguments();
                if (arguments == null) {
                    arguments = new Bundle(0);
                }
                arguments.putString("BaseDialogFragment_REQUEST", it2);
                baseDialogFragment.setArguments(arguments);
                return baseDialogFragment;
        }
    }
}
