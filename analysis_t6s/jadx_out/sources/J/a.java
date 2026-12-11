package J;

import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.realsil.sdk.dfu.DfuException;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2826b;
    public static final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f2827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f2828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f2829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f2830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f2831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f2832i;
    public static final long j;
    public static final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f2833l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f2834m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f2835n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2836a;

    static {
        p095h3.d.j(0);
        p095h3.d.j(1);
        p095h3.d.j(2);
        p095h3.d.j(3);
        f2826b = p095h3.d.j(4);
        D0.c.t(259, 260, 261, 262, 263);
        D0.c.t(DfuException.ERROR_ENTER_OTA_MODE_FAILED, DfuException.ERROR_DFU_SPP_OTA_NOT_SUPPORTED, 282, DfuException.ERROR_DFU_ROLE_SWAP_FAILED, 5);
        p095h3.d.j(6);
        c = p095h3.d.j(19);
        f2827d = p095h3.d.j(20);
        f2828e = p095h3.d.j(21);
        f2829f = p095h3.d.j(22);
        f2830g = p095h3.d.j(23);
        D0.c.t(DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES, DfuException.ERROR_BATTERY_LEVEL_LOW, DfuException.ERROR_READ_DEVICE_INFO_ERROR, DfuException.ERROR_READ_APP_INFO_ERROR, 24);
        D0.c.t(25, 26, 27, 28, 7);
        D0.c.t(8, 9, 10, 11, 12);
        D0.c.t(13, 14, 15, 16, 81);
        D0.c.t(69, 17, 70, 18, 29);
        D0.c.t(30, 31, 32, 33, 34);
        D0.c.t(35, 36, 37, 38, 39);
        D0.c.t(40, 41, 42, 43, 44);
        D0.c.t(45, 46, 47, 48, 49);
        D0.c.t(50, 51, 52, 53, 54);
        D0.c.t(55, 56, 57, 58, 59);
        p095h3.d.j(60);
        f2831h = p095h3.d.j(61);
        p095h3.d.j(62);
        p095h3.d.j(63);
        p095h3.d.j(64);
        p095h3.d.j(65);
        f2832i = p095h3.d.j(66);
        p095h3.d.j(67);
        p095h3.d.j(112);
        j = p095h3.d.j(111);
        D0.c.t(113, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 115, 116, 117);
        D0.c.t(118, 119, 120, 121, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
        D0.c.t(LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, 124, DfuException.ERROR_READ_REMOTE_MAC_ADDR, 278, DfuException.ERROR_SEND_COMMAND_FAIL);
        D0.c.t(68, 71, 72, 76, 73);
        D0.c.t(74, 75, 77, 78, 79);
        p095h3.d.j(80);
        p095h3.d.j(82);
        p095h3.d.j(83);
        p095h3.d.j(84);
        k = p095h3.d.j(92);
        f2833l = p095h3.d.j(93);
        D0.c.t(94, 95, 96, 97, 98);
        D0.c.t(99, 100, 101, 102, 103);
        D0.c.t(104, GifError.ERR_NO_IMAG_DSCR, GifError.ERR_D_NO_COLOR_MAP, GifError.ERR_WRONG_RECORD, GifError.ERR_D_DATA_TOO_BIG);
        D0.c.t(GifError.ERR_D_NOT_ENOUGH_MEM, 110, 188, 189, 190);
        D0.c.t(AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 192, 193, 194, 195);
        D0.c.t(196, 197, Opcodes.IFNULL, Opcodes.IFNONNULL, 200);
        D0.c.t(HttpStatusCodesKt.HTTP_CREATED, HttpStatusCodesKt.HTTP_ACCEPTED, HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE, 125, 131);
        D0.c.t(OptionNumberRegistry.RESERVED_2, GattError.GATT_ERROR, 134, 135, OptionNumberRegistry.RESERVED_3);
        D0.c.t(137, 138, 139, OptionNumberRegistry.RESERVED_4, 141);
        D0.c.t(142, 143, 144, 145, 146);
        D0.c.t(147, Opcodes.LCMP, Opcodes.FCMPL, 150, Opcodes.DCMPL);
        D0.c.t(152, Opcodes.IFEQ, Opcodes.IFNE, 155, 156);
        p095h3.d.j(157);
        p095h3.d.j(Opcodes.IFLE);
        p095h3.d.j(Opcodes.IF_ICMPEQ);
        f2834m = p095h3.d.j(160);
        D0.c.t(161, 162, 163, 126, 127);
        D0.c.t(85, 86, 130, 87, 88);
        D0.c.t(89, 90, 128, 222, 129);
        D0.c.t(226, DfuException.ERROR_READ_PATCH_INFO_ERROR, 273, DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR, DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
        D0.c.t(91, Command.CMD_NFC_OPERATION, 165, 166, 167);
        D0.c.t(168, Opcodes.RET, 170, 171, 172);
        D0.c.t(173, 174, 175, Opcodes.ARETURN, Opcodes.RETURN);
        D0.c.t(Opcodes.GETSTATIC, 179, Opcodes.GETFIELD, Opcodes.PUTFIELD, Opcodes.INVOKEVIRTUAL);
        D0.c.t(Opcodes.INVOKESPECIAL, Opcodes.INVOKESTATIC, Opcodes.INVOKEINTERFACE, 186, Opcodes.NEW);
        D0.c.t(204, HttpStatusCodesKt.HTTP_RESET_CONTENT, HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, HttpStatusCodesKt.HTTP_MULTI_STATUS, 208);
        D0.c.t(209, Command.CMD_RECEIVE_SPEECH_CANCEL, 211, 212, Command.CMD_GET_LOW_LATENCY_SETTINGS);
        D0.c.t(Command.CMD_GET_EXTERNAL_FLASH_MSG, 215, Command.CMD_SET_DEVICE_STORAGE, Command.CMD_GET_DEVICE_CONFIG_INFO, 218);
        D0.c.t(219, 220, 221, 223, 224);
        D0.c.t(DfuException.ERROR_REQUEST_MTU_NO_CALLBACK, 225, 229, 230, 231);
        D0.c.t(232, 233, 234, 235, 236);
        D0.c.t(237, 238, 239, 240, Command.CMD_PHONE_NUMBER_PLAY_MODE);
        D0.c.t(Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 243, 244, 245, 246);
        D0.c.t(247, 248, 249, 250, 251);
        D0.c.t(252, 253, 254, 255, 256);
        D0.c.t(257, 258, 264, 265, DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR);
        D0.c.t(DfuException.ERROR_WRITE_CHARAC_ERROR, DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE, DfuException.ERROR_DFU_PUB_KEYS_CONFLICT, DfuException.ERROR_DFU_HAND_SHAKE_FAILED, DfuException.ERROR_DFU_ALREADY_BE_LATEST_VERSION);
        p095h3.d.j(DfuException.ERROR_DFU_COPY_IMAGE_FAILED);
    }

    public /* synthetic */ a(long j2) {
        this.f2836a = j2;
    }

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f2836a == ((a) obj).f2836a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2836a);
    }

    public final String toString() {
        return o.i(this.f2836a, "Key code: ");
    }
}
