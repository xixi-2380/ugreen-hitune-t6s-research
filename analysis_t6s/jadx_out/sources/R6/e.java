package R6;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends J6.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ArrayList f4549s;

    static {
        ArrayList arrayList = new ArrayList();
        f4549s = arrayList;
        arrayList.add(J6.a.c);
        arrayList.add(new a(0, false, "SOCV Config File", 257, 1));
        arrayList.add(new a(2, "OTA Header", ErrorCode.MSP_ERROR_CONFIG_INITIALIZE, 2048, true, 1, false));
        arrayList.add(new a(3, "Secure Boot Loader", ErrorCode.MSP_ERROR_CREATE_HANDLE, 1792, true, 3, false));
        arrayList.add(new a(4, "ROM Patch", ErrorCode.MSP_ERROR_CODING_LIB_NOT_LOAD, 512, true, 3, false));
        arrayList.add(new a(5, "App", ErrorCode.MSP_ERROR_USER_CANCELLED, 768, true, 5, false));
        arrayList.add(new a(6, "DSP System", ErrorCode.MSP_ERROR_INVALID_OPERATION, 1280, true, 515, false));
        arrayList.add(new a(7, "DSP App", ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE, 1538, true, 515, false));
        arrayList.add(new a(8, "DSP Config", 10135, 1040, true, 514, true));
        arrayList.add(new a(9, "App Config", 10134, 1024, true, 2, true));
        arrayList.add(new a(10, "Ext Image 0", ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT, 2304, false, 1, true));
        arrayList.add(new a(11, "Ext Image 1", ErrorCode.MSP_ERROR_BUSY_GRMBUILDING, 2305, false, 1, false));
        arrayList.add(new a(12, "Ext Image 2", ErrorCode.MSP_ERROR_BUSY_LEXUPDATING, 2306, false, 1, false));
        arrayList.add(new a(13, "Ext Image 3", 10139, 2307, false, 1, false));
        arrayList.add(new a(17, "Sys Patch", ErrorCode.MSP_ERROR_BOS_TIMEOUT, 513, false, 3, false));
        arrayList.add(new a(18, "Stack Patch", ErrorCode.MSP_ERROR_GROUP_EMPTY, 514, false, 3, false));
        a aVarE = D0.c.e(arrayList, new a(20, "Framework", ErrorCode.MSP_ERROR_NO_GROUP, 516, false, 1, false));
        aVarE.f4495a = 14;
        aVarE.f4496b = "Factory Image";
        aVarE.c = ErrorCode.MSP_ERROR_INVALID_MEDIA_TYPE;
        aVarE.f4497d = 2560;
        aVarE.f4498e = false;
        aVarE.f4499f = 1;
        aVarE.f4500g = false;
        aVarE.f4501h = false;
        aVarE.f4502i = true;
        arrayList.add(aVarE);
        arrayList.add(J6.a.f2927i);
        arrayList.add(J6.a.j);
        arrayList.add(J6.a.f2923e);
        arrayList.add(J6.a.f2924f);
        arrayList.add(J6.a.f2925g);
        arrayList.add(J6.a.f2926h);
        arrayList.add(J6.a.k);
        arrayList.add(J6.a.f2928l);
        arrayList.add(J6.a.f2929m);
        arrayList.add(J6.a.f2930n);
        arrayList.add(J6.a.f2931o);
        arrayList.add(J6.a.f2932p);
        arrayList.add(J6.a.f2933q);
        arrayList.add(J6.a.f2934r);
    }
}
