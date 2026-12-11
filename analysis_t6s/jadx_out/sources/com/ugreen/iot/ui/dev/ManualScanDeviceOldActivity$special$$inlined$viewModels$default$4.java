package com.ugreen.iot.ui.dev;

import androidx.p011lifecycle.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/k0;", "invoke", "()Landroidx/lifecycle/k0;", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$2", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class ManualScanDeviceOldActivity$special$$inlined$viewModels$default$4 extends Lambda implements p051dc.a {
    final /* synthetic */ androidx.activity.o $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualScanDeviceOldActivity$special$$inlined$viewModels$default$4(androidx.activity.o oVar) {
        super(0);
        this.$this_viewModels = oVar;
    }

    @Override // p051dc.a
    public final k0 invoke() {
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }
}
