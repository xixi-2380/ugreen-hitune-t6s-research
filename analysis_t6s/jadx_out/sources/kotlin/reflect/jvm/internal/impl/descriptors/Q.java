package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface Q extends InterfaceC1966g {
    boolean D();

    Variance F();

    kotlin.reflect.jvm.internal.impl.storage.n S();

    boolean Y();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    Q a();

    int getIndex();

    List getUpperBounds();
}
