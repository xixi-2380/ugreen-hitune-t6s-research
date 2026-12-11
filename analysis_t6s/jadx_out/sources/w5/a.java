package w5;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.h2.api.Profile;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
import com.baidu.platform.comapi.UIMsg;
import com.facebook.react.common.assets.ReactFontManager;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.jl_rcsp.BuildConfig;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import com.luck.picture.lib.config.Crop;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.realsil.sdk.bbpro.core.protocol.CommandContract;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.dfu.DfuException;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.text.DecimalFormat;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[][] f38135a = {new int[]{121, 120, 127, 126, GattError.GATT_ERROR, OptionNumberRegistry.RESERVED_2, 139, 138, 145, 144, Opcodes.DCMPL, 150, 157, 156, 163, 162, Opcodes.RET, 168, 175, 174, Opcodes.PUTFIELD, Opcodes.GETFIELD, Opcodes.NEW, 186, 193, 192, Opcodes.IFNONNULL, Opcodes.IFNULL, -2, -2}, new int[]{LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, 129, 128, 135, 134, 141, OptionNumberRegistry.RESERVED_4, 147, 146, Opcodes.IFEQ, 152, Opcodes.IF_ICMPEQ, Opcodes.IFLE, 165, Command.CMD_NFC_OPERATION, 171, 170, Opcodes.RETURN, Opcodes.ARETURN, Opcodes.INVOKESPECIAL, Opcodes.INVOKEVIRTUAL, 189, 188, 195, 194, HttpStatusCodesKt.HTTP_CREATED, 200, 816, -3}, new int[]{125, 124, 131, 130, 137, OptionNumberRegistry.RESERVED_3, 143, 142, Opcodes.FCMPL, Opcodes.LCMP, 155, Opcodes.IFNE, 161, 160, 167, 166, 173, 172, 179, Opcodes.GETSTATIC, Opcodes.INVOKEINTERFACE, Opcodes.INVOKESTATIC, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 190, 197, 196, HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE, HttpStatusCodesKt.HTTP_ACCEPTED, 818, 817}, new int[]{DfuException.ERROR_DFU_ROLE_SWAP_FAILED, 282, DfuException.ERROR_READ_REMOTE_MAC_ADDR, DfuException.ERROR_REQUEST_MTU_NO_CALLBACK, DfuException.ERROR_READ_APP_INFO_ERROR, DfuException.ERROR_READ_DEVICE_INFO_ERROR, 265, 264, 259, 258, 253, 252, 247, 246, Command.CMD_PHONE_NUMBER_PLAY_MODE, 240, 235, 234, 229, 228, 223, 222, Command.CMD_GET_DEVICE_CONFIG_INFO, Command.CMD_SET_DEVICE_STORAGE, 211, Command.CMD_RECEIVE_SPEECH_CANCEL, HttpStatusCodesKt.HTTP_RESET_CONTENT, 204, 819, -3}, new int[]{DfuException.ERROR_DFU_PUB_KEYS_CONFLICT, DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE, DfuException.ERROR_SEND_COMMAND_FAIL, 278, 273, DfuException.ERROR_READ_PATCH_INFO_ERROR, DfuException.ERROR_WRITE_CHARAC_ERROR, DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR, 261, 260, 255, 254, 249, 248, 243, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 237, 236, 231, 230, 225, 224, 219, 218, Command.CMD_GET_LOW_LATENCY_SETTINGS, 212, HttpStatusCodesKt.HTTP_MULTI_STATUS, HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, 821, 820}, new int[]{DfuException.ERROR_DFU_ALREADY_BE_LATEST_VERSION, DfuException.ERROR_DFU_HAND_SHAKE_FAILED, DfuException.ERROR_DFU_SPP_OTA_NOT_SUPPORTED, DfuException.ERROR_ENTER_OTA_MODE_FAILED, DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES, DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR, DfuException.ERROR_BATTERY_LEVEL_LOW, DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES, 263, 262, 257, 256, 251, 250, 245, 244, 239, 238, 233, 232, 227, 226, 221, 220, 215, Command.CMD_GET_EXTERNAL_FLASH_MSG, 209, 208, 822, -3}, new int[]{DfuException.ERROR_DFU_B2B_DISCONNECTED, DfuException.ERROR_DFU_COPY_IMAGE_FAILED, 295, 294, 301, 300, HttpStatusCodesKt.HTTP_TEMP_REDIRECT, ErrorCode.ERROR_CODE_ONLINEFAIL, 313, 312, 319, 318, 325, 324, 331, 330, 337, 336, 343, 342, 349, 348, 355, 354, 361, 360, 367, 366, 824, 823}, new int[]{291, 290, 297, 296, 303, 302, 309, HttpStatusCodesKt.HTTP_PERM_REDIRECT, 315, 314, 321, 320, 327, 326, 333, 332, 339, 338, 345, 344, 351, 350, 357, 356, 363, 362, 369, 368, 825, -3}, new int[]{293, 292, 299, 298, 305, 304, 311, 310, 317, 316, 323, 322, 329, 328, 335, 334, 341, 340, 347, 346, 353, 352, 359, 358, 365, 364, 371, 370, 827, 826}, new int[]{HttpStatusCodesKt.HTTP_CONFLICT, 408, HttpStatusCodesKt.HTTP_FORBIDDEN, 402, 397, 396, 391, 390, 79, 78, -2, -2, 13, 12, 37, 36, 2, -1, 44, 43, GifError.ERR_D_NOT_ENOUGH_MEM, GifError.ERR_D_DATA_TOO_BIG, 385, 384, 379, 378, 373, 372, 828, -3}, new int[]{HttpStatusCodesKt.HTTP_LENGTH_REQUIRED, 410, HttpStatusCodesKt.HTTP_BAD_METHOD, 404, 399, 398, 393, 392, 81, 80, 40, -2, 15, 14, 39, 38, 3, -1, -1, 45, 111, 110, 387, 386, 381, 380, 375, 374, 830, 829}, new int[]{HttpStatusCodesKt.HTTP_REQUEST_TOO_LONG, HttpStatusCodesKt.HTTP_PRECONDITION_FAILED, HttpStatusCodesKt.HTTP_PROXY_AUTH, HttpStatusCodesKt.HTTP_NOT_ACCEPTABLE, 401, 400, 395, 394, 83, 82, 41, -3, -3, -3, -3, -3, 5, 4, 47, 46, 113, 112, 389, 388, 383, 382, 377, 376, 831, -3}, new int[]{HttpStatusCodesKt.HTTP_UNSUPPORTED_MEDIA_TYPE, HttpStatusCodesKt.HTTP_REQ_TOO_LONG, HttpStatusCodesKt.HTTP_MISDIRECTED_REQUEST, HttpStatusCodesKt.HTTP_METHOD_FAILURE, 427, HttpStatusCodesKt.HTTP_UPGRADE_REQUIRED, 103, 102, 55, 54, 16, -3, -3, -3, -3, -3, -3, -3, 20, 19, 85, 84, 433, 432, 439, 438, 445, 444, 833, 832}, new int[]{HttpStatusCodesKt.HTTP_EXPECTATION_FAILED, HttpStatusCodesKt.HTTP_REQUESTED_RANGE_NOT_SATISFIABLE, HttpStatusCodesKt.HTTP_LOCKED, HttpStatusCodesKt.HTTP_UNPROCESSABLE_ENTITY, HttpStatusCodesKt.HTTP_TOO_MANY_REQUESTS, HttpStatusCodesKt.HTTP_PRECONDITION_REQUIRED, GifError.ERR_NO_IMAG_DSCR, 104, 57, 56, -3, -3, -3, -3, -3, -3, -3, -3, 22, 21, 87, 86, 435, 434, 441, 440, 447, 446, 834, -3}, new int[]{HttpStatusCodesKt.HTTP_INSUFFICIENT_SPACE_ON_RESOURCE, 418, HttpStatusCodesKt.HTTP_TOO_EARLY, HttpStatusCodesKt.HTTP_FAILED_DEPENDENCY, HttpStatusCodesKt.HTTP_REQUEST_HEADER_FIELDS_TOO_LARGE, 430, GifError.ERR_WRONG_RECORD, GifError.ERR_D_NO_COLOR_MAP, 59, 58, -3, -3, -3, -3, -3, -3, -3, -3, -3, 23, 89, 88, 437, 436, Profile.DEFAULT_PORT, 442, 449, 448, 836, 835}, new int[]{481, 480, 475, 474, 469, 468, 48, -2, 30, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 0, 53, 52, 463, 462, 457, 456, HttpStatusCodesKt.HTTP_UNAVAILABLE_FOR_LEGAL_REASONS, 450, 837, -3}, new int[]{483, 482, 477, 476, 471, 470, 49, -1, -2, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -2, -1, 465, 464, 459, 458, 453, 452, 839, 838}, new int[]{485, 484, 479, 478, 473, 472, 51, 50, 31, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, 1, -2, 42, 467, 466, 461, 460, 455, 454, 840, -3}, new int[]{487, 486, 493, 492, 499, 498, 97, 96, 61, 60, -3, -3, -3, -3, -3, -3, -3, -3, -3, 26, 91, 90, 505, 504, 511, 510, 517, 516, 842, 841}, new int[]{489, 488, 495, 494, 501, 500, 99, 98, 63, 62, -3, -3, -3, -3, -3, -3, -3, -3, 28, 27, 93, 92, 507, 506, 513, 512, 519, 518, 843, -3}, new int[]{491, 490, 497, 496, 503, 502, 101, 100, 65, 64, 17, -3, -3, -3, -3, -3, -3, -3, 18, 29, 95, 94, 509, 508, 515, 514, 521, 520, 845, 844}, new int[]{559, 558, 553, 552, 547, 546, 541, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 73, 72, 32, -3, -3, -3, -3, -3, -3, 10, 67, 66, 115, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 535, 534, DMErrorCode.ERROR_CMP_REGISTER_CONNECT_IS_REGISTERING, DMErrorCode.ERROR_API_CLIENT_SEND_FAIL, UIMsg.MsgDefine.MSG_COMMON_ENGINE, 522, 846, -3}, new int[]{561, 560, 555, 554, 549, 548, 543, 542, 75, 74, -2, -1, 7, 6, 35, 34, 11, -2, 69, 68, 117, 116, 537, 536, 531, 530, UIMsg.MsgDefine.MSG_MSG_CENTER, 524, 848, 847}, new int[]{563, 562, 557, 556, UIMsg.MsgDefine.MSG_LOG_GESTURE, 550, 545, 544, 77, 76, -2, 33, 9, 8, 25, 24, -1, -2, 71, 70, 119, 118, UIMsg.MsgDefine.MSG_USERINFO_SECURE, 538, 533, 532, BuildConfig.VERSION_CODE, 526, 849, -3}, new int[]{565, 564, 571, 570, 577, 576, 583, 582, 589, 588, 595, 594, 601, 600, 607, 606, 613, 612, 619, 618, 625, 624, 631, 630, 637, 636, 643, 642, 851, 850}, new int[]{567, 566, 573, 572, 579, 578, 585, 584, 591, 590, 597, 596, 603, 602, 609, 608, 615, 614, 621, 620, 627, 626, 633, 632, 639, 638, 645, 644, 852, -3}, new int[]{569, 568, 575, 574, 581, 580, 587, 586, 593, 592, 599, 598, 605, 604, 611, 610, 617, 616, 623, 622, 629, 628, 635, 634, 641, 640, 647, 646, 854, 853}, new int[]{727, 726, 721, 720, 715, 714, 709, 708, 703, 702, 697, Crop.REQUEST_EDIT_CROP, 691, 690, 685, 684, 679, 678, 673, 672, 667, 666, 661, 660, 655, 654, 649, 648, 855, -3}, new int[]{729, 728, 723, 722, 717, 716, 711, 710, 705, 704, 699, 698, 693, 692, 687, 686, 681, 680, 675, 674, 669, 668, 663, 662, 657, 656, 651, 650, 857, 856}, new int[]{731, 730, 725, 724, 719, 718, 713, 712, 707, 706, 701, ReactFontManager.TypefaceStyle.BOLD, 695, 694, 689, 688, 683, 682, 677, 676, 671, 670, 665, 664, 659, 658, 653, 652, 858, -3}, new int[]{733, 732, 739, 738, 745, 744, 751, 750, 757, 756, 763, 762, 769, 768, 775, 774, 781, 780, 787, 786, 793, 792, 799, 798, 805, 804, 811, 810, 860, 859}, new int[]{735, 734, 741, 740, 747, 746, 753, 752, 759, 758, 765, 764, 771, 770, 777, 776, CommandContract.CMD_GET_PACKAGE_ID, 782, 789, 788, 795, 794, 801, 800, 807, 806, 813, 812, 861, -3}, new int[]{737, 736, 743, 742, 749, 748, 755, 754, 761, 760, DfuException.ERROR_NOTIFICATION_NO_RESPONSE, DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED, 773, 772, 779, 778, 785, 784, 791, 790, 797, 796, 803, 802, 809, 808, 815, 814, 863, 862}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f38136b = {Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, 43, HttpConstants.COMMA, 45, 46, 47, 48, 37, 38};
    public static final byte[] c = {Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 58, 59, Mmi.AU_MMI_AV_REWIND_RELEASE, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f38137d = {39, 40, 41, 42, 31, 32};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f38138e = {33, 34, BinaryMemcacheOpcodes.GATK, BinaryMemcacheOpcodes.GATKQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[][] f38139f = {new byte[]{39, 40, 41, 42, 31, 32}, new byte[]{33, 34, BinaryMemcacheOpcodes.GATK, BinaryMemcacheOpcodes.GATKQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ}, new byte[]{27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 19, 20}, new byte[]{21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, 13, 14}, new byte[]{15, 16, 17, 18, 7, 8}, new byte[]{9, 10, 11, 12, 1, 2}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f38140g = {"\rABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001e\ufffbÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8"};

    public static int a(byte[] bArr, byte[] bArr2) {
        int length = 0;
        for (int i3 = 0; i3 < bArr2.length; i3++) {
            int i10 = bArr2[i3] - 1;
            length += (((1 << (5 - (i10 % 6))) & bArr[i10 / 6]) == 0 ? 0 : 1) << ((bArr2.length - i3) - 1);
        }
        return length;
    }

    public static String b(int i3, int i10, byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = i3;
        int i12 = -1;
        int i13 = 0;
        int i14 = 0;
        while (i11 < i3 + i10) {
            char cCharAt = f38140g[i13].charAt(bArr[i11]);
            switch (cCharAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i14 = i13;
                    i13 = cCharAt - 65520;
                    i12 = 1;
                    break;
                case 65525:
                    i12 = 2;
                    i14 = i13;
                    i13 = 0;
                    break;
                case 65526:
                    i12 = 3;
                    i14 = i13;
                    i13 = 0;
                    break;
                case 65527:
                    i12 = -1;
                    i13 = 0;
                    break;
                case 65528:
                    i12 = -1;
                    i13 = 1;
                    break;
                case 65529:
                    i12 = -1;
                    break;
                case 65530:
                default:
                    sb2.append(cCharAt);
                    break;
                case 65531:
                    int i15 = (bArr[i11 + 1] << BinaryMemcacheOpcodes.FLUSHQ) + (bArr[i11 + 2] << 18) + (bArr[i11 + 3] << 12) + (bArr[i11 + 4] << 6);
                    i11 += 5;
                    sb2.append(new DecimalFormat("000000000").format(i15 + bArr[i11]));
                    break;
            }
            int i16 = i12 - 1;
            if (i12 == 0) {
                i13 = i14;
            }
            i11++;
            i12 = i16;
        }
        while (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == 65532) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }
}
