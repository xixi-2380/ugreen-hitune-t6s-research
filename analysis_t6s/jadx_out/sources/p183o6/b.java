package p183o6;

import android.os.Bundle;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.internal.ModelClient;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends ModelClient {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile b f36292o;

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public final boolean processAckPacket(AckPacket ackPacket) {
        int toAckId = ackPacket.getToAckId();
        byte status = ackPacket.getStatus();
        if (toAckId == 1664) {
            if (status != 0) {
                F6.b.k("CMD_QUERY_INFO not supported");
            }
            notifyOperationComplete(1, status);
            return true;
        }
        if (toAckId == 1669) {
            if (status != 0) {
                F6.b.k("CMD_VALID_SONG not supported");
            }
            notifyOperationComplete(4, status);
            return true;
        }
        if (toAckId == 1666) {
            if (status != 0) {
                F6.b.k("CMD_TRANS_START not supported");
            }
            notifyOperationComplete(2, status);
            return true;
        }
        if (toAckId == 1667) {
            if (status != 0) {
                F6.b.k("CMD_TRANS_CONTINUE not supported");
            }
            notifyOperationComplete(3, status);
            return true;
        }
        if (toAckId == 1671) {
            if (status != 0) {
                F6.b.k("CMD_TRANS_CANCEL not supported");
            }
            notifyOperationComplete(5, status);
            return true;
        }
        if (toAckId == 1672) {
            if (status != 0) {
                F6.b.k("CMD_TRANS_EXIT not supported");
            }
            notifyOperationComplete(6, status);
            return true;
        }
        switch (toAckId) {
            case 1677:
                if (status != 0) {
                    F6.b.k("CMD_GET_SDCARD_SPACE_INFO not supported");
                }
                notifyOperationComplete(7, status);
                return true;
            case 1678:
                if (status != 0) {
                    F6.b.k("CMD_GET_FLASH_SPACE_INFO not supported");
                }
                notifyOperationComplete(8, status);
                return true;
            case 1679:
                if (status != 0) {
                    F6.b.k("CMD_PERMANENT_DELETE_ALL_FILE_BY_FORMAT not supported");
                }
                notifyOperationComplete(9, status);
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public final boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        int opcode = transportLayerPacket.getOpcode();
        byte[] parameters = transportLayerPacket.getParameters();
        transportLayerPacket.getPayload();
        switch (opcode) {
            case 1664:
                if (parameters == null || parameters.length < 32) {
                    F6.b.f("query device info response error");
                    return true;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(parameters);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i3 = byteBufferWrap.getShort(0) & 65535;
                int i10 = 65535 & byteBufferWrap.getShort(2);
                int i11 = byteBufferWrap.get(4) & 255;
                byte b10 = byteBufferWrap.get(5);
                int i12 = b10 & 1;
                int i13 = (2 & b10) >> 1;
                byteBufferWrap.get(6);
                int i14 = byteBufferWrap.get(7) & 255;
                Bundle bundle = new Bundle();
                bundle.putInt("com.realsil.android.extra.SEND_PACKET_SIZE", i3);
                bundle.putInt("com.realsil.android.extra.BUFFER_CHECK_SIZE", i10);
                bundle.putInt("com.realsil.android.extra.PROTOCOL_VERSION", i11);
                bundle.putInt("com.realsil.android.extra.RWS_STATUS", i12);
                bundle.putInt("com.realsil.android.extra.BUD_ROLE", i13);
                bundle.putInt("com.realsil.android.extra.SUPPORT_FORMATS", i14);
                List<MCB> list = this.mCallbacks;
                if (list != 0 && !list.isEmpty()) {
                    Iterator it = this.mCallbacks.iterator();
                    if (it.hasNext()) {
                        throw AbstractC1141j.j(it);
                    }
                }
                return true;
            case 1665:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("file list data response error", ModelClient.DBG);
                    return true;
                }
                byte b11 = parameters[0];
                if (b11 == 0) {
                    ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(parameters);
                    byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                    int i15 = byteBufferWrap2.getShort(1) & 65535;
                    long j = ((long) byteBufferWrap2.getInt(3)) & 4294967295L;
                    F6.b.l("current file crc: " + i15 + ", total length: " + j, ModelClient.VDBG);
                    List<MCB> list2 = this.mCallbacks;
                    if (list2 != 0 && !list2.isEmpty()) {
                        Iterator it2 = this.mCallbacks.iterator();
                        if (it2.hasNext()) {
                            throw AbstractC1141j.j(it2);
                        }
                    }
                } else if (b11 == 1 || b11 == 2) {
                    ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(parameters);
                    byteBufferWrap3.order(ByteOrder.LITTLE_ENDIAN);
                    int i16 = byteBufferWrap3.getShort(1) & 65535;
                    F6.b.l("current file length: " + i16, ModelClient.VDBG);
                    System.arraycopy(parameters, 3, new byte[i16], 0, i16);
                    List<MCB> list3 = this.mCallbacks;
                    if (list3 != 0 && !list3.isEmpty()) {
                        Iterator it3 = this.mCallbacks.iterator();
                        if (it3.hasNext()) {
                            if (it3.next() != null) {
                                throw new ClassCastException();
                            }
                            if (b11 == 1) {
                                throw null;
                            }
                            throw null;
                        }
                    }
                }
                return true;
            case 1666:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("start transfer response error", ModelClient.DBG);
                    return true;
                }
                byte b12 = parameters[0];
                List<MCB> list4 = this.mCallbacks;
                if (list4 != 0 && !list4.isEmpty()) {
                    Iterator it4 = this.mCallbacks.iterator();
                    if (it4.hasNext()) {
                        throw AbstractC1141j.j(it4);
                    }
                }
                return true;
            case 1667:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("write completed flag response error", ModelClient.DBG);
                    return true;
                }
                int i17 = parameters[0] & 255;
                List<MCB> list5 = this.mCallbacks;
                if (list5 != 0 && !list5.isEmpty()) {
                    Iterator it5 = this.mCallbacks.iterator();
                    if (it5.hasNext()) {
                        if (it5.next() != null) {
                            throw new ClassCastException();
                        }
                        if (i17 == 241 || i17 == 242) {
                            throw null;
                        }
                        throw null;
                    }
                }
                return true;
            case 1668:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("valid file response error", ModelClient.DBG);
                    return true;
                }
                byte b13 = parameters[0];
                List<MCB> list6 = this.mCallbacks;
                if (list6 != 0 && !list6.isEmpty()) {
                    Iterator it6 = this.mCallbacks.iterator();
                    if (it6.hasNext()) {
                        throw AbstractC1141j.j(it6);
                    }
                }
                return true;
            case 1669:
            case 1674:
            default:
                return true;
            case 1670:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("cancel transfer response error", ModelClient.DBG);
                    return true;
                }
                byte b14 = parameters[0];
                List<MCB> list7 = this.mCallbacks;
                if (list7 != 0 && !list7.isEmpty()) {
                    Iterator it7 = this.mCallbacks.iterator();
                    if (it7.hasNext()) {
                        throw AbstractC1141j.j(it7);
                    }
                }
                return true;
            case 1671:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("exit transfer response error", ModelClient.DBG);
                    return true;
                }
                byte b15 = parameters[0];
                List<MCB> list8 = this.mCallbacks;
                if (list8 != 0 && !list8.isEmpty()) {
                    Iterator it8 = this.mCallbacks.iterator();
                    if (it8.hasNext()) {
                        throw AbstractC1141j.j(it8);
                    }
                }
                return true;
            case 1672:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("delete file response error", ModelClient.DBG);
                    return true;
                }
                byte b16 = parameters[0];
                List<MCB> list9 = this.mCallbacks;
                if (list9 != 0 && !list9.isEmpty()) {
                    Iterator it9 = this.mCallbacks.iterator();
                    if (it9.hasNext()) {
                        throw AbstractC1141j.j(it9);
                    }
                }
                return true;
            case 1673:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("add or delete file response error", ModelClient.DBG);
                    return true;
                }
                byte b17 = parameters[0];
                List<MCB> list10 = this.mCallbacks;
                if (list10 != 0 && !list10.isEmpty()) {
                    Iterator it10 = this.mCallbacks.iterator();
                    if (it10.hasNext()) {
                        throw AbstractC1141j.j(it10);
                    }
                }
                return true;
            case 1675:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("delete all file response error", ModelClient.DBG);
                    return true;
                }
                byte b18 = parameters[0];
                List<MCB> list11 = this.mCallbacks;
                if (list11 != 0 && !list11.isEmpty()) {
                    Iterator it11 = this.mCallbacks.iterator();
                    if (it11.hasNext()) {
                        throw AbstractC1141j.j(it11);
                    }
                }
                return true;
            case 1676:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("get sdcard space response error", ModelClient.DBG);
                    return true;
                }
                ByteBuffer byteBufferWrap4 = ByteBuffer.wrap(parameters);
                byteBufferWrap4.order(ByteOrder.LITTLE_ENDIAN);
                if (byteBufferWrap4.get(0) == 1) {
                    byteBufferWrap4.getInt(1);
                    byteBufferWrap4.getInt(5);
                }
                List<MCB> list12 = this.mCallbacks;
                if (list12 != 0 && !list12.isEmpty()) {
                    Iterator it12 = this.mCallbacks.iterator();
                    if (it12.hasNext()) {
                        throw AbstractC1141j.j(it12);
                    }
                }
                return true;
            case 1677:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("get flash space response error", ModelClient.DBG);
                    return true;
                }
                ByteBuffer byteBufferWrap5 = ByteBuffer.wrap(parameters);
                byteBufferWrap5.order(ByteOrder.LITTLE_ENDIAN);
                if (byteBufferWrap5.get(0) == 1) {
                    byteBufferWrap5.getInt(1);
                    byteBufferWrap5.getInt(5);
                }
                List<MCB> list13 = this.mCallbacks;
                if (list13 != 0 && !list13.isEmpty()) {
                    Iterator it13 = this.mCallbacks.iterator();
                    if (it13.hasNext()) {
                        throw AbstractC1141j.j(it13);
                    }
                }
                return true;
            case 1678:
                if (parameters == null || parameters.length <= 0) {
                    F6.b.g("delete all file by format response error", ModelClient.DBG);
                    return true;
                }
                byte b19 = parameters[0];
                List<MCB> list14 = this.mCallbacks;
                if (list14 != 0 && !list14.isEmpty()) {
                    Iterator it14 = this.mCallbacks.iterator();
                    if (it14.hasNext()) {
                        throw AbstractC1141j.j(it14);
                    }
                }
                return true;
        }
    }
}
