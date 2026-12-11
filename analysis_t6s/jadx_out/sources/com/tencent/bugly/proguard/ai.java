package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ai f26438b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ah f26439a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f26440d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f26442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f26443g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<Integer, Long> f26441e = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LinkedBlockingQueue<Runnable> f26444h = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinkedBlockingQueue<Runnable> f26445i = new LinkedBlockingQueue<>();
    private final Object j = new Object();
    private long k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f26446l = 0;
    private final C1428w c = C1428w.a();

    private ai(Context context) {
        this.f26440d = context;
    }

    public static /* synthetic */ int b(ai aiVar) {
        int i3 = aiVar.f26446l - 1;
        aiVar.f26446l = i3;
        return i3;
    }

    public static synchronized ai a(Context context) {
        try {
            if (f26438b == null) {
                f26438b = new ai(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26438b;
    }

    public final boolean b(int i3) {
        if (C1422p.c) {
            al.c("Uploading frequency will not be checked if SDK is in debug mode.", new Object[0]);
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - a(i3);
        al.c("[UploadManager] Time interval is %d seconds since last uploading(ID: %d).", Long.valueOf(jCurrentTimeMillis / 1000), Integer.valueOf(i3));
        if (jCurrentTimeMillis >= 30000) {
            return true;
        }
        al.a("[UploadManager] Data only be uploaded once in %d seconds.", 30L);
        return false;
    }

    public static synchronized ai a() {
        return f26438b;
    }

    public final void a(int i3, bq bqVar, String str, String str2, ah ahVar, long j, boolean z10) {
        try {
            a(new aj(this.f26440d, i3, bqVar.f26643g, ae.a((Object) bqVar), str, str2, ahVar, z10), true, true, j);
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private void b() {
        ak akVarA = ak.a();
        LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<>();
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        synchronized (this.j) {
            try {
                al.c("[UploadManager] Try to poll all upload task need and put them into temp queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                int size = this.f26444h.size();
                int size2 = this.f26445i.size();
                if (size == 0 && size2 == 0) {
                    al.c("[UploadManager] There is no upload task in queue.", new Object[0]);
                    return;
                }
                if (akVarA == null || !akVarA.c()) {
                    size2 = 0;
                }
                a(this.f26444h, linkedBlockingQueue, size);
                a(this.f26445i, linkedBlockingQueue2, size2);
                a(size, linkedBlockingQueue);
                if (size2 > 0) {
                    al.c("[UploadManager] Execute upload tasks of queue which has %d tasks (pid=%d | tid=%d)", Integer.valueOf(size2), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                }
                ak akVarA2 = ak.a();
                if (akVarA2 != null) {
                    akVarA2.a(new M5.e(size2, linkedBlockingQueue2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(int i3, int i10, byte[] bArr, String str, String str2, ah ahVar, boolean z10) {
        try {
            a(new aj(this.f26440d, i3, i10, bArr, str, str2, ahVar, 0, 0, false), z10, false, 0L);
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public final void a(int i3, bq bqVar, String str, String str2, ah ahVar, boolean z10) {
        a(i3, bqVar.f26643g, ae.a((Object) bqVar), str, str2, ahVar, z10);
    }

    public final long a(boolean z10) {
        long jD;
        long jB = ap.b();
        int i3 = z10 ? 5 : 3;
        List<C1430y> listA = this.c.a(i3);
        if (listA != null && listA.size() > 0) {
            jD = 0;
            try {
                C1430y c1430y = listA.get(0);
                if (c1430y.f26773e >= jB) {
                    jD = ap.d(c1430y.f26775g);
                    if (i3 == 3) {
                        this.f26442f = jD;
                    } else {
                        this.f26443g = jD;
                    }
                    listA.remove(c1430y);
                }
            } catch (Throwable th) {
                al.a(th);
            }
            if (listA.size() > 0) {
                this.c.a(listA);
            }
        } else {
            jD = z10 ? this.f26443g : this.f26442f;
        }
        al.c("[UploadManager] Local network consume: %d KB", Long.valueOf(jD / 1024));
        return jD;
    }

    public final synchronized void a(long j, boolean z10) {
        int i3 = z10 ? 5 : 3;
        try {
            C1430y c1430y = new C1430y();
            c1430y.f26771b = i3;
            c1430y.f26773e = ap.b();
            c1430y.c = "";
            c1430y.f26772d = "";
            c1430y.f26775g = ap.c(j);
            this.c.b(i3);
            this.c.a(c1430y);
            if (z10) {
                this.f26443g = j;
            } else {
                this.f26442f = j;
            }
            al.c("[UploadManager] Network total consume: %d KB", Long.valueOf(j / 1024));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(int i3, long j) {
        try {
            if (i3 >= 0) {
                this.f26441e.put(Integer.valueOf(i3), Long.valueOf(j));
                C1430y c1430y = new C1430y();
                c1430y.f26771b = i3;
                c1430y.f26773e = j;
                c1430y.c = "";
                c1430y.f26772d = "";
                c1430y.f26775g = new byte[0];
                this.c.b(i3);
                this.c.a(c1430y);
                al.c("[UploadManager] Uploading(ID:%d) time: %s", Integer.valueOf(i3), ap.a(j));
                return;
            }
            al.e("[UploadManager] Unknown uploading ID: %d", Integer.valueOf(i3));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long a(int i3) {
        try {
            if (i3 >= 0) {
                Long l3 = this.f26441e.get(Integer.valueOf(i3));
                if (l3 != null) {
                    return l3.longValue();
                }
            } else {
                al.e("[UploadManager] Unknown upload ID: %d", Integer.valueOf(i3));
            }
            return 0L;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void a(LinkedBlockingQueue<Runnable> linkedBlockingQueue, LinkedBlockingQueue<Runnable> linkedBlockingQueue2, int i3) {
        for (int i10 = 0; i10 < i3; i10++) {
            Runnable runnablePeek = linkedBlockingQueue.peek();
            if (runnablePeek == null) {
                return;
            }
            try {
                linkedBlockingQueue2.put(runnablePeek);
                linkedBlockingQueue.poll();
            } catch (Throwable th) {
                al.e("[UploadManager] Failed to add upload task to temp urgent queue: %s", th.getMessage());
            }
        }
    }

    private void a(int i3, LinkedBlockingQueue<Runnable> linkedBlockingQueue) {
        ak akVarA = ak.a();
        if (i3 > 0) {
            al.c("[UploadManager] Execute urgent upload tasks of queue which has %d tasks (pid=%d | tid=%d)", Integer.valueOf(i3), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        }
        for (int i10 = 0; i10 < i3; i10++) {
            Runnable runnablePoll = linkedBlockingQueue.poll();
            if (runnablePoll == null) {
                return;
            }
            synchronized (this.j) {
                try {
                    if (this.f26446l >= 2 && akVarA != null) {
                        akVarA.a(runnablePoll);
                    } else {
                        al.a("[UploadManager] Create and start a new thread to execute a upload task: %s", "BUGLY_ASYNC_UPLOAD");
                        if (ap.a(new Ba.m(5, this, runnablePoll), "BUGLY_ASYNC_UPLOAD") != null) {
                            synchronized (this.j) {
                                this.f26446l++;
                            }
                        } else {
                            al.d("[UploadManager] Failed to start a thread to execute asynchronous upload task,will try again next time.", new Object[0]);
                            a(runnablePoll, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private boolean a(Runnable runnable, boolean z10) {
        if (runnable == null) {
            al.a("[UploadManager] Upload task should not be null", new Object[0]);
            return false;
        }
        try {
            al.c("[UploadManager] Add upload task to queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            synchronized (this.j) {
                try {
                    if (z10) {
                        this.f26444h.put(runnable);
                    } else {
                        this.f26445i.put(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (Throwable th2) {
            al.e("[UploadManager] Failed to add upload task to queue: %s", th2.getMessage());
            return false;
        }
    }

    private void a(Runnable runnable, long j) {
        if (runnable == null) {
            al.d("[UploadManager] Upload task should not be null", new Object[0]);
            return;
        }
        al.c("[UploadManager] Execute synchronized upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        Thread threadA = ap.a(runnable, "BUGLY_SYNC_UPLOAD");
        if (threadA == null) {
            al.e("[UploadManager] Failed to start a thread to execute synchronized upload task, add it to queue.", new Object[0]);
            a(runnable, true);
            return;
        }
        try {
            threadA.join(j);
        } catch (Throwable th) {
            al.e("[UploadManager] Failed to join upload synchronized task with message: %s. Add it to queue.", th.getMessage());
            a(runnable, true);
            b();
        }
    }

    private void a(Runnable runnable, boolean z10, boolean z11, long j) {
        al.c("[UploadManager] Add upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        if (z11) {
            a(runnable, j);
        } else {
            a(runnable, z10);
            b();
        }
    }
}
