package com.google.common.collect;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.ArrayList;
import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class X3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21779a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashBasedTable f21780b = HashBasedTable.create();

    public final void a(Object obj, Object obj2, Object obj3, BinaryOperator binaryOperator) {
        HashBasedTable hashBasedTable = this.f21780b;
        Y3 y6 = (Y3) hashBasedTable.get(obj, obj2);
        if (y6 == null) {
            Y3 y10 = new Y3(obj, obj2, obj3);
            this.f21779a.add(y10);
            hashBasedTable.put(obj, obj2, y10);
        } else {
            com.google.common.base.y.l(obj3, TmpConstant.PROPERTY_VALUE);
            Object objApply = binaryOperator.apply(y6.c, obj3);
            com.google.common.base.y.l(objApply, "mergeFunction.apply");
            y6.c = objApply;
        }
    }
}
