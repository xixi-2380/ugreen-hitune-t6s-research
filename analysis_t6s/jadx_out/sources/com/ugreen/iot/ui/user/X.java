package com.ugreen.iot.ui.user;

import android.content.Intent;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.C0963v;
import com.ugreen.iot.R;
import com.ugreen.uikit.dialog.C1710i;
import com.ugreen.uikit.dialog.UActionSheet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class X implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PersonalCenterActivityNew f28973b;

    public /* synthetic */ X(PersonalCenterActivityNew personalCenterActivityNew, int i3) {
        this.f28972a = i3;
        this.f28973b = personalCenterActivityNew;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28972a;
        kotlin.m mVar = kotlin.m.f33901a;
        PersonalCenterActivityNew personalCenterActivityNew = this.f28973b;
        switch (i3) {
            case 0:
                int i10 = PersonalCenterActivityNew.x;
                C0963v c0963vH = androidx.p011lifecycle.A.h(personalCenterActivityNew);
                Zc.e eVar = kotlinx.coroutines.L.f35054a;
                kotlinx.coroutines.D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new PersonalCenterActivityNew$initListener$1$1(personalCenterActivityNew, null), 2);
                return mVar;
            case 1:
                return PersonalCenterActivityNew$initListener$1$1.invokeSuspend$lambda$1$lambda$0(personalCenterActivityNew);
            case 2:
                int i11 = PersonalCenterActivityNew.x;
                personalCenterActivityNew.H().f29260b.d(1, "key_is_upload_files");
                String string = personalCenterActivityNew.getString(R.string.takePhoto);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                com.ugreen.uikit.dialog.A a2 = new com.ugreen.uikit.dialog.A("camera", R.drawable.ic_uikit_came, string, false, 24);
                String string2 = personalCenterActivityNew.getString(R.string.album);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                UActionSheet uActionSheetA = com.ugreen.uikit.dialog.J.a(kotlin.collections.t.b0(a2, new com.ugreen.uikit.dialog.A("album", R.drawable.ic_uikit_image, string2, false, 24)), personalCenterActivityNew.getString(R.string.avatar_settings), 0, null, UActionSheet.Mode.INSTANT, 28412);
                AbstractC0924k0 supportFragmentManager = personalCenterActivityNew.getSupportFragmentManager();
                kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                UActionSheet.J(uActionSheetA, supportFragmentManager, null, new Y(personalCenterActivityNew, 7), 6);
                return mVar;
            case 3:
                int i12 = PersonalCenterActivityNew.x;
                personalCenterActivityNew.H().f29260b.d(2, "key_is_upload_files");
                String string3 = personalCenterActivityNew.getString(R.string.change_nickname);
                String strI = personalCenterActivityNew.H().i();
                if (strI == null) {
                    strI = "";
                }
                com.ugreen.uikit.dialog.c0 c0VarC = com.ugreen.uikit.dialog.e0.c(string3, strI, personalCenterActivityNew.getString(R.string.enter_name), personalCenterActivityNew.getString(R.string.dialog_changename_dev_tip_custom, 2, 30), new p119ic.i(2, 30, 1), personalCenterActivityNew.getString(R.string.confirm));
                AbstractC0924k0 supportFragmentManager2 = personalCenterActivityNew.getSupportFragmentManager();
                kotlin.jvm.internal.h.f(supportFragmentManager2, "getSupportFragmentManager(...)");
                com.ugreen.uikit.dialog.d0 d0Var = new com.ugreen.uikit.dialog.d0(new C1710i(c0VarC, 1));
                int i13 = PersonalCenterActivityNew.x;
                d0Var.f29735f = new Y(personalCenterActivityNew, 4);
                d0Var.f29763a = new C1710i(d0Var, 2);
                c0VarC.G(supportFragmentManager2, "UInputDialog", null, d0Var);
                return mVar;
            case 4:
                int i14 = PersonalCenterActivityNew.x;
                personalCenterActivityNew.startActivity(new Intent(personalCenterActivityNew, (Class<?>) ChangePasswordActivity.class));
                return mVar;
            default:
                int i15 = PersonalCenterActivityNew.x;
                personalCenterActivityNew.startActivity(V.e(personalCenterActivityNew, true, false, 12));
                return mVar;
        }
    }
}
