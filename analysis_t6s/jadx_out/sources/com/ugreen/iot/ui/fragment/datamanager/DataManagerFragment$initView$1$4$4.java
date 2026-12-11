package com.ugreen.iot.ui.fragment.datamanager;

import androidx.p011lifecycle.A;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DataManagerFragment$initView$1$4$4 extends FunctionReferenceImpl implements Function2 {
    public DataManagerFragment$initView$1$4$4(Object obj) {
        super(2, obj, DataManagerFragment.class, "toDetail", "toDetail(ILcom/ugreen/db/room/base/model/datamanager/DMFile;)V", 0);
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
        D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$toDetail$1(p3, dataManagerFragment, i3, null), 3);
    }
}
