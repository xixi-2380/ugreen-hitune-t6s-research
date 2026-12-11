package com.jieli.jl_fatfs;

import A0.a;
import E5.b;
import E5.c;
import E5.d;
import E5.e;
import E5.f;
import E5.g;
import E5.h;
import E5.i;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.jieli.jl_fatfs.interfaces.IBluetoothCtrl;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.interfaces.OnFatFsInitListener;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.model.FatOpParam;
import com.jieli.jl_fatfs.model.FatWriteOp;
import com.jieli.jl_fatfs.model.FileExtMsg;
import com.jieli.jl_fatfs.tool.PackResFormat;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FatFileSystem {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f22923u = "FatFileSystem";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String[] f22924v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f22925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f22926b;
    public final ExecutorService c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IBluetoothCtrl f22927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f22928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, ArrayList<FatFile>> f22929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f22931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22932i;
    public short j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f22933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f22935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OnFatFsInitListener f22937p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FatOpParam f22938q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PackResFormat f22939r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Gson f22940s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String[] f22941t;

    static {
        try {
            System.loadLibrary("jl_fatfs");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        f22924v = new String[]{"JL", "FONT", "SIDEBAR"};
    }

    public FatFileSystem(int i3, int i10, int i11, String[] strArr, IBluetoothCtrl iBluetoothCtrl, OnFatFsInitListener onFatFsInitListener, OnFatFileProgressListener onFatFileProgressListener) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.c = executorServiceNewSingleThreadExecutor;
        this.f22928e = new Handler(Looper.getMainLooper());
        this.f22929f = new HashMap();
        this.f22930g = "/";
        this.f22931h = null;
        this.f22932i = 0;
        this.j = (short) 0;
        this.f22935n = null;
        this.f22936o = 0;
        this.f22941t = strArr;
        this.f22927d = iBluetoothCtrl;
        this.f22937p = onFatFsInitListener;
        if (iBluetoothCtrl == null) {
            throw new RuntimeException("IBluetoothCtrl cannot be null.");
        }
        this.f22926b = libInit(i3 > i10 ? i10 : i3, i10);
        if (this.f22926b == 0) {
            throw new RuntimeException("init lib failed.");
        }
        a(false);
        updateSysStatus(this.f22926b, i11);
        if (i11 != 0 && onFatFileProgressListener != null) {
            this.f22938q = new FatOpParam().setOp(255).setFilePath("/").setTotalSize(Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE).setProgressListener(onFatFileProgressListener);
        }
        executorServiceNewSingleThreadExecutor.submit(new b(this, i11, 1));
    }

    public static /* synthetic */ void a(OnFatFsOpResultListener onFatFsOpResultListener, int i3) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(Integer.valueOf(i3));
        }
    }

    public static boolean isIgnoreFile(String str) {
        String[] strArr;
        if (str != null && (strArr = f22924v) != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (str2.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final /* synthetic */ void b(OnFatFsOpResultListener onFatFsOpResultListener) {
        int iMountDevice = mountDevice(this.f22926b);
        if (iMountDevice == 0) {
            JL_Log.w(f22923u, "mount", "FatFs mount ok.");
        }
        this.f22928e.post(new h(onFatFsOpResultListener, iMountDevice, 0));
    }

    public final /* synthetic */ void c(String str, OnFatFsOpResultListener onFatFsOpResultListener) {
        byte[] bArrOpenFile = openFile(str);
        JL_Log.w(f22923u, "openFatFile", "file data : " + CHexConver.byte2HexStr(bArrOpenFile));
        this.f22928e.post(new i(onFatFsOpResultListener, bArrOpenFile, 1));
    }

    public void callbackProgress(int i3) {
        if (this.f22938q != null) {
            a(c(i3));
        }
        this.f22932i += i3;
        this.k -= i3;
        this.f22934m += i3;
    }

    public void createFatFile(String str, boolean z10, OnFatFileProgressListener onFatFileProgressListener) {
        if (!this.f22925a || this.c.isShutdown()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else {
            if (this.f22938q == null) {
                this.f22938q = new FatOpParam().setOp(2).setFilePath(str).setProgressListener(onFatFileProgressListener);
                this.c.submit(new c(this, z10, str, onFatFileProgressListener));
                return;
            }
            JL_Log.w(f22923u, "createFatFile", "An operation is in progress. " + this.f22938q);
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4352);
            }
        }
    }

    public native int createNewFile(String str, byte[] bArr);

    public void createReadBuffer(int i3) {
        this.f22935n = new byte[i3];
        this.f22936o = 0;
    }

    public final long d() {
        return ((long) getFreeSize()) * 4096;
    }

    public void deleteFatFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (!this.f22925a || this.c.isShutdown()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else {
            if (this.f22938q == null) {
                this.f22938q = new FatOpParam().setOp(3).setFilePath(str).setProgressListener(onFatFileProgressListener).setTotalSize(16384L);
                this.c.submit(new e(this, 0));
                return;
            }
            JL_Log.w(f22923u, "deleteFatFile", "An operation is in progress. " + this.f22938q);
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4352);
            }
        }
    }

    public native int deleteFile(String str);

    public void destroy() {
        JL_Log.w(f22923u, "destroy", "");
        j();
        i();
        if (!this.c.isShutdown()) {
            this.c.shutdownNow();
        }
        this.f22929f.clear();
        PackResFormat packResFormat = this.f22939r;
        if (packResFormat != null) {
            packResFormat.destroy();
            this.f22939r = null;
        }
        this.f22927d.release();
        libDestroy(this.f22926b);
        this.f22926b = 0L;
        this.f22940s = null;
        a(false);
    }

    public final /* synthetic */ void e() {
        OnFatFsInitListener onFatFsInitListener = this.f22937p;
        if (onFatFsInitListener != null) {
            onFatFsInitListener.onInitOk();
        }
    }

    public final /* synthetic */ void f() {
        FatOpParam fatOpParam = this.f22938q;
        if (fatOpParam == null || fatOpParam.getProgressListener() == null) {
            return;
        }
        this.f22938q.getProgressListener().onStart(this.f22938q.getFilePath());
    }

    public final /* synthetic */ void g(int i3) {
        b();
        int iInitDiskOp = initDiskOp();
        if (iInitDiskOp != 0) {
            JL_Log.e(f22923u, "init", "FatFs init error. ret = " + iInitDiskOp);
            a(iInitDiskOp);
            return;
        }
        JL_Log.w(f22923u, "init", "FatFs init ok.");
        if (i3 != 0) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            updateSysStatus(0);
        }
        int iMountDevice = mountDevice(this.f22926b);
        a(iMountDevice == 0);
        if (this.f22925a) {
            JL_Log.w(f22923u, "init", "FatFs mount ok.");
            a();
            listFatDir("/", null);
            this.f22939r = new PackResFormat();
            this.f22940s = new GsonBuilder().create();
            return;
        }
        JL_Log.e(f22923u, "init", "FatFs mount failed. res = " + iMountDevice);
        a(iMountDevice);
    }

    public short getCrc16() {
        return this.j;
    }

    public String getCurBrowsePath() {
        return this.f22930g;
    }

    public FatFile getFatFileMsg(String str) {
        FatFile fatFile = null;
        if (str != null && !this.f22929f.isEmpty()) {
            String str2 = f22923u;
            JL_Log.d(str2, "getFatFileMsg", "filePath = ".concat(str));
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf == -1) {
                return null;
            }
            String strSubstring = iLastIndexOf > 0 ? str.substring(0, iLastIndexOf) : "/";
            JL_Log.d(str2, "getFatFileMsg", "key = " + strSubstring);
            ArrayList<FatFile> arrayList = this.f22929f.get(strSubstring);
            if (arrayList == null) {
                arrayList = this.f22929f.get(strSubstring + "/");
            }
            if (arrayList != null) {
                for (FatFile fatFile2 : arrayList) {
                    JL_Log.d(f22923u, "getFatFileMsg", "" + fatFile2);
                    if (str.equalsIgnoreCase(fatFile2.getPath())) {
                        fatFile = fatFile2;
                        break;
                    }
                }
            }
            JL_Log.d(f22923u, "getFatFileMsg", "fatFile = " + fatFile);
        }
        return fatFile;
    }

    public void getFatFsFreeSize(OnFatFsOpResultListener<Long> onFatFsOpResultListener) {
        if (this.f22925a && !this.c.isShutdown()) {
            this.c.submit(new d(this, onFatFsOpResultListener, 1));
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(0L);
        }
    }

    public native byte[] getFileHead(String str);

    public void getFileHeadData(String str, OnFatFsOpResultListener<byte[]> onFatFsOpResultListener) {
        if (this.f22925a && !this.c.isShutdown()) {
            this.c.submit(new g(this, str, onFatFsOpResultListener, 1));
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(null);
        }
    }

    public int getFlagStatus() {
        return getFlagStatus(this.f22926b);
    }

    public native int getFlagStatus(long j);

    public native int getFreeSize();

    public int getLeftDevSize() {
        return this.k;
    }

    public byte[] getNeedSendLeftData() {
        byte[] bArr = this.f22933l;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i3 = this.f22934m;
        int i10 = length - i3;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i3, bArr2, 0, i10);
        return bArr2;
    }

    public byte[] getNeedWriteData() {
        byte[] bArr = this.f22933l;
        if (bArr != null) {
            return (byte[]) bArr.clone();
        }
        return null;
    }

    public byte[] getReadBuffer() {
        byte[] bArr = this.f22935n;
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public int getReadLeftSize() {
        byte[] bArr = this.f22935n;
        if (bArr == null) {
            return 0;
        }
        return bArr.length - this.f22936o;
    }

    public int getReadStatus() {
        return getReadStatus(this.f22926b);
    }

    public native int getReadStatus(long j);

    public byte[] getWriteLeftData() {
        byte[] bArr = this.f22931h;
        int length = bArr.length;
        int i3 = this.f22932i;
        int i10 = length - i3;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i3, bArr2, 0, i10);
        return bArr2;
    }

    public int getWriteStatus() {
        return getWriteStatus(this.f22926b);
    }

    public native int getWriteStatus(long j);

    public final /* synthetic */ void h() {
        FatOpParam fatOpParam = this.f22938q;
        if (fatOpParam == null) {
            b(4097);
            return;
        }
        byte[] fileData = WatchFileUtil.readFileData(fatOpParam.getFilePath());
        if (fileData == null || fileData.length == 0) {
            b(4);
            return;
        }
        if (this.f22927d.getConnectedDevice() == null) {
            b(8192);
            return;
        }
        this.f22938q.setTotalSize(fileData.length + 32768);
        String fatFilePath = FatUtil.getFatFilePath(this.f22930g, this.f22938q.getFilePath());
        if (d(fileData.length)) {
            b();
            int iReplaceFatFile = replaceFatFile(fatFilePath, fileData);
            JL_Log.w(f22923u, "replaceFatFile", "replaceFatFile ---> " + iReplaceFatFile);
            b(iReplaceFatFile);
            return;
        }
        b();
        int iDeleteFile = deleteFile(fatFilePath);
        String str = f22923u;
        JL_Log.d(str, "replaceFatFile", "deleteFile ---> " + iDeleteFile);
        if (iDeleteFile != 0) {
            b(iDeleteFile);
            return;
        }
        int iCreateNewFile = createNewFile(fatFilePath, fileData);
        JL_Log.w(str, "replaceFatFile", "createNewFile ---> " + iCreateNewFile);
        b(iCreateNewFile);
    }

    public final void i() {
        this.f22935n = null;
        this.f22936o = 0;
    }

    public native int initDiskOp();

    public boolean isMatchVersion(String str, byte[] bArr) {
        String jsonFileName = WatchFileUtil.getJsonFileName(str);
        if (this.f22939r != null && jsonFileName != null && bArr != null && bArr.length != 0) {
            String str2 = f22923u;
            StringBuilder sbO = androidx.media3.common.d.o("filePath = ", str, ", jsonFileName = ", jsonFileName, ", file size = ");
            sbO.append(bArr.length);
            JL_Log.d(str2, "isMatchVersion", sbO.toString());
            byte[] fileData = this.f22939r.getFileData(bArr, jsonFileName);
            StringBuilder sb2 = new StringBuilder("data = ");
            sb2.append(CHexConver.byte2HexStr(fileData));
            sb2.append(", text = ");
            sb2.append(fileData == null ? "" : new String(fileData));
            JL_Log.d(str2, "isMatchVersion", sb2.toString());
            if (fileData == null) {
                return false;
            }
            try {
                FileExtMsg fileExtMsg = (FileExtMsg) c().fromJson(new String(fileData).trim(), FileExtMsg.class);
                JL_Log.d(str2, "isMatchVersion", "fileExtMsg = " + fileExtMsg);
                if (fileExtMsg == null) {
                    return false;
                }
                StringBuilder sb3 = new StringBuilder("matchVersions = ");
                String[] strArr = this.f22941t;
                sb3.append(strArr == null ? TmpConstant.GROUP_ROLE_UNKNOWN : Arrays.toString(strArr));
                JL_Log.d(str2, "isMatchVersion", sb3.toString());
                String[] strArr2 = this.f22941t;
                if (strArr2 == null || strArr2.length <= 0) {
                    return true;
                }
                for (String str3 : strArr2) {
                    JL_Log.d(f22923u, "isMatchVersion", "version = " + str3);
                    if (str3.equalsIgnoreCase(fileExtMsg.getVersionID())) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public final void j() {
        this.f22931h = null;
        this.j = (short) 0;
        this.f22932i = 0;
        this.k = 0;
        this.f22934m = 0;
        this.f22933l = null;
    }

    public boolean judgeWriteFinish(int i3) {
        byte[] bArr = this.f22931h;
        return bArr != null && this.f22932i + i3 >= bArr.length;
    }

    public native void libDestroy(long j);

    public native long libInit(int i3, int i10);

    public native ArrayList<FatFile> listDir(String str);

    public void listFatDir(String str, OnFatFsOpResultListener<ArrayList<FatFile>> onFatFsOpResultListener) {
        if (this.f22925a && !this.c.isShutdown()) {
            this.c.submit(new g(this, str, onFatFsOpResultListener, 2));
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(null);
        }
    }

    public void mount(OnFatFsOpResultListener<Integer> onFatFsOpResultListener) {
        if (!this.c.isShutdown()) {
            this.c.submit(new d(this, onFatFsOpResultListener, 0));
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(8);
        }
    }

    public native int mountDevice(long j);

    public void onReadDataNotify(int i3, int i10) {
        IBluetoothCtrl iBluetoothCtrl = this.f22927d;
        iBluetoothCtrl.readFatDataFromDevice(iBluetoothCtrl.getConnectedDevice(), i3, i10);
    }

    public void onWriteDataNotify(byte[] bArr, int i3) {
        IBluetoothCtrl iBluetoothCtrl = this.f22927d;
        iBluetoothCtrl.writeFatDataToDevice(iBluetoothCtrl.getConnectedDevice(), i3, bArr);
    }

    public void onWriteFlagNotify(boolean z10) {
        IBluetoothCtrl iBluetoothCtrl = this.f22927d;
        iBluetoothCtrl.sendWriteFlag(iBluetoothCtrl.getConnectedDevice(), z10);
    }

    public void openFatFile(String str, OnFatFsOpResultListener<byte[]> onFatFsOpResultListener) {
        if (this.f22925a && !this.c.isShutdown()) {
            this.c.submit(new g(this, str, onFatFsOpResultListener, 0));
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(null);
        }
    }

    public native byte[] openFile(String str);

    public void putDataInReadBuff(byte[] bArr) {
        byte[] bArr2;
        if (bArr != null && bArr.length != 0 && (bArr2 = this.f22935n) != null) {
            int length = bArr.length;
            int i3 = this.f22936o;
            if (length + i3 <= bArr2.length) {
                System.arraycopy(bArr, 0, bArr2, i3, bArr.length);
                this.f22936o += bArr.length;
                return;
            }
        }
        JL_Log.e(f22923u, "putDataInReadBuff", "readBuffer no enough space.");
    }

    public boolean readBufferIsEmpty() {
        return this.f22935n == null;
    }

    public native int replaceFatFile(String str, byte[] bArr);

    public void replaceFatFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (!this.f22925a || this.c.isShutdown()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else {
            if (this.f22938q == null) {
                this.f22938q = new FatOpParam().setOp(4).setFilePath(str).setProgressListener(onFatFileProgressListener);
                this.c.submit(new e(this, 2));
                return;
            }
            JL_Log.w(f22923u, "replaceFatFile", "An operation is in progress. " + this.f22938q);
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4352);
            }
        }
    }

    public void setNeedWriteData(int i3) {
        byte[] bArr = this.f22931h;
        if (bArr != null) {
            int length = bArr.length;
            int i10 = this.f22932i;
            if (length >= i10 + i3) {
                this.f22933l = new byte[i3];
            } else {
                this.f22933l = new byte[length - i10];
            }
            byte[] bArr2 = this.f22933l;
            System.arraycopy(bArr, i10, bArr2, 0, bArr2.length);
            this.f22934m = 0;
        }
        this.k = i3;
    }

    public void setWriteBuffer(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            this.f22931h = null;
            this.f22932i = 0;
            return;
        }
        byte[] bArr2 = (byte[]) bArr.clone();
        this.f22931h = bArr2;
        short sCRC16 = CryptoUtil.CRC16(bArr2, (short) 0);
        this.j = sCRC16;
        this.f22932i = 0;
        this.f22934m = 0;
        this.f22933l = null;
        JL_Log.d(f22923u, "setWriteBuffer", RcspUtil.formatString("crc16 : %d(0x%X)", Short.valueOf(sCRC16), Short.valueOf(this.j)));
    }

    public native void updateFlagStatus(long j, int i3);

    public void updateFlagStatus(boolean z10) {
        updateFlagStatus(this.f22926b, z10 ? 1 : 0);
    }

    public native void updateReadStatus(long j, int i3, byte[] bArr);

    public void updateReadStatus(boolean z10, byte[] bArr) {
        updateReadStatus(this.f22926b, z10 ? 1 : 0, bArr);
    }

    public void updateSysStatus(int i3) {
        updateSysStatus(this.f22926b, i3);
    }

    public native void updateSysStatus(long j, int i3);

    public native void updateWriteStatus(long j, int i3);

    public void updateWriteStatus(boolean z10) {
        if (!z10) {
            j();
        }
        updateWriteStatus(this.f22926b, z10 ? 1 : 0);
    }

    public boolean writeBufferIsEmpty() {
        return this.f22931h == null;
    }

    public final /* synthetic */ void a(boolean z10, String str, OnFatFileProgressListener onFatFileProgressListener) {
        int iCreateNewFile;
        FatOpParam fatOpParam = this.f22938q;
        if (fatOpParam == null) {
            b(4097);
            return;
        }
        byte[] fileData = WatchFileUtil.readFileData(fatOpParam.getFilePath());
        if (fileData == null || fileData.length == 0) {
            b(4);
            return;
        }
        if (this.f22927d.getConnectedDevice() == null) {
            b(8192);
            return;
        }
        this.f22938q.setTotalSize(fileData.length + 16384);
        if (!z10 && !isMatchVersion(this.f22938q.getFilePath(), fileData)) {
            b(16896);
            return;
        }
        String fatFilePath = FatUtil.getFatFilePath(this.f22930g, this.f22938q.getFilePath());
        FatFile fatFileMsg = getFatFileMsg(fatFilePath);
        if (!d(fileData.length)) {
            if (fatFileMsg != null) {
                long size = fatFileMsg.getSize() + d();
                String str2 = f22923u;
                StringBuilder sbV = o.v(size, "freeSize = ", ", file data size = ");
                sbV.append(fileData.length);
                JL_Log.w(str2, "createFatFile", sbV.toString());
                if (size >= fileData.length) {
                    this.f22938q = null;
                    replaceFatFile(str, onFatFileProgressListener);
                    return;
                }
            }
            b(20);
            return;
        }
        b();
        if (fatFileMsg != null) {
            iCreateNewFile = deleteFile(fatFilePath);
            JL_Log.w(f22923u, "createFatFile", androidx.media3.common.d.d(iCreateNewFile, "deleteFile ---> ", ", fatFilePath = ", fatFilePath));
        } else {
            iCreateNewFile = 0;
        }
        if (iCreateNewFile == 0 || iCreateNewFile == 4 || iCreateNewFile == 5) {
            iCreateNewFile = createNewFile(fatFilePath, fileData);
        }
        JL_Log.w(f22923u, "createFatFile", "createNewFile ---> " + iCreateNewFile);
        b(iCreateNewFile);
        if (iCreateNewFile == 0) {
            listFatDir("/", null);
        }
    }

    public final boolean d(int i3) {
        long jD = d();
        JL_Log.d(f22923u, "hasEnoughSpace", "fatFsFreeSize = " + jD + ", dataLen = " + i3);
        return jD - ((long) i3) >= 0;
    }

    public final /* synthetic */ void e(int i3) {
        OnFatFsInitListener onFatFsInitListener = this.f22937p;
        if (onFatFsInitListener != null) {
            onFatFsInitListener.onInitFailed(i3);
        }
    }

    public static /* synthetic */ void b(OnFatFsOpResultListener onFatFsOpResultListener, byte[] bArr) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(bArr);
        }
    }

    public final float c(int i3) {
        FatOpParam fatOpParam = this.f22938q;
        if (fatOpParam == null || fatOpParam.getTotalSize() == 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        int sumFileDataLen = this.f22938q.getSumFileDataLen() + i3;
        this.f22938q.setSumFileDataLen(sumFileDataLen);
        float totalSize = (sumFileDataLen * 100.0f) / this.f22938q.getTotalSize();
        if (totalSize > 100.0f) {
            return 100.0f;
        }
        return totalSize;
    }

    public final /* synthetic */ void f(int i3) {
        String str = f22923u;
        StringBuilder sbP = D0.c.p(i3, "result : ", ", ");
        sbP.append(this.f22938q);
        JL_Log.i(str, "callbackStop", sbP.toString());
        FatOpParam fatOpParam = this.f22938q;
        if (fatOpParam != null) {
            OnFatFileProgressListener progressListener = fatOpParam.getProgressListener();
            j();
            this.f22938q = null;
            if (progressListener != null) {
                progressListener.onStop(WatchError.fatfsToWatchErr(i3));
            }
        }
    }

    public final /* synthetic */ void b(String str, OnFatFsOpResultListener onFatFsOpResultListener) {
        ArrayList<FatFile> arrayListListDir = listDir(str);
        if (arrayListListDir != null) {
            if (!this.f22930g.equalsIgnoreCase(str)) {
                if (this.f22930g.equalsIgnoreCase("/")) {
                    this.f22930g = d1.p(this.f22930g, str, new StringBuilder());
                } else {
                    this.f22930g = o.u(new StringBuilder(), this.f22930g, "/", str);
                }
            }
            JL_Log.i(f22923u, "listFatDir", "put list in cache. curBrowsePath = " + this.f22930g + ", fatFiles size = " + arrayListListDir.size());
            this.f22929f.put(this.f22930g, arrayListListDir);
        }
        this.f22928e.post(new a(8, onFatFsOpResultListener, a(arrayListListDir)));
    }

    public final Gson c() {
        if (this.f22940s == null) {
            this.f22940s = new GsonBuilder().create();
        }
        return this.f22940s;
    }

    public final /* synthetic */ void g() {
        if (this.f22938q == null) {
            b(4097);
            return;
        }
        if (this.f22927d.getConnectedDevice() == null) {
            b(8192);
            return;
        }
        b();
        int iDeleteFile = deleteFile(this.f22938q.getFilePath());
        String str = f22923u;
        StringBuilder sbP = D0.c.p(iDeleteFile, "deleteFile ---> ", ", FilePath : ");
        sbP.append(this.f22938q.getFilePath());
        JL_Log.w(str, "deleteFatFile", sbP.toString());
        b(iDeleteFile);
        if (iDeleteFile == 0) {
            listFatDir("/", null);
        }
    }

    public final void b() {
        FatOpParam fatOpParam = this.f22938q;
        if (fatOpParam != null) {
            fatOpParam.setSumFileDataLen(0);
        }
        this.f22928e.post(new e(this, 1));
    }

    public void onWriteFailed(ArrayList<FatWriteOp> arrayList) {
    }

    public final /* synthetic */ void b(float f10) {
        FatOpParam fatOpParam = this.f22938q;
        if (fatOpParam == null || fatOpParam.getProgressListener() == null) {
            return;
        }
        this.f22938q.getProgressListener().onProgress(f10);
    }

    public final void b(int i3) {
        this.f22928e.post(new b(this, i3, 0));
    }

    public static /* synthetic */ void a(OnFatFsOpResultListener onFatFsOpResultListener, ArrayList arrayList) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(arrayList);
        }
    }

    public final /* synthetic */ void a(OnFatFsOpResultListener onFatFsOpResultListener) {
        this.f22928e.post(new E5.a(d(), 0, onFatFsOpResultListener));
    }

    public static /* synthetic */ void a(OnFatFsOpResultListener onFatFsOpResultListener, long j) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(Long.valueOf(j));
        }
    }

    public final /* synthetic */ void a(String str, OnFatFsOpResultListener onFatFsOpResultListener) {
        byte[] fileHead = getFileHead(str);
        if (onFatFsOpResultListener != null) {
            this.f22928e.post(new i(onFatFsOpResultListener, fileHead, 0));
        }
    }

    public final void a(float f10) {
        this.f22928e.post(new f(this, f10, 0));
    }

    public final void a() {
        this.f22928e.post(new e(this, 3));
        JL_Log.d(f22923u, "callbackInitOk", "" + this.f22938q);
        if (this.f22938q != null) {
            b(0);
        }
    }

    public final void a(int i3) {
        JL_Log.e(f22923u, "callbackInitFailed", RcspUtil.formatString("code : %d(0x%X), %s", Integer.valueOf(i3), Integer.valueOf(i3), this.f22938q));
        if (this.f22938q != null) {
            b(i3);
        }
        this.f22928e.post(new b(this, i3, 2));
    }

    public final void a(boolean z10) {
        this.f22925a = z10;
    }

    public final ArrayList<FatFile> a(ArrayList<FatFile> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList<FatFile> arrayList2 = new ArrayList<>();
        for (FatFile fatFile : arrayList) {
            if (!isIgnoreFile(fatFile.getName())) {
                arrayList2.add(fatFile);
            }
        }
        return arrayList2;
    }

    public final boolean a(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }
}
