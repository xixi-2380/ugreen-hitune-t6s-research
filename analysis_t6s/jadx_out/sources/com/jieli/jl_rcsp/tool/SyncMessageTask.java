package com.jieli.jl_rcsp.tool;

import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.NotificationMsg;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd;
import com.jieli.jl_rcsp.model.device.MessageInfo;
import com.jieli.jl_rcsp.task.SimpleTaskListener;
import com.jieli.jl_rcsp.task.smallfile.AddFileTask;
import com.jieli.jl_rcsp.task.smallfile.DeleteFileTask;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SyncMessageTask extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f23284i = "SyncMessageTask";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f23285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue<SyncTask> f23286b;
    public final ThreadStateListener c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f23287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f23288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<String, Short> f23291h;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final NotificationMsg f23304b;
        public final OnWatchOpCallback<Boolean> c;

        public SyncTask(int i3, NotificationMsg notificationMsg, OnWatchOpCallback<Boolean> onWatchOpCallback) {
            this.f23303a = i3;
            this.f23304b = notificationMsg;
            this.c = onWatchOpCallback;
        }

        public OnWatchOpCallback<Boolean> getCallback() {
            return this.c;
        }

        public NotificationMsg getMessage() {
            return this.f23304b;
        }

        public int getTaskOp() {
            return this.f23303a;
        }

        public String toString() {
            return "SyncTask{taskOp=" + this.f23303a + ", message=" + this.f23304b + ", callback=" + this.c + '}';
        }
    }

    public SyncMessageTask(RcspOpImpl rcspOpImpl, ThreadStateListener threadStateListener) {
        super(f23284i);
        this.f23286b = new LinkedBlockingQueue<>();
        this.f23291h = new HashMap();
        if (rcspOpImpl == null) {
            throw new NullPointerException("RcspOpImpl can not be null.");
        }
        this.f23285a = rcspOpImpl;
        this.c = threadStateListener;
    }

    public final void b(final NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (notificationMsg == null) {
            return;
        }
        if (this.f23285a.getDeviceInfo() == null) {
            this.f23286b.clear();
            return;
        }
        this.f23290g = true;
        final AddFileTask addFileTask = new AddFileTask(this.f23285a, new AddFileTask.Param((byte) 6, new MessageInfo(notificationMsg.getAppName(), notificationMsg.getFlag(), notificationMsg.getTitle(), notificationMsg.getContent(), notificationMsg.getTime()).beanToData()));
        addFileTask.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.4
            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i3) {
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(4098, B.b(i3, "User cancel. reason : ")));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i3, String str) {
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(i3, str));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() {
                SyncMessageTask syncMessageTask = SyncMessageTask.this;
                syncMessageTask.a(syncMessageTask.a(notificationMsg.getAppName(), notificationMsg.getTime()), addFileTask.getFile().f23258id);
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        });
        addFileTask.start();
        if (this.f23290g) {
            b();
        }
    }

    public final void c(NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (this.f23285a.getDeviceInfo() == null) {
            this.f23286b.clear();
            return;
        }
        this.f23290g = true;
        RcspOpImpl rcspOpImpl = this.f23285a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildRemoveMessageCmd(new PushInfoDataToDeviceCmd.RemoveMsg(notificationMsg.getAppName(), notificationMsg.getTime())), new BooleanRcspActionCallback("removeMessage", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.3
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                JL_Log.e(SyncMessageTask.f23284i, "removeMessage", "onFailed ---> " + baseError);
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        }));
        if (this.f23290g) {
            b();
        }
    }

    public final void d(NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (notificationMsg == null) {
            return;
        }
        if (this.f23285a.getDeviceInfo() == null) {
            this.f23286b.clear();
            return;
        }
        final String strA = a(notificationMsg.getAppName(), notificationMsg.getTime());
        Short shA = a(strA);
        JL_Log.d(f23284i, "removeMessageBySFT", "key = " + strA + ", id = " + shA);
        if (shA == null) {
            return;
        }
        this.f23290g = true;
        DeleteFileTask deleteFileTask = new DeleteFileTask(this.f23285a, new DeleteFileTask.Param((byte) 6, shA.shortValue()));
        deleteFileTask.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.5
            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i3) {
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(4098, B.b(i3, "Cancel operation. reason : ")));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i3, String str) {
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(i3, str));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() {
                SyncMessageTask.this.b(strA);
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        });
        deleteFileTask.start();
        if (this.f23290g) {
            b();
        }
    }

    public void exit() {
        this.f23287d = false;
        c();
    }

    public boolean isRunning() {
        return this.f23287d;
    }

    public void putNotification(SyncTask syncTask) {
        if (this.f23285a.isRcspInit()) {
            try {
                this.f23286b.put(syncTask);
                if (this.f23288e) {
                    this.f23288e = false;
                    c();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f23287d = true;
        ThreadStateListener threadStateListener = this.c;
        if (threadStateListener != null) {
            threadStateListener.onStart(getId());
        }
        synchronized (this.f23286b) {
            while (this.f23287d) {
                try {
                    this.f23288e = this.f23286b.isEmpty();
                    if (this.f23288e) {
                        b();
                    } else {
                        SyncTask syncTaskPoll = this.f23286b.poll();
                        if (!this.f23285a.isRcspInit()) {
                            this.f23286b.clear();
                            this.f23287d = false;
                            return;
                        } else if (syncTaskPoll != null) {
                            if (syncTaskPoll.getTaskOp() == 0) {
                                if (this.f23285a.getDeviceInfo().isContactsTransferBySmallFile()) {
                                    b(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                                } else {
                                    a(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                                }
                            } else if (this.f23285a.getDeviceInfo().isContactsTransferBySmallFile()) {
                                d(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                            } else {
                                c(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f23286b.clear();
            this.f23291h.clear();
            this.f23287d = false;
            this.f23288e = false;
            this.f23290g = false;
            ThreadStateListener threadStateListener2 = this.c;
            if (threadStateListener2 != null) {
                threadStateListener2.onFinish(getId());
            }
            String str = f23284i;
            JL_Log.w(str, str, "thread end");
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
    }

    public final void a(NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        byte[] bArr;
        if (notificationMsg == null) {
            return;
        }
        if (this.f23285a.getDeviceInfo() == null) {
            this.f23286b.clear();
            return;
        }
        JL_Log.i(f23284i, "pushMessageInfo", "" + notificationMsg);
        byte[] bArrBeanToData = new MessageInfo(notificationMsg.getAppName(), notificationMsg.getFlag(), notificationMsg.getTitle(), notificationMsg.getContent(), notificationMsg.getTime()).beanToData();
        if (bArrBeanToData.length > 240) {
            int length = bArrBeanToData.length / 240;
            if (bArrBeanToData.length % 240 != 0) {
                length++;
            }
            int length2 = 0;
            for (final int i3 = length - 1; i3 >= 0; i3--) {
                int length3 = bArrBeanToData.length - length2;
                if (length3 <= 0) {
                    return;
                }
                if (length3 > 240) {
                    bArr = new byte[240];
                } else {
                    bArr = new byte[length3];
                }
                System.arraycopy(bArrBeanToData, length2, bArr, 0, bArr.length);
                length2 += bArr.length;
                a(i3, bArr, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.1
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                        if (onWatchOpCallback2 != null) {
                            onWatchOpCallback2.onFailed(baseError);
                        }
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        OnWatchOpCallback onWatchOpCallback2;
                        if (i3 != 0 || (onWatchOpCallback2 = onWatchOpCallback) == null) {
                            return;
                        }
                        onWatchOpCallback2.onSuccess(Boolean.TRUE);
                    }
                });
            }
            return;
        }
        a(0, bArrBeanToData, onWatchOpCallback);
    }

    public final void c() {
        synchronized (this.f23286b) {
            try {
                if (this.f23289f) {
                    this.f23286b.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f23286b) {
            try {
                if (!this.f23289f) {
                    this.f23289f = true;
                    this.f23286b.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.f23289f = false;
        }
    }

    public final void b(String str) {
        if (str != null) {
            this.f23291h.remove(str);
        }
    }

    public final void a(int i3, byte[] bArr, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        PushInfoDataToDeviceCmd.MessageData messageData = new PushInfoDataToDeviceCmd.MessageData(i3, bArr);
        this.f23290g = true;
        RcspOpImpl rcspOpImpl = this.f23285a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildPushMessageInfoCmd(messageData), new BooleanRcspActionCallback("pushMessageInfo", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.2
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                JL_Log.e(SyncMessageTask.f23284i, "pushMessageInfo", "onFailed ---> " + baseError);
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                JL_Log.d(SyncMessageTask.f23284i, "pushMessageInfo", "" + bool);
                SyncMessageTask.this.f23290g = false;
                SyncMessageTask.this.c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        }));
        if (this.f23290g) {
            b();
        }
    }

    public final String a(String str, long j) {
        return str + "_" + j;
    }

    public final void a(String str, short s10) {
        if (str != null) {
            this.f23291h.put(str, Short.valueOf(s10));
        }
    }

    public final Short a(String str) {
        if (str == null) {
            return null;
        }
        return this.f23291h.get(str);
    }
}
