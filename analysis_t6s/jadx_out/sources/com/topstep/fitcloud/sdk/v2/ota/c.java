package com.topstep.fitcloud.sdk.v2.ota;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.jl_rcsp.constant.Command;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum c {
    OTA_CMD_NULL(0),
    OTA_CMD_START(1),
    OTA_CMD_HEAD_SYNC(2),
    OTA_CMD_DATA_SYNC(3),
    OTA_CMD_END(4),
    OTA_CMD_ABORT(5),
    OTA_CMD_START_ACK(129),
    OTA_CMD_HEAD_SYNC_ACK(130),
    OTA_CMD_DATA_SYNC_ACK(131),
    OTA_CMD_END_ACK(OptionNumberRegistry.RESERVED_2),
    OTA_CMD_ABORT_ACK(GattError.GATT_ERROR),
    OTA_CMD_OTHER_ERROR_ACK(160),
    LOG_CMD_RAM_SYNC_CMD(Command.CMD_PHONE_NUMBER_PLAY_MODE);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26939a;

    c(int i3) {
        this.f26939a = i3;
    }

    public final int b() {
        return this.f26939a;
    }
}
