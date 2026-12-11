package com.ugreen.iot.ui.fragment.datamanager;

import com.ugreen.uikit.dialog.C1713l;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.p f28704b;
    public final /* synthetic */ List c;

    public /* synthetic */ h(com.ugreen.iot.base.p pVar, List list, int i3) {
        this.f28703a = i3;
        this.f28704b = pVar;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f28703a) {
            case 0:
                return DataManagerFragment$showDeviceFilterActionSheet$1.invokeSuspend$lambda$7$lambda$6((DataManagerFragment) this.f28704b, this.c, (List) obj);
            case 1:
                return DataManagerFragment$showFileTypeFilterActionSheet$1.invokeSuspend$lambda$7$lambda$6((DataManagerFragment) this.f28704b, this.c, (List) obj);
            default:
                return LanguagePackFragment$showDeleteDialog$1.invokeSuspend$lambda$1((LanguagePackFragment) this.f28704b, this.c, (C1713l) obj);
        }
    }
}
