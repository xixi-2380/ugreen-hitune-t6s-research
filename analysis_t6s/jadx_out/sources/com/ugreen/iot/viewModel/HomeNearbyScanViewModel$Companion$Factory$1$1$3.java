package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class HomeNearbyScanViewModel$Companion$Factory$1$1$3 extends AdaptedFunctionReference implements Function1 {
    public static final HomeNearbyScanViewModel$Companion$Factory$1$1$3 INSTANCE = new HomeNearbyScanViewModel$Companion$Factory$1$1$3();

    public HomeNearbyScanViewModel$Companion$Factory$1$1$3() {
        super(1, com.ugreen.care.repo.device.setup.b.class, "<init>", "<init>(Lcom/ugreen/care/domain/repo/ProductRepository;Lcom/ugreen/care/repo/device/setup/UGreenDeviceScanner;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final com.ugreen.care.repo.device.setup.b invoke(com.ugreen.care.domain.repo.k p3) {
        kotlin.jvm.internal.h.g(p3, "p0");
        return new com.ugreen.care.repo.device.setup.b(p3);
    }
}
