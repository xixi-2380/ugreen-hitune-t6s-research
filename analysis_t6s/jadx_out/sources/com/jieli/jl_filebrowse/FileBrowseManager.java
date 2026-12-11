package com.jieli.jl_filebrowse;

import D0.c;
import D4.t;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.jieli.jl_filebrowse.bean.File;
import com.jieli.jl_filebrowse.bean.FileChangeInfo;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.PathData;
import com.jieli.jl_filebrowse.bean.RegFile;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_filebrowse.interfaces.FileBrowseOperator;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_filebrowse.interfaces.LrcDecoder;
import com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback;
import com.jieli.jl_filebrowse.interfaces.OperatCallback;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadObserver;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadOperator;
import com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback;
import com.jieli.jl_filebrowse.tool.FileObserverHelper;
import com.jieli.jl_filebrowse.tool.LrcReadObserverHelper;
import com.jieli.jl_rcsp.impl.OnFileBrowseCallbackImpl;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.tool.filebrowse.FileBrowseOperatorImpl;
import com.jieli.jl_rcsp.tool.filebrowse.LrcReadOperatorImpl;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileBrowseManager implements OnFileBrowseCallback, OnLrcCallback {
    public static int MAX_FOLDER_LEVEL = 8;
    public static long WAITING_CMD_TIMEOUT = 20000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f22948v = "FileBrowseManager";
    public static final int w = 4112;

    @SuppressLint({"StaticFieldLeak"})
    public static volatile FileBrowseManager x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f22949y = 3072;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f22950z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FileBrowseOperator f22951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LrcReadOperator f22952b;
    public final FileObserverHelper c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LrcReadObserverHelper f22953d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile RcspOpImpl f22958i;
    public volatile SDCardBean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile PathData f22959l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Context f22960m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OnRcspCallback f22962o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f22963p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte[] f22964q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f22965r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public FileStruct f22966s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LrcDecoder f22967t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f22968u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, Folder> f22954e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ByteArrayOutputStream f22955f = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<SDCardBean> f22956g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22957h = 10;
    public volatile boolean j = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f22961n = false;

    public FileBrowseManager() {
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message == null) {
                    return false;
                }
                if (message.what == 4112) {
                    int i3 = message.arg1;
                    String str = FileBrowseManager.f22948v;
                    StringBuilder sbP = c.p(i3, "type = ", ", ");
                    sbP.append(FileBrowseManager.this.k);
                    JL_Log.i(str, "MSG_WAITING_FOR_DATA_TIMEOUT", sbP.toString());
                    FileBrowseManager.this.c();
                    if (i3 == 1) {
                        FileBrowseManager.this.c.OnFlayCallback(false);
                    } else {
                        FileBrowseManager.this.onFileReadFailed(4099);
                    }
                }
                return true;
            }
        });
        this.f22963p = handler;
        this.f22965r = 0;
        this.f22968u = true;
        this.c = new FileObserverHelper(handler);
        this.f22953d = new LrcReadObserverHelper(handler);
    }

    public static FileBrowseManager getInstance() {
        if (x == null) {
            synchronized (FileBrowseManager.class) {
                x = new FileBrowseManager();
            }
        }
        return x;
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void OnFlayCallback(boolean z10) {
        JL_Log.d(f22948v, "OnFlayCallback", "isSuccess : " + z10);
        c();
        this.c.OnFlayCallback(z10);
    }

    public void addFileObserver(FileObserver fileObserver) {
        this.c.registerCallback(fileObserver);
    }

    public void addLrcReadObserver(LrcReadObserver lrcReadObserver) {
        this.f22953d.registerCallback(lrcReadObserver);
    }

    public int appenBrowse(FileStruct fileStruct, SDCardBean sDCardBean) {
        int iListFiles = 4097;
        if (fileStruct != null && sDCardBean != null) {
            if (b(sDCardBean)) {
                return 16384;
            }
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                JL_Log.w(f22948v, "appenBrowse", "No file found. " + fileStruct);
                return 16387;
            }
            File childFile = currentReadFile.getChildFile(fileStruct.getCluster());
            if (childFile == null) {
                childFile = new Folder(currentReadFile, fileStruct);
            }
            if (childFile.isFile()) {
                JL_Log.w(f22948v, "appenBrowse", "Target is not folder. " + fileStruct);
                return 4097;
            }
            Folder folder = (Folder) childFile;
            if (folder.getLevel() > MAX_FOLDER_LEVEL) {
                JL_Log.w(f22948v, "appenBrowse", "Folders are too deep. limit level = " + MAX_FOLDER_LEVEL);
                return 16388;
            }
            if (isReading()) {
                JL_Log.w(f22948v, "appenBrowse", "Reading file data.");
                return 16385;
            }
            String str = f22948v;
            JL_Log.d(str, "appenBrowse", "" + folder);
            this.f22954e.put(a(sDCardBean), folder);
            iListFiles = listFiles(folder, 1);
            if (iListFiles != 0) {
                this.f22954e.put(a(sDCardBean), currentReadFile);
                JL_Log.i(str, "appenBrowse", "result = " + iListFiles + ", target = " + folder + ",\n cacheFolder = " + currentReadFile);
            }
        }
        return iListFiles;
    }

    public int backBrowse(SDCardBean sDCardBean) {
        return backBrowse(sDCardBean, true);
    }

    public void cleanCache() {
        JL_Log.i(f22948v, "cleanCache", "clear all");
        Iterator<SDCardBean> it = this.f22956g.iterator();
        while (it.hasNext()) {
            cleanCache(it.next());
        }
        this.f22956g.clear();
    }

    public int deleteFile(SDCardBean sDCardBean, List<FileStruct> list, DeleteCallback deleteCallback) {
        return deleteFile(sDCardBean, list, true, deleteCallback);
    }

    public int formatDevice(final SDCardBean sDCardBean, final OperatCallback operatCallback) {
        if (sDCardBean == null) {
            return 4097;
        }
        if (b(sDCardBean)) {
            return 16384;
        }
        if (isReading()) {
            return 16385;
        }
        a(true);
        this.f22951a.formatDevice(sDCardBean.getDevHandler(), new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.2
            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onError(int i3) {
                FileBrowseManager.this.c();
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(i3);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.cleanCache(sDCardBean);
                FileBrowseManager.this.c();
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onSuccess();
                }
            }
        });
        return 0;
    }

    public List<FileStruct> getCurrentFileStructs(SDCardBean sDCardBean) {
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        return currentReadFile == null ? new ArrayList() : currentReadFile.getChildFileStructs();
    }

    public Folder getCurrentReadFile(SDCardBean sDCardBean) {
        if (b(sDCardBean)) {
            return null;
        }
        return this.f22954e.get(a(sDCardBean));
    }

    public List<SDCardBean> getOnlineDev() {
        ArrayList arrayList = new ArrayList();
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (sDCardBean.isOnline()) {
                arrayList.add(sDCardBean);
            }
        }
        return arrayList;
    }

    public SDCardBean getOnlineStorage(FileStruct fileStruct) {
        if (fileStruct == null) {
            return null;
        }
        return a(fileStruct.getDevIndex());
    }

    public int getPageSize() {
        return this.f22957h;
    }

    public List<SDCardBean> getSdCardBeans() {
        return new ArrayList(this.f22956g);
    }

    public void init(RcspOpImpl rcspOpImpl) {
        if (this.f22961n) {
            throw new RuntimeException("It cannot be initialize morn than once!");
        }
        this.f22958i = rcspOpImpl;
        setLrcReadOperator(new LrcReadOperatorImpl(rcspOpImpl));
        setFileBrowseOperator(new FileBrowseOperatorImpl(rcspOpImpl));
        OnFileBrowseCallbackImpl onFileBrowseCallbackImpl = new OnFileBrowseCallbackImpl(rcspOpImpl, this, this);
        this.f22962o = onFileBrowseCallbackImpl;
        rcspOpImpl.registerOnRcspCallback(onFileBrowseCallbackImpl);
        this.f22961n = true;
    }

    public boolean isInit() {
        return this.f22961n;
    }

    public boolean isOnline(int i3) {
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (sDCardBean.getIndex() == i3) {
                return sDCardBean.isOnline();
            }
        }
        return false;
    }

    public boolean isOpenLrcCache() {
        return this.f22968u;
    }

    public boolean isReading() {
        return this.j;
    }

    public int listFiles(Folder folder, int i3) {
        return listFiles(folder, i3, true);
    }

    public int loadMore(SDCardBean sDCardBean) {
        if (b(sDCardBean)) {
            return 16384;
        }
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        if (currentReadFile == null) {
            return 16387;
        }
        if (currentReadFile.isLoadFinished(false)) {
            return 16386;
        }
        int childCount = currentReadFile.getChildCount() + 1;
        JL_Log.d(f22948v, "loadMore", currentReadFile + ", offset = " + childCount);
        return listFiles(currentReadFile, childCount);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice == null) {
            return;
        }
        JL_Log.i(f22948v, "onBluetoothConnectionChange", "device : " + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", status : " + i3);
        if (i3 == 0) {
            cleanCache(bluetoothDevice);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileDataReceive(byte[] bArr) {
        if (isReading()) {
            try {
                String str = f22948v;
                StringBuilder sb2 = new StringBuilder("data size = ");
                sb2.append(bArr == null ? 0 : bArr.length);
                JL_Log.d(str, "onFileDataReceive", sb2.toString());
                b(0);
                this.f22955f.write(bArr);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadFailed(int i3) {
        if (isReading()) {
            PathData pathData = this.f22959l;
            SDCardBean sDCardBean = this.k;
            JL_Log.i(f22948v, "onFileReadFailed", "reason : " + i3 + "+ " + pathData);
            if (i3 == 3 && pathData != null && pathData.getRepeatTimes() > 0) {
                this.f22963p.postDelayed(new t(11, this, pathData, sDCardBean), 500L);
            } else {
                c();
                this.c.onFileReadFailed(i3);
            }
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStart() {
        this.c.onFileReadStart();
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStop(boolean z10) {
        if (isReading()) {
            SDCardBean sDCardBean = this.k;
            PathData pathData = this.f22959l;
            byte[] byteArray = this.f22955f.toByteArray();
            String str = f22948v;
            JL_Log.d(str, "onFileReadStop", "isEnd = " + z10 + ", storage = " + sDCardBean + ", data size = " + byteArray.length);
            List<FileStruct> dataHasPacket = this.f22951a.dataHasPacket() ? FileBrowseUtil.parseDataHasPacket(byteArray) : FileBrowseUtil.parseData(byteArray);
            this.f22955f.reset();
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                JL_Log.e(str, "onFileReadStop", "not found read folder. " + sDCardBean);
                c();
                this.c.onFileReadFailed(16387);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (FileStruct fileStruct : dataHasPacket) {
                if (fileStruct != null) {
                    JL_Log.d(f22948v, "onFileReadStop", "" + fileStruct);
                    arrayList.add(fileStruct.isFile() ? new RegFile(currentReadFile, fileStruct) : new Folder(currentReadFile, fileStruct));
                }
            }
            if (!arrayList.isEmpty() && ((File) arrayList.get(0)).getDevIndex() != currentReadFile.getDevIndex()) {
                JL_Log.w(f22948v, "onFileReadStop", "File data does not match.");
                b(pathData, sDCardBean);
                return;
            }
            if (!z10 && dataHasPacket.isEmpty()) {
                z10 = true;
            }
            currentReadFile.addChild(arrayList);
            currentReadFile.setLoadFinished(z10);
            c();
            this.c.onFileReceiver(dataHasPacket);
            this.c.onFileReadStop(z10);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileStructureChange(FileChangeInfo fileChangeInfo) {
        List<SDCardBean> onlineDev;
        SDCardBean next;
        Folder currentReadFile;
        Folder parent;
        if (fileChangeInfo == null || (onlineDev = getOnlineDev()) == null || onlineDev.isEmpty()) {
            return;
        }
        Iterator<SDCardBean> it = onlineDev.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getDevHandler() != fileChangeInfo.getDevHandle());
        if (next == null || next.getDevHandler() != fileChangeInfo.getDevHandle() || (currentReadFile = getCurrentReadFile(next)) == null) {
            return;
        }
        do {
            parent = currentReadFile.getParent();
            if (parent != null) {
                currentReadFile = parent;
            }
        } while (parent != null);
        String str = f22948v;
        JL_Log.d(str, "onFileStructureChange", currentReadFile + ",\n " + fileChangeInfo);
        Folder folderA = a(currentReadFile, fileChangeInfo.getFilePath());
        JL_Log.d(str, "onFileStructureChange", "op = " + fileChangeInfo.getOp() + ", targetFolder = " + folderA);
        if (folderA == null) {
            return;
        }
        int op = fileChangeInfo.getOp();
        if (op == 1) {
            folderA.removeChild(fileChangeInfo.getCluster());
        } else {
            if (op != 2) {
                return;
            }
            folderA.setLoadFinished(false);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcDataReceive(byte[] bArr) throws Throwable {
        byte[] bArr2 = this.f22964q;
        if (bArr2 != null) {
            int i3 = this.f22965r;
            if (bArr.length + i3 > bArr2.length) {
                byte[] bArr3 = new byte[bArr2.length * 2];
                System.arraycopy(bArr2, 0, bArr3, 0, i3);
                this.f22964q = bArr3;
            }
            String str = f22948v;
            StringBuilder sb2 = new StringBuilder("lrcBuffer ---> ");
            byte[] bArr4 = this.f22964q;
            sb2.append(CHexConver.byte2HexStr(bArr4, bArr4.length));
            JL_Log.d(str, "onLrcDataReceive", sb2.toString());
            System.arraycopy(bArr, 3, this.f22964q, this.f22965r, bArr.length - 3);
            this.f22965r = (bArr.length - 3) + this.f22965r;
            if ((bArr[0] & 255) == 255) {
                onLrcReadStop();
            }
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadFailed(int i3) {
        JL_Log.d(f22948v, "onLrcReadFailed", "reason : " + i3);
        this.f22965r = 0;
        this.f22964q = null;
        this.f22953d.onLrcReadFailed(i3);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStart() {
        this.f22965r = 0;
        this.f22964q = new byte[3072];
        this.f22953d.onLrcReadStart();
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStop() throws Throwable {
        int i3;
        String str;
        Throwable th;
        FileOutputStream fileOutputStream;
        byte[] bArr = this.f22964q;
        if (bArr == null || (i3 = this.f22965r) < 5) {
            onLrcReadFailed(-1);
            return;
        }
        byte[] bytes = new byte[i3];
        System.arraycopy(bArr, 0, bytes, 0, i3);
        LrcDecoder lrcDecoder = this.f22967t;
        if (lrcDecoder != null) {
            bytes = lrcDecoder.decode(bytes);
        }
        byte b10 = bytes[0];
        if (b10 == -1) {
            str = "utf_16le";
        } else if (b10 == -2 && bytes[1] == -1) {
            str = "utf_16be";
        } else {
            str = (b10 == -17 && bytes[1] == -69 && bytes[2] == -65) ? "utf-8" : "gbk";
        }
        try {
            bytes = new String(bytes, str).getBytes(StandardCharsets.UTF_8);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(a(this.f22960m, this.f22966s));
            try {
                try {
                    fileOutputStream.write(bytes);
                    this.f22965r = 0;
                    this.f22964q = null;
                    try {
                        fileOutputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    a(a(this.f22960m, this.f22966s));
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    onLrcReadFailed(16389);
                    this.f22965r = 0;
                    this.f22964q = null;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                this.f22965r = 0;
                this.f22964q = null;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            this.f22965r = 0;
            this.f22964q = null;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onSdCardChange(List<SDCardBean> list) {
        SDCardBean sDCardBean = this.k;
        this.f22956g.clear();
        this.f22956g.addAll(list);
        for (SDCardBean sDCardBean2 : list) {
            if (!sDCardBean2.isOnline()) {
                cleanCache(sDCardBean2);
                if (sDCardBean2.equals(sDCardBean)) {
                    this.f22963p.removeCallbacksAndMessages(null);
                    if (isReading()) {
                        onFileReadFailed(16384);
                    }
                }
            } else if (getCurrentReadFile(sDCardBean2) == null) {
                this.f22954e.put(a(sDCardBean2), File.createRootFolder(sDCardBean2.getIndex()));
            }
        }
        this.c.onSdCardStatusChange(getOnlineDev());
    }

    public int playFile(FileStruct fileStruct, SDCardBean sDCardBean) {
        if (fileStruct != null && sDCardBean != null) {
            if (b(sDCardBean)) {
                return 16384;
            }
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                return 16387;
            }
            File childFile = currentReadFile.getChildFile(fileStruct.getCluster());
            if (childFile != null && !childFile.isFolder()) {
                return playFile((RegFile) childFile);
            }
        }
        return 4097;
    }

    public void release() {
        JL_Log.i(f22948v, "release", "");
        this.f22961n = false;
        if (this.f22958i != null) {
            this.f22958i.unregisterOnRcspCallback(this.f22962o);
        }
        c();
        cleanCache();
        this.c.release();
        this.f22953d.release();
        this.f22954e.clear();
        x = null;
    }

    public void removeFileObserver(FileObserver fileObserver) {
        this.c.unregisterCallback(fileObserver);
    }

    public void removeLrcReadObserver(LrcReadObserver lrcReadObserver) {
        this.f22953d.unregisterCallback(lrcReadObserver);
    }

    public void setFileBrowseOperator(FileBrowseOperator fileBrowseOperator) {
        this.f22951a = fileBrowseOperator;
    }

    public void setLrcDecoder(LrcDecoder lrcDecoder) {
        this.f22967t = lrcDecoder;
    }

    public void setLrcReadOperator(LrcReadOperator lrcReadOperator) {
        this.f22952b = lrcReadOperator;
    }

    public void setOpenLrcCache(boolean z10) {
        this.f22968u = z10;
    }

    public void setPageSize(int i3) {
        this.f22957h = i3;
    }

    public void startLrcRead(Context context, FileStruct fileStruct) {
        if (this.f22952b != null) {
            java.io.File file = new java.io.File(a(context, fileStruct));
            JL_Log.d(f22948v, "startLrcRead", "path : " + file.getPath());
            if (file.exists()) {
                if (isOpenLrcCache()) {
                    a(file.getPath());
                    return;
                }
                file.delete();
            }
            this.f22960m = context;
            this.f22966s = fileStruct;
            this.f22952b.startLrcRead(new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.5
                @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
                public void onError(int i3) {
                    FileBrowseManager.this.onLrcReadFailed(i3);
                }

                @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
                public void onSuccess() {
                    FileBrowseManager.this.onLrcReadStart();
                }
            });
        }
    }

    public final boolean b(SDCardBean sDCardBean) {
        if (sDCardBean == null) {
            return true;
        }
        return !isOnline(sDCardBean.getIndex());
    }

    public int backBrowse(SDCardBean sDCardBean, boolean z10) {
        if (sDCardBean == null) {
            return 4097;
        }
        if (b(sDCardBean)) {
            return 16384;
        }
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        if (currentReadFile == null) {
            return 16387;
        }
        if (isReading()) {
            JL_Log.w(f22948v, "backBrowse", "Reading file data.");
            return 16385;
        }
        Folder parent = currentReadFile.getParent();
        if (parent == null) {
            parent = currentReadFile;
        }
        String str = f22948v;
        JL_Log.d(str, "backBrowse", "" + parent);
        this.f22954e.put(a(sDCardBean), parent);
        int iListFiles = listFiles(parent, 1, z10);
        if (iListFiles != 0) {
            this.f22954e.put(a(sDCardBean), currentReadFile);
            JL_Log.d(str, "backBrowse", "result = " + iListFiles + ", target = " + parent + ",\n currentFolder = " + currentReadFile);
        }
        return iListFiles;
    }

    public final void c() {
        a(false);
        this.f22955f.reset();
        b();
        this.f22963p.removeCallbacksAndMessages(null);
        this.k = null;
        this.f22959l = null;
    }

    public int deleteFile(SDCardBean sDCardBean, List<FileStruct> list, boolean z10, DeleteCallback deleteCallback) {
        if (sDCardBean == null || list == null || list.isEmpty()) {
            return 4097;
        }
        if (b(sDCardBean)) {
            return 16384;
        }
        if (isReading()) {
            return 16385;
        }
        return a(sDCardBean, new ArrayList(list), z10, deleteCallback);
    }

    public int listFiles(Folder folder, int i3, boolean z10) {
        if (folder == null) {
            return 4097;
        }
        SDCardBean onlineStorage = getOnlineStorage(folder);
        if (onlineStorage == null || b(onlineStorage)) {
            JL_Log.w(f22948v, "listFiles", RcspUtil.formatString("Storage[%s] is offline.", onlineStorage));
            return 16384;
        }
        if (onlineStorage.getDevice() == null) {
            JL_Log.w(f22948v, "listFiles", "Wrong parameters.");
            return 4097;
        }
        if (isReading()) {
            JL_Log.w(f22948v, "listFiles", "Reading file data.");
            return 16385;
        }
        List<FileStruct> listA = a(folder, i3);
        int size = listA.size();
        String str = f22948v;
        JL_Log.d(str, "listFiles", folder + ", offset = " + i3 + ", cacheFiles size = " + size);
        if (size > 0) {
            if (z10) {
                JL_Log.d(str, "listFiles", "callback cache file list.");
                this.f22963p.postDelayed(new a(this, 0, listA, a(folder, listA.get(size - 1))), 300L);
            }
            return 0;
        }
        PathData pathDataConvertPathData = folder.convertPathData(onlineStorage, (short) i3, this.f22957h);
        if (pathDataConvertPathData == null) {
            JL_Log.w(str, "listFiles", "File is not in storage.");
            return 16390;
        }
        a(true);
        b(pathDataConvertPathData, onlineStorage);
        return 0;
    }

    public final void b(int i3) {
        b();
        Handler handler = this.f22963p;
        handler.sendMessageDelayed(handler.obtainMessage(4112, i3, 0), WAITING_CMD_TIMEOUT);
    }

    public final void b() {
        this.f22963p.removeMessages(4112);
    }

    public void cleanCache(BluetoothDevice bluetoothDevice) {
        Folder value;
        if (bluetoothDevice == null) {
            return;
        }
        JL_Log.i(f22948v, "cleanCache", "device : " + bluetoothDevice);
        for (Map.Entry<String, Folder> entry : this.f22954e.entrySet()) {
            if (entry.getKey().endsWith(bluetoothDevice.getAddress()) && (value = entry.getValue()) != null) {
                entry.setValue(a(value));
            }
        }
    }

    public final /* synthetic */ void a(List list, boolean z10) {
        this.c.onFileReceiver(list);
        this.c.onFileReadStop(z10);
    }

    public final void b(final PathData pathData, final SDCardBean sDCardBean) {
        if (pathData == null || sDCardBean == null) {
            return;
        }
        this.k = sDCardBean;
        this.f22959l = pathData;
        JL_Log.d(f22948v, "sendPathDataToDevice", pathData + ",\n" + sDCardBean);
        this.f22951a.sendPathDataCmd(pathData, FileBrowseUtil.coverPathDataToCmd(pathData), new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.4
            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onError(int i3) {
                String str = FileBrowseManager.f22948v;
                StringBuilder sbP = c.p(i3, "onError :: code = ", ", data = ");
                sbP.append(pathData);
                sbP.append(", ");
                sbP.append(sDCardBean);
                JL_Log.d(str, "sendPathDataToDevice", sbP.toString());
                if (pathData.getType() == 0) {
                    FileBrowseManager.this.onFileReadFailed(i3);
                } else {
                    FileBrowseManager.this.OnFlayCallback(false);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.b(pathData.getType());
                if (pathData.getType() != 0) {
                    JL_Log.d(FileBrowseManager.f22948v, "sendPathDataToDevice", "Ready to play music.");
                } else {
                    JL_Log.d(FileBrowseManager.f22948v, "sendPathDataToDevice", "Ready to receive file data.");
                    FileBrowseManager.this.onFileReadStart();
                }
            }
        });
    }

    public int deleteFile(List<FileStruct> list, boolean z10, DeleteCallback deleteCallback) {
        if (list == null || list.isEmpty()) {
            return 4097;
        }
        return deleteFile(getOnlineStorage(list.get(0)), new ArrayList(list), z10, deleteCallback);
    }

    public int playFile(RegFile regFile) {
        if (regFile == null) {
            return 4097;
        }
        SDCardBean onlineStorage = getOnlineStorage(regFile);
        if (onlineStorage == null || b(onlineStorage)) {
            return 16384;
        }
        if (isReading()) {
            return 16385;
        }
        JL_Log.d(f22948v, "playFile", "" + regFile);
        a(true);
        b(regFile.convertPathData(onlineStorage, (short) 1, this.f22957h), onlineStorage);
        return 0;
    }

    public final /* synthetic */ void a(PathData pathData, SDCardBean sDCardBean) {
        pathData.setRepeatTimes(pathData.getRepeatTimes() - 1);
        b(pathData, sDCardBean);
    }

    public final void a(boolean z10) {
        this.j = z10;
    }

    public final SDCardBean a(int i3) {
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (i3 == sDCardBean.getIndex() && sDCardBean.isOnline()) {
                return sDCardBean;
            }
        }
        return null;
    }

    public void cleanCache(SDCardBean sDCardBean) {
        String strA;
        Folder folder;
        if (sDCardBean == null || (folder = this.f22954e.get((strA = a(sDCardBean)))) == null) {
            return;
        }
        JL_Log.i(f22948v, "cleanCache", sDCardBean + ",\n " + folder);
        this.f22954e.put(strA, a(folder));
    }

    public final int a(final SDCardBean sDCardBean, final List<FileStruct> list, final boolean z10, final DeleteCallback deleteCallback) {
        if (sDCardBean == null || list == null) {
            return 4097;
        }
        if (list.isEmpty()) {
            return 0;
        }
        boolean z11 = list.size() == 1;
        final FileStruct fileStructRemove = list.remove(list.size() - 1);
        a(true);
        final boolean z12 = z11;
        this.f22951a.deleteFile(sDCardBean.getDevHandler(), fileStructRemove.isFile() ? (byte) 1 : (byte) 0, fileStructRemove.getCluster(), z11, z10, new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.3
            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onError(int i3) {
                FileBrowseManager.this.c();
                DeleteCallback deleteCallback2 = deleteCallback;
                if (deleteCallback2 != null) {
                    deleteCallback2.onError(i3, fileStructRemove);
                }
                if (!z12) {
                    FileBrowseManager.this.a(sDCardBean, list, z10, deleteCallback);
                    return;
                }
                DeleteCallback deleteCallback3 = deleteCallback;
                if (deleteCallback3 != null) {
                    deleteCallback3.onFinish();
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.a(fileStructRemove);
                FileBrowseManager.this.c();
                DeleteCallback deleteCallback2 = deleteCallback;
                if (deleteCallback2 != null) {
                    deleteCallback2.onSuccess(fileStructRemove);
                }
                if (!z12) {
                    FileBrowseManager.this.a(sDCardBean, list, z10, deleteCallback);
                    return;
                }
                DeleteCallback deleteCallback3 = deleteCallback;
                if (deleteCallback3 != null) {
                    deleteCallback3.onFinish();
                }
            }
        });
        return 0;
    }

    public final String a(SDCardBean sDCardBean) {
        if (sDCardBean == null) {
            return "";
        }
        BluetoothDevice device = sDCardBean.getDevice();
        if (device == null) {
            return String.valueOf(sDCardBean.getIndex());
        }
        return sDCardBean.getIndex() + "-" + device.getAddress();
    }

    public int appenBrowse(Folder folder) {
        if (folder == null) {
            return 4097;
        }
        SDCardBean sDCardBeanA = a(folder.getDevIndex());
        if (sDCardBeanA == null || b(sDCardBeanA)) {
            return 16384;
        }
        return appenBrowse(folder.getFileStruct(), sDCardBeanA);
    }

    public final List<FileStruct> a(Folder folder, int i3) {
        SDCardBean onlineStorage = getOnlineStorage(folder);
        if (onlineStorage == null) {
            return new ArrayList();
        }
        Folder currentReadFile = getCurrentReadFile(onlineStorage);
        if (currentReadFile == null) {
            return new ArrayList();
        }
        int childCount = currentReadFile.getChildCount();
        boolean zIsLoadFinished = currentReadFile.isLoadFinished(false);
        JL_Log.d(f22948v, "readCacheFiles", childCount + ", offset = " + i3 + ", isLoadFinished = " + zIsLoadFinished);
        if (zIsLoadFinished && childCount >= i3) {
            int i10 = i3 - 1;
            return currentReadFile.getChildFileStructs().subList(i10, childCount + i10);
        }
        if (childCount < (this.f22957h + i3) - 1) {
            return new ArrayList();
        }
        int i11 = i3 - 1;
        return currentReadFile.getChildFileStructs().subList(i11, this.f22957h + i11);
    }

    public final boolean a(Folder folder, FileStruct fileStruct) {
        SDCardBean onlineStorage;
        Folder currentReadFile;
        if (folder == null || fileStruct == null || (onlineStorage = getOnlineStorage(folder)) == null || (currentReadFile = getCurrentReadFile(onlineStorage)) == null) {
            return false;
        }
        return currentReadFile.isEndElement(fileStruct);
    }

    public final void a(FileStruct fileStruct) {
        SDCardBean sDCardBeanA;
        Folder currentReadFile;
        if (fileStruct == null || (sDCardBeanA = a(fileStruct.getDevIndex())) == null || (currentReadFile = getCurrentReadFile(sDCardBeanA)) == null) {
            return;
        }
        for (currentReadFile = getCurrentReadFile(sDCardBeanA); currentReadFile != null && !currentReadFile.removeChild(fileStruct.getCluster()); currentReadFile = currentReadFile.getParent()) {
        }
    }

    public final Folder a(Folder folder) {
        if (folder == null) {
            return null;
        }
        folder.clean();
        Folder parent = folder.getParent();
        while (true) {
            Folder folder2 = parent;
            Folder folder3 = folder;
            folder = folder2;
            if (folder != null) {
                folder.clean();
                parent = folder.getParent();
            } else {
                folder3.clean();
                return folder3;
            }
        }
    }

    public final Folder a(Folder folder, String str) {
        if (folder == null || str == null || str.isEmpty()) {
            return null;
        }
        String str2 = java.io.File.separator;
        int iLastIndexOf = str.lastIndexOf(str2);
        if (iLastIndexOf != -1 && !str2.equals(str)) {
            int i3 = 0;
            String strSubstring = str.substring(0, iLastIndexOf);
            String[] strArrSplit = strSubstring.split(str2);
            if (strArrSplit.length == 0) {
                strArrSplit = new String[]{strSubstring};
            }
            int length = strArrSplit.length;
            while (i3 < length) {
                Folder folderFindFolderByName = folder.findFolderByName(strArrSplit[i3]);
                if (folderFindFolderByName == null) {
                    break;
                }
                i3++;
                folder = folderFindFolderByName;
            }
        }
        return folder;
    }

    public final void a(String str) {
        this.f22953d.onLrcReadStop(str);
    }

    public final String a(Context context, FileStruct fileStruct) {
        if (fileStruct == null) {
            return "lrc_Default";
        }
        return a(context) + java.io.File.separator + fileStruct.getName() + fileStruct.getCluster();
    }

    public final String a(Context context) {
        if (context == null) {
            return "";
        }
        if (TextUtils.isEmpty(f22950z)) {
            StringBuilder sbW = o.w(context.getFilesDir().getPath());
            String str = java.io.File.separator;
            sbW.append(str);
            sbW.append(context.getPackageName());
            sbW.append(str);
            sbW.append("lrcCache");
            f22950z = sbW.toString();
        }
        java.io.File file = new java.io.File(f22950z);
        if (!file.exists() && !file.mkdirs()) {
            JL_Log.w(f22948v, "getLrcCachePath", "can not create lrc cache path");
            return "";
        }
        return file.getPath();
    }
}
