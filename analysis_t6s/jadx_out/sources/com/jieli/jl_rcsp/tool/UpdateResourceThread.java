package com.jieli.jl_rcsp.tool;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_fatfs.utils.ZipUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.jieli.jl_rcsp.watch.fatfs.FatFsWatch;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class UpdateResourceThread extends Thread {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f23324n = "UpdateResourceThread";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23326b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FatFsWatch f23327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FatFileSystem f23328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f23329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f23330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f23331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final OnUpdateResourceCallback f23332i;
    public final ThreadStateListener j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public BaseError f23334m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23325a = new Object();
    public final Handler k = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class UpdateTask {
        public static final int OP_CREATE_FILE = 1;
        public static final int OP_REPLACE_FILE = 2;
        public String filePath;
        public long fileSize;
        public int op;

        public UpdateTask() {
        }
    }

    public UpdateResourceThread(FatFsWatch fatFsWatch, String str, OnUpdateResourceCallback onUpdateResourceCallback, ThreadStateListener threadStateListener) {
        if (fatFsWatch == null) {
            throw new NullPointerException("FatFsWatch can not be null.");
        }
        this.f23327d = fatFsWatch;
        this.f23328e = fatFsWatch.getWatchSystem();
        this.f23329f = str;
        this.f23332i = onUpdateResourceCallback;
        this.j = threadStateListener;
    }

    public final long d() {
        FatFileSystem fatFileSystem = this.f23328e;
        if (fatFileSystem == null) {
            return 0L;
        }
        return ((long) fatFileSystem.getFreeSize()) * 4096;
    }

    public final void e() {
        synchronized (this.f23325a) {
            try {
                if (!this.f23326b) {
                    this.f23326b = true;
                    this.f23325a.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.f23326b = false;
        }
    }

    public final void f() {
        String strObtainUpdateFilePath = WatchFileUtil.obtainUpdateFilePath(this.f23330g, ".ufw");
        if (strObtainUpdateFilePath == null) {
            if (this.f23327d.isOTAResource()) {
                this.f23327d.writeResourceOTAFlag(true, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.5
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        UpdateResourceThread.this.a(baseError.getSubCode(), baseError.getMessage(), false);
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        UpdateResourceThread.this.f();
                    }
                });
                return;
            } else {
                if (this.f23333l) {
                    this.f23327d.jumpToUpdateResource(true, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.6
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            UpdateResourceThread.this.a(baseError.getSubCode(), baseError.getMessage(), false);
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(Boolean bool) {
                            UpdateResourceThread.this.f();
                        }
                    });
                    return;
                }
                WatchFileUtil.deleteFile(this.f23329f);
            }
        }
        WatchFileUtil.deleteFile(this.f23330g + "/res.ori");
        b(strObtainUpdateFilePath);
    }

    public final void g() {
        synchronized (this.f23325a) {
            try {
                if (this.f23326b) {
                    this.f23325a.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        File file = new File(this.f23331h);
        ArrayList<UpdateTask> arrayList = new ArrayList<>();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    UpdateTask updateTaskA = a(file2);
                    if (updateTaskA != null) {
                        arrayList.add(updateTaskA);
                    }
                } catch (RuntimeException e10) {
                    a(a(e10), true);
                    return;
                }
            }
        }
        ArrayList<UpdateTask> arrayListA = a(arrayList);
        if (!a((List<UpdateTask>) arrayListA)) {
            a(16897, true);
            return;
        }
        synchronized (this.f23325a) {
            try {
                String str = f23324n;
                JL_Log.i(str, "updateResource", "isOTAResource = " + this.f23327d.isOTAResource());
                if (!this.f23327d.isOTAResource()) {
                    this.f23327d.writeResourceOTAFlag(false, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.1
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            UpdateResourceThread.this.f23334m = baseError;
                            UpdateResourceThread.this.g();
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(Boolean bool) {
                            UpdateResourceThread.this.g();
                        }
                    });
                    e();
                    if (!this.f23327d.isOTAResource()) {
                        a(b(), c(), false);
                        return;
                    }
                }
                this.f23327d.jumpToUpdateResource(false, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.2
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        UpdateResourceThread.this.f23333l = false;
                        UpdateResourceThread.this.f23334m = baseError;
                        UpdateResourceThread.this.g();
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        UpdateResourceThread.this.f23333l = bool.booleanValue();
                        UpdateResourceThread.this.g();
                    }
                });
                e();
                if (!this.f23333l) {
                    a(b(), c(), false);
                    return;
                }
                JL_Log.i(str, "updateResource", "task size : " + arrayListA.size());
                if (arrayListA.isEmpty()) {
                    f();
                    return;
                }
                b(this.f23331h, arrayListA.size());
                for (final int i3 = 0; i3 < arrayListA.size(); i3++) {
                    final UpdateTask updateTask = arrayListA.get(i3);
                    if (this.c != 0) {
                        break;
                    }
                    int i10 = updateTask.op;
                    if (i10 != 1) {
                        if (i10 != 2) {
                            continue;
                        } else {
                            FatFileSystem fatFileSystem = this.f23328e;
                            if (fatFileSystem == null) {
                                this.c = 22;
                                JL_Log.i(f23324n, "updateResource", "replaceFatFile ---> updateResult : 2");
                                break;
                            }
                            fatFileSystem.replaceFatFile(updateTask.filePath, new OnFatFileProgressListener() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.4
                                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                                public void onProgress(float f10) {
                                    JL_Log.i(UpdateResourceThread.f23324n, "updateResource", "replaceFatFile ---> onProgress : " + f10);
                                    UpdateResourceThread.this.b(i3, updateTask.filePath, f10);
                                }

                                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                                public void onStart(String str2) {
                                    JL_Log.i(UpdateResourceThread.f23324n, "updateResource", "replaceFatFile ---> onStart : " + str2);
                                    UpdateResourceThread.this.b(i3, updateTask.filePath, CropImageView.DEFAULT_ASPECT_RATIO);
                                }

                                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                                public void onStop(int i11) {
                                    JL_Log.e(UpdateResourceThread.f23324n, "updateResource", "replaceFatFile ---> onStop : " + i11);
                                    UpdateResourceThread.this.c = i11;
                                    if (UpdateResourceThread.this.c == 0) {
                                        UpdateResourceThread.this.b(i3, updateTask.filePath, 100.0f);
                                    }
                                    UpdateResourceThread.this.g();
                                }
                            });
                            if (this.c != 0) {
                                break;
                            }
                            String str2 = f23324n;
                            JL_Log.e(str2, "updateResource", "replaceFatFile ---> lock >> ");
                            e();
                            JL_Log.e(str2, "updateResource", "replaceFatFile ---> unlock >> ");
                        }
                    } else {
                        if (this.f23328e == null) {
                            this.c = 22;
                            JL_Log.i(f23324n, "updateResource", "createFatFile ---> updateResult : 2");
                            break;
                        }
                        String str3 = f23324n;
                        JL_Log.i(str3, "updateResource", "createFatFile ---> filePath : " + updateTask.filePath);
                        this.f23328e.createFatFile(updateTask.filePath, true, new OnFatFileProgressListener() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.3
                            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                            public void onProgress(float f10) {
                                JL_Log.i(UpdateResourceThread.f23324n, "updateResource", "createFatFile ---> onProgress : " + f10);
                                UpdateResourceThread.this.b(i3, updateTask.filePath, f10);
                            }

                            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                            public void onStart(String str4) {
                                JL_Log.i(UpdateResourceThread.f23324n, "updateResource", "createFatFile ---> onStart : " + str4);
                                UpdateResourceThread.this.b(i3, str4, CropImageView.DEFAULT_ASPECT_RATIO);
                            }

                            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                            public void onStop(int i11) {
                                JL_Log.e(UpdateResourceThread.f23324n, "updateResource", "createFatFile ---> onStop : " + i11);
                                UpdateResourceThread.this.c = i11;
                                if (i11 == 0) {
                                    UpdateResourceThread.this.b(i3, updateTask.filePath, 100.0f);
                                }
                                UpdateResourceThread.this.g();
                            }
                        });
                        if (this.c != 0) {
                            break;
                        }
                        JL_Log.w(str3, "updateResource", "createFatFile ---> lock... >> ");
                        e();
                        JL_Log.w(str3, "updateResource", "createFatFile ---> unlock... >> ");
                    }
                }
                JL_Log.e(f23324n, "updateResource", "end >> " + this.c);
                int i11 = this.c;
                if (i11 == 0) {
                    f();
                } else {
                    a(i11, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ThreadStateListener threadStateListener = this.j;
        if (threadStateListener != null) {
            threadStateListener.onStart(getId());
        }
        if (this.f23329f == null) {
            a(5);
            return;
        }
        File file = new File(this.f23329f);
        if (!file.exists()) {
            a(5);
            return;
        }
        this.f23330g = WatchFileUtil.getDirPath(this.f23329f);
        String fileName = WatchFileUtil.getFileName(this.f23329f);
        String str = f23324n;
        JL_Log.i(str, str, o.u(new StringBuilder("dirPath = "), this.f23330g, ", fileName = ", fileName));
        if (fileName.endsWith(".zip")) {
            try {
                ZipUtil.unZipFolder(this.f23329f, this.f23330g);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f23331h = UpdateResourceTask.findFolder(this.f23330g, WatchConstant.RES_DIR_NAME);
        } else if (file.isDirectory() && WatchConstant.RES_DIR_NAME.equalsIgnoreCase(fileName)) {
            this.f23331h = this.f23329f;
        }
        String str2 = f23324n;
        JL_Log.i(str2, str2, "targetPath = " + this.f23331h);
        if (this.f23331h != null) {
            h();
            return;
        }
        String strObtainUpdateFilePath = WatchFileUtil.obtainUpdateFilePath(this.f23330g, ".ufw");
        JL_Log.i(str2, str2, "otaFilePath = " + strObtainUpdateFilePath);
        if (strObtainUpdateFilePath == null) {
            a(4);
        } else {
            b(strObtainUpdateFilePath);
        }
    }

    public void stopThread() {
        this.c = 28;
        g();
    }

    public final void b(String str, int i3) {
        if (this.f23332i != null) {
            this.k.post(new e(this, str, i3));
        }
    }

    public final String c() {
        BaseError baseError = this.f23334m;
        return baseError == null ? "" : baseError.getMessage();
    }

    public final void b(String str) {
        if (this.f23332i != null) {
            this.k.post(new c(this, str, 1));
        }
        ThreadStateListener threadStateListener = this.j;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    public final void b(int i3, String str) {
        JL_Log.w(f23324n, "notifyError", RcspUtil.formatString("code : %d(0x%X), %s.", Integer.valueOf(i3), Integer.valueOf(i3), str));
        WatchFileUtil.deleteFile(WatchFileUtil.obtainUpdateFilePath(this.f23330g, ".ufw"));
        WatchFileUtil.deleteFile(this.f23330g + File.separator + WatchConstant.RES_DIR_NAME);
        if (this.f23332i != null) {
            this.k.post(new e(this, i3, str));
        }
        ThreadStateListener threadStateListener = this.j;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    public final /* synthetic */ void a(String str, int i3) {
        this.f23332i.onStart(str, i3);
    }

    public final /* synthetic */ void a(String str) {
        this.f23332i.onStop(str);
    }

    public final /* synthetic */ void a(int i3, String str) {
        this.f23332i.onError(i3, str);
    }

    public final /* synthetic */ void a(int i3, String str, float f10) {
        this.f23332i.onProgress(i3, str, f10);
    }

    public final void a(int i3) {
        a(i3, false);
    }

    public final void a(int i3, boolean z10) {
        a(i3, FatUtil.getFatFsErrorCodeMsg(i3), z10);
    }

    public final void a(final int i3, final String str, boolean z10) {
        if (z10 && this.f23333l) {
            this.f23327d.jumpToUpdateResource(true, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.7
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    UpdateResourceThread.this.b(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    onFailed(new BaseError(i3, str));
                }
            });
        } else {
            b(i3, str);
        }
    }

    public final void b(int i3, String str, float f10) {
        if (this.f23332i != null) {
            this.k.post(new d(this, i3, str, f10, 1));
        }
    }

    public final int b() {
        BaseError baseError = this.f23334m;
        if (baseError == null) {
            return 12288;
        }
        return baseError.getSubCode();
    }

    public final UpdateTask a(File file) throws RuntimeException {
        byte[] fileData = WatchFileUtil.readFileData(file.getPath());
        if (fileData == null || fileData.length < 512) {
            return null;
        }
        String fatFilePath = FatUtil.getFatFilePath(this.f23328e.getCurBrowsePath(), file.getPath());
        FatFile fatFileMsg = this.f23328e.getFatFileMsg(fatFilePath);
        if (fatFileMsg != null) {
            byte[] fileHead = this.f23328e.getFileHead(fatFilePath);
            if (fileHead != null) {
                byte[] bArr = new byte[512];
                System.arraycopy(fileData, 0, bArr, 0, 512);
                if (Arrays.equals(bArr, fileHead) && file.length() == fatFileMsg.getSize()) {
                    JL_Log.w(f23324n, "convertUpdateTask", "head same, file size : " + file.length() + ", fat File size = " + fatFileMsg.getSize());
                    return null;
                }
                UpdateTask updateTask = new UpdateTask();
                updateTask.filePath = file.getPath();
                updateTask.fileSize = fileData.length;
                updateTask.op = 2;
                return updateTask;
            }
            throw new RuntimeException(String.valueOf(24));
        }
        UpdateTask updateTask2 = new UpdateTask();
        updateTask2.filePath = file.getPath();
        updateTask2.fileSize = fileData.length;
        updateTask2.op = 1;
        return updateTask2;
    }

    public final ArrayList<UpdateTask> a(ArrayList<UpdateTask> arrayList) {
        if (arrayList == null || arrayList.size() <= 1) {
            return arrayList;
        }
        ArrayList<UpdateTask> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        for (UpdateTask updateTask : arrayList) {
            if (updateTask.op == 2) {
                arrayList2.add(updateTask);
            } else {
                arrayList3.add(updateTask);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    public final boolean a(List<UpdateTask> list) {
        if (this.f23328e == null) {
            return false;
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        long jD = d();
        JL_Log.d(f23324n, "hasEnoughSpace", "leftSize = " + jD);
        for (UpdateTask updateTask : list) {
            JL_Log.d(f23324n, "hasEnoughSpace", "task = " + updateTask.filePath + ", size = " + updateTask.fileSize + ", op = " + updateTask.op);
            int i3 = updateTask.op;
            if (i3 == 1) {
                jD -= updateTask.fileSize;
            } else if (i3 == 2) {
                FatFileSystem fatFileSystem = this.f23328e;
                jD -= updateTask.fileSize - fatFileSystem.getFatFileMsg(FatUtil.getFatFilePath(fatFileSystem.getCurBrowsePath(), updateTask.filePath)).getSize();
            }
            if (jD < 0) {
                break;
            }
        }
        boolean z10 = jD >= 0;
        JL_Log.e(f23324n, "hasEnoughSpace", z10 + ", leftSize = " + jD);
        return z10;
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
}
