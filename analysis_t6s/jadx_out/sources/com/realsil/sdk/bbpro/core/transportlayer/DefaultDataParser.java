package com.realsil.sdk.bbpro.core.transportlayer;

import F6.b;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultDataParser implements DataParser {
    @Override // com.realsil.sdk.bbpro.core.transportlayer.DataParser
    public DataRarserResult decodeRxData(byte[] bArr, boolean z10) {
        DataRarserResult dataRarserResult = new DataRarserResult();
        int length = bArr.length;
        Locale locale = Locale.US;
        b.i("decodeRxData,totalLength=" + length + ", containsCache=" + z10);
        int packetLength = 0;
        do {
            int i3 = length - packetLength;
            if (i3 <= 0) {
                break;
            }
            try {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, packetLength, bArr2, 0, i3);
                TransportLayerPacket transportLayerPacketBuilderPacket = TransportLayerPacket.builderPacket(bArr2);
                if (transportLayerPacketBuilderPacket == null) {
                    break;
                }
                dataRarserResult.transportLayerPacketList.add(transportLayerPacketBuilderPacket);
                packetLength += transportLayerPacketBuilderPacket.getPacketLength();
            } catch (Exception e10) {
                b.k(e10.toString());
            }
        } while (packetLength < length);
        int i10 = length - packetLength;
        if (i10 <= 0) {
            dataRarserResult.cacheBuffer = new byte[0];
        } else if (!z10 || i10 <= 2024) {
            byte[] bArr3 = new byte[i10];
            dataRarserResult.cacheBuffer = bArr3;
            System.arraycopy(bArr, packetLength, bArr3, 0, i10);
        } else {
            b.i("auto clean cache:" + i10);
            dataRarserResult.cacheBuffer = new byte[0];
        }
        return dataRarserResult;
    }
}
