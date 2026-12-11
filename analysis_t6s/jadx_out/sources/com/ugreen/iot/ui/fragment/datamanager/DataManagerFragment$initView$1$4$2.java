package com.ugreen.iot.ui.fragment.datamanager;

import com.ugreen.db.room.base.model.datamanager.DMFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DataManagerFragment$initView$1$4$2 extends FunctionReferenceImpl implements Function2 {
    public DataManagerFragment$initView$1$4$2(Object obj) {
        super(2, obj, DataManagerFragment.class, "showDeleteDialog", "showDeleteDialog(Ljava/util/List;Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((List<Integer>) obj, (List<DMFile>) obj2);
        return kotlin.m.f33901a;
    }

    public final void invoke(List<Integer> p3, List<DMFile> p10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        kotlin.jvm.internal.h.g(p10, "p1");
        ((DataManagerFragment) this.receiver).v(p3, p10);
    }
}
