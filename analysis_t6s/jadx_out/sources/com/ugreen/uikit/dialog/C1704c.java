package com.ugreen.uikit.dialog;

import android.os.Bundle;
import android.util.Log;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1704c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseDialogFragment f29728b;

    public /* synthetic */ C1704c(BaseDialogFragment baseDialogFragment, int i3) {
        this.f29727a = i3;
        this.f29728b = baseDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29727a) {
            case 0:
                AbstractC1726z it = (AbstractC1726z) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Log.d("BaseDialogFragment", "updateTestFlow: value:" + it + " result:" + ((C1712k) this.f29728b.k.getValue()).f29762b.a(it));
                return kotlin.m.f33901a;
            default:
                String it2 = (String) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                BaseDialogFragment baseDialogFragment = this.f29728b;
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
