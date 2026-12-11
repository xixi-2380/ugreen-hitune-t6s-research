package com.ugreen.iot.ui.fragment.datamanager;

import androidx.fragment.app.AbstractC0924k0;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.iot.R;
import com.ugreen.uikit.dialog.C1710i;
import com.ugreen.uikit.dialog.c0;
import com.ugreen.uikit.dialog.d0;
import com.ugreen.uikit.dialog.e0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DataManagerFragment$initView$1$4$1 extends FunctionReferenceImpl implements Function2 {
    public DataManagerFragment$initView$1$4$1(Object obj) {
        super(2, obj, DataManagerFragment.class, "showEditDialog", "showEditDialog(ILcom/ugreen/db/room/base/model/datamanager/DMFile;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), (DMFile) obj2);
        return kotlin.m.f33901a;
    }

    public final void invoke(int i3, DMFile p3) {
        kotlin.jvm.internal.h.g(p3, "p1");
        DataManagerFragment dataManagerFragment = (DataManagerFragment) this.receiver;
        dataManagerFragment.getClass();
        c0 c0VarC = e0.c(dataManagerFragment.getString(R.string.rename), p3.getFileName(), dataManagerFragment.getString(R.string.enter_name), dataManagerFragment.getString(R.string.dialog_changename_dev_tip_custom, 2, 30), new p119ic.i(2, 30, 1), dataManagerFragment.getString(R.string.confirm));
        AbstractC0924k0 parentFragmentManager = dataManagerFragment.getParentFragmentManager();
        kotlin.jvm.internal.h.f(parentFragmentManager, "getParentFragmentManager(...)");
        d0 d0Var = new d0(new C1710i(c0VarC, 1));
        d0Var.f29735f = new d(dataManagerFragment, p3, i3, 0);
        d0Var.f29763a = new C1710i(d0Var, 2);
        c0VarC.G(parentFragmentManager, "UInputDialog", null, d0Var);
    }
}
