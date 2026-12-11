package com.aliyun.alink.linksdk.tools;

import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tools.log.ILogDispatcher;
import com.aliyun.alink.linksdk.tools.log.ILogStrategy;
import com.aliyun.alink.linksdk.tools.log.ILogUpload;
import com.aliyun.alink.linksdk.tools.log.LogHelper;
import com.aliyun.alink.linksdk.tools.log.LogStrategyFactory;
import com.aliyun.alink.linksdk.tools.log.LogStrategyType;
import com.aliyun.alink.linksdk.tools.log.LogcatLogStrategy;
import com.aliyun.alink.linksdk.tools.log.TLogHelper;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ALog {
    public static final byte LEVEL_DEBUG = 1;
    public static final byte LEVEL_ERROR = 4;
    public static final byte LEVEL_INFO = 2;
    public static final byte LEVEL_WARNING = 3;
    private static final String LOG_PREFIX = "linksdk_";
    private static final int LOG_PREFIX_LENGTH = 8;
    private static final int MAX_LENGTH = 900;
    private static final int MAX_LOG_TAG_LENGTH = 36;
    private static final String TAG = "ALog";
    private static byte level = 3;
    private static byte uploadLevel = 4;
    private static ILogStrategy logStrategy = new LogcatLogStrategy();
    private static ILogUpload logUpload = null;
    private static LogStrategyType logStrategyType = null;
    private static ILogDispatcher logDispatcher = null;

    public static void d(String str, String str2) {
        log(3, str, str2);
    }

    public static void e(String str, String str2) {
        log(6, str, str2);
    }

    public static byte getLevel() {
        return level;
    }

    public static LogStrategyType getLogStrategyType() {
        return logStrategyType;
    }

    public static ILogUpload getLogUpload() {
        return logUpload;
    }

    public static byte getUploadLevel() {
        return uploadLevel;
    }

    public static void i(String str, String str2) {
        log(4, str, str2);
    }

    public static void llog(byte b10, String str, String str2) {
        if (level + 2 <= b10 && str2 != null) {
            int length = str2.length();
            int i3 = 0;
            while (i3 < length - 900) {
                int i10 = i3 + 900;
                log(b10, str, str2.substring(i3, i10));
                i3 = i10;
            }
            log(b10, str, str2.substring(i3));
        }
    }

    private static void log(int i3, String str, String str2) {
        String strTargetStackTraceMSg;
        ILogStrategy iLogStrategy;
        ILogStrategy iLogStrategy2;
        ILogDispatcher iLogDispatcher = logDispatcher;
        if (iLogDispatcher != null) {
            iLogDispatcher.log(i3, str, str2);
        }
        if (level + 2 > i3) {
            return;
        }
        TLogHelper.printToTLog(i3, str, str2);
        if (6 < i3) {
            i3 = 6;
        }
        if (3 > i3) {
            i3 = 3;
        }
        if (str == null) {
            LogHelper.print(i3, str, str2);
            return;
        }
        if (!str.startsWith("AWSS-")) {
            if (i3 < uploadLevel || (iLogStrategy2 = logStrategy) == null || !iLogStrategy2.isSupport() || !str.toLowerCase().contains("performancetag".toLowerCase())) {
                LogHelper.print(i3, str, str2);
                return;
            } else {
                logStrategy.log(i3, "android-".concat(str), str2);
                LogHelper.print(i3, str, str2);
                return;
            }
        }
        try {
            strTargetStackTraceMSg = LogHelper.targetStackTraceMSg();
            try {
                if (str.length() + strTargetStackTraceMSg.length() > 36) {
                    strTargetStackTraceMSg = str.substring(0, 36 - strTargetStackTraceMSg.length()) + strTargetStackTraceMSg;
                } else {
                    strTargetStackTraceMSg = str.concat(strTargetStackTraceMSg);
                }
                if (i3 >= uploadLevel + 2 && (iLogStrategy = logStrategy) != null && iLogStrategy.isSupport() && str.startsWith("AWSS-")) {
                    logStrategy.log(i3, strTargetStackTraceMSg, str2);
                    if (logStrategy instanceof LogcatLogStrategy) {
                        return;
                    }
                    LogHelper.print(i3, str, str2);
                    return;
                }
            } catch (Exception unused) {
                LogHelper.print(5, str, str2);
            }
        } catch (Exception unused2) {
            strTargetStackTraceMSg = null;
        }
        LogHelper.print(i3, strTargetStackTraceMSg, str2);
    }

    public static String makeLogTag(String str) {
        int length = str.length();
        int i3 = LOG_PREFIX_LENGTH;
        if (length <= 36 - i3) {
            return LOG_PREFIX.concat(str);
        }
        return LOG_PREFIX + str.substring(0, 35 - i3);
    }

    public static void setLevel(byte b10) {
        level = b10;
    }

    public static void setLogDispatcher(ILogDispatcher iLogDispatcher) {
        logDispatcher = iLogDispatcher;
    }

    public static void setLogStrategyType(LogStrategyType logStrategyType2) {
        if (logStrategyType2 == null) {
            throw new RuntimeException("LogStrategyType cannot be null.");
        }
        Log.d(TAG, "setLogStrategyType type:" + logStrategyType2);
        logStrategyType = logStrategyType2;
        logStrategy = LogStrategyFactory.getInstance().createStrategy(logStrategyType);
    }

    public static void setLogUpload(ILogUpload iLogUpload) {
        Log.d(TAG, "setLogUpload upload:" + iLogUpload);
        logUpload = iLogUpload;
    }

    public static void setUploadLevel(byte b10) {
        B.i(b10, "setUploadLevel uploadLevel:", TAG);
        if (b10 < 2) {
            b10 = 2;
        }
        uploadLevel = b10;
    }

    public static void w(String str, String str2) {
        log(5, str, str2);
    }

    public static void e(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        if (str2 == null) {
            str2 = "";
        }
        log(6, str, o.u(sb2, str2, " ERROR: ", str3));
    }

    public static String makeLogTag(Class cls) {
        return makeLogTag(cls.getSimpleName());
    }

    public static void e(String str, String str2, Exception exc) {
        if (exc != null) {
            StringBuilder sb2 = new StringBuilder();
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(" EXCEPTION: ");
            sb2.append(exc.getMessage());
            log(6, str, sb2.toString());
            exc.printStackTrace();
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        if (str2 == null) {
            str2 = "";
        }
        log(6, str, d1.p(str2, " EXCEPTION: unknown", sb3));
    }
}
