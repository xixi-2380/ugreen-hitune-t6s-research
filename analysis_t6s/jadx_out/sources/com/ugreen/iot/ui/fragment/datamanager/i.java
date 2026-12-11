package com.ugreen.iot.ui.fragment.datamanager;

import com.ugreen.uikit.dialog.O;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataManagerFragment f28706b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ i(DataManagerFragment dataManagerFragment, ArrayList arrayList, int i3) {
        this.f28705a = i3;
        this.f28706b = dataManagerFragment;
        this.c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f28705a) {
            case 0:
                return DataManagerFragment$showDeviceFilterActionSheet$1.invokeSuspend$lambda$7(this.f28706b, this.c, (O) obj);
            default:
                return DataManagerFragment$showFileTypeFilterActionSheet$1.invokeSuspend$lambda$7(this.f28706b, this.c, (O) obj);
        }
    }
}
