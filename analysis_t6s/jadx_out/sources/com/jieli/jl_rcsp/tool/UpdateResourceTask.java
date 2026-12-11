package com.jieli.jl_rcsp.tool;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_fatfs.utils.ZipUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.WatchFileContent;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class UpdateResourceTask extends Thread {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f23305n = "UpdateResourceTask";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspWatch f23306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23307b;
    public final OnUpdateResourceCallback c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadStateListener f23308d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23310f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f23312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f23313i;
    public int j;
    public WatchFileContent k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public BaseError f23315m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f23309e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f23311g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f23314l = 0;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class MyProgressListener implements OnFatFileProgressListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23322a;
        public String funcName;
        public int index;
        public String taskPath;

        public MyProgressListener() {
            this.f23322a = MyProgressListener.class.getSimpleName();
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onProgress(float f10) {
            JL_Log.d(UpdateResourceTask.f23305n, this.f23322a, RcspUtil.formatString("(%s) onProgress ---> %.1f.", this.funcName, Float.valueOf(f10)));
            UpdateResourceTask.this.b(this.index, this.taskPath, f10);
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStart(String str) {
            JL_Log.d(UpdateResourceTask.f23305n, this.f23322a, RcspUtil.formatString("(%s) onStart ---> %s.", this.funcName, str));
            UpdateResourceTask.this.b(this.index, this.taskPath, CropImageView.DEFAULT_ASPECT_RATIO);
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStop(int i3) {
            JL_Log.e(UpdateResourceTask.f23305n, this.f23322a, RcspUtil.formatString("(%s) onStop ---> %d.", this.funcName, Integer.valueOf(i3)));
            UpdateResourceTask.this.j = i3;
            if (UpdateResourceTask.this.j == 0) {
                UpdateResourceTask.this.b(this.index, this.taskPath, 100.0f);
            }
            UpdateResourceTask.this.f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Task {
        public static final int OP_CREATE_FILE = 1;
        public static final int OP_REPLACE_FILE = 2;
        public String filePath;
        public long needSize;
        public int op;

        public Task() {
        }
    }

    public UpdateResourceTask(RcspWatch rcspWatch, String str, OnUpdateResourceCallback onUpdateResourceCallback, ThreadStateListener threadStateListener) {
        if (rcspWatch == null) {
            throw new NullPointerException("RcspWatch can not be null.");
        }
        this.f23306a = rcspWatch;
        this.f23307b = str;
        this.c = onUpdateResourceCallback;
        this.f23308d = threadStateListener;
    }

    public static String findFolder(String str, String str2) {
        File[] fileArrListFiles;
        if (str != null && str2 != null) {
            File file = new File(str);
            if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
                return null;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory() && str2.equalsIgnoreCase(file2.getName())) {
                    return file2.getPath();
                }
            }
        }
        return null;
    }

    public final void e() {
        final String strObtainUpdateFilePath = WatchFileUtil.obtainUpdateFilePath(this.f23312h, ".ufw");
        if (strObtainUpdateFilePath == null) {
            if (this.f23306a.isOTAResource()) {
                this.f23306a.writeResourceOTAFlag(true, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.4
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        UpdateResourceTask.this.a(baseError.getSubCode());
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        UpdateResourceTask.this.e();
                    }
                });
                return;
            }
            WatchFileUtil.deleteFile(this.f23307b);
        }
        WatchFileUtil.deleteFile(this.f23312h + File.separator + WatchConstant.RES_DIR_NAME);
        this.f23306a.reLoadFolder(new OnWatchOpCallback<ArrayList<FatFile>>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.5
            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onFailed(BaseError baseError) {
                UpdateResourceTask.this.a(baseError.getSubCode());
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onSuccess(ArrayList<FatFile> arrayList) {
                UpdateResourceTask.this.b(strObtainUpdateFilePath);
            }
        });
    }

    public final void f() {
        synchronized (this.f23309e) {
            try {
                if (this.f23310f) {
                    this.f23309e.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        File file = new File(this.f23313i);
        ArrayList<Task> arrayList = new ArrayList<>();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    Task taskA = a(file2);
                    if (taskA != null) {
                        arrayList.add(taskA);
                    }
                } catch (RuntimeException e10) {
                    a(a(e10));
                    return;
                }
            }
        }
        String str = f23305n;
        JL_Log.i(str, "updateResource", "taskList = " + arrayList.size());
        ArrayList<Task> arrayListB = b(arrayList);
        try {
            if (!a(arrayListB)) {
                a(16897);
                return;
            }
            if (!this.f23306a.isOTAResource()) {
                this.f23306a.writeResourceOTAFlag(false, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.1
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        UpdateResourceTask.this.f23315m = baseError;
                        UpdateResourceTask.this.f();
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        UpdateResourceTask.this.f();
                    }
                });
                d();
                if (!this.f23306a.isOTAResource()) {
                    c(b(), c());
                    return;
                }
            }
            JL_Log.i(str, "updateResource", "size : " + arrayListB.size());
            if (arrayListB.isEmpty()) {
                e();
                return;
            }
            b(this.f23313i, arrayListB.size());
            for (int i3 = 0; i3 < arrayListB.size(); i3++) {
                Task task = arrayListB.get(i3);
                if (this.j != 0) {
                    break;
                }
                JL_Log.i(f23305n, "updateResource", "task >> op = " + task.op + ", filePath = " + task.filePath);
                if (task.op == 2) {
                    MyProgressListener myProgressListener = new MyProgressListener();
                    myProgressListener.index = i3;
                    String str2 = task.filePath;
                    myProgressListener.taskPath = str2;
                    myProgressListener.funcName = "replaceWatchFile";
                    this.f23306a.replaceWatchFile(str2, myProgressListener);
                    if (this.j != 0) {
                        break;
                    }
                    d();
                } else {
                    MyProgressListener myProgressListener2 = new MyProgressListener();
                    myProgressListener2.index = i3;
                    String str3 = task.filePath;
                    myProgressListener2.taskPath = str3;
                    myProgressListener2.funcName = "createWatchFile";
                    this.f23306a.createWatchFile(str3, true, myProgressListener2);
                    if (this.j != 0) {
                        break;
                    }
                    d();
                }
            }
            JL_Log.e(f23305n, "updateResource", "end ---> " + this.j);
            int i10 = this.j;
            if (i10 == 0) {
                e();
            } else {
                a(i10);
            }
        } catch (RuntimeException e11) {
            a(a(e11));
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ThreadStateListener threadStateListener = this.f23308d;
        if (threadStateListener != null) {
            threadStateListener.onStart(getId());
        }
        if (this.f23307b == null) {
            a(5);
            return;
        }
        File file = new File(this.f23307b);
        if (!file.exists()) {
            a(5);
            return;
        }
        this.f23312h = WatchFileUtil.getDirPath(this.f23307b);
        String fileName = WatchFileUtil.getFileName(this.f23307b);
        String str = f23305n;
        JL_Log.i(str, str, o.u(new StringBuilder("dirPath = "), this.f23312h, ", fileName = ", fileName));
        if (fileName.endsWith(".zip")) {
            try {
                ZipUtil.unZipFolder(this.f23307b, this.f23312h);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f23313i = findFolder(this.f23312h, WatchConstant.RES_DIR_NAME);
        } else if (file.isDirectory() && WatchConstant.RES_DIR_NAME.equalsIgnoreCase(fileName)) {
            this.f23313i = this.f23307b;
        }
        String str2 = f23305n;
        JL_Log.i(str2, str2, "targetPath = " + this.f23313i);
        if (this.f23313i != null) {
            g();
            return;
        }
        String strObtainUpdateFilePath = WatchFileUtil.obtainUpdateFilePath(this.f23312h, ".ufw");
        JL_Log.i(str2, str2, "otaFilePath = " + strObtainUpdateFilePath);
        if (strObtainUpdateFilePath == null) {
            a(4);
        } else {
            b(strObtainUpdateFilePath);
        }
    }

    public void stopThread() {
        this.j = 4098;
        f();
    }

    public final String c() {
        BaseError baseError = this.f23315m;
        return baseError == null ? "" : baseError.getMessage();
    }

    public final void d() {
        synchronized (this.f23309e) {
            try {
                if (!this.f23310f) {
                    this.f23310f = true;
                    this.f23309e.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.f23310f = false;
        }
    }

    public final ArrayList<Task> b(ArrayList<Task> arrayList) {
        if (arrayList == null || arrayList.size() <= 1) {
            return arrayList;
        }
        ArrayList<Task> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        for (Task task : arrayList) {
            if (task.op == 2) {
                arrayList2.add(task);
            } else {
                arrayList3.add(task);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    public final void c(int i3, String str) {
        if (TextUtils.isEmpty(str)) {
            str = FatUtil.getFatFsErrorCodeMsg(i3);
        }
        b(i3, str);
    }

    public final Task a(File file) throws RuntimeException {
        byte[] fileData = WatchFileUtil.readFileData(file.getPath());
        if (fileData != null && fileData.length >= 512) {
            FatFile watchFileByPath = this.f23306a.getWatchFileByPath(file.getPath());
            if (watchFileByPath == null) {
                Task task = new Task();
                task.filePath = file.getPath();
                task.needSize = file.length();
                task.op = 1;
                return task;
            }
            this.k = null;
            String str = f23305n;
            JL_Log.d(str, "convertTask", "file path : " + watchFileByPath.getPath());
            this.f23306a.getWatchFileSize(watchFileByPath.getPath(), new OnWatchOpCallback<WatchFileContent>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.2
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.e(UpdateResourceTask.f23305n, "convertTask", "onFailed ---> " + baseError);
                    UpdateResourceTask.this.f23315m = baseError;
                    UpdateResourceTask.this.f();
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(WatchFileContent watchFileContent) {
                    UpdateResourceTask.this.k = watchFileContent;
                    JL_Log.d(UpdateResourceTask.f23305n, "convertTask", "onSuccess ---> " + watchFileContent);
                    UpdateResourceTask.this.f();
                }
            });
            d();
            WatchFileContent watchFileContent = this.k;
            if (watchFileContent != null) {
                short crc = watchFileContent.getCrc();
                long fileSize = this.k.getFileSize();
                short sCRC16 = CryptoUtil.CRC16(fileData, (short) 0);
                JL_Log.i(str, "convertTask", RcspUtil.formatString("SDK calc file crc : %d(0x%X), Device returned file crc : %d(0x%X).", Short.valueOf(sCRC16), Short.valueOf(sCRC16), Short.valueOf(crc), Short.valueOf(crc)));
                if (sCRC16 == crc) {
                    return null;
                }
                Task task2 = new Task();
                task2.filePath = file.getPath();
                task2.needSize = file.length() - fileSize;
                task2.op = 2;
                return task2;
            }
            throw new RuntimeException(String.valueOf(b()));
        }
        JL_Log.e(f23305n, "convertTask", "Invalid File.");
        return null;
    }

    public final int b() {
        BaseError baseError = this.f23315m;
        if (baseError == null) {
            return 12288;
        }
        return baseError.getSubCode();
    }

    public final void b(String str, int i3) {
        if (this.c != null) {
            this.f23311g.post(new b(this, str, i3));
        }
    }

    public final void b(String str) {
        if (this.c != null) {
            this.f23311g.post(new c(this, str, 0));
        }
        ThreadStateListener threadStateListener = this.f23308d;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    public final void b(int i3, String str) {
        JL_Log.w(f23305n, "notifyError", RcspUtil.formatString("code : %d(0x%X), %s.", Integer.valueOf(i3), Integer.valueOf(i3), str));
        WatchFileUtil.deleteFile(WatchFileUtil.obtainUpdateFilePath(this.f23312h, ".ufw"));
        WatchFileUtil.deleteFile(this.f23312h + File.separator + WatchConstant.RES_DIR_NAME);
        if (this.c != null) {
            this.f23311g.post(new b(this, i3, str));
        }
        ThreadStateListener threadStateListener = this.f23308d;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    public final void b(int i3, String str, float f10) {
        if (this.c != null) {
            this.f23311g.post(new d(this, i3, str, f10, 0));
        }
    }

    public final boolean a(ArrayList<Task> arrayList) throws RuntimeException {
        if (arrayList == null || arrayList.isEmpty()) {
            return true;
        }
        this.f23314l = -1L;
        JL_Log.d(f23305n, "hasEnoughSpace", "task size : " + arrayList.size());
        this.f23306a.getWatchSysLeftSize(new OnWatchOpCallback<Long>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.3
            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onFailed(BaseError baseError) {
                JL_Log.e(UpdateResourceTask.f23305n, "hasEnoughSpace", "onFailed ---> " + baseError);
                UpdateResourceTask.this.f23315m = baseError;
                UpdateResourceTask.this.f();
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onSuccess(Long l3) {
                UpdateResourceTask.this.f23314l = l3.longValue();
                JL_Log.d(UpdateResourceTask.f23305n, "hasEnoughSpace", "onSuccess ---> " + UpdateResourceTask.this.f23314l);
                UpdateResourceTask.this.f();
            }
        });
        d();
        long j = this.f23314l;
        if (j != -1) {
            Iterator<Task> it = arrayList.iterator();
            while (it.hasNext()) {
                j -= it.next().needSize;
            }
            boolean z10 = j >= 0;
            JL_Log.e(f23305n, "hasEnoughSpace", "enough space : " + z10 + ", leftSize = " + j);
            return z10;
        }
        throw new RuntimeException(String.valueOf(b()));
    }

    public final int a(RuntimeException runtimeException) {
        if (runtimeException == null) {
            return 12288;
        }
        try {
            if (!TextUtils.isEmpty(runtimeException.getMessage()) && TextUtils.isDigitsOnly(runtimeException.getMessage())) {
                return Integer.parseInt(runtimeException.getMessage());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return 12288;
    }

    public final /* synthetic */ void a(String str, int i3) {
        this.c.onStart(str, i3);
    }

    public final /* synthetic */ void a(String str) {
        this.c.onStop(str);
    }

    public final /* synthetic */ void a(int i3, String str) {
        this.c.onError(i3, str);
    }

    public final /* synthetic */ void a(int i3, String str, float f10) {
        this.c.onProgress(i3, str, f10);
    }

    public final void a(int i3) {
        c(i3, FatUtil.getFatFsErrorCodeMsg(i3));
    }
}
