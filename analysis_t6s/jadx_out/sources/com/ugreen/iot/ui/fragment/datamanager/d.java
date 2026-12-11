package com.ugreen.iot.ui.fragment.datamanager;

import androidx.p011lifecycle.A;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataManagerFragment f28695b;
    public final /* synthetic */ DMFile c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28696d;

    public /* synthetic */ d(DataManagerFragment dataManagerFragment, DMFile dMFile, int i3, int i10) {
        this.f28694a = i10;
        this.f28695b = dataManagerFragment;
        this.c = dMFile;
        this.f28696d = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f28694a) {
            case 0:
                String text = (String) obj;
                kotlin.jvm.internal.h.g(text, "text");
                DataManagerFragment dataManagerFragment = this.f28695b;
                D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$showEditDialog$1$1$1(dataManagerFragment, text, this.c, this.f28696d, null), 3);
                return kotlin.m.f33901a;
            default:
                return DataManagerFragment$toDetail$1.invokeSuspend$lambda$2$lambda$1$lambda$0(this.f28695b, this.c, this.f28696d, (androidx.activity.result.b) obj);
        }
    }
}
