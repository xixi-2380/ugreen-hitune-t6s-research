package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import android.graphics.Color;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.device.AlarmBean;
import com.jieli.jl_rcsp.model.device.AlarmListInfo;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.ChannelInfo;
import com.jieli.jl_rcsp.model.device.DefaultAlarmBell;
import com.jieli.jl_rcsp.model.device.DevStorageInfo;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.DynamicLimiterParam;
import com.jieli.jl_rcsp.model.device.EqInfo;
import com.jieli.jl_rcsp.model.device.EqPresetInfo;
import com.jieli.jl_rcsp.model.device.ExpandFunction;
import com.jieli.jl_rcsp.model.device.FmStatusInfo;
import com.jieli.jl_rcsp.model.device.ID3MusicInfo;
import com.jieli.jl_rcsp.model.device.LightControlInfo;
import com.jieli.jl_rcsp.model.device.MusicNameInfo;
import com.jieli.jl_rcsp.model.device.MusicStatusInfo;
import com.jieli.jl_rcsp.model.device.PlayModeInfo;
import com.jieli.jl_rcsp.model.device.ReverberationParam;
import com.jieli.jl_rcsp.model.device.VoiceMode;
import com.jieli.jl_rcsp.model.device.VolumeInfo;
import com.jieli.jl_rcsp.model.device.health.AutomaticPressureDetection;
import com.jieli.jl_rcsp.model.device.health.BloodOxygenMeasurementAlert;
import com.jieli.jl_rcsp.model.device.health.DisconnectReminder;
import com.jieli.jl_rcsp.model.device.health.EmergencyContact;
import com.jieli.jl_rcsp.model.device.health.ExerciseHeartRateReminder;
import com.jieli.jl_rcsp.model.device.health.FallDetection;
import com.jieli.jl_rcsp.model.device.health.HealthSettingInfo;
import com.jieli.jl_rcsp.model.device.health.HeartRateMeasure;
import com.jieli.jl_rcsp.model.device.health.LiftWristDetection;
import com.jieli.jl_rcsp.model.device.health.SedentaryReminder;
import com.jieli.jl_rcsp.model.device.health.SensorInfo;
import com.jieli.jl_rcsp.model.device.health.SleepDetection;
import com.jieli.jl_rcsp.model.device.health.UserInfo;
import com.jieli.jl_rcsp.tool.callback.RcspEventListenerManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.yalantis.ucrop.view.CropImageView;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RcspDataHandler {
    public static final String c = "rcsp_handler";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f23279d = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f23280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RcspEventListenerManager f23281b;

    public RcspDataHandler(RcspOpImpl rcspOpImpl, RcspEventListenerManager rcspEventListenerManager) {
        this.f23280a = rcspOpImpl;
        this.f23281b = rcspEventListenerManager;
    }

    public final void a(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        if (list == null || (deviceInfo = this.f23280a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0 && attrBean.getType() == 0) {
                boolean z10 = CHexConver.byteToInt(attrData[0]) == 1;
                JL_Log.i(c, "parseAUXData", "onAuxStatusChange >> " + z10);
                deviceInfo.setAuxPlay(z10);
                this.f23281b.onAuxStatusChange(bluetoothDevice, z10);
            }
        }
    }

    public final void b(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (list == null || (deviceInfo = this.f23280a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        ID3MusicInfo iD3MusicInfo = deviceInfo.getiD3MusicInfo();
        if (iD3MusicInfo == null) {
            iD3MusicInfo = new ID3MusicInfo();
        }
        ID3MusicInfo iD3MusicInfo2 = iD3MusicInfo;
        boolean z10 = false;
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                switch (attrBean.getType()) {
                    case 0:
                        String strByte2HexStr = CHexConver.byte2HexStr(attrData);
                        try {
                            str = new String(attrData, StandardCharsets.UTF_8);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            str = null;
                        }
                        if (str != null && attrData.length == 64) {
                            str = str.substring(0, str.length() - 1) + "...";
                        }
                        iD3MusicInfo2.setTitle("00".equals(strByte2HexStr) ? "" : str);
                        break;
                    case 1:
                        String strByte2HexStr2 = CHexConver.byte2HexStr(attrData);
                        try {
                            str2 = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            str2 = null;
                        }
                        if (str2 != null && attrData.length == 64) {
                            str2 = str2.substring(0, str2.length() - 1) + "...";
                        }
                        iD3MusicInfo2.setArtist("00".equals(strByte2HexStr2) ? "" : str2);
                        break;
                    case 2:
                        String strByte2HexStr3 = CHexConver.byte2HexStr(attrData);
                        try {
                            str3 = new String(attrData, StandardCharsets.UTF_8);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            str3 = null;
                        }
                        if (str3 != null && attrData.length == 64) {
                            str3 = str3.substring(0, str3.length() - 1) + "...";
                        }
                        iD3MusicInfo2.setAlbum("00".equals(strByte2HexStr3) ? "" : str3);
                        break;
                    case 3:
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        JL_Log.d(c, "parseBtData", "id3 number: " + iByteToInt);
                        iD3MusicInfo2.setNumber(iByteToInt);
                        break;
                    case 4:
                        int iBytesToInt = attrData.length >= 2 ? CHexConver.bytesToInt(attrData, 0, 2) : 0;
                        JL_Log.d(c, "parseBtData", "id3 allNum: " + iBytesToInt);
                        iD3MusicInfo2.setTotal(iBytesToInt);
                        break;
                    case 5:
                        try {
                            str4 = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e13) {
                            e13.printStackTrace();
                            str4 = null;
                        }
                        JL_Log.d(c, "parseBtData", "id3 genre: " + str4);
                        iD3MusicInfo2.setGenre(str4);
                        break;
                    case 6:
                        int iBytesToInt2 = attrData.length >= 2 ? CHexConver.bytesToInt(attrData, 0, 2) : 0;
                        JL_Log.i(c, "parseBtData", "id3 allTime: " + iBytesToInt2);
                        iD3MusicInfo2.setTotalTime(iBytesToInt2);
                        break;
                    case 7:
                        boolean z11 = (attrData[0] & 1) == 1;
                        JL_Log.d(c, "parseBtData", "id3 isPlay: " + z11);
                        iD3MusicInfo2.setPlayStatus(z11);
                        break;
                    case 8:
                        int iBytesToInt3 = attrData.length >= 4 ? CHexConver.bytesToInt(attrData, 0, 4) / 1000 : 0;
                        JL_Log.d(c, "parseBtData", "id3 currentTime: " + iBytesToInt3);
                        iD3MusicInfo2.setCurrentTime(iBytesToInt3);
                        break;
                    default:
                        continue;
                }
                z10 = true;
            }
        }
        if (z10) {
            deviceInfo.setiD3MusicInfo(iD3MusicInfo2);
            this.f23281b.onID3MusicInfo(bluetoothDevice, iD3MusicInfo2);
        }
    }

    public final void c(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        if (list == null || (deviceInfo = this.f23280a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                byte type = attrBean.getType();
                int i3 = 1;
                if (type == 0) {
                    FmStatusInfo fmStatusInfo = new FmStatusInfo(CHexConver.byteToInt(attrData[0]) == 1, attrData.length > 1 ? CHexConver.byteToInt(attrData[1]) : 0, attrData.length > 3 ? CHexConver.bytesToInt(attrData[2], attrData[3]) / 10.0f : CropImageView.DEFAULT_ASPECT_RATIO, attrData.length > 4 ? CHexConver.byteToInt(attrData[4]) : 0);
                    deviceInfo.setFmStatusInfo(fmStatusInfo);
                    this.f23281b.onFmStatusChange(bluetoothDevice, fmStatusInfo);
                } else if (type == 1) {
                    ArrayList arrayList = new ArrayList();
                    int length = attrData.length;
                    while (length - i3 >= 3) {
                        int iByteToInt = CHexConver.byteToInt(attrData[i3]);
                        float fBytesToInt = CHexConver.bytesToInt(attrData[i3 + 1], attrData[i3 + 2]) / 10.0f;
                        i3 += 3;
                        arrayList.add(new ChannelInfo(iByteToInt, fBytesToInt));
                    }
                    deviceInfo.setChannelInfos(arrayList);
                    this.f23281b.onFmChannelsChange(bluetoothDevice, arrayList);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    public final void d(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        String str;
        int i3;
        int iBytesToInt;
        if (list == null || (deviceInfo = this.f23280a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                byte type = attrBean.getType();
                int iByteToInt = 0;
                if (type == 0) {
                    boolean z10 = (attrData[0] & 1) == 1;
                    if (attrData.length > 4) {
                        byte[] bArr = new byte[4];
                        System.arraycopy(attrData, 1, bArr, 0, 4);
                        int iBytesToInt2 = CHexConver.bytesToInt(bArr) * 1000;
                        if (attrData.length > 8) {
                            System.arraycopy(attrData, 5, bArr, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr) * 1000;
                            if (attrData.length > 9) {
                                iByteToInt = CHexConver.byteToInt(attrData[9]);
                            }
                        } else {
                            iBytesToInt = 0;
                        }
                        i3 = iByteToInt;
                        iByteToInt = iBytesToInt2;
                    } else {
                        i3 = 0;
                        iBytesToInt = 0;
                    }
                    MusicStatusInfo musicStatusInfo = new MusicStatusInfo(z10, iByteToInt, iBytesToInt, i3);
                    deviceInfo.setMusicStatusInfo(musicStatusInfo);
                    deviceInfo.setCurrentDevIndex(CHexConver.intToByte(musicStatusInfo.getCurrentDev()));
                    this.f23281b.onMusicStatusChange(bluetoothDevice, musicStatusInfo);
                } else if (type != 1) {
                    if (type == 2) {
                        int iByteToInt2 = CHexConver.byteToInt(attrData[0]);
                        JL_Log.d(c, "parseMusicData", "music play mode : " + iByteToInt2);
                        PlayModeInfo playModeInfo = new PlayModeInfo(iByteToInt2);
                        deviceInfo.setPlayModeInfo(playModeInfo);
                        this.f23281b.onPlayModeChange(bluetoothDevice, playModeInfo);
                    }
                } else if (attrData.length > 3) {
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(attrData, 0, bArr2, 0, 4);
                    int iBytesToInt3 = CHexConver.bytesToInt(bArr2);
                    if (attrData.length <= 4) {
                        str = null;
                    } else {
                        boolean z11 = (attrData[4] & 255) == 1;
                        if (attrData.length > 5) {
                            try {
                                str = new String(attrData, 5, attrData.length - 5, z11 ? "gbk" : "utf-16le");
                            } catch (UnsupportedEncodingException e10) {
                                e10.printStackTrace();
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                    }
                    MusicNameInfo musicNameInfo = new MusicNameInfo(iBytesToInt3, str);
                    deviceInfo.setMusicNameInfo(musicNameInfo);
                    deviceInfo.setCluster(musicNameInfo.getCluster());
                    this.f23281b.onMusicNameChange(bluetoothDevice, musicNameInfo);
                }
            }
        }
    }

    public final void e(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        String str;
        DeviceInfo deviceInfo = this.f23280a.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != 0 && attrData.length != 0) {
                int i3 = 1;
                int iBytesToInt = 0;
                switch (attrBean.getType()) {
                    case 0:
                        this.f23281b.onBatteryChange(bluetoothDevice, new BatteryInfo(CHexConver.byteToInt(attrData[0])));
                        break;
                    case 1:
                        int maxVol = deviceInfo.getMaxVol();
                        boolean zIsSupportVolumeSync = deviceInfo.isSupportVolumeSync();
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        deviceInfo.setVolume(iByteToInt);
                        this.f23281b.onVolumeChange(bluetoothDevice, new VolumeInfo(maxVol, iByteToInt, zIsSupportVolumeSync));
                        break;
                    case 2:
                        DevStorageInfo devStorageInfo = new DevStorageInfo();
                        devStorageInfo.parseData(attrData);
                        deviceInfo.setDevStorageInfo(devStorageInfo);
                        this.f23281b.onDevStorageInfoChange(bluetoothDevice, devStorageInfo);
                        break;
                    case 4:
                        byte b10 = attrData[0];
                        boolean z10 = (b10 & 128) == 128;
                        int iByteToInt2 = CHexConver.byteToInt(b10) & 127;
                        EqInfo eqInfo = new EqInfo();
                        eqInfo.setMode(iByteToInt2);
                        eqInfo.setDynamic(z10);
                        if (z10) {
                            int i10 = attrData[1];
                            byte[] bArr = new byte[i10];
                            System.arraycopy(attrData, 2, bArr, 0, i10);
                            eqInfo.setValue(bArr);
                            EqPresetInfo eqPresetInfoA = a(list);
                            if (eqPresetInfoA == null) {
                                eqPresetInfoA = deviceInfo.getEqPresetInfo();
                            }
                            if (eqPresetInfoA != null) {
                                eqInfo.setFreqs(eqPresetInfoA.getFreqs());
                            }
                            JL_Log.d(c, "parsePublicData", "eq data freq-->" + eqPresetInfoA);
                        } else {
                            byte[] bArr2 = new byte[0];
                            if (attrData.length > 10) {
                                bArr2 = new byte[10];
                                System.arraycopy(attrData, 1, bArr2, 0, 10);
                            }
                            eqInfo.setValue(bArr2);
                        }
                        deviceInfo.setEqInfo(eqInfo);
                        this.f23281b.onEqChange(bluetoothDevice, eqInfo);
                        break;
                    case 5:
                        try {
                            str = new String(attrData);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            str = null;
                        }
                        deviceInfo.setPlayFileFormat(str);
                        this.f23281b.onFileFormatChange(bluetoothDevice, str);
                        break;
                    case 6:
                        int iByteToInt3 = CHexConver.byteToInt(attrData[0]);
                        deviceInfo.setCurFunction(attrData[0]);
                        JL_Log.i(c, "parsePublicData", "onDeviceModeChange >> " + iByteToInt3);
                        this.f23281b.onDeviceModeChange(bluetoothDevice, iByteToInt3);
                        break;
                    case 7:
                        JL_Log.i(c, "parsePublicData", "SYS_INFO_ATTR_LIGHT");
                        int iByteToInt4 = CHexConver.byteToInt(attrData[0]);
                        int iByteToInt5 = CHexConver.byteToInt(attrData[1]);
                        int iByteToInt6 = CHexConver.byteToInt(attrData[2]);
                        int iByteToInt7 = CHexConver.byteToInt(attrData[3]);
                        int iByteToInt8 = CHexConver.byteToInt(attrData[4]);
                        int iByteToInt9 = CHexConver.byteToInt(attrData[5]);
                        int iByteToInt10 = CHexConver.byteToInt(attrData[6]);
                        LightControlInfo luminance = new LightControlInfo().setSwitchState(iByteToInt4 & 3).setLightMode((iByteToInt4 & 12) >>> 2).setColor(Color.rgb(iByteToInt5, iByteToInt6, iByteToInt7)).setTwinkleMode(iByteToInt8).setTwinkleFreq(iByteToInt9).setSceneMode(iByteToInt10).setHue(CHexConver.bytesToInt(attrData[7], attrData[8])).setSaturation(CHexConver.byteToInt(attrData[9])).setLuminance(CHexConver.byteToInt(attrData[10]));
                        deviceInfo.setLightControlInfo(luminance);
                        this.f23281b.onLightControlInfo(bluetoothDevice, luminance);
                        break;
                    case 8:
                        if (attrData.length >= 2 && attrData.length < 4) {
                            byte[] bArr3 = new byte[2];
                            System.arraycopy(attrData, 0, bArr3, 0, 2);
                            iBytesToInt = CHexConver.bytesToInt(bArr3[0], bArr3[1]);
                        } else if (attrData.length >= 4) {
                            byte[] bArr4 = new byte[4];
                            System.arraycopy(attrData, 0, bArr4, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr4);
                        }
                        float f10 = iBytesToInt / 10.0f;
                        deviceInfo.setFrequency(f10);
                        this.f23281b.onFrequencyTx(bluetoothDevice, f10);
                        break;
                    case 9:
                        this.f23281b.onPeripheralsModeChange(bluetoothDevice, CHexConver.byteToInt(attrData[0]));
                        break;
                    case 10:
                        byte[] bArr5 = new byte[0];
                        boolean z11 = attrData[0] == 1;
                        if (z11 && attrData.length > 6) {
                            bArr5 = new byte[6];
                            System.arraycopy(attrData, 1, bArr5, 0, 6);
                        }
                        this.f23281b.onPeripheralsConnectStatusChange(bluetoothDevice, z11, CHexConver.hexDataCovetToAddress(bArr5));
                        break;
                    case 11:
                        if (attrData.length >= 8) {
                            this.f23281b.onHighAndBassChange(bluetoothDevice, CHexConver.bytesToInt(attrData, 0, 4), CHexConver.bytesToInt(attrData, 4, 4));
                        }
                        break;
                    case 12:
                        JL_Log.d(c, "parsePublicData", "eq preset data-->" + CHexConver.byte2HexStr(attrData, attrData.length));
                        EqPresetInfo eqPresetInfoA2 = a(attrBean);
                        deviceInfo.setEqPresetInfo(eqPresetInfoA2);
                        this.f23281b.onEqPresetChange(bluetoothDevice, eqPresetInfoA2);
                        break;
                    case 13:
                        if (attrData.length >= 9) {
                            byte[] bArr6 = new byte[9];
                            System.arraycopy(attrData, 0, bArr6, 0, 9);
                            VoiceMode voiceMode = VoiceMode.parse(bArr6);
                            deviceInfo.setCurrentVoiceMode(voiceMode);
                            this.f23281b.onCurrentVoiceMode(bluetoothDevice, voiceMode);
                        }
                        break;
                    case 14:
                        int i11 = attrData[0];
                        if (i11 > 0 && attrData.length >= (i11 * 9) + 1) {
                            byte[] bArr7 = new byte[9];
                            ArrayList arrayList = new ArrayList();
                            for (int i12 = 0; i12 < i11; i12++) {
                                System.arraycopy(attrData, i3, bArr7, 0, 9);
                                i3 += 9;
                                arrayList.add(VoiceMode.parse(bArr7));
                            }
                            deviceInfo.setVoiceModeList(arrayList);
                            this.f23281b.onVoiceModeList(bluetoothDevice, arrayList);
                        }
                        break;
                    case 15:
                        JL_Log.e(c, "parsePublicData", "phone status change ：" + CHexConver.byte2HexStr(attrData));
                        int iByteToInt11 = CHexConver.byteToInt(attrData[0]);
                        deviceInfo.setPhoneStatus(iByteToInt11);
                        this.f23281b.onPhoneCallStatusChange(bluetoothDevice, iByteToInt11);
                        break;
                    case 16:
                        int length = attrData.length;
                        byte[] bArr8 = new byte[length];
                        System.arraycopy(attrData, 0, bArr8, 0, length);
                        a(bluetoothDevice, bArr8);
                        break;
                    case 17:
                        EqInfo eqInfo2 = new EqInfo();
                        eqInfo2.setDynamic(true);
                        eqInfo2.setMode(0);
                        int i13 = attrData[0];
                        int[] iArr = new int[i13];
                        while (iBytesToInt < i13) {
                            iArr[iBytesToInt] = CHexConver.bytesToInt(attrData, i3, 2);
                            iBytesToInt++;
                            i3 += 2;
                        }
                        eqInfo2.setFreqs(iArr);
                        deviceInfo.setSoundCardEqInfo(eqInfo2);
                        break;
                    case 18:
                        EqInfo soundCardEqInfo = deviceInfo.getSoundCardEqInfo();
                        if (soundCardEqInfo != null) {
                            int i14 = attrData[0];
                            byte[] bArr9 = new byte[i14];
                            System.arraycopy(attrData, 1, bArr9, 0, i14);
                            soundCardEqInfo.setValue(bArr9);
                            deviceInfo.setSoundCardEqInfo(soundCardEqInfo);
                            this.f23281b.onSoundCardEqChange(bluetoothDevice, soundCardEqInfo);
                        }
                        break;
                    case 19:
                        JL_Log.d(c, "parsePublicData", "SYS_INFO_ATTR_SOUND_CARD : " + CHexConver.byte2HexStr(attrData));
                        if (attrData.length >= 8) {
                            long jBytesToLong = CHexConver.bytesToLong(attrData, 0, 8);
                            JL_Log.d(c, "parsePublicData", "mask  ->  " + CHexConver.byte2HexStr(attrData, 8));
                            byte[] bArr10 = new byte[0];
                            if (attrData.length > 8) {
                                int length2 = attrData.length - 8;
                                byte[] bArr11 = new byte[length2];
                                System.arraycopy(attrData, 8, bArr11, 0, length2);
                                JL_Log.d(c, "parsePublicData", "values  ->  " + CHexConver.byte2HexStr(bArr11));
                                bArr10 = bArr11;
                            }
                            this.f23281b.onSoundCardStatusChange(bluetoothDevice, jBytesToLong, bArr10);
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        Iterator<AttrBean> it;
        int i3;
        String str;
        String str2;
        int i10;
        byte b10;
        byte b11;
        int iBytesToInt;
        AlarmBean alarmBean;
        List<AlarmBean> alarmBeans;
        if (list == null || (deviceInfo = this.f23280a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        int iB = b(list);
        Iterator<AttrBean> it2 = list.iterator();
        while (it2.hasNext()) {
            AttrBean next = it2.next();
            byte[] attrData = next.getAttrData();
            if (attrData == 0 || attrData.length == 0) {
                it = it2;
            } else {
                byte type = next.getType();
                int i11 = 5;
                int i12 = 1;
                boolean z10 = false;
                if (type != 1) {
                    if (type == 2 || type == 3) {
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        if (deviceInfo.getAlarmListInfo() != null && (alarmBeans = deviceInfo.getAlarmListInfo().getAlarmBeans()) != null && !alarmBeans.isEmpty()) {
                            Iterator<AlarmBean> it3 = alarmBeans.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    alarmBean = null;
                                    break;
                                }
                                AlarmBean next2 = it3.next();
                                if (iByteToInt == next2.getIndex()) {
                                    alarmBean = next2.copy();
                                    break;
                                }
                            }
                        } else {
                            alarmBean = null;
                            break;
                        }
                        if (alarmBean == null) {
                            alarmBean = new AlarmBean();
                            alarmBean.setIndex((byte) iByteToInt);
                            alarmBean.setName("Alarm");
                            Calendar calendar = Calendar.getInstance();
                            alarmBean.setHour((byte) calendar.get(11));
                            alarmBean.setMin((byte) calendar.get(12));
                        }
                        JL_Log.e(c, "parseRTCData", "index = " + iByteToInt + " " + alarmBean);
                        if (next.getType() == 3) {
                            this.f23281b.onAlarmStop(bluetoothDevice, alarmBean);
                        } else {
                            this.f23281b.onAlarmNotify(bluetoothDevice, alarmBean);
                        }
                    } else if (type == 4) {
                        JL_Log.d(c, "parseRTCData", "parse alarm ver " + CHexConver.byte2HexStr(attrData));
                        deviceInfo.setAlarmVersion(iB);
                        if (deviceInfo.getAlarmListInfo() == null) {
                            deviceInfo.setAlarmListInfo(new AlarmListInfo(iB, new ArrayList()));
                        } else {
                            deviceInfo.getAlarmListInfo().setVersion(iB);
                        }
                    } else if (type == 5) {
                        JL_Log.i(c, "parseRTCData", "parse alarm default bell " + CHexConver.byte2HexStr(attrData));
                        int i13 = attrData[0] & 15;
                        ArrayList arrayList = new ArrayList();
                        while (i12 < attrData.length && arrayList.size() < i13) {
                            int i14 = i12 + 1;
                            int i15 = attrData[i12];
                            int i16 = i12 + 2;
                            int i17 = attrData[i14];
                            byte[] bArr = new byte[i17];
                            System.arraycopy(attrData, i16, bArr, 0, i17);
                            i12 = i16 + i17;
                            arrayList.add(new DefaultAlarmBell(i15, new String(bArr), false));
                        }
                        deviceInfo.setAlarmDefaultBells(arrayList);
                        this.f23281b.onAlarmDefaultBellListChange(bluetoothDevice, arrayList);
                    } else if (type == 7) {
                        deviceInfo.setAlarmExpandFlag(attrData[0]);
                    }
                    it = it2;
                } else {
                    int iByteToInt2 = CHexConver.byteToInt(attrData[0]);
                    ArrayList arrayList2 = new ArrayList();
                    if (iByteToInt2 > 0) {
                        int i18 = 1;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= iByteToInt2 || attrData.length - i18 <= i11) {
                                i3 = iB;
                                break;
                            }
                            byte b12 = attrData[i18];
                            int i20 = i18 + 2;
                            boolean z11 = CHexConver.byteToInt(attrData[i18 + 1]) == i12 ? i12 : z10;
                            byte b13 = attrData[i20];
                            byte b14 = attrData[i18 + 3];
                            byte b15 = attrData[i18 + 4];
                            int i21 = i18 + 6;
                            int iByteToInt3 = CHexConver.byteToInt(attrData[i18 + 5]);
                            i3 = iB;
                            if (iByteToInt3 > attrData.length - i21) {
                                break;
                            }
                            if (iByteToInt3 > 0) {
                                try {
                                    str = new String(attrData, i21, iByteToInt3);
                                    i21 += iByteToInt3;
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                    str = null;
                                }
                            } else {
                                str = null;
                            }
                            int alarmVersion = i3 == 0 ? deviceInfo.getAlarmVersion() : i3;
                            int length = attrData.length - i21;
                            int i22 = iByteToInt2;
                            if (alarmVersion != 1 || length <= 6) {
                                str2 = "";
                                i10 = i21;
                                b10 = 0;
                                b11 = 0;
                                iBytesToInt = 0;
                                attrData = attrData;
                            } else {
                                byte b16 = attrData[i21];
                                int i23 = i21 + 2;
                                b10 = attrData[i21 + 1];
                                int i24 = i21;
                                byte[] bArr2 = new byte[4];
                                System.arraycopy(attrData, i23, bArr2, 0, 4);
                                iBytesToInt = CHexConver.bytesToInt(bArr2);
                                int i25 = i24 + 7;
                                int i26 = attrData[i24 + 6] & 255;
                                if (i26 <= attrData.length - i25) {
                                    try {
                                        str2 = new String(attrData, i25, i26);
                                        i10 = i25 + i26;
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                        str2 = "";
                                        i10 = i25;
                                    }
                                } else {
                                    str2 = "";
                                    i10 = i25;
                                }
                                b11 = b16;
                            }
                            arrayList2.add(new AlarmBean().setVersion(alarmVersion).setIndex(b12).setRepeatMode(b13).setName(str).setDevIndex(b10).setHour(b14).setMin(b15).setBellCluster(iBytesToInt).setBellName(str2).setBellType(b11).setOpen(z11));
                            i19++;
                            iB = alarmVersion;
                            i18 = i10;
                            attrData = attrData;
                            it2 = it2;
                            iByteToInt2 = i22;
                            i11 = 5;
                            i12 = 1;
                            z10 = false;
                        }
                        it = it2;
                        iB = i3;
                    } else {
                        it = it2;
                    }
                    AlarmListInfo alarmListInfo = new AlarmListInfo(arrayList2);
                    alarmListInfo.setVersion(iB);
                    deviceInfo.setAlarmListInfo(alarmListInfo);
                    this.f23281b.onAlarmListChange(bluetoothDevice, alarmListInfo);
                }
            }
            it2 = it;
        }
    }

    public void parseAttrMessage(BluetoothDevice bluetoothDevice, byte b10, List<AttrBean> list) {
        if (bluetoothDevice == null || list == null) {
            return;
        }
        if (b10 == -1) {
            e(bluetoothDevice, list);
            return;
        }
        if (b10 == 0) {
            b(bluetoothDevice, list);
            return;
        }
        if (b10 == 1) {
            d(bluetoothDevice, list);
            return;
        }
        if (b10 == 2) {
            f(bluetoothDevice, list);
        } else if (b10 == 3) {
            a(bluetoothDevice, list);
        } else {
            if (b10 != 4) {
                return;
            }
            c(bluetoothDevice, list);
        }
    }

    public void parseHealthSetting(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo = this.f23280a.getDeviceInfo();
        if (deviceInfo == null) {
            return;
        }
        HealthSettingInfo healthSettingInfo = deviceInfo.getHealthSettingInfo();
        if (healthSettingInfo == null) {
            healthSettingInfo = new HealthSettingInfo();
            deviceInfo.setHealthSettingInfo(healthSettingInfo);
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            healthSettingInfo.setFuncFlag(attrBean.getType());
            switch (attrBean.getType()) {
                case 1:
                    healthSettingInfo.setSensorInfo(new SensorInfo(CHexConver.bytesToInt(attrData, 0, 2)));
                    break;
                case 2:
                    healthSettingInfo.setSedentaryReminder(new SedentaryReminder(attrData));
                    break;
                case 3:
                    healthSettingInfo.setHeartRateMeasure(new HeartRateMeasure(attrData));
                    break;
                case 4:
                    healthSettingInfo.setExerciseHeartRateReminder(new ExerciseHeartRateReminder(attrData));
                    break;
                case 5:
                    healthSettingInfo.setAutomaticPressureDetection(new AutomaticPressureDetection(attrData));
                    break;
                case 6:
                    healthSettingInfo.setSleepDetection(new SleepDetection(attrData));
                    break;
                case 7:
                    healthSettingInfo.setFallDetection(new FallDetection(attrData));
                    break;
                case 8:
                    healthSettingInfo.setLiftWristDetection(new LiftWristDetection(attrData));
                    break;
                case 9:
                    healthSettingInfo.setUserInfo(new UserInfo(attrData));
                    break;
                case 10:
                    healthSettingInfo.setDisconnectReminder(new DisconnectReminder(attrData));
                    break;
                case 11:
                    healthSettingInfo.setBloodOxygenMeasurementAlert(new BloodOxygenMeasurementAlert(attrData));
                    break;
                case 12:
                    healthSettingInfo.setEmergencyContact(new EmergencyContact(attrData));
                    break;
            }
            this.f23281b.onHealthSettingChange(bluetoothDevice, healthSettingInfo.cloneObject());
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.d(c, "parseFixedLenData", "data ---> " + CHexConver.byte2HexStr(bArr));
        DeviceInfo deviceInfo = this.f23280a.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return;
        }
        ExpandFunction expandFunction = deviceInfo.getExpandFunction();
        int i3 = 4;
        if (bArr.length >= 4) {
            int iBytesToInt = CHexConver.bytesToInt(bArr, 0, 4);
            if (expandFunction == null) {
                expandFunction = new ExpandFunction();
                expandFunction.setMask(iBytesToInt);
            } else {
                expandFunction.setMask(expandFunction.getMask() | iBytesToInt);
            }
            if ((iBytesToInt & 1) == 1 && bArr.length >= 9) {
                byte[] bArr2 = new byte[5];
                System.arraycopy(bArr, 4, bArr2, 0, 5);
                expandFunction.putData(0, bArr2);
                this.f23281b.onExpandFunction(bluetoothDevice, 0, bArr2);
                ReverberationParam data = ReverberationParam.parseData(bArr2);
                if (data != null) {
                    this.f23281b.onReverberation(bluetoothDevice, data);
                }
                i3 = 9;
            }
            if ((iBytesToInt & 2) == 2 && bArr.length >= i3 + 2) {
                byte[] bArr3 = new byte[2];
                System.arraycopy(bArr, i3, bArr3, 0, 2);
                expandFunction.putData(1, bArr3);
                this.f23281b.onExpandFunction(bluetoothDevice, 1, bArr3);
                DynamicLimiterParam data2 = DynamicLimiterParam.parseData(bArr3);
                if (data2 != null) {
                    this.f23281b.onDynamicLimiter(bluetoothDevice, data2);
                }
            }
            deviceInfo.setExpandFunction(expandFunction);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final EqPresetInfo a(List<AttrBean> list) {
        for (AttrBean attrBean : list) {
            if (attrBean.getType() == 12) {
                if (attrBean == null) {
                    return null;
                }
                return a(attrBean);
            }
        }
        attrBean = null;
        if (attrBean == null) {
            return null;
        }
        return a(attrBean);
    }

    public final EqPresetInfo a(AttrBean attrBean) {
        EqPresetInfo eqPresetInfo = new EqPresetInfo();
        byte[] attrData = attrBean.getAttrData();
        ArrayList arrayList = new ArrayList();
        int i3 = attrData[0];
        int[] iArr = new int[i3];
        int i10 = 1;
        for (int i11 = 0; i11 < i3; i11++) {
            iArr[i11] = ((attrData[i10] & 255) << 8) | (attrData[i10 + 1] & 255);
            i10 += 2;
        }
        for (int i12 = 0; i12 < 7; i12++) {
            byte[] bArr = new byte[i3];
            byte b10 = (byte) (attrData[i10] & 127);
            System.arraycopy(attrData, i10 + 1, bArr, 0, i3);
            EqInfo eqInfo = new EqInfo(b10, bArr, iArr);
            eqInfo.setDynamic((attrData[i10] & 128) == 128);
            arrayList.add(eqInfo);
            i10 += i3 + 1;
        }
        eqPresetInfo.setNumber(i3);
        eqPresetInfo.setFreqs(iArr);
        eqPresetInfo.setEqInfos(arrayList);
        JL_Log.d(c, "parseEqPresetInfo", "eq--->" + eqPresetInfo);
        return eqPresetInfo;
    }

    public final int b(List<AttrBean> list) {
        for (AttrBean attrBean : list) {
            if (attrBean.getType() == 4) {
                return attrBean.getAttrData()[0] & 7;
            }
        }
        return 0;
    }
}
