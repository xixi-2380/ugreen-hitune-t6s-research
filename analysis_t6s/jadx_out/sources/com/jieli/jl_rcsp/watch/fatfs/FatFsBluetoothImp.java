package com.jieli.jl_rcsp.watch.fatfs;

import D0.c;
import android.bluetooth.BluetoothDevice;
import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.IBluetoothCtrl;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.external_flash.ExtFlashIOCtrlNoResponseCmd;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.tool.WatchCacheManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FatFsBluetoothImp implements IBluetoothCtrl {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f23512e = "FatFsBluetoothImp";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f23513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FatFsWatch f23514b;
    public final DeviceStatusManager c = DeviceStatusManager.getInstance();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WatchCacheManager f23515d = new WatchCacheManager();

    public FatFsBluetoothImp(FatFsWatch fatFsWatch) {
        this.f23514b = fatFsWatch;
        this.f23513a = fatFsWatch.getRcspOp();
    }

    public final int c(BluetoothDevice bluetoothDevice) {
        ExternalFlashMsgResponse extFlashMsg = this.c.getExtFlashMsg(bluetoothDevice);
        if (extFlashMsg == null) {
            return 0;
        }
        return extFlashMsg.getCluster();
    }

    public final int d(BluetoothDevice bluetoothDevice) {
        ExternalFlashMsgResponse extFlashMsg = this.c.getExtFlashMsg(bluetoothDevice);
        if (extFlashMsg == null) {
            return 0;
        }
        return extFlashMsg.getReceiveMtu();
    }

    public final FatFileSystem e(BluetoothDevice bluetoothDevice) {
        if (RcspUtil.deviceEquals(bluetoothDevice, this.f23513a.getTargetDevice())) {
            return this.f23514b.getWatchSystem();
        }
        return null;
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public BluetoothDevice getConnectedDevice() {
        return this.f23513a.getTargetDevice();
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void readFatDataFromDevice(BluetoothDevice bluetoothDevice, int i3, int i10) {
        String str = f23512e;
        JL_Log.d(str, "readFatDataFromDevice", RcspUtil.formatString("device = %s, offset = %d, size = %d", RcspUtil.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i3), Integer.valueOf(i10)));
        FatFileSystem fatFileSystemE = e(bluetoothDevice);
        if (fatFileSystemE == null) {
            JL_Log.w(str, "readFatDataFromDevice", "No Fat File System.");
            a(bluetoothDevice, false, new byte[0]);
        } else {
            fatFileSystemE.createReadBuffer(i10);
            a(bluetoothDevice, i3, i10);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void release() {
        this.f23515d.destroy();
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void sendWriteFlag(final BluetoothDevice bluetoothDevice, boolean z10) {
        String str = f23512e;
        JL_Log.d(str, "sendWriteFlag", RcspUtil.formatString("device = %s, writeFlag = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice), Boolean.valueOf(z10)));
        if (e(bluetoothDevice) != null) {
            this.f23514b.sendWriteProtectFlag(z10, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.2
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    FatFsBluetoothImp.this.a(bluetoothDevice, false);
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    FatFsBluetoothImp.this.a(bluetoothDevice, true);
                }
            });
        } else {
            JL_Log.w(str, "sendWriteFlag", "No Fat File System.");
            a(bluetoothDevice, false);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void writeFatDataToDevice(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        String str = f23512e;
        JL_Log.d(str, "writeFatDataToDevice", RcspUtil.formatString("device = %s, offset = %d, \ndata = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i3), CHexConver.byte2HexStr(bArr)));
        FatFileSystem fatFileSystemE = e(bluetoothDevice);
        if (fatFileSystemE == null) {
            a(bluetoothDevice, "writeFatDataToDevice", "No Fat File System.");
            return;
        }
        fatFileSystemE.setWriteBuffer(bArr);
        if (a(i3)) {
            this.f23515d.putWatchCacheByDevice(bluetoothDevice, new WatchCacheManager.WatchCache().setWriteOffset(i3).setWriteLen(bArr.length).setCrc16(CryptoUtil.CRC16(bArr, (short) 0)));
        }
        if (d(bluetoothDevice) == 0) {
            a(bluetoothDevice, i3, bArr);
            return;
        }
        int leftDevSize = fatFileSystemE.getLeftDevSize();
        JL_Log.i(str, "writeFatDataToDevice", "leftDevSize ==> " + leftDevSize);
        if (leftDevSize > 0) {
            fatFileSystemE.setNeedWriteData(leftDevSize);
            bArr = fatFileSystemE.getNeedSendLeftData();
        }
        b(bluetoothDevice, i3, bArr);
    }

    public final int b(BluetoothDevice bluetoothDevice) {
        ExternalFlashMsgResponse extFlashMsg = this.c.getExtFlashMsg(bluetoothDevice);
        if (extFlashMsg == null) {
            return 0;
        }
        return extFlashMsg.getBlockSize();
    }

    public final void b(BluetoothDevice bluetoothDevice, boolean z10) {
        if (RcspUtil.deviceEquals(bluetoothDevice, this.f23513a.getTargetDevice())) {
            JL_Log.w(f23512e, "updateWriteResult", "device : " + bluetoothDevice + ", isSuccess : " + z10);
            if (this.f23514b.getWatchSystem() != null) {
                this.f23514b.getWatchSystem().updateWriteStatus(z10);
            }
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        int iB = b(bluetoothDevice);
        if (iB == 0) {
            a(bluetoothDevice, "handleWriteFatData", "mtu is 0.");
            return;
        }
        FatFileSystem fatFileSystemE = e(bluetoothDevice);
        if (fatFileSystemE != null && !fatFileSystemE.writeBufferIsEmpty()) {
            int i10 = 0;
            if (bArr.length > iB) {
                byte[] bArr2 = new byte[iB];
                System.arraycopy(bArr, 0, bArr2, 0, iB);
                i10 = 1;
                bArr = bArr2;
            }
            a(bluetoothDevice, i10, i3, bArr);
            return;
        }
        a(bluetoothDevice, "handleWriteFatData", "FatFs is null or write buffer is empty.");
    }

    public final void b(BluetoothDevice bluetoothDevice, int i3, int i10, byte[] bArr) {
        JL_Log.d(f23512e, "writeDataToDeviceModify", "device =" + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", offset = " + i10 + ", flag = " + i3);
        this.f23513a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashWriteDataCmd(i3, i10, bArr), new RcspCommandCallback<ExtFlashIOCtrlNoResponseCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.4
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                FatFsBluetoothImp.this.a(bluetoothDevice2, "writeDataToDeviceModify", "onErrCode ---> " + baseError);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExtFlashIOCtrlNoResponseCmd extFlashIOCtrlNoResponseCmd) {
                FatFileSystem fatFileSystemE = FatFsBluetoothImp.this.e(bluetoothDevice2);
                if (fatFileSystemE == null || fatFileSystemE.writeBufferIsEmpty()) {
                    FatFsBluetoothImp.this.a(bluetoothDevice2, "writeDataToDeviceModify", "fatFs is null or write buffer is empty.");
                    return;
                }
                ExternalFlashIOCtrlParam externalFlashIOCtrlParam = (ExternalFlashIOCtrlParam) extFlashIOCtrlNoResponseCmd.getParam();
                int length = externalFlashIOCtrlParam.getData().length;
                JL_Log.d(FatFsBluetoothImp.f23512e, "writeDataToDeviceModify", RcspUtil.formatString("device = %s, dataLen = %d, ctrlCmd = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice2), Integer.valueOf(length), extFlashIOCtrlNoResponseCmd));
                fatFileSystemE.callbackProgress(length);
                int offset = externalFlashIOCtrlParam.getOffset();
                if (externalFlashIOCtrlParam.getFlag() == 1) {
                    byte[] needSendLeftData = fatFileSystemE.getNeedSendLeftData();
                    FatFsBluetoothImp.this.b(bluetoothDevice2, offset + length, needSendLeftData);
                } else if (FatFsBluetoothImp.this.a(offset)) {
                    FatFsBluetoothImp.this.a(bluetoothDevice2);
                } else {
                    FatFsBluetoothImp.this.a(bluetoothDevice2, 1);
                }
            }
        });
    }

    public final void b(BluetoothDevice bluetoothDevice, final int i3, final byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            int iB = b(bluetoothDevice);
            if (iB == 0) {
                a(bluetoothDevice, "handleWriteFatDataModify", "mtu is 0.");
                return;
            }
            final FatFileSystem fatFileSystemE = e(bluetoothDevice);
            if (fatFileSystemE != null && !fatFileSystemE.writeBufferIsEmpty()) {
                int leftDevSize = fatFileSystemE.getLeftDevSize();
                String str = f23512e;
                StringBuilder sbL = d.l(leftDevSize, iB, "lefDevSize = ", ", mtu = ", ", leftData length = ");
                sbL.append(bArr.length);
                JL_Log.i(str, "handleWriteFatDataModify", sbL.toString());
                int i10 = 1;
                if (leftDevSize < iB) {
                    this.f23513a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashQueryWriteResultCmd(1, CryptoUtil.CRC16(fatFileSystemE.getNeedWriteData(), (short) 0)), new RcspCommandCallback<ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.5
                        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                        public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                            FatFsBluetoothImp.this.a(bluetoothDevice2, "handleWriteFatDataModify", "onErrCode ---> " + baseError);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                        public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                            JL_Log.i(FatFsBluetoothImp.f23512e, "handleWriteFatDataModify", "onCommandResponse = " + externalFlashIOCtrlCmd);
                            ExternalFlashIOCtrlResponse externalFlashIOCtrlResponse = (ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse();
                            int status = externalFlashIOCtrlCmd.getStatus();
                            int result = externalFlashIOCtrlResponse.getResult();
                            if (status == 0 && result == 0) {
                                int size = externalFlashIOCtrlResponse.getSize();
                                if (size > 0) {
                                    fatFileSystemE.setNeedWriteData(size);
                                    FatFsBluetoothImp.this.b(bluetoothDevice2, i3, bArr);
                                    return;
                                }
                                JL_Log.e(FatFsBluetoothImp.f23512e, "handleWriteFatDataModify", "left size is zero. error data");
                            } else {
                                JL_Log.e(FatFsBluetoothImp.f23512e, "handleWriteFatDataModify", RcspUtil.formatString("Device reply bad status(%d). result : %d.", Integer.valueOf(status), Integer.valueOf(result)));
                            }
                            FatFsBluetoothImp.this.b(bluetoothDevice2, false);
                        }
                    });
                    return;
                }
                if (bArr.length <= iB) {
                    i10 = 1 ^ (fatFileSystemE.judgeWriteFinish(bArr.length) ? 1 : 0);
                } else {
                    byte[] bArr2 = new byte[iB];
                    System.arraycopy(bArr, 0, bArr2, 0, iB);
                    bArr = bArr2;
                }
                b(bluetoothDevice, i10, i3, bArr);
                return;
            }
            a(bluetoothDevice, "handleWriteFatDataModify", "fatfs is null or write buffer is empty.");
            return;
        }
        a(bluetoothDevice, "handleWriteFatDataModify", "data is null.");
    }

    public final void a(BluetoothDevice bluetoothDevice, String str) {
        JL_Log.w(f23512e, "updateWriteFailed", "device : " + bluetoothDevice + ", " + str);
        b(bluetoothDevice, false);
    }

    public final void a(BluetoothDevice bluetoothDevice, String str, String str2) {
        a(bluetoothDevice, RcspUtil.formatString("(%s) ---> %s", str, str2));
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, int i10, byte[] bArr) {
        JL_Log.d(f23512e, "writeDataToDevice", "device =" + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", offset = " + i10 + ", flag = " + i3);
        this.f23513a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashWriteDataCmd(i3, i10, bArr), new RcspCommandCallback<ExtFlashIOCtrlNoResponseCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.3
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                FatFsBluetoothImp.this.a(bluetoothDevice2, "writeDataToDevice", RcspUtil.formatString("device = %s, error = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice2), baseError));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExtFlashIOCtrlNoResponseCmd extFlashIOCtrlNoResponseCmd) {
                FatFileSystem fatFileSystemE = FatFsBluetoothImp.this.e(bluetoothDevice2);
                if (fatFileSystemE == null || fatFileSystemE.writeBufferIsEmpty()) {
                    FatFsBluetoothImp.this.a(bluetoothDevice2, "writeDataToDevice", "fatFs is null or write buffer is empty.");
                    return;
                }
                ExternalFlashIOCtrlParam externalFlashIOCtrlParam = (ExternalFlashIOCtrlParam) extFlashIOCtrlNoResponseCmd.getParam();
                int length = externalFlashIOCtrlParam.getData().length;
                JL_Log.d(FatFsBluetoothImp.f23512e, "writeDataToDevice", RcspUtil.formatString("device = %s, ctrlCmd = %s, dataLen = %d", RcspUtil.printBtDeviceInfo(bluetoothDevice2), extFlashIOCtrlNoResponseCmd, Integer.valueOf(length)));
                fatFileSystemE.callbackProgress(length);
                int offset = externalFlashIOCtrlParam.getOffset();
                if (externalFlashIOCtrlParam.isFinalData()) {
                    if (FatFsBluetoothImp.this.a(offset)) {
                        FatFsBluetoothImp.this.a(bluetoothDevice2);
                        return;
                    } else {
                        FatFsBluetoothImp.this.a(bluetoothDevice2, 0);
                        return;
                    }
                }
                int i11 = length + offset;
                byte[] writeLeftData = fatFileSystemE.getWriteLeftData();
                JL_Log.i(FatFsBluetoothImp.f23512e, "writeDataToDevice", RcspUtil.formatString("oldOffset = %d, offset = %d", Integer.valueOf(offset), Integer.valueOf(i11)));
                FatFsBluetoothImp.this.a(bluetoothDevice2, i11, writeLeftData);
            }
        });
    }

    public final void a(BluetoothDevice bluetoothDevice, final int i3) {
        short crc16;
        final FatFileSystem fatFileSystemE = e(bluetoothDevice);
        if (fatFileSystemE == null) {
            a(bluetoothDevice, "queryWriteDataResult", "No Fat File System.");
            return;
        }
        int i10 = 0;
        if (i3 == 1) {
            crc16 = CryptoUtil.CRC16(fatFileSystemE.getNeedWriteData(), (short) 0);
            i10 = 1;
        } else {
            crc16 = fatFileSystemE.getCrc16();
        }
        JL_Log.i(f23512e, "queryWriteDataResult", RcspUtil.formatString("version = %d, crc16 = %d(0x%X), flag = %d.", Integer.valueOf(i3), Short.valueOf(crc16), Short.valueOf(crc16), Integer.valueOf(i10)));
        this.f23513a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashQueryWriteResultCmd(i10, crc16), new RcspCommandCallback<ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.6
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                FatFsBluetoothImp.this.a(bluetoothDevice2, "queryWriteDataResult", "onErrCode ---> " + baseError);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                ExternalFlashIOCtrlResponse externalFlashIOCtrlResponse = (ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse();
                JL_Log.w(FatFsBluetoothImp.f23512e, "queryWriteDataResult", "FlashQueryWriteResultCmd  = " + externalFlashIOCtrlCmd);
                int status = externalFlashIOCtrlCmd.getStatus();
                int result = externalFlashIOCtrlResponse.getResult();
                if (status != 0 || result != 0) {
                    FatFsBluetoothImp.this.a(bluetoothDevice2, "queryWriteDataResult", RcspUtil.formatString("Device reply bad status(%d). result : %d.", Integer.valueOf(status), Integer.valueOf(result)));
                    return;
                }
                if (i3 == 1) {
                    fatFileSystemE.setNeedWriteData(externalFlashIOCtrlResponse.getSize());
                }
                FatFsBluetoothImp.this.b(bluetoothDevice2, true);
            }
        });
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        FatFileSystem fatFileSystemE = e(bluetoothDevice);
        if (fatFileSystemE == null) {
            a(bluetoothDevice, "checkWriteDataResult", "No Fat File System.");
            return;
        }
        WatchCacheManager.WatchCache watchCacheByDevice = this.f23515d.getWatchCacheByDevice(bluetoothDevice);
        if (watchCacheByDevice == null) {
            a(bluetoothDevice, "checkWriteDataResult", "No write data cache.");
            return;
        }
        watchCacheByDevice.setNeedCheckReadData(true);
        fatFileSystemE.createReadBuffer(watchCacheByDevice.getWriteLen());
        a(bluetoothDevice, watchCacheByDevice.getWriteOffset(), watchCacheByDevice.getWriteLen());
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, int i10) {
        int iD = d(bluetoothDevice);
        if (iD == 0) {
            iD = b(bluetoothDevice);
        }
        if (iD == 0) {
            JL_Log.w(f23512e, "handleReadData", "mtu is 0.");
            a(bluetoothDevice, false, new byte[0]);
            return;
        }
        JL_Log.d(f23512e, "handleReadData", d1.k(i3, i10, "offset = ", ", size = "));
        if (i10 <= iD) {
            a(bluetoothDevice, 0, i3, i10);
        } else {
            a(bluetoothDevice, 1, i3, iD);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, boolean z10, byte[] bArr) {
        FatFileSystem fatFileSystemE = e(bluetoothDevice);
        if (fatFileSystemE == null) {
            return;
        }
        String str = f23512e;
        JL_Log.d(str, "updateReadResult", "device : " + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", isSuccess : " + z10);
        if (WatchConstant.ENABLE_WRITE_DATA_CHECK && this.f23515d.isNeedCheckReadData(bluetoothDevice)) {
            WatchCacheManager.WatchCache watchCacheRemoveWatchCacheByDevice = this.f23515d.removeWatchCacheByDevice(bluetoothDevice);
            if (z10) {
                short sCRC16 = CryptoUtil.CRC16(bArr, (short) 0);
                StringBuilder sbP = c.p(sCRC16, "readCrc16 : ", ", cacheCrc16 : ");
                sbP.append((int) watchCacheRemoveWatchCacheByDevice.getCrc16());
                sbP.append(", cache offset = ");
                sbP.append(watchCacheRemoveWatchCacheByDevice.getWriteOffset());
                JL_Log.i(str, "updateReadResult", sbP.toString());
                if (watchCacheRemoveWatchCacheByDevice.getCrc16() == sCRC16) {
                    a(bluetoothDevice, d(bluetoothDevice) != 0 ? 1 : 0);
                    return;
                }
            }
            JL_Log.w(str, "updateReadResult", "isSuccess : " + z10 + ", crc is error. ");
            b(bluetoothDevice, false);
            return;
        }
        fatFileSystemE.updateReadStatus(z10, bArr);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, int i10, int i11) {
        JL_Log.d(f23512e, "readDataFromDevice", RcspUtil.formatString("device = %s, flag = %d, offset=%d, size=%s", RcspUtil.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11)));
        this.f23513a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashReadDataCmd(i3, i10, i11), new RcspCommandCallback<ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.7
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.w(FatFsBluetoothImp.f23512e, "readDataFromDevice", "onErrCode ---> " + baseError);
                FatFsBluetoothImp.this.a(bluetoothDevice2, false, new byte[0]);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                FatFileSystem fatFileSystemE = FatFsBluetoothImp.this.e(bluetoothDevice2);
                if (fatFileSystemE == null || fatFileSystemE.readBufferIsEmpty()) {
                    String str = FatFsBluetoothImp.f23512e;
                    StringBuilder sb2 = new StringBuilder("fatfs = ");
                    sb2.append(fatFileSystemE);
                    sb2.append(", readBufferIsEmpty : ");
                    sb2.append(fatFileSystemE != null && fatFileSystemE.readBufferIsEmpty());
                    JL_Log.w(str, "readDataFromDevice", sb2.toString());
                    FatFsBluetoothImp.this.a(bluetoothDevice2, false, new byte[0]);
                    return;
                }
                ExternalFlashIOCtrlResponse externalFlashIOCtrlResponse = (ExternalFlashIOCtrlResponse) externalFlashIOCtrlCmd.getResponse();
                if (externalFlashIOCtrlResponse == null) {
                    JL_Log.w(FatFsBluetoothImp.f23512e, "readDataFromDevice", "No response.");
                    FatFsBluetoothImp.this.a(bluetoothDevice2, false, new byte[0]);
                    return;
                }
                JL_Log.d(FatFsBluetoothImp.f23512e, "readDataFromDevice", RcspUtil.formatString("device = %s, ctrlCmd = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice2), externalFlashIOCtrlCmd));
                int status = externalFlashIOCtrlCmd.getStatus();
                int result = externalFlashIOCtrlResponse.getResult();
                if (status != 0 || result != 0) {
                    JL_Log.i(FatFsBluetoothImp.f23512e, "readDataFromDevice", RcspUtil.formatString("Device reply bad status(%d). result : %d.", Integer.valueOf(status), Integer.valueOf(result)));
                    FatFsBluetoothImp.this.a(bluetoothDevice2, false, new byte[0]);
                    return;
                }
                ExternalFlashIOCtrlParam externalFlashIOCtrlParam = (ExternalFlashIOCtrlParam) externalFlashIOCtrlCmd.getParam();
                byte[] data = externalFlashIOCtrlResponse.getData();
                int offset = externalFlashIOCtrlParam.getOffset();
                if (data != null && data.length > 0) {
                    fatFileSystemE.putDataInReadBuff(data);
                    offset += data.length;
                }
                if (externalFlashIOCtrlParam.isFinalData()) {
                    FatFsBluetoothImp.this.a(bluetoothDevice2, true, fatFileSystemE.getReadBuffer());
                } else {
                    FatFsBluetoothImp.this.a(bluetoothDevice2, offset, fatFileSystemE.getReadLeftSize());
                }
            }
        });
    }

    public final void a(BluetoothDevice bluetoothDevice, boolean z10) {
        FatFileSystem fatFileSystemE = e(bluetoothDevice);
        if (fatFileSystemE == null) {
            return;
        }
        fatFileSystemE.updateFlagStatus(z10);
    }

    public final boolean a(int i3) {
        return WatchConstant.ENABLE_WRITE_DATA_CHECK && i3 >= 8192 && i3 <= 16384;
    }
}
