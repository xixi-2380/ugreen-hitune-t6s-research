package io.mimi.sdk.profile;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f31790b;

    public /* synthetic */ m(p051dc.a aVar, int i3) {
        this.f31789a = i3;
        this.f31790b = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f31789a) {
            case 0:
                p051dc.a retry = this.f31790b;
                kotlin.jvm.internal.h.g(retry, "$retry");
                retry.invoke();
                break;
            case 1:
                p051dc.a onNegative = this.f31790b;
                kotlin.jvm.internal.h.g(onNegative, "$onNegative");
                dialogInterface.dismiss();
                onNegative.invoke();
                break;
            case 2:
                p051dc.a negativeAction = this.f31790b;
                kotlin.jvm.internal.h.g(negativeAction, "$negativeAction");
                negativeAction.invoke();
                break;
            case 3:
                p051dc.a negativeAction2 = this.f31790b;
                kotlin.jvm.internal.h.g(negativeAction2, "$negativeAction");
                negativeAction2.invoke();
                break;
            default:
                dialogInterface.dismiss();
                p051dc.a aVar = this.f31790b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
        }
    }
}
