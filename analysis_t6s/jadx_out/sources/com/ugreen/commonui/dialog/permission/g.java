package com.ugreen.commonui.dialog.permission;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.ugreen.common.dialog.BaseDialogFragment;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/commonui/dialog/permission/g;", "Lcom/ugreen/common/dialog/BaseDialogFragment;", "Lp9/c;", "", "<init>", "()V", "commonUi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g extends BaseDialogFragment<p198p9.c, Object> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f27742i = "";
    public String j = "";

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    public final Function1 k() {
        return PermissionTopDesDialog$bindingBind$1.INSTANCE;
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: o */
    public final int getC() {
        return 48;
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setDimAmount(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    public final void p(View view, Bundle bundle) {
        String string;
        String string2;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("des")) == null) {
            string = "";
        }
        this.j = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("title")) != null) {
            str = string2;
        }
        this.f27742i = str;
        ((p198p9.c) l()).c.setText(this.f27742i);
        ((p198p9.c) l()).f37151b.setText(this.j);
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    public final int q() {
        return R.layout.dialog_top_des_permission;
    }
}
