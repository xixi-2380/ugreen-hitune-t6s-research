package com.topstep.fitcloud.sdk.v2.ota;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.DescriptorProtos;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b%\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/ota/FcACKTypeInfo;", "", "", TmpConstant.PROPERTY_VALUE, "<init>", "(Ljava/lang/String;II)V", az.av, "I", "getValue", "()I", "setValue", "(I)V", "Companion", "F8/a", "OTA_ACK_OK", "OTA_ACK_CMD_INVAILD", "OTA_ACK_OFFSET_ERROR", "OTA_ACK_CRC_ERROR", "OTA_ACK_LENGTH_ERROR", "OTA_ACK_TAG_ERROR", "OTA_ACK_PROJECT_ERROR", "OTA_ACK_PROTOCOL_VERSION_ERROR", "OTA_ACK_FILE_ITEM_ERROR", "OTA_ACK_FILE_TYPE_ERROR", "OTA_ACK_PACK_TYPE_ERROR", "OTA_ACK_FILE_SIZE_ERROR", "OTA_ACK_FILE_OFFSET_ERROR", "OTA_ACK_FILE_ADDR_ERROR", "OTA_ACK_FILE_NAME_ERROR", "OTA_ACK_FILE_ITEM_LEN_ERROR", "OTA_UNKNOWN", "OTA_ACK_TIMEOUT_ERROR", "OTA_ACK_LOW_BATTERY_ERROR", "OTA_ACK_PACKAGE_RESEND", "OTA_ACK_OTHER_ERROR", "OTA_UPGRADE_CANCEL", "OTA_UPGRADE_ING", "OTA_UPGRADE_SUCCESS", "OTA_UPGRADE_NONE", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcACKTypeInfo {
    OTA_ACK_OK(0),
    OTA_ACK_CMD_INVAILD(1),
    OTA_ACK_OFFSET_ERROR(2),
    OTA_ACK_CRC_ERROR(3),
    OTA_ACK_LENGTH_ERROR(4),
    OTA_ACK_TAG_ERROR(5),
    OTA_ACK_PROJECT_ERROR(6),
    OTA_ACK_PROTOCOL_VERSION_ERROR(7),
    OTA_ACK_FILE_ITEM_ERROR(8),
    OTA_ACK_FILE_TYPE_ERROR(9),
    OTA_ACK_PACK_TYPE_ERROR(10),
    OTA_ACK_FILE_SIZE_ERROR(11),
    OTA_ACK_FILE_OFFSET_ERROR(12),
    OTA_ACK_FILE_ADDR_ERROR(13),
    OTA_ACK_FILE_NAME_ERROR(14),
    OTA_ACK_FILE_ITEM_LEN_ERROR(15),
    OTA_UNKNOWN(17),
    OTA_ACK_TIMEOUT_ERROR(20),
    OTA_ACK_LOW_BATTERY_ERROR(21),
    OTA_ACK_PACKAGE_RESEND(22),
    OTA_ACK_OTHER_ERROR(128),
    OTA_UPGRADE_CANCEL(997),
    OTA_UPGRADE_ING(DescriptorProtos.Edition.EDITION_PROTO2_VALUE),
    OTA_UPGRADE_SUCCESS(999),
    OTA_UPGRADE_NONE(-1);

    public static final F8.a Companion = new F8.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int value;

    FcACKTypeInfo(int i3) {
        this.value = i3;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i3) {
        this.value = i3;
    }
}
