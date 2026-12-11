package com.joygem.ai;

import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/joygem/ai/ReceivedSdkDataCallBack;", "", "", "data", "Ljava/util/UUID;", "serviceUUID", "writeUUId", "Lkotlin/m;", "onReceivedData", "([BLjava/util/UUID;Ljava/util/UUID;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ReceivedSdkDataCallBack {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onReceivedData$default(ReceivedSdkDataCallBack receivedSdkDataCallBack, byte[] bArr, UUID uuid, UUID uuid2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onReceivedData");
            }
            if ((i3 & 2) != 0) {
                uuid = JoyGemOperate.INSTANCE.getServiceUUID();
            }
            if ((i3 & 4) != 0) {
                uuid2 = JoyGemOperate.INSTANCE.getHsWriteUUID();
            }
            receivedSdkDataCallBack.onReceivedData(bArr, uuid, uuid2);
        }
    }

    void onReceivedData(byte[] data, UUID serviceUUID, UUID writeUUId);
}
