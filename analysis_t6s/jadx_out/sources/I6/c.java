package I6;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends J6.b {
    public static final ArrayList c;

    static {
        ArrayList arrayList = new ArrayList();
        c = arrayList;
        arrayList.add(new R6.a(1, "System Config", 256));
        arrayList.add(new R6.a(0, "SOCV Config", 257));
        arrayList.add(new R6.a(2, "OTA Header", ErrorCode.MSP_ERROR_CONFIG_INITIALIZE, 2048, true, 1, false));
        arrayList.add(new R6.a(3, "Secure Boot Loader", ErrorCode.MSP_ERROR_CREATE_HANDLE, 1792, true, 3, false));
        arrayList.add(new R6.a(4, "ROM Patch", ErrorCode.MSP_ERROR_CODING_LIB_NOT_LOAD, 512, true, 3, false));
        arrayList.add(new R6.a(5, "App", ErrorCode.MSP_ERROR_USER_CANCELLED, 768, true, 3, false));
        arrayList.add(new R6.a(6, "App Data 1", ErrorCode.MSP_ERROR_INVALID_OPERATION, 2305, true, 3, false));
        arrayList.add(new R6.a(7, "App Data 2", ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE, 2306, true, 3, false));
        arrayList.add(new R6.a(8, "App Data 3", 10134, 2307, true, 3, false));
        arrayList.add(new R6.a(9, "App Data 4", 10135, 2308, true, 3, false));
        arrayList.add(new R6.a(10, "App Data 5", ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT, 2309, true, 3, false));
        arrayList.add(new R6.a(11, "App Data 6", ErrorCode.MSP_ERROR_BUSY_GRMBUILDING, 2310, true, 3, false));
        arrayList.add(new R6.a(12, "Upper Stack", ErrorCode.MSP_ERROR_BUSY_LEXUPDATING, 2560, true, 3, false));
        arrayList.add(new R6.a(13, "Stack Patch", 10139, 515, true, 3, false));
        arrayList.add(new R6.a(14, "User Data 1", 65534, 61441, true, 3, false));
        arrayList.add(new R6.a(15, "User Data 2", Utf8.REPLACEMENT_CODE_POINT, 61442, true, 3, false));
        arrayList.add(new R6.a(16, "MP RF Test", 513));
        arrayList.add(new R6.a(17, "Factory Code", -1, 2816, true, 3, false));
    }
}
