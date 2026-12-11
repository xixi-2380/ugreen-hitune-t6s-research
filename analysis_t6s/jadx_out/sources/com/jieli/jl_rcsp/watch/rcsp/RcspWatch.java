package com.jieli.jl_rcsp.watch.rcsp;

import D0.c;
import E5.f;
import E5.h;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.GsonBuilder;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.model.FileExtMsg;
import com.jieli.jl_fatfs.tool.PackResFormat;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.NetworkOpImpl;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.impl.SettingFunctionImpl;
import com.jieli.jl_rcsp.impl.WatchOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.IWatchManager;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.WatchConfigure;
import com.jieli.jl_rcsp.model.WatchFileContent;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CmdError;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.command.setting.PublicSettingsCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.settings.v0.DialExpandInfo;
import com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.task.GetFileByClusterTask;
import com.jieli.jl_rcsp.task.GetFileTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.UpdateResourceTask;
import com.jieli.jl_rcsp.tool.WatchCallbackManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.jieli.jl_rcsp.watch.WatchBase;
import com.jieli.jl_rcsp.watch.WatchProgressHandler;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RcspWatch extends WatchBase implements IWatchManager, TaskListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f23550o = 4114;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnFatFileProgressListener f23551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OnWatchOpCallback<byte[]> f23552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PackResFormat f23553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ITask f23554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public UpdateResourceTask f23555i;
    public volatile boolean j;
    public volatile boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ExecutorService f23556l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f23557m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FileObserver f23558n;

    /* JADX INFO: renamed from: com.jieli.jl_rcsp.watch.rcsp.RcspWatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AnonymousClass1 implements OnWatchOpCallback<ArrayList<FatFile>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23559a;

        public AnonymousClass1() {
        }

        public final /* synthetic */ void a() {
            RcspWatch.this.listWatchList(this);
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onFailed(BaseError baseError) {
            int i3;
            if (baseError.getSubCode() == 16385 && (i3 = this.f23559a) < 2) {
                this.f23559a = i3 + 1;
                RcspWatch.this.f23557m.postDelayed(new b(this, 0), 500L);
                return;
            }
            JL_Log.e(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH#listWatchList", "onFailed ---> " + baseError);
            this.f23559a = 0;
            RcspWatch.this.b(baseError.getSubCode());
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onSuccess(ArrayList<FatFile> arrayList) {
            JL_Log.i(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH#listWatchList", "onSuccess :: " + arrayList);
            this.f23559a = 0;
            BluetoothDevice connectedDevice = RcspWatch.this.getConnectedDevice();
            WatchConfigure watchConfigure = RcspWatch.this.getWatchConfigure(connectedDevice);
            JL_Log.d(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH", "" + watchConfigure);
            if (watchConfigure != null && watchConfigure.getFunctionOption().isSupportDialExpandInfo()) {
                RcspWatch.this.a(connectedDevice);
            }
            RcspWatch.this.b(0);
            if (watchConfigure != null && watchConfigure.getFunctionOption().isSupportNetworkModule()) {
                RcspWatch rcspWatch = RcspWatch.this;
                if (rcspWatch.a(((WatchBase) rcspWatch).mRcspOp.getDeviceInfo().getNetworkInfo())) {
                    JL_Log.w(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH", "Network Module has exception. ");
                    return;
                }
            }
            JL_Log.w(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH", "isOTAResource = " + ((WatchBase) RcspWatch.this).isOTAResource);
            if (((WatchBase) RcspWatch.this).isOTAResource) {
                ((WatchBase) RcspWatch.this).mWatchCallbackManager.onResourceUpdateUnfinished(connectedDevice);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ListDirObserver implements FileObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OnWatchOpCallback<ArrayList<FatFile>> f23579a;

        public /* synthetic */ ListDirObserver(RcspWatch rcspWatch, OnWatchOpCallback onWatchOpCallback, AnonymousClass1 anonymousClass1) {
            this(onWatchOpCallback);
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadFailed(int i3) {
            OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback = this.f23579a;
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(RcspErrorCode.buildJsonError(13, 12293, i3, null));
            }
            FileBrowseManager.getInstance().removeFileObserver(this);
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStop(boolean z10) {
            if (z10) {
                RcspWatch.this.listWatchList(this.f23579a);
            } else {
                FileBrowseManager.getInstance().loadMore(RcspWatch.this.e());
            }
            if (z10) {
                FileBrowseManager.getInstance().removeFileObserver(this);
            }
        }

        public ListDirObserver(OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
            this.f23579a = onWatchOpCallback;
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStart() {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void OnFlayCallback(boolean z10) {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReceiver(List<FileStruct> list) {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onSdCardStatusChange(List<SDCardBean> list) {
        }
    }

    public RcspWatch(RcspOpImpl rcspOpImpl, WatchCallbackManager watchCallbackManager) {
        super(rcspOpImpl, watchCallbackManager);
        this.f23556l = Executors.newSingleThreadExecutor();
        this.f23557m = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_rcsp.watch.rcsp.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f23581a.a(message);
            }
        });
        this.f23558n = new FileObserver() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.9
            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onSdCardStatusChange(List<SDCardBean> list) {
                RcspWatch.this.i();
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReadStart() {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void OnFlayCallback(boolean z10) {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReadFailed(int i3) {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReadStop(boolean z10) {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReceiver(List<FileStruct> list) {
            }
        };
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public boolean cancelTransfer() {
        return d();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void createWatchFile(String str, boolean z10, OnFatFileProgressListener onFatFileProgressListener) {
        if (e() == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
                return;
            }
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(5);
                return;
            }
            return;
        }
        String fatFilePath = FatUtil.getFatFilePath(str);
        JL_Log.d(this.TAG, "createWatchFile", "fatFilePath : " + fatFilePath + ", OnFatFileProgressListener = " + onFatFileProgressListener);
        a(str, z10, new WatchProgressHandler(this, 1, onFatFileProgressListener));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void deleteWatchFile(String str, final OnFatFileProgressListener onFatFileProgressListener) {
        final SDCardBean sDCardBeanE = e();
        if (sDCardBeanE == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
                return;
            }
            return;
        }
        final FileStruct fileStructA = a(str);
        if (fileStructA == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4);
            }
        } else {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStart(fileStructA.getName());
                onFatFileProgressListener.onProgress(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            deleteFileStart("/" + fileStructA.getName(), new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.6
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                    if (onFatFileProgressListener2 != null) {
                        onFatFileProgressListener2.onStop(baseError.getSubCode());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    RcspWatch.this.a(sDCardBeanE, fileStructA, onFatFileProgressListener);
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.watch.WatchBase, com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void destroy() {
        super.destroy();
        this.j = false;
        d();
        this.f23557m.removeCallbacksAndMessages(null);
        if (!this.f23556l.isShutdown()) {
            this.f23556l.shutdownNow();
        }
        UpdateResourceTask updateResourceTask = this.f23555i;
        if (updateResourceTask != null) {
            updateResourceTask.stopThread();
        }
        FileBrowseManager.getInstance().removeFileObserver(this.f23558n);
        PackResFormat packResFormat = this.f23553g;
        if (packResFormat != null) {
            packResFormat.destroy();
            this.f23553g = null;
        }
        this.f23554h = null;
    }

    public final void f() {
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public String getCurrentBrowsePath() {
        Folder currentReadFile;
        SDCardBean sDCardBeanE = e();
        if (sDCardBeanE == null || (currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanE)) == null) {
            return null;
        }
        return currentReadFile.getPathString();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public FatFile getWatchFileByPath(String str) {
        FileStruct fileStructA = a(str);
        if (fileStructA == null) {
            return null;
        }
        return FatFile.create(fileStructA);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchFileSize(String str, OnWatchOpCallback<WatchFileContent> onWatchOpCallback) {
        if (str != null) {
            RcspOpImpl rcspOpImpl = this.mRcspOp;
            rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashGetFileMsgCmd(str), 5000, new WatchBase.HandleRcspCallback("getWatchFileSize", onWatchOpCallback, new IHandleResult<WatchFileContent, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.8
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public WatchFileContent handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    if (externalFlashIOCtrlCmd.getResponse() == 0) {
                        return null;
                    }
                    return new WatchFileContent(((ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse()).getSize(), ((ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse()).getCrc16());
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    if (externalFlashIOCtrlCmd == null) {
                        return 1;
                    }
                    if (externalFlashIOCtrlCmd.getStatus() != 0) {
                        return externalFlashIOCtrlCmd.getStatus();
                    }
                    if (externalFlashIOCtrlCmd.getResponse() == 0) {
                        return 1;
                    }
                    return ((ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse()).getResult();
                }
            }));
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(19, FatUtil.getFatFsErrorCodeMsg(19)));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchSysLeftSize(OnWatchOpCallback<Long> onWatchOpCallback) {
        RcspOpImpl rcspOpImpl = this.mRcspOp;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashGetLeftSpaceCmd(), new WatchBase.HandleRcspCallback("getWatchSysLeftSize", onWatchOpCallback, new IHandleResult<Long, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Long handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd.getResponse() == 0) {
                    return 0L;
                }
                return Long.valueOf(((long) ((ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse()).getSize()) * 1024);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd == null) {
                    return 1;
                }
                if (externalFlashIOCtrlCmd.getStatus() != 0) {
                    return externalFlashIOCtrlCmd.getStatus();
                }
                if (externalFlashIOCtrlCmd.getResponse() == 0) {
                    return 1;
                }
                return ((ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse()).getResult();
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void init() {
        this.j = false;
        this.k = false;
        FileBrowseManager.getInstance().addFileObserver(this.f23558n);
        this.f23553g = new PackResFormat();
        if (this.f23556l.isShutdown()) {
            this.f23556l = Executors.newSingleThreadExecutor();
        }
        BluetoothDevice connectedDevice = getConnectedDevice();
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo(connectedDevice);
        JL_Log.w(this.TAG, "init", "" + deviceInfo);
        if (deviceInfo == null) {
            b(8192);
            return;
        }
        ExternalFlashMsgResponse externalFlashMsg = getExternalFlashMsg(connectedDevice);
        if (externalFlashMsg != null) {
            setSysException(externalFlashMsg.getSysStatus() != 0);
            JL_Log.w(this.TAG, "init", "isSysException = " + this.isSysException);
            if (this.isSysException) {
                b(externalFlashMsg.getSysStatus());
                return;
            }
        }
        setOTAResource(deviceInfo.getExpandMode() == 1);
        if (!deviceInfo.isSupportDevConfigure()) {
            i();
        } else {
            this.k = true;
            requestDeviceConfigure(new OnWatchOpCallback<WatchConfigure>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.2
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.w(((WatchBase) RcspWatch.this).TAG, "init#requestDeviceConfigure", "onFailed ---> " + baseError);
                    RcspWatch.this.k = false;
                    RcspWatch.this.i();
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(WatchConfigure watchConfigure) {
                    RcspWatch.this.k = false;
                    JL_Log.d(((WatchBase) RcspWatch.this).TAG, "init#requestDeviceConfigure", "" + watchConfigure);
                    if (watchConfigure == null || !watchConfigure.getFunctionOption().isSupportNetworkModule()) {
                        RcspWatch.this.i();
                    } else {
                        NetworkOpImpl.instance(((WatchBase) RcspWatch.this).mRcspOp).queryNetworkInfo(RcspWatch.this.getConnectedDevice(), new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.2.1
                            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                            public void onFailed(BaseError baseError) {
                                JL_Log.w(((WatchBase) RcspWatch.this).TAG, "init#queryNetworkInfo", "onFailed ---> " + baseError);
                                RcspWatch.this.i();
                            }

                            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                            public void onSuccess(Boolean bool) {
                                NetworkInfo networkInfo = ((WatchBase) RcspWatch.this).mStatusManager.getDeviceInfo(RcspWatch.this.getConnectedDevice()).getNetworkInfo();
                                JL_Log.d(((WatchBase) RcspWatch.this).TAG, "init#queryNetworkInfo", networkInfo + ", isInit = " + RcspWatch.this.j);
                                if (RcspWatch.this.j) {
                                    RcspWatch.this.a(networkInfo);
                                } else {
                                    RcspWatch.this.i();
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public boolean isInit() {
        ExternalFlashMsgResponse externalFlashMsg;
        return getConnectedDevice() != null && (externalFlashMsg = getExternalFlashMsg(getConnectedDevice())) != null && externalFlashMsg.getSysStatus() == 0 && this.j;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void listWatchList(OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
        SDCardBean sDCardBeanE = e();
        JL_Log.d(this.TAG, "listWatchList", "flash = " + sDCardBeanE);
        if (sDCardBeanE == null) {
            onCallbackError(onWatchOpCallback, 16384);
            return;
        }
        Folder currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanE);
        JL_Log.d(this.TAG, "listWatchList", "folder = " + currentReadFile);
        if (currentReadFile == null) {
            onCallbackError(onWatchOpCallback, 16387);
            return;
        }
        boolean zIsReading = FileBrowseManager.getInstance().isReading();
        JL_Log.d(this.TAG, "listWatchList", "isReading = " + zIsReading);
        if (zIsReading) {
            onCallbackError(onWatchOpCallback, 16385);
            return;
        }
        List<FileStruct> childFileStructs = currentReadFile.getChildFileStructs();
        if (!currentReadFile.isLoadFinished(false)) {
            FileBrowseManager.getInstance().addFileObserver(new ListDirObserver(this, onWatchOpCallback, null));
            FileBrowseManager.getInstance().loadMore(sDCardBeanE);
            JL_Log.d(this.TAG, "listWatchList", "loadMore >>>> ");
            return;
        }
        ArrayList<FatFile> arrayList = new ArrayList<>();
        for (FileStruct fileStruct : childFileStructs) {
            if (!FatFileSystem.isIgnoreFile(fileStruct.getName())) {
                arrayList.add(FatFile.create(fileStruct));
            }
        }
        JL_Log.d(this.TAG, "listWatchList", "callback ----> " + arrayList.size());
        if (onWatchOpCallback != null) {
            onWatchOpCallback.onSuccess(arrayList);
        }
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onBegin() {
        c();
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onCancel(int i3) {
        JL_Log.w(this.TAG, "Transfer", "onCancel ==== >>> reason = " + i3);
        a(4098);
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onError(int i3, String str) {
        CmdError cmdError;
        JL_Log.e(this.TAG, "Transfer", d.d(i3, "onError ==== >>> code = ", ", message = ", str));
        if (i3 == 12293 && (cmdError = CmdError.parseCmdError(str)) != null && (cmdError.getCmdId() == 27 || cmdError.getCmdId() == 28)) {
            int subCode = cmdError.getSubCode();
            if (subCode == 3) {
                i3 = 12544;
            } else if (subCode == 4) {
                i3 = 20;
            }
        }
        a(i3);
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onFinish() {
        JL_Log.i(this.TAG, "Transfer", "onFinish ==== >>> ");
        a(0);
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onProgress(int i3) {
        a(i3);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void openWatchFile(String str, OnWatchOpCallback<byte[]> onWatchOpCallback) {
        if (e() == null) {
            onCallbackError(onWatchOpCallback, 16384);
            return;
        }
        FileStruct fileStructA = a(str);
        if (fileStructA != null) {
            this.f23552f = onWatchOpCallback;
            d(fileStructA.getCluster());
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(4, FatUtil.getFatFsErrorCodeMsg(4)));
        }
    }

    public void reLoadFolder(OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
        SDCardBean sDCardBeanE = e();
        if (sDCardBeanE != null) {
            FileBrowseManager.getInstance().cleanCache(sDCardBeanE);
        }
        listWatchList(onWatchOpCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void replaceWatchFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (e() == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
            }
        } else if (WatchFileUtil.isFileExist(str)) {
            createWatchFile(str, true, onFatFileProgressListener);
        } else if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(5);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void restoreWatchSystem(OnFatFileProgressListener onFatFileProgressListener) {
        if (e() == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
            }
        } else {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStart("/");
                onFatFileProgressListener.onProgress(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            final WatchProgressHandler watchProgressHandler = new WatchProgressHandler(this, 4, onFatFileProgressListener);
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashRestoreSystemCmd(), 5000, new CustomRcspActionCallback("restoreWatchSystem", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    watchProgressHandler.onStop(baseError.getSubCode());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    watchProgressHandler.onProgress(100.0f);
                    watchProgressHandler.onStop(0);
                }
            }, new IHandleResult<Boolean, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.4
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public Boolean handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    return Boolean.TRUE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    ExternalFlashIOCtrlResponse externalFlashIOCtrlResponse;
                    if (externalFlashIOCtrlCmd == null || (externalFlashIOCtrlResponse = (ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse()) == null) {
                        return -1;
                    }
                    return externalFlashIOCtrlResponse.getResult();
                }
            }));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void updateWatchResource(final String str, final OnUpdateResourceCallback onUpdateResourceCallback) {
        if (e() != null) {
            listWatchList(new OnWatchOpCallback<ArrayList<FatFile>>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.5
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    OnUpdateResourceCallback onUpdateResourceCallback2 = onUpdateResourceCallback;
                    if (onUpdateResourceCallback2 != null) {
                        onUpdateResourceCallback2.onError(baseError.getSubCode(), WatchError.getErrorDesc(baseError.getSubCode()));
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(ArrayList<FatFile> arrayList) {
                    if (RcspWatch.this.f23555i == null) {
                        RcspWatch.this.f23555i = new UpdateResourceTask(RcspWatch.this, str, onUpdateResourceCallback, new ThreadStateListener() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.5.1
                            @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                            public void onFinish(long j) {
                                if (RcspWatch.this.f23555i == null || RcspWatch.this.f23555i.getId() != j) {
                                    return;
                                }
                                RcspWatch.this.f23555i = null;
                            }

                            @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                            public void onStart(long j) {
                            }
                        });
                        RcspWatch.this.f23555i.start();
                    }
                }
            });
        } else if (onUpdateResourceCallback != null) {
            onUpdateResourceCallback.onError(16384, WatchError.getErrorDesc(16384));
        }
    }

    public final void b(String str) {
        if (e() == null) {
            a(16384);
            return;
        }
        ITask iTask = this.f23554h;
        if (iTask == null || !iTask.isRun()) {
            TransferTask.Param param = new TransferTask.Param();
            param.devHandler = e().getDevHandler();
            param.useFlash = true;
            this.f23554h = new TransferTask(this.mRcspOp, str, param);
        } else if (this.f23554h.isRun()) {
            a(4352);
            return;
        }
        this.f23554h.setListener(this);
        ((TransferTask) this.f23554h).setPath(str);
        this.f23554h.start();
    }

    public final void c() {
        this.f23557m.post(new b(this, 1));
    }

    public final void d(int i3) {
        if (e() == null) {
            a(16384);
            return;
        }
        ITask iTask = this.f23554h;
        if (iTask == null || !iTask.isRun()) {
            this.f23554h = new GetFileByClusterTask(this.mRcspOp, new GetFileByClusterTask.Param(e().getDevHandler(), 0, i3, GetFileTask.BYTE_ARRAY_STREAM));
        } else if (this.f23554h.isRun()) {
            a(4352);
            return;
        }
        this.f23554h.setListener(this);
        this.f23554h.start();
    }

    public final SDCardBean e() {
        return a(FileBrowseManager.getInstance().getOnlineDev());
    }

    public final boolean g() {
        ITask iTask = this.f23554h;
        return iTask != null && iTask.isRun();
    }

    public final /* synthetic */ void h() {
        if (this.f23551e != null) {
            ITask iTask = this.f23554h;
            this.f23551e.onStart((iTask == null || !(iTask instanceof TransferTask)) ? null : ((TransferTask) iTask).getPath());
        }
    }

    public final void i() {
        if (this.j || this.k) {
            return;
        }
        SDCardBean sDCardBeanE = e();
        this.f23557m.removeMessages(4114);
        if (sDCardBeanE == null || !sDCardBeanE.isOnline()) {
            this.f23557m.sendEmptyMessageDelayed(4114, 3000L);
        } else {
            this.f23557m.sendEmptyMessage(4114);
        }
    }

    public final /* synthetic */ void c(int i3) {
        OnWatchOpCallback<byte[]> onWatchOpCallback;
        JL_Log.i(this.TAG, "callbackStop", "result = " + i3);
        OnFatFileProgressListener onFatFileProgressListener = this.f23551e;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(i3);
            this.f23551e = null;
        }
        ITask iTask = this.f23554h;
        if (!(iTask instanceof GetFileByClusterTask) || (onWatchOpCallback = this.f23552f) == null) {
            return;
        }
        if (i3 == 0) {
            this.f23552f.onSuccess(((GetFileByClusterTask) iTask).getCacheData());
        } else {
            onWatchOpCallback.onFailed(new BaseError(i3, WatchError.getErrorDesc(i3)));
        }
        this.f23552f = null;
    }

    public final /* synthetic */ boolean a(Message message) {
        if (message.what != 4114) {
            return true;
        }
        if (this.j) {
            return false;
        }
        SDCardBean sDCardBeanE = e();
        JL_Log.w(this.TAG, "MSG_INIT_WATCH", "flash = " + sDCardBeanE);
        if (sDCardBeanE != null && sDCardBeanE.isOnline()) {
            listWatchList(new AnonymousClass1());
            return true;
        }
        b(16384);
        return true;
    }

    public final boolean d() {
        ITask iTask = this.f23554h;
        if (iTask == null || !iTask.isRun()) {
            return false;
        }
        this.f23554h.cancel((byte) 0);
        return true;
    }

    public final void b(int i3) {
        this.j = i3 == 0;
        String str = this.TAG;
        StringBuilder sbP = c.p(i3, "code : ", ", isInit = ");
        sbP.append(this.j);
        JL_Log.i(str, "callbackWatchSystemInit", sbP.toString());
        this.mWatchCallbackManager.onWatchSystemInit(i3);
    }

    public final SDCardBean a(List<SDCardBean> list) {
        int[] iArr = WatchOpImpl.WATCH_STORAGE_INDEX_LIST;
        if (iArr == null) {
            return null;
        }
        for (SDCardBean sDCardBean : list) {
            for (int i3 : iArr) {
                if (sDCardBean.getIndex() == i3) {
                    return sDCardBean;
                }
            }
        }
        return null;
    }

    public final FileStruct a(String str) {
        String fileName = WatchFileUtil.getFileName(str);
        if (fileName == null) {
            JL_Log.w(this.TAG, "getFileStructByFlashPath", "fileName is null.");
            return null;
        }
        SDCardBean sDCardBeanE = e();
        if (sDCardBeanE == null) {
            JL_Log.w(this.TAG, "getFileStructByFlashPath", "flash is null.");
            return null;
        }
        Folder currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanE);
        if (currentReadFile == null) {
            JL_Log.w(this.TAG, "getFileStructByFlashPath", "folder is null.");
            return null;
        }
        List<FileStruct> childFileStructs = currentReadFile.getChildFileStructs();
        for (FileStruct fileStruct : childFileStructs) {
            if (fileName.equalsIgnoreCase(fileStruct.getName())) {
                return fileStruct;
            }
        }
        JL_Log.w(this.TAG, "getFileStructByFlashPath", "not found file info. file size = " + childFileStructs.size() + ", path = " + str);
        return null;
    }

    public final /* synthetic */ void b(float f10) {
        OnFatFileProgressListener onFatFileProgressListener = this.f23551e;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onProgress(f10);
        }
    }

    public final void a(SDCardBean sDCardBean, FileStruct fileStruct, final OnFatFileProgressListener onFatFileProgressListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(fileStruct);
        int iDeleteFile = FileBrowseManager.getInstance().deleteFile(sDCardBean, arrayList, new DeleteCallback() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.10
            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onError(int i3, FileStruct fileStruct2) {
                JL_Log.w(((WatchBase) RcspWatch.this).TAG, "deleteFlashFile", "onError :: code = " + i3 + ", " + fileStruct2);
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onStop(i3);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onSuccess(FileStruct fileStruct2) {
                JL_Log.i(((WatchBase) RcspWatch.this).TAG, "deleteFlashFile", "onSuccess :: " + fileStruct2);
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onProgress(100.0f);
                    onFatFileProgressListener.onStop(0);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onFinish() {
            }
        });
        JL_Log.w(this.TAG, "deleteFlashFile", "delResult = " + iDeleteFile);
        if (iDeleteFile == 0 || onFatFileProgressListener == null) {
            return;
        }
        onFatFileProgressListener.onStop(iDeleteFile);
    }

    public final boolean a(String str, byte[] bArr) {
        String jsonFileName = WatchFileUtil.getJsonFileName(str);
        PackResFormat packResFormat = this.f23553g;
        if (packResFormat != null && jsonFileName != null && bArr != null && bArr.length != 0) {
            byte[] fileData = packResFormat.getFileData(bArr, jsonFileName);
            String str2 = this.TAG;
            StringBuilder sb2 = new StringBuilder("data = ");
            sb2.append(CHexConver.byte2HexStr(fileData));
            sb2.append(", text = ");
            sb2.append(fileData == null ? "" : new String(fileData));
            JL_Log.d(str2, "isMatchVersion", sb2.toString());
            if (fileData == null) {
                return false;
            }
            try {
                FileExtMsg fileExtMsg = (FileExtMsg) new GsonBuilder().create().fromJson(new String(fileData).trim(), FileExtMsg.class);
                JL_Log.d(this.TAG, "isMatchVersion", "fileExtMsg = " + fileExtMsg);
                if (fileExtMsg == null) {
                    return false;
                }
                String[] matchVersions = getExternalFlashMsg(this.mRcspOp.getTargetDevice()) != null ? getExternalFlashMsg(this.mRcspOp.getTargetDevice()).getMatchVersions() : null;
                String str3 = this.TAG;
                StringBuilder sb3 = new StringBuilder("matchVersions = ");
                sb3.append(matchVersions == null ? TmpConstant.GROUP_ROLE_UNKNOWN : Arrays.toString(matchVersions));
                JL_Log.d(str3, "isMatchVersion", sb3.toString());
                if (matchVersions == null || matchVersions.length <= 0) {
                    return true;
                }
                for (String str4 : matchVersions) {
                    JL_Log.d(this.TAG, "isMatchVersion", "version = " + str4);
                    if (str4.equalsIgnoreCase(fileExtMsg.getVersionID())) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public final void a(String str, boolean z10, OnFatFileProgressListener onFatFileProgressListener) {
        if (!g()) {
            this.f23551e = onFatFileProgressListener;
            this.f23556l.submit(new com.jieli.jl_filebrowse.a(this, 1, str, z10));
        } else if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(4352);
        }
    }

    public final /* synthetic */ void a(String str, boolean z10) {
        byte[] fileData = WatchFileUtil.readFileData(str);
        if (fileData != null && fileData.length != 0) {
            if (!z10 && !a(str, fileData)) {
                a(16896);
                return;
            } else {
                b(str);
                return;
            }
        }
        a(4);
    }

    public final void a(float f10) {
        this.f23557m.post(new f(this, f10, 1));
    }

    public final void a(int i3) {
        this.f23557m.post(new h(this, i3, 7));
    }

    public final boolean a(NetworkInfo networkInfo) {
        JL_Log.d(this.TAG, "checkNetworkOTAState", "networkInfo = " + networkInfo);
        if (networkInfo == null || !networkInfo.isMandatoryOTA()) {
            return false;
        }
        this.mWatchCallbackManager.onNetworkModuleException(getConnectedDevice(), networkInfo);
        return true;
    }

    public final void a(final BluetoothDevice bluetoothDevice) {
        SettingFunctionImpl.instance(this.mRcspOp).settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new DialExpandInfo()), new OnOperationCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.11
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                JL_Log.d(((WatchBase) RcspWatch.this).TAG, "readDialExpandInfo", "onFailed :: " + baseError);
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(PublicSettingsCmd.Response response) {
                WatchConfigure watchConfigure = RcspWatch.this.getWatchConfigure(bluetoothDevice);
                JL_Log.d(((WatchBase) RcspWatch.this).TAG, "readDialExpandInfo", "onSuccess :: " + response);
                if (watchConfigure == null || !(response.getSettingData() instanceof DialExpandInfo)) {
                    return;
                }
                watchConfigure.setDialExpandInfo((DialExpandInfo) response.getSettingData());
                ((WatchBase) RcspWatch.this).mStatusManager.updateDeviceConfigure(bluetoothDevice, watchConfigure);
            }
        });
    }
}
