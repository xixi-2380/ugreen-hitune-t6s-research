package com.jieli.jl_rcsp.model;

import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.model.device.settings.v0.DialExpandInfo;
import com.jieli.jl_rcsp.util.CHexConver;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WatchConfigure extends DeviceConfiguration {
    private DialExpandInfo dialExpandInfo;
    private FunctionOption functionOption;
    private NecessaryFunc necessaryFunc;
    private SportHealthConfigure sportHealthConfigure;
    private SystemSetup systemSetup;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DataBlock {
        public byte[] data;
        public int offset;

        private DataBlock() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FunctionOption {
        private final byte[] data;
        private boolean isSupportAICloud;
        private boolean isSupportAIDial;
        private boolean isSupportAlarmSetting;
        private boolean isSupportContacts;
        private boolean isSupportDialExpandInfo;
        private boolean isSupportFileBrowse;
        private boolean isSupportMessageSync;
        private boolean isSupportMusicTransfer;
        private boolean isSupportNetworkModule;
        private boolean isSupportPlatformInfo;
        private boolean isSupportSearchDevice;
        private boolean isSupportWeatherSync;
        private final int version;

        public FunctionOption(int i3, byte[] bArr) throws RuntimeException {
            this.version = i3;
            this.data = bArr;
            parseData(i3, bArr);
        }

        private void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr == null || bArr.length < 1) {
                throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
            }
            byte b10 = bArr[0];
            this.isSupportContacts = CHexConver.checkBitValue(b10, 0);
            this.isSupportFileBrowse = CHexConver.checkBitValue(b10, 1);
            this.isSupportMusicTransfer = CHexConver.checkBitValue(b10, 2);
            this.isSupportAlarmSetting = CHexConver.checkBitValue(b10, 3);
            this.isSupportMessageSync = CHexConver.checkBitValue(b10, 4);
            this.isSupportWeatherSync = CHexConver.checkBitValue(b10, 5);
            this.isSupportSearchDevice = CHexConver.checkBitValue(b10, 6);
            this.isSupportAICloud = CHexConver.checkBitValue(b10, 7);
            if (bArr.length <= 1) {
                return;
            }
            byte b11 = bArr[1];
            this.isSupportAIDial = CHexConver.checkBitValue(b11, 0);
            this.isSupportPlatformInfo = CHexConver.checkBitValue(b11, 1);
            this.isSupportNetworkModule = CHexConver.checkBitValue(b11, 2);
            this.isSupportDialExpandInfo = CHexConver.checkBitValue(b11, 3);
        }

        public byte[] getData() {
            return this.data;
        }

        public int getVersion() {
            return this.version;
        }

        public boolean isSupportAICloud() {
            return this.isSupportAICloud;
        }

        public boolean isSupportAIDial() {
            return this.isSupportAIDial;
        }

        public boolean isSupportAlarmSetting() {
            return this.isSupportAlarmSetting;
        }

        public boolean isSupportContacts() {
            return this.isSupportContacts;
        }

        public boolean isSupportDialExpandInfo() {
            return this.isSupportDialExpandInfo;
        }

        public boolean isSupportFileBrowse() {
            return this.isSupportFileBrowse;
        }

        public boolean isSupportMessageSync() {
            return this.isSupportMessageSync;
        }

        public boolean isSupportMusicTransfer() {
            return this.isSupportMusicTransfer;
        }

        public boolean isSupportNetworkModule() {
            return this.isSupportNetworkModule;
        }

        public boolean isSupportPlatformInfo() {
            return this.isSupportPlatformInfo;
        }

        public boolean isSupportSearchDevice() {
            return this.isSupportSearchDevice;
        }

        public boolean isSupportWeatherSync() {
            return this.isSupportWeatherSync;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FunctionOption{isSupportContacts=");
            sb2.append(this.isSupportContacts);
            sb2.append(", isSupportFileBrowse=");
            sb2.append(this.isSupportFileBrowse);
            sb2.append(", isSupportMusicTransfer=");
            sb2.append(this.isSupportMusicTransfer);
            sb2.append(", isSupportAlarmSetting=");
            sb2.append(this.isSupportAlarmSetting);
            sb2.append(", isSupportMessageSync=");
            sb2.append(this.isSupportMessageSync);
            sb2.append(", isSupportWeatherSync=");
            sb2.append(this.isSupportWeatherSync);
            sb2.append(", isSupportSearchDevice=");
            sb2.append(this.isSupportSearchDevice);
            sb2.append(", isSupportAICloud=");
            sb2.append(this.isSupportAICloud);
            sb2.append(", isSupportAIDial=");
            sb2.append(this.isSupportAIDial);
            sb2.append(", isSupportPlatformInfo=");
            sb2.append(this.isSupportPlatformInfo);
            sb2.append(", isSupportNetworkModule=");
            sb2.append(this.isSupportNetworkModule);
            sb2.append(", isSupportDialExpandInfo=");
            return d1.u(sb2, this.isSupportDialExpandInfo, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class NecessaryFunc {
        private final byte[] data;
        private boolean isSupportDialBrowse;
        private boolean isSupportDialOp;
        private boolean isSupportDialSwitch;
        private boolean isSupportOTA;
        private boolean isSupportResourceUpdate;
        private final int version;

        public NecessaryFunc(int i3, byte[] bArr) throws RuntimeException {
            this.version = i3;
            this.data = bArr;
            parseData(i3, bArr);
        }

        private void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isSupportOTA = (b10 & 1) == 1;
                    this.isSupportResourceUpdate = ((b10 >> 1) & 1) == 1;
                    this.isSupportDialOp = ((b10 >> 2) & 1) == 1;
                    this.isSupportDialSwitch = ((b10 >> 3) & 1) == 1;
                    this.isSupportDialBrowse = ((b10 >> 4) & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public byte[] getData() {
            return this.data;
        }

        public int getVersion() {
            return this.version;
        }

        public boolean isSupportDialBrowse() {
            return this.isSupportDialBrowse;
        }

        public boolean isSupportDialOp() {
            return this.isSupportDialOp;
        }

        public boolean isSupportDialSwitch() {
            return this.isSupportDialSwitch;
        }

        public boolean isSupportOTA() {
            return this.isSupportOTA;
        }

        public boolean isSupportResourceUpdate() {
            return this.isSupportResourceUpdate;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("NecessaryFunc{isSupportOTA=");
            sb2.append(this.isSupportOTA);
            sb2.append(", isSupportResourceUpdate=");
            sb2.append(this.isSupportResourceUpdate);
            sb2.append(", isSupportDialOp=");
            sb2.append(this.isSupportDialOp);
            sb2.append(", isSupportDialSwitch=");
            sb2.append(this.isSupportDialSwitch);
            sb2.append(", isSupportDialBrowse=");
            return d1.u(sb2, this.isSupportDialBrowse, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SystemSetup {
        private final byte[] data;
        private boolean isSupportBtDisconnectSetting;
        private boolean isSupportDNDMode;
        private boolean isSupportExerciseSetting;
        private boolean isSupportScreenSetting;
        private boolean isSupportVibrationSetting;
        private final int version;

        public SystemSetup(int i3, byte[] bArr) throws RuntimeException {
            this.version = i3;
            this.data = bArr;
            parseData(i3, bArr);
        }

        private void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isSupportScreenSetting = (b10 & 1) == 1;
                    this.isSupportVibrationSetting = ((b10 >> 1) & 1) == 1;
                    this.isSupportDNDMode = ((b10 >> 2) & 1) == 1;
                    this.isSupportExerciseSetting = ((b10 >> 3) & 1) == 1;
                    this.isSupportBtDisconnectSetting = ((b10 >> 4) & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public byte[] getData() {
            return this.data;
        }

        public int getVersion() {
            return this.version;
        }

        public boolean isSupportBtDisconnectSetting() {
            return this.isSupportBtDisconnectSetting;
        }

        public boolean isSupportDNDMode() {
            return this.isSupportDNDMode;
        }

        public boolean isSupportExerciseSetting() {
            return this.isSupportExerciseSetting;
        }

        public boolean isSupportScreenSetting() {
            return this.isSupportScreenSetting;
        }

        public boolean isSupportVibrationSetting() {
            return this.isSupportVibrationSetting;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SystemSetup{isSupportScreenSetting=");
            sb2.append(this.isSupportScreenSetting);
            sb2.append(", isSupportVibrationSetting=");
            sb2.append(this.isSupportVibrationSetting);
            sb2.append(", isSupportDNDMode=");
            sb2.append(this.isSupportDNDMode);
            sb2.append(", isSupportExerciseSetting=");
            sb2.append(this.isSupportExerciseSetting);
            sb2.append(", isSupportBtDisconnectSetting=");
            return d1.u(sb2, this.isSupportBtDisconnectSetting, '}');
        }
    }

    public WatchConfigure(int i3, byte[] bArr) throws RuntimeException {
        super(0, i3, bArr);
        parsePayload(bArr);
    }

    private void getDataBlock(byte[] bArr, DataBlock dataBlock) {
        if (bArr == null || dataBlock == null) {
            return;
        }
        int i3 = dataBlock.offset;
        byte[] bArr2 = new byte[2];
        int i10 = 0;
        while (true) {
            int i11 = i3 + 2;
            if (i11 > bArr.length) {
                i10 = 0;
                break;
            }
            System.arraycopy(bArr, i3, bArr2, 0, 2);
            byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(bArr2[1]);
            i10 += 2;
            if (CHexConver.byteToInt(booleanArrayBig[booleanArrayBig.length - 1]) == 0) {
                break;
            } else {
                i3 = i11;
            }
        }
        if (i10 <= 0) {
            dataBlock.data = new byte[0];
            return;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr, dataBlock.offset, bArr3, 0, i10);
        dataBlock.data = bArr3;
    }

    private int parseData(int i3, byte[] bArr) throws RuntimeException {
        if (i3 != 0) {
            throw new RuntimeException(B.b(i3, "Unsupported version :  "));
        }
        if (bArr == null || bArr.length < 8) {
            throw new RuntimeException("Data exception : " + CHexConver.byte2HexStr(bArr));
        }
        DataBlock dataBlock = new DataBlock();
        int length = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            dataBlock.offset = length;
            getDataBlock(bArr, dataBlock);
            byte[] bArr2 = dataBlock.data;
            if (bArr2.length == 0) {
                throw new RuntimeException("Data exception : not found block");
            }
            if (i10 == 0) {
                this.necessaryFunc = new NecessaryFunc(i3, bArr2);
            } else if (i10 == 1) {
                this.systemSetup = new SystemSetup(i3, bArr2);
            } else if (i10 == 2) {
                this.functionOption = new FunctionOption(i3, bArr2);
            }
            length = dataBlock.offset + dataBlock.data.length;
            dataBlock.offset = length;
        }
        if (length + 2 >= bArr.length) {
            return length;
        }
        int length2 = bArr.length - length;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, length, bArr3, 0, length2);
        int i11 = length + length2;
        this.sportHealthConfigure = new SportHealthConfigure(i3, bArr3);
        return i11;
    }

    public DialExpandInfo getDialExpandInfo() {
        return this.dialExpandInfo;
    }

    public FunctionOption getFunctionOption() {
        return this.functionOption;
    }

    public NecessaryFunc getNecessaryFunc() {
        return this.necessaryFunc;
    }

    public SportHealthConfigure getSportHealthConfigure() {
        return this.sportHealthConfigure;
    }

    public SystemSetup getSystemSetup() {
        return this.systemSetup;
    }

    @Override // com.jieli.jl_rcsp.model.device.DeviceConfiguration
    public int parsePayload(byte[] bArr) throws RuntimeException {
        return parseData(getVersion(), bArr);
    }

    public WatchConfigure setDialExpandInfo(DialExpandInfo dialExpandInfo) {
        this.dialExpandInfo = dialExpandInfo;
        return this;
    }

    public String toString() {
        return "WatchConfigure{version=" + getVersion() + ", data=" + CHexConver.byte2HexStr(getData()) + ", necessaryFunc=" + this.necessaryFunc + ", systemSetup=" + this.systemSetup + ", functionOption=" + this.functionOption + ", sportHealthConfigure=" + this.sportHealthConfigure + ", dialExpandInfo=" + this.dialExpandInfo + '}';
    }
}
