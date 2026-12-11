package com.topstep.fitcloud.sdk.v2.dfu;

import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"com/topstep/fitcloud/sdk/v2/dfu/FcDfuManager$DfuState", "", "Lcom/topstep/fitcloud/sdk/v2/dfu/FcDfuManager$DfuState;", "", "finished", "<init>", "(Ljava/lang/String;IZ)V", az.av, "Z", "getFinished", "()Z", "NONE", "DOWNLOAD_FILE", "PREPARE_FILE", "PREPARE_DFU", "DFU_ING", "DFU_SUCCESS", "DFU_FAIL", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcDfuManager$DfuState {
    NONE(true),
    DOWNLOAD_FILE(false),
    PREPARE_FILE(false),
    PREPARE_DFU(false),
    DFU_ING(false),
    DFU_SUCCESS(true),
    DFU_FAIL(true);


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final boolean finished;

    FcDfuManager$DfuState(boolean z10) {
        this.finished = z10;
    }

    public final boolean getFinished() {
        return this.finished;
    }
}
