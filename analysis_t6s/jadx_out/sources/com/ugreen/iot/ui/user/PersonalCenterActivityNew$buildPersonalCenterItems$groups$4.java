package com.ugreen.iot.ui.user;

import android.content.Intent;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class PersonalCenterActivityNew$buildPersonalCenterItems$groups$4 extends FunctionReferenceImpl implements p051dc.a {
    public PersonalCenterActivityNew$buildPersonalCenterItems$groups$4(Object obj) {
        super(0, obj, PersonalCenterActivityNew.class, "openCancelAccountPage", "openCancelAccountPage()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m502invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m502invoke() {
        PersonalCenterActivityNew personalCenterActivityNew = (PersonalCenterActivityNew) this.receiver;
        int i3 = PersonalCenterActivityNew.x;
        if (!personalCenterActivityNew.K()) {
            personalCenterActivityNew.O();
            return;
        }
        Intent intent = new Intent(personalCenterActivityNew, (Class<?>) CancelWithdrawActivity.class);
        intent.putExtra("pageType", personalCenterActivityNew.getString(R.string.cancel_account));
        personalCenterActivityNew.startActivity(intent);
    }
}
