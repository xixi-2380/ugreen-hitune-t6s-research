package com.jieli.bluetooth_connect.util;

import D0.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.pro.az;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class JL_Log {
    private static final String DIR_LOGCAT = "logcat";
    public static final int LEVEL_DEBUG = 2;
    public static final int LEVEL_ERROR = 5;
    public static final int LEVEL_INFO = 3;
    public static final int LEVEL_VERBOSE = 1;
    public static final int LEVEL_WARN = 4;
    public static int LOG_FILE_SIZE_LIMIT = 62914560;
    public static int SAVE_LOG_LEVEL = 1;
    private static final String TAG_PREFIX = "bt:";
    private static boolean isLog = true;
    private static boolean isSaveLogFile = false;
    private static ILogOutput logOutput;

    @SuppressLint({"StaticFieldLeak"})
    private static Context mContext;

    @SuppressLint({"StaticFieldLeak"})
    private static SaveLogFileThread mSaveLogFileThread;
    private static String saveLogFilePath;

    @SuppressLint({"ConstantLocale"})
    private static final SimpleDateFormat yyyyMMdd_HHmmssSSS = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.ENGLISH);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ILogOutput {
        void output(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface LogLevel {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SaveLogFileThread extends Thread {
        private long fileSize;
        private volatile boolean isSaving;
        private volatile boolean isWaiting;
        private final Context mContext;
        private FileOutputStream mLogFileOutputStream;
        private final LinkedBlockingQueue<byte[]> mQueue;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.mQueue = new LinkedBlockingQueue<>();
            this.mContext = context;
        }

        private boolean createFile(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.saveLogFilePath)) {
                String unused = JL_Log.saveLogFilePath = JL_Log.getSaveLogPath(context);
            }
            try {
                this.mLogFileOutputStream = new FileOutputStream(JL_Log.saveLogFilePath + "/bluetooth_log_app_" + JL_Log.currentTimeString() + ".txt", true);
                this.fileSize = 0L;
                return true;
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        private void wakeupSaveThread() {
            if (this.isWaiting) {
                synchronized (this.mQueue) {
                    this.mQueue.notify();
                }
            }
        }

        public void addLog(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.mQueue.put(bArr);
                    wakeupSaveThread();
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.isSaving = false;
            wakeupSaveThread();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            this.isSaving = createFile(this.mContext);
            synchronized (this.mQueue) {
                while (this.isSaving) {
                    if (this.mQueue.isEmpty()) {
                        this.isWaiting = true;
                        try {
                            this.mQueue.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        this.isWaiting = false;
                        byte[] bArrPoll = this.mQueue.poll();
                        if (bArrPoll != null && (fileOutputStream = this.mLogFileOutputStream) != null) {
                            try {
                                fileOutputStream.write(bArrPoll);
                                this.fileSize += (long) bArrPoll.length;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            if (this.fileSize >= JL_Log.LOG_FILE_SIZE_LIMIT) {
                                try {
                                    this.mLogFileOutputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                                this.isSaving = createFile(this.mContext);
                                break;
                            }
                        }
                    }
                }
            }
            this.isSaving = false;
            this.isWaiting = false;
            this.mQueue.clear();
            FileOutputStream fileOutputStream2 = this.mLogFileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                this.mLogFileOutputStream = null;
            }
            SaveLogFileThread unused = JL_Log.mSaveLogFileThread = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.fileSize = 0L;
            this.isSaving = this.mContext != null;
            super.start();
        }
    }

    public static void addLogOutput(String str) {
        if (isSaveLogFile) {
            if (mSaveLogFileThread == null) {
                openLogFileStream(mContext);
                SystemClock.sleep(20L);
            }
            mSaveLogFileThread.addLog(str.getBytes());
        }
    }

    private static void closeLogFile() {
        SaveLogFileThread saveLogFileThread = mSaveLogFileThread;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            mSaveLogFileThread = null;
        }
    }

    public static String createFilePath(Context context, String... strArr) {
        File externalFilesDir;
        if (context == null || strArr == null || strArr.length == 0 || (externalFilesDir = context.getExternalFilesDir(null)) == null || !externalFilesDir.exists()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(externalFilesDir.getPath());
        if (sb2.toString().endsWith("/")) {
            sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf("/")));
        }
        for (String str : strArr) {
            sb2.append("/");
            sb2.append(str);
            File file = new File(sb2.toString());
            if ((!file.exists() || file.isFile()) && !file.mkdir()) {
                w("jieli", "createFilePath", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String currentTimeString() {
        return yyyyMMdd_HHmmssSSS.format(Calendar.getInstance().getTime());
    }

    public static void d(String str, String str2) {
        logFormat(2, str, str2);
    }

    public static void e(String str, String str2) {
        logFormat(5, str, str2);
    }

    private static String formatLog(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        c.C(sb2, currentTimeString(), "   ", str, "   ");
        if (str2 == null) {
            str2 = TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        sb2.append(str2);
        sb2.append(" :  ");
        if (str3 == null) {
            str3 = TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        return d1.p(str3, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, sb2);
    }

    private static String formatMethod(String str, String str2) {
        Locale locale = Locale.ENGLISH;
        return d.h("[", str, "] >>> ", str2);
    }

    private static String formatTag(String str) {
        return c.k(TAG_PREFIX, str);
    }

    private static String getLevelString(int i3) {
        if (i3 == 1) {
            return az.aE;
        }
        if (i3 == 2) {
            return LinkFormat.DOMAIN;
        }
        if (i3 == 3) {
            return az.aC;
        }
        if (i3 != 4) {
            return i3 != 5 ? "" : "e";
        }
        return "w";
    }

    public static boolean getSaveLogFile() {
        return isSaveLogFile;
    }

    public static String getSaveLogPath(Context context) {
        return createFilePath(context, "logcat");
    }

    public static void i(String str, String str2) {
        logFormat(3, str, str2);
    }

    public static boolean isLog() {
        return isLog;
    }

    private static void logFormat(int i3, String str, String str2) {
        String tag = formatTag(str);
        if (isLog) {
            if (i3 == 1) {
                Log.v(tag, str2);
            } else if (i3 == 2) {
                Log.d(tag, str2);
            } else if (i3 == 3) {
                Log.i(tag, str2);
            } else if (i3 == 4) {
                Log.w(tag, str2);
            } else if (i3 != 5) {
                return;
            } else {
                Log.e(tag, str2);
            }
        }
        saveLogInFile(i3, tag, str2);
    }

    private static void openLogFileStream(Context context) {
        SaveLogFileThread saveLogFileThread = mSaveLogFileThread;
        if (saveLogFileThread == null || !saveLogFileThread.isSaving) {
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(context);
            mSaveLogFileThread = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }

    private static void saveLogInFile(int i3, String str, String str2) {
        String log = formatLog(getLevelString(i3), str, str2);
        ILogOutput iLogOutput = logOutput;
        if (iLogOutput != null) {
            iLogOutput.output(log);
        } else {
            if (i3 < SAVE_LOG_LEVEL) {
                return;
            }
            addLogOutput(log);
        }
    }

    public static void setIsSaveLogFile(boolean z10, Context context) {
        isSaveLogFile = z10;
        if (z10) {
            mContext = context;
            openLogFileStream(context);
        } else {
            mContext = null;
            closeLogFile();
        }
    }

    public static void setLog(boolean z10) {
        isLog = z10;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        logOutput = iLogOutput;
    }

    public static void v(String str, String str2) {
        logFormat(1, str, str2);
    }

    public static void w(String str, String str2) {
        logFormat(4, str, str2);
    }

    public static void d(String str, String str2, String str3) {
        d(str, formatMethod(str2, str3));
    }

    public static void e(String str, String str2, String str3) {
        e(str, formatMethod(str2, str3));
    }

    public static void i(String str, String str2, String str3) {
        i(str, formatMethod(str2, str3));
    }

    public static void v(String str, String str2, String str3) {
        v(str, formatMethod(str2, str3));
    }

    public static void w(String str, String str2, String str3) {
        w(str, formatMethod(str2, str3));
    }
}
