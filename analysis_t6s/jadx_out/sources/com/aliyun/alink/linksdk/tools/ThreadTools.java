package com.aliyun.alink.linksdk.tools;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ThreadTools {
    private static final String TAG = "ThreadTools";
    private static LoopHandler uiThreadHandler = new LoopHandler(Looper.getMainLooper());
    private static ExecutorService executorService = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ALXHDefaultThreadFactory implements ThreadFactory {
        private final ThreadGroup group;
        private final String namePrefix;
        private final AtomicInteger poolNumber;
        private final AtomicInteger threadNumber;

        public ALXHDefaultThreadFactory() {
            AtomicInteger atomicInteger = new AtomicInteger(1);
            this.poolNumber = atomicInteger;
            this.threadNumber = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            this.group = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.namePrefix = "pool-" + atomicInteger.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            Process.setThreadPriority(10);
            return thread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class LoopHandler extends Handler {
        private static final String TAG = "ThreadTools_ThreadTools";

        public LoopHandler(Looper looper) {
            super(looper);
        }

        public void enqueue(Runnable runnable) {
            enqueue(runnable, 0);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            if (message == null || (obj = message.obj) == null || !(obj instanceof Runnable)) {
                return;
            }
            try {
                ((Runnable) obj).run();
            } catch (Exception e10) {
                ALog.e(TAG, "run task error: " + e10.getMessage());
                e10.printStackTrace();
            }
        }

        public void enqueue(Runnable runnable, int i3) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.obj = runnable;
            sendMessageDelayed(messageObtainMessage, i3);
        }
    }

    private static void createThreadPool() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors > 10) {
            executorService = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors + 7, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(15), new ALXHDefaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());
        } else {
            executorService = new ThreadPoolExecutor(iAvailableProcessors, 15, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(15), new ALXHDefaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());
        }
    }

    private static ExecutorService getExecutorService() {
        if (executorService == null) {
            createThreadPool();
        }
        return executorService;
    }

    public static String getProcessName(Context context, int i3) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == i3) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    private static LoopHandler getUIThreadHandler() {
        if (uiThreadHandler == null) {
            uiThreadHandler = new LoopHandler(Looper.myLooper());
        }
        return uiThreadHandler;
    }

    public static boolean isAppBroughtToBackgroundByTask(Application application) {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) application.getSystemService("activity")).getRunningTasks(1);
            if (runningTasks.isEmpty()) {
                return false;
            }
            return !runningTasks.get(0).topActivity.getPackageName().equals(application.getPackageName());
        } catch (Exception unused) {
            return true;
        }
    }

    public static void runOnUiThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        uiThreadHandler.enqueue(runnable);
    }

    public static void submitTask(Runnable runnable, boolean z10) {
        submitTask(runnable, z10, 0);
    }

    public static void submitTask(Runnable runnable, boolean z10, int i3) {
        if (z10) {
            getUIThreadHandler().enqueue(runnable, i3);
        } else {
            getExecutorService().submit(runnable);
        }
    }
}
