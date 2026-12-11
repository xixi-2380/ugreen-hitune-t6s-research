package com.realsil.sdk.bbpro.vendor;

import F6.b;
import android.content.Context;
import com.realsil.sdk.bbpro.DspConfig;
import com.realsil.sdk.bbpro.apt.AptVolumeInfo;
import com.realsil.sdk.bbpro.apt.AptVolumeStatus;
import com.realsil.sdk.bbpro.apt.GetAptVolumeInfoReq;
import com.realsil.sdk.bbpro.authentication.AuthenticationConfigure;
import com.realsil.sdk.bbpro.authentication.AuthenticationState;
import com.realsil.sdk.bbpro.authentication.BindKeyInfo;
import com.realsil.sdk.bbpro.b.d;
import com.realsil.sdk.bbpro.c.c;
import com.realsil.sdk.bbpro.c.e;
import com.realsil.sdk.bbpro.c.f;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.protocol.CommandContract;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.internal.ModelClient;
import com.realsil.sdk.bbpro.internal.UserTask;
import com.realsil.sdk.bbpro.llapt.LlAptBasicInfo;
import com.realsil.sdk.bbpro.llapt.LlAptBrightnessInfo;
import com.realsil.sdk.bbpro.llapt.LlAptBrightnessStatus;
import com.realsil.sdk.bbpro.model.AncGroup;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.model.DspCapability;
import com.realsil.sdk.bbpro.model.KeyMmiSettings;
import com.realsil.sdk.bbpro.multilink.MultiLinkInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.profile.GetStatusReq;
import com.realsil.sdk.bbpro.profile.MmiReq;
import com.realsil.sdk.bbpro.vp.VpToneVolumeLevelSetRsp;
import com.realsil.sdk.bbpro.vp.VpToneVolumeStatusRsp;
import com.th3rdwave.safeareacontext.g;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends ModelClient {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ChargingCaseCallback f25799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DspConfig f25800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AuthenticationConfigure f25801i;
    public com.realsil.sdk.bbpro.c.a j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f25802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f25803m;

    /* JADX INFO: renamed from: com.realsil.sdk.bbpro.vendor.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0143a extends UserTask {
        public final /* synthetic */ AuthenticationConfigure k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0143a(int i3, UUID uuid, AuthenticationConfigure authenticationConfigure) {
            super(i3, uuid);
            this.k = authenticationConfigure;
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            b.i("authentication start");
            BindKeyInfo bindKeyInfoA = com.realsil.sdk.bbpro.c.b.a(this.k, g.D(com.realsil.sdk.bbpro.i.b.c().a(a.this.deviceAddress, "")));
            b.i(bindKeyInfoA.toString());
            startSubTask(false);
            if (a.this.f25546a.sendAppReq(new f.b().a(bindKeyInfoA.deviceKeyStatus).a()).code != 0) {
                stopSubTask();
                b.k("StartAuthenticationReq failed");
                return;
            }
            waitTaskComplete();
            if (bindKeyInfoA.deviceKeyStatus == 1 && a.this.j.f25269a == 1) {
                b.j("generate shared aes data", ModelClient.VDBG);
                System.arraycopy(bindKeyInfoA.peerPublicKey, 0, a.this.j.c, 0, 48);
                b.i(a.this.getDspConfig().calculateShareKey(bindKeyInfoA.privateKey, bindKeyInfoA.publicKey, bindKeyInfoA.peerPublicKey).toString());
            } else {
                b.i("generate private key and public key");
                bindKeyInfoA = a.this.getDspConfig().authen();
                b.i(bindKeyInfoA.toString());
                startSubTask(false);
                b.i("exchange public key");
                if (a.this.f25546a.sendAppReq(new e.b().a(bindKeyInfoA.publicKey).a()).code != 0) {
                    stopSubTask();
                    b.k("ExchangeKeyReq failed");
                    return;
                } else {
                    waitTaskComplete();
                    b.j("generate shared aes data", ModelClient.VDBG);
                    a.this.getDspConfig().calculateShareKey(bindKeyInfoA.privateKey, bindKeyInfoA.publicKey, a.this.j.c);
                }
            }
            b.i("generate auth data");
            byte[] bArrWrapperAuthData = a.this.getDspConfig().wrapperAuthData(com.realsil.sdk.bbpro.c.b.a());
            startSubTask(false);
            if (a.this.f25546a.sendAppReq(new c.b().a(bArrWrapperAuthData).a()).code != 0) {
                stopSubTask();
                b.k("ExchangeAuthenticationDataReq failed");
                return;
            }
            waitTaskComplete();
            b.i("verify encrypted auth data");
            a aVar = a.this;
            aVar.k = aVar.getDspConfig().verifyEncryptData(a.this.j.f25271d);
            if (a.this.k) {
                b.h("Authentication verify success");
                com.realsil.sdk.bbpro.i.b.c().b(a.this.deviceAddress, g.d(com.realsil.sdk.bbpro.c.b.a(bindKeyInfoA, a.this.j.c)));
            } else {
                b.k("Authentication verify failed");
                com.realsil.sdk.bbpro.i.b.c().b(a.this.deviceAddress, "");
            }
            a aVar2 = a.this;
            aVar2.a(new AuthenticationState(aVar2.k, new byte[0]));
            a.this.removeTask(this);
        }
    }

    public a(Context context, String str) {
        super(context, str);
        this.f25797e = true;
        this.f25798f = true;
        this.f25801i = new AuthenticationConfigure.Builder().build();
        this.j = new com.realsil.sdk.bbpro.c.a();
        this.k = false;
        this.f25802l = new Object();
        this.f25803m = false;
    }

    public BeeError authentication() {
        return authentication(this.f25801i);
    }

    public void autoAuth() {
        b.i("authentication start");
        BindKeyInfo bindKeyInfoA = com.realsil.sdk.bbpro.c.b.a(this.f25801i, g.D(com.realsil.sdk.bbpro.i.b.c().a(this.deviceAddress, "")));
        b.i(bindKeyInfoA.toString());
        startAuthLock(false);
        if (this.f25546a.sendAppReq(new f.b().a(bindKeyInfoA.deviceKeyStatus).a()).code != 0) {
            b.k("StartAuthenticationReq failed");
            return;
        }
        waitAuthLockComplete();
        if (bindKeyInfoA.deviceKeyStatus == 1 && this.j.f25269a == 1) {
            b.j("generate shared aes data", ModelClient.VDBG);
            System.arraycopy(bindKeyInfoA.peerPublicKey, 0, this.j.c, 0, 48);
            b.i(getDspConfig().calculateShareKey(bindKeyInfoA.privateKey, bindKeyInfoA.publicKey, bindKeyInfoA.peerPublicKey).toString());
        } else {
            b.i("generate private key and public key");
            bindKeyInfoA = getDspConfig().authen();
            b.i(bindKeyInfoA.toString());
            startAuthLock(false);
            b.i("exchange public key");
            if (this.f25546a.sendAppReq(new e.b().a(bindKeyInfoA.publicKey).a()).code != 0) {
                b.k("ExchangeKeyReq failed");
                return;
            } else {
                waitAuthLockComplete();
                b.j("generate shared aes data", ModelClient.VDBG);
                getDspConfig().calculateShareKey(bindKeyInfoA.privateKey, bindKeyInfoA.publicKey, this.j.c);
            }
        }
        b.j("generate auth data", ModelClient.VDBG);
        byte[] bArrWrapperAuthData = getDspConfig().wrapperAuthData(com.realsil.sdk.bbpro.c.b.a());
        startAuthLock(false);
        if (this.f25546a.sendAppReq(new c.b().a(bArrWrapperAuthData).a()).code != 0) {
            b.k("ExchangeAuthenticationDataReq failed");
            return;
        }
        waitAuthLockComplete();
        b.j("verify encrypted auth data", ModelClient.VDBG);
        boolean zVerifyEncryptData = getDspConfig().verifyEncryptData(this.j.f25271d);
        this.k = zVerifyEncryptData;
        if (zVerifyEncryptData) {
            b.h("Authentication verify success");
            com.realsil.sdk.bbpro.i.b.c().b(this.deviceAddress, g.d(com.realsil.sdk.bbpro.c.b.a(bindKeyInfoA, this.j.c)));
        } else {
            b.k("Authentication verify failed");
            com.realsil.sdk.bbpro.i.b.c().b(this.deviceAddress, "");
        }
        a(new AuthenticationState(this.k, new byte[0]));
    }

    public DeviceInfo getDeviceInfo() {
        return this.f25546a.getDeviceInfo();
    }

    public DspConfig getDspConfig() {
        if (this.f25800h == null) {
            this.f25800h = new DspConfig();
        }
        return this.f25800h;
    }

    public BeeError getKeyMmiMap() {
        return sendVendorCommand(CommandFactory.fromCommandId(1795));
    }

    public BeeError getRwsKeyMmiMap() {
        return sendVendorCommand(CommandFactory.fromCommandId(1800));
    }

    public BeeError getStatus(byte b10) {
        return sendAppReq(new GetStatusReq.Builder(b10).build());
    }

    public BeeError getVpLanguage() {
        return sendVendorCommand(new Command.Builder().writeType(3).packet(21, null).eventId(23).build());
    }

    public boolean isDeviceAuthenticationVerified() {
        return this.k;
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public boolean processAckPacket(AckPacket ackPacket) {
        int toAckId = ackPacket.getToAckId();
        byte status = ackPacket.getStatus();
        if (toAckId == 2) {
            if (ModelClient.VDBG) {
                b.i(String.format("onCreateConnectionResponse: 0x%02X", Byte.valueOf(status)));
            }
            List<MCB> list = this.mCallbacks;
            if (list != 0 && list.size() > 0) {
                Iterator it = this.mCallbacks.iterator();
                while (it.hasNext()) {
                    ((VendorModelCallback) it.next()).onCreateConnectionResponse(status);
                }
            } else if (ModelClient.TDBG) {
                b.i("no callback registered");
            }
            return true;
        }
        if (toAckId == 3) {
            if (ModelClient.VDBG) {
                b.i(String.format("onDisconnectResponse: 0x%02X", Byte.valueOf(status)));
            }
            List<MCB> list2 = this.mCallbacks;
            if (list2 != 0 && list2.size() > 0) {
                Iterator it2 = this.mCallbacks.iterator();
                while (it2.hasNext()) {
                    ((VendorModelCallback) it2.next()).onDisconnectResponse(status);
                }
            } else if (ModelClient.TDBG) {
                b.i("no callback registered");
            }
            return true;
        }
        if (toAckId == 4) {
            if (status != 0) {
                b.d("CMD_MMI not supported");
            }
            notifyOperationComplete(29, status);
        } else if (toAckId == 521) {
            if (status == 2) {
                b.i("CMD_DSP_SET_APT_GAIN not supported");
            }
            notifyOperationComplete(40, status);
        } else if (toAckId == 522) {
            if (status == 2) {
                b.i("CMD_SET_VOLUME not supported");
            }
            notifyOperationComplete(4, status);
        } else if (toAckId == 526) {
            if (status == 2) {
                b.i("CMD_APT_SET_VOLUME_OUT_LEVEL not supported");
            } else if (status == 0) {
                sendAppReq(new GetAptVolumeInfoReq.Builder(2).build());
            }
            notifyOperationComplete(40, status);
        } else if (toAckId == 527) {
            if (status == 2) {
                b.i("CMD_APT_GET_VOLUME_OUT_LEVEL not supported");
            }
            notifyOperationComplete(39, status);
        } else if (toAckId == 3115) {
            notifyOperationComplete(36, status);
        } else if (toAckId == 3116) {
            if (status == 2) {
                b.d("CMD_LISTENING_MODE_CYCLE_GET not supported");
                updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, status);
            }
            notifyOperationComplete(37, status);
        } else {
            if (toAckId == 3585) {
                if (status == 2) {
                    b.i("CMD_GET_LOW_LATENCY_MODE_STATUS not supported");
                    getDeviceInfo().setGamingModeEnabled(false);
                    a(21);
                } else {
                    notifyOperationComplete(45, status);
                }
                return true;
            }
            if (toAckId == 3586) {
                if (status == 2) {
                    b.i("CMD_GET_EAR_DETECTION_STATUS not supported");
                    getDeviceInfo().setEarDetectionStatus((byte) 0);
                    a(55);
                } else {
                    notifyOperationComplete(35, status);
                }
                return true;
            }
            switch (toAckId) {
                case 12:
                    if (status == 2) {
                        b.e("CMD_INFO_REQ not supported", ModelClient.DBG);
                        getDeviceInfo().setCmdSetInfo(com.realsil.sdk.bbpro.j.c.c);
                    }
                    notifyOperationComplete(30, status);
                    break;
                case 18:
                    notifyOperationComplete(26, status);
                    break;
                case 33:
                    if (status == 2) {
                        b.d("CMD_GET_BUD_INFO not supported");
                    }
                    notifyOperationComplete(54, status);
                    break;
                case 261:
                    if (status == 2) {
                        getDeviceInfo().setLeAddr("");
                        a(4);
                    }
                    notifyOperationComplete(24, status);
                    break;
                case 534:
                    notifyOperationComplete(64, status);
                    break;
                case 776:
                    if (status != 0) {
                        notifyOperationComplete(63, status);
                    }
                    return true;
                case CommandContract.CMD_GET_PACKAGE_ID /* 783 */:
                    if (status == 2) {
                        b.e("CMD_GET_PACKAGE_ID not supported, cmdVersion=0", ModelClient.DBG);
                    }
                    notifyOperationComplete(34, status);
                    break;
                case 789:
                    if (status == 2) {
                        b.d("CMD_GET_NUM_OF_CONNECTION not supported");
                    }
                    notifyOperationComplete(55, status);
                    break;
                case 1536:
                    if (status == 2 || status == 1) {
                        getDeviceInfo().setSppOtaSupported(false);
                        a(14);
                    } else if (status == 0) {
                        getDeviceInfo().setSppOtaSupported(true);
                        a(14);
                    }
                    notifyOperationComplete(25, status);
                    break;
                case 2832:
                    if (ModelClient.VDBG) {
                        b.i(String.format("onPlayRingtongResponse: 0x%02X", Byte.valueOf(status)));
                    }
                    List<MCB> list3 = this.mCallbacks;
                    if (list3 != 0 && list3.size() > 0) {
                        Iterator it3 = this.mCallbacks.iterator();
                        while (it3.hasNext()) {
                            ((VendorModelCallback) it3.next()).onPlayRingtongResponse(status);
                        }
                    } else if (ModelClient.TDBG) {
                        b.i("no callback registered");
                    }
                    return true;
                case 3588:
                    if (status == 2) {
                        b.i("CMD_SET_LOW_LATENCY_LEVEL not supported");
                        a(22);
                    } else {
                        notifyOperationComplete(46, status);
                    }
                    return true;
                case 33030:
                    if (status == 2) {
                        getDeviceInfo().setChargingCaseAddress("");
                        a();
                    } else if (status == 1) {
                        a();
                    }
                    notifyOperationComplete(68, status);
                    break;
                default:
                    switch (toAckId) {
                        case 3118:
                            if (status != 0) {
                                b.j("CMD_APT_VOLUME_INFO not supported", ModelClient.VDBG);
                                notifyOperationComplete(39, status);
                            }
                            return true;
                        case 3119:
                            if (status != 0) {
                                b.j("CMD_APT_VOLUME_SET not supported", ModelClient.VDBG);
                                notifyOperationComplete(40, status);
                            }
                            return true;
                        case 3120:
                            if (status != 0) {
                                b.e("CMD_APT_VOLUME_STATUS not supported", ModelClient.VDBG);
                                notifyOperationComplete(41, status);
                            }
                            return true;
                        case 3121:
                            if (status != 0) {
                                b.e("CMD_LLAPT_BRIGHTNESS_INFO not supported", ModelClient.VDBG);
                                notifyOperationComplete(44, status);
                            }
                            return true;
                        case 3122:
                            if (status != 0) {
                                b.e("CMD_LLAPT_BRIGHTNESS_SET not supported", ModelClient.VDBG);
                                notifyOperationComplete(42, status);
                            }
                            return true;
                        case 3123:
                            if (status != 0) {
                                b.d("CMD_LLAPT_BRIGHTNESS_STATUS not supported");
                                notifyOperationComplete(43, status);
                            }
                            return true;
                        case 3124:
                            if (status != 0) {
                                b.e("CMD_APT_SET_NR_ON_OFF not supported", ModelClient.VDBG);
                                notifyOperationComplete(47, status);
                            }
                            return true;
                        case 3125:
                            if (status != 0) {
                                b.e("CMD_APT_GET_NR_ON_OFF not supported", ModelClient.VDBG);
                                notifyOperationComplete(48, status);
                            }
                            return true;
                        case 3126:
                            if (status != 0) {
                                b.d("CMD_LLAPT_SCENARIO_CHOOSE_INFO not supported");
                                notifyOperationComplete(49, status);
                            }
                            return true;
                        case 3127:
                            if (status != 0) {
                                b.d("CMD_LLAPT_SCENARIO_CHOOSE_TRY not supported");
                                notifyOperationComplete(50, status);
                            }
                            return true;
                        case 3128:
                            if (status == 2) {
                                b.d("CMD_LLAPT_SCENARIO_CHOOSE_RESULT not supported");
                                notifyOperationComplete(51, status);
                            }
                            return true;
                        case 3129:
                            if (status != 0) {
                                b.j("CMD_APT_GET_POWER_ON_DELAY_TIME not supported", ModelClient.VDBG);
                                notifyOperationComplete(52, status);
                            }
                            return true;
                        case 3130:
                            if (status != 0) {
                                b.j("CMD_APT_SET_POWER_ON_DELAY_TIME not supported", ModelClient.VDBG);
                                notifyOperationComplete(53, status);
                            }
                            return true;
                        case 3131:
                            if (status != 0) {
                                notifyOperationComplete(38, status);
                            }
                            return true;
                        case 3132:
                            if (status == 2) {
                                b.e("CMD_LISTENING_MODE_STATUS not supported", ModelClient.DBG);
                                updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, status);
                            }
                            return true;
                        case 3133:
                            if (status != 0) {
                                updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, status);
                                notifyOperationComplete(66, status);
                            }
                            return true;
                        case 3134:
                            if (status != 0) {
                                notifyOperationComplete(67, status);
                            }
                            return true;
                        default:
                            switch (toAckId) {
                                case 3140:
                                    if (status != 0) {
                                        b.e("CMD_ANC_SCENARIO_CHOOSE_INFO not supported", ModelClient.DBG);
                                        notifyOperationComplete(57, status);
                                    }
                                    return true;
                                case 3141:
                                    if (status != 0) {
                                        b.e("CMD_ANC_SCENARIO_CHOOSE_TRY not supported", ModelClient.DBG);
                                        notifyOperationComplete(58, status);
                                    }
                                    return true;
                                case 3142:
                                    if (status == 2) {
                                        b.e("CMD_ANC_SCENARIO_CHOOSE_RESULT not supported", ModelClient.DBG);
                                        notifyOperationComplete(59, status);
                                    }
                                    return true;
                                default:
                                    switch (toAckId) {
                                        case 33842:
                                        case 33843:
                                        case 33844:
                                            if (status == 2) {
                                                updateUserTasks(ModelClient.UUID_IC_AUTHENTICATION, status);
                                                updateAuthLock((byte) 0);
                                            }
                                            return true;
                                        default:
                                            switch (toAckId) {
                                                case 21:
                                                    if (status != 0) {
                                                        updateUserTasks(ModelClient.UUID_TTS_REGISTER_MODEL, (byte) 0);
                                                    }
                                                    notifyOperationComplete(70, status);
                                                    break;
                                                case 22:
                                                    if (status == 0) {
                                                        getVpLanguage();
                                                    }
                                                    notifyOperationComplete(69, status);
                                                    break;
                                                case 23:
                                                    notifyOperationComplete(23, status);
                                                    break;
                                                case 24:
                                                    if (status == 2 || status == 1) {
                                                        b.e("CMD_GET_STATUS not supported", ModelClient.DBG);
                                                        updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, status);
                                                    }
                                                    notifyOperationComplete(31, status);
                                                    break;
                                                default:
                                                    switch (toAckId) {
                                                        case 1792:
                                                            if (status == 2) {
                                                                b.i("CMD_GET_SUPPORTED_MMI_LIST not supported");
                                                                getDeviceInfo().setSupportedMmi(null);
                                                            }
                                                            notifyOperationComplete(16, status);
                                                            break;
                                                        case 1793:
                                                            if (status == 2) {
                                                                b.i("CMD_GET_SUPPORTED_CLICK_TYPE not supported");
                                                                getDeviceInfo().setSupportedClickType(null);
                                                            }
                                                            notifyOperationComplete(17, status);
                                                            break;
                                                        case 1794:
                                                            if (status == 2) {
                                                                b.i("CMD_GET_SUPPORTED_CALL_STATUS not supported");
                                                                getDeviceInfo().setSupportedCallStatus(null);
                                                            }
                                                            notifyOperationComplete(18, status);
                                                            break;
                                                        case 1795:
                                                            if (status == 2) {
                                                                b.j("CMD_GET_KEY_MMI_MAP not supported", ModelClient.VDBG);
                                                                getDeviceInfo().setKeyMmiSettings(null);
                                                            }
                                                            notifyOperationComplete(19, status);
                                                            break;
                                                        case 1796:
                                                            notifyOperationComplete(20, status);
                                                            if (status == 0) {
                                                                getKeyMmiMap();
                                                            }
                                                            return true;
                                                        default:
                                                            switch (toAckId) {
                                                                case 1798:
                                                                    notifyOperationComplete(1, status);
                                                                    break;
                                                                case 1799:
                                                                    notifyOperationComplete(56, status);
                                                                    break;
                                                                case 1800:
                                                                    if (status == 2) {
                                                                        b.j("CMD_GET_RWS_KEY_MMI_MAP not supported", ModelClient.VDBG);
                                                                        getDeviceInfo().setRwsKeyMmiSettings(null);
                                                                    }
                                                                    notifyOperationComplete(60, status);
                                                                    break;
                                                                case 1801:
                                                                    notifyOperationComplete(61, status);
                                                                    if (status == 0) {
                                                                        getRwsKeyMmiMap();
                                                                    }
                                                                    return true;
                                                                case 1802:
                                                                    notifyOperationComplete(62, status);
                                                                    break;
                                                                default:
                                                                    switch (toAckId) {
                                                                        case 1808:
                                                                            if (status == 2) {
                                                                                b.i("CMD_MOTOR_SET_ENABLE not supported");
                                                                            }
                                                                            notifyOperationComplete(6, status);
                                                                            break;
                                                                        case 1809:
                                                                            if (status == 2) {
                                                                                b.i("CMD_MOTOR_SET_DISENABLE not supported");
                                                                            }
                                                                            notifyOperationComplete(7, status);
                                                                            break;
                                                                        case 1810:
                                                                            if (status == 2) {
                                                                                b.i("CMD_MOTOR_TOGGLE not supported");
                                                                            }
                                                                            notifyOperationComplete(8, status);
                                                                            break;
                                                                        case 1811:
                                                                            b.i("ACK-CMD_MOTOR_GET_STATUS");
                                                                            if (status == 2 || status == 1) {
                                                                                getDeviceInfo().setMotorFeature((byte) 0);
                                                                            } else if (status == 0) {
                                                                                getDeviceInfo().setMotorFeature((byte) 1);
                                                                            }
                                                                            notifyOperationComplete(10, status);
                                                                            break;
                                                                        case 1812:
                                                                            if (status == 2) {
                                                                                b.i("CMD_MOTOR_SET_MODE not supported");
                                                                            }
                                                                            notifyOperationComplete(13, status);
                                                                            break;
                                                                        case 1813:
                                                                            if (status == 2) {
                                                                                b.i("CMD_MOTOR_STOP_VIBRATION not supported");
                                                                            }
                                                                            notifyOperationComplete(9, status);
                                                                            break;
                                                                        case 1814:
                                                                            if (status == 2) {
                                                                                b.i("CMD_MOTOR_CHECK_VIBRATION not supported");
                                                                            }
                                                                            notifyOperationComplete(11, status);
                                                                            break;
                                                                        case 1815:
                                                                            if (status == 2) {
                                                                                b.i("CMD_MOTOR_GET_MODE_PARAMETER not supported");
                                                                            }
                                                                            notifyOperationComplete(12, status);
                                                                            break;
                                                                        default:
                                                                            switch (toAckId) {
                                                                                case 3104:
                                                                                    if (status == 2) {
                                                                                        b.e("CMD_ANC_QUERY not supported", ModelClient.DBG);
                                                                                        getDeviceInfo().setAncGroup(null);
                                                                                        updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, status);
                                                                                    }
                                                                                    notifyOperationComplete(22, status);
                                                                                    break;
                                                                                case 3105:
                                                                                    if (status == 2) {
                                                                                        b.e("CMD_ANC_SET_STATE not supported", ModelClient.DBG);
                                                                                        getDeviceInfo().setAncStatus((byte) 0);
                                                                                    }
                                                                                    notifyOperationComplete(14, status);
                                                                                    break;
                                                                                case 3106:
                                                                                    if (status == 2) {
                                                                                        b.e("CMD_LLAPT_QUERY not supported", ModelClient.DBG);
                                                                                        getDeviceInfo().setLlAptStatus((byte) 0);
                                                                                        updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, status);
                                                                                    }
                                                                                    notifyOperationComplete(32, status);
                                                                                    break;
                                                                                case 3107:
                                                                                    if (status == 2) {
                                                                                        b.e("CMD_LLAPT_ENABLE_DISABLE not supported", ModelClient.DBG);
                                                                                        getDeviceInfo().setLlAptStatus((byte) 0);
                                                                                    }
                                                                                    if (status != 0) {
                                                                                        notifyOperationComplete(33, status);
                                                                                    }
                                                                                    return true;
                                                                                case 3108:
                                                                                    if (status == 2) {
                                                                                        b.e("CMD_SPECIFY_ANC_QUERY not supported", ModelClient.DBG);
                                                                                        getDeviceInfo().setSpecialAncGroup(null);
                                                                                        updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, status);
                                                                                    }
                                                                                    notifyOperationComplete(65, status);
                                                                                    break;
                                                                                default:
                                                                                    return false;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        return true;
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        int opcode = transportLayerPacket.getOpcode();
        byte[] parameters = transportLayerPacket.getParameters();
        byte[] payload = transportLayerPacket.getPayload();
        if (opcode == 3) {
            if (parameters != null && parameters.length >= 7) {
                byte b10 = parameters[0];
                byte[] bArr = new byte[6];
                System.arraycopy(parameters, 1, bArr, 0, 6);
                List<MCB> list = this.mCallbacks;
                if (list != 0 && !list.isEmpty()) {
                    Iterator it = this.mCallbacks.iterator();
                    while (it.hasNext()) {
                        ((VendorModelCallback) it.next()).onProfileConnected(b10, bArr);
                    }
                } else if (ModelClient.TDBG) {
                    b.i("no callback registered");
                }
            }
            return true;
        }
        if (opcode == 4) {
            if (parameters != null && parameters.length >= 7) {
                byte b11 = parameters[0];
                byte[] bArr2 = new byte[6];
                System.arraycopy(parameters, 1, bArr2, 0, 6);
                List<MCB> list2 = this.mCallbacks;
                if (list2 != 0 && !list2.isEmpty()) {
                    Iterator it2 = this.mCallbacks.iterator();
                    while (it2.hasNext()) {
                        ((VendorModelCallback) it2.next()).onProfileDisconnected(b11, bArr2);
                    }
                } else if (ModelClient.TDBG) {
                    b.i("no callback registered");
                }
            }
            return true;
        }
        if (opcode == 521) {
            VpToneVolumeStatusRsp vpToneVolumeStatusRsp = VpToneVolumeStatusRsp.parse(parameters);
            if (vpToneVolumeStatusRsp != null) {
                if (ModelClient.DBG) {
                    b.d(vpToneVolumeStatusRsp.toString());
                }
                getDeviceInfo().setVpVolumeInfo(vpToneVolumeStatusRsp.toVpVolumeInfo());
                a(56);
            } else if (ModelClient.VDBG) {
                b.i(">> EVENT_VP_TONE_VOLUME_STATUS");
            }
            return true;
        }
        if (opcode == 522) {
            VpToneVolumeLevelSetRsp vpToneVolumeLevelSetRsp = VpToneVolumeLevelSetRsp.parse(parameters);
            if (vpToneVolumeLevelSetRsp != null) {
                if (ModelClient.DBG) {
                    b.i(vpToneVolumeLevelSetRsp.toString());
                }
                getDeviceInfo().setVpVolumeInfo(vpToneVolumeLevelSetRsp.toVpVolumeInfo());
                a(56);
            } else if (ModelClient.VDBG) {
                b.i(">> EVENT_VP_TONE_VOLUME_LEVEL_SET");
            }
            return true;
        }
        if (opcode == 3115 || opcode == 3116) {
            if (ModelClient.VDBG) {
                b.i(">> EVENT_LISTENING_MODE_CYCLE_SET/GET");
            }
            if (parameters != null && parameters.length > 0) {
                getDeviceInfo().setListeningModeCycle(parameters[0]);
                updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                a(41);
            }
            return true;
        }
        switch (opcode) {
            case 17:
                if (parameters != null && parameters.length >= 2) {
                    byte b12 = parameters[0];
                    if (b12 == 0) {
                        getDeviceInfo().setCmdSetInfo(com.realsil.sdk.bbpro.j.c.a(parameters));
                        a(12);
                    } else if (b12 == 1 && parameters[1] == 0 && parameters.length >= 8) {
                        int length = parameters.length - 2;
                        byte[] bArr3 = new byte[length];
                        System.arraycopy(parameters, 2, bArr3, 0, length);
                        getDeviceInfo().setDspCapability(new DspCapability(bArr3));
                        a(13);
                    }
                }
                return true;
            case 34:
                com.realsil.sdk.bbpro.k.a aVarA = com.realsil.sdk.bbpro.k.a.a(parameters);
                if (aVarA != null) {
                    if (ModelClient.VDBG) {
                        b.i(aVarA.toString());
                    }
                    getDeviceInfo().setDeviceStatusInfo(aVarA.a());
                    a(39);
                }
                return true;
            case 260:
                getDeviceInfo().setLeAddr(p058e3.a.f(parameters));
                a(4);
                return true;
            case 517:
                AptVolumeInfo aptVolumeInfoBuilderV2 = AptVolumeInfo.builderV2(parameters);
                if (aptVolumeInfoBuilderV2 != null) {
                    if (ModelClient.VDBG) {
                        b.i(aptVolumeInfoBuilderV2.toString());
                    }
                    getDeviceInfo().setAptVolumeInfo(aptVolumeInfoBuilderV2);
                    updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                    a(33);
                }
                return true;
            case 789:
                com.realsil.sdk.bbpro.h.a aVarA2 = com.realsil.sdk.bbpro.h.a.a(parameters);
                if (aVarA2 != null) {
                    if (ModelClient.VDBG) {
                        b.i(aVarA2.toString());
                    }
                    a(aVarA2.a());
                }
                return true;
            case 1536:
                getDeviceInfo().setSppOtaSupported(true);
                a(14);
                return true;
            case 1800:
                List<KeyMmiSettings> listA = com.realsil.sdk.bbpro.f.a.a(parameters);
                getDeviceInfo().setRwsKeyMmiSettings(listA);
                List<MCB> list3 = this.mCallbacks;
                if (list3 != 0 && !list3.isEmpty()) {
                    Iterator it3 = this.mCallbacks.iterator();
                    while (it3.hasNext()) {
                        ((VendorModelCallback) it3.next()).onRwsKeyMapSettingsReported(listA);
                    }
                } else if (ModelClient.TDBG) {
                    b.i("no callback registered");
                }
                return true;
            case 2313:
                com.realsil.sdk.bbpro.k.b bVarA = com.realsil.sdk.bbpro.k.b.a(parameters);
                if (bVarA != null) {
                    if (ModelClient.VDBG) {
                        b.i(bVarA.toString());
                    }
                    getDeviceInfo().setPrimaryUiOtaVersion(bVarA.f25577f);
                    a(63);
                }
                return true;
            case 2321:
                if (parameters != null && parameters.length >= 2) {
                    getDeviceInfo().setChipId(parameters[0]);
                    getDeviceInfo().setPackageId(parameters[1]);
                    a(11);
                }
                return true;
            case 2832:
                if (parameters != null && parameters.length >= 1) {
                    byte b13 = parameters[0];
                    List<MCB> list4 = this.mCallbacks;
                    if (list4 != 0 && !list4.isEmpty()) {
                        Iterator it4 = this.mCallbacks.iterator();
                        while (it4.hasNext()) {
                            ((VendorModelCallback) it4.next()).onPlayRingtongResult(b13);
                        }
                    } else if (ModelClient.TDBG) {
                        b.i("no callback registered");
                    }
                }
                return true;
            case 3118:
                AptVolumeInfo aptVolumeInfoBuilder = AptVolumeInfo.builder(parameters);
                if (aptVolumeInfoBuilder != null) {
                    if (ModelClient.VDBG) {
                        b.i(aptVolumeInfoBuilder.toString());
                    }
                    getDeviceInfo().setAptVolumeInfo(aptVolumeInfoBuilder);
                    updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                    a(33);
                }
                return true;
            case 3119:
                d dVarA = d.a(parameters);
                if (dVarA != null) {
                    if (dVarA.b()) {
                        getDeviceInfo().setAptVolumeStatus(dVarA.a());
                        a(33);
                    } else {
                        notifyOperationComplete(40, (byte) 5);
                    }
                }
                return true;
            case 3120:
                AptVolumeStatus aptVolumeStatusBuilder = AptVolumeStatus.builder(parameters);
                if (aptVolumeStatusBuilder != null) {
                    if (ModelClient.VDBG) {
                        b.i(aptVolumeStatusBuilder.toString());
                    }
                    getDeviceInfo().setAptVolumeStatus(aptVolumeStatusBuilder);
                    a(33);
                }
                return true;
            case 3121:
                LlAptBrightnessInfo llAptBrightnessInfoBuilder = LlAptBrightnessInfo.builder(parameters);
                if (llAptBrightnessInfoBuilder != null) {
                    if (ModelClient.VDBG) {
                        b.i(llAptBrightnessInfoBuilder.toString());
                    }
                    getDeviceInfo().setLlAptBrightnessInfo(llAptBrightnessInfoBuilder);
                    updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                    a(51);
                }
                return true;
            case 3122:
                com.realsil.sdk.bbpro.g.c cVarA = com.realsil.sdk.bbpro.g.c.a(parameters);
                if (cVarA != null) {
                    if (ModelClient.VDBG) {
                        b.i(cVarA.toString());
                    }
                    if (cVarA.b()) {
                        getDeviceInfo().setLlAptBrighenessStatus(cVarA.a());
                        a(52);
                    } else {
                        notifyOperationComplete(42, (byte) 5);
                    }
                }
                return true;
            case 3123:
                LlAptBrightnessStatus llAptBrightnessStatusBuilder = LlAptBrightnessStatus.builder(parameters);
                if (llAptBrightnessStatusBuilder != null) {
                    if (ModelClient.VDBG) {
                        b.i(llAptBrightnessStatusBuilder.toString());
                    }
                    getDeviceInfo().setLlAptBrighenessStatus(llAptBrightnessStatusBuilder);
                    a(52);
                }
                return true;
            case 3124:
                com.realsil.sdk.bbpro.b.a aVarA3 = com.realsil.sdk.bbpro.b.a.a(parameters);
                if (aVarA3 != null) {
                    if (ModelClient.VDBG) {
                        b.i(aVarA3.toString());
                    }
                    getDeviceInfo().setAptNrEnabled(aVarA3.a());
                    a(32);
                }
                return true;
            case 3131:
                if (parameters != null && parameters.length > 0) {
                    if (parameters[0] == 0) {
                        notifyOperationComplete(38, (byte) 0);
                    } else {
                        notifyOperationComplete(38, (byte) 5);
                    }
                }
                return true;
            case 3132:
                com.realsil.sdk.bbpro.hearing.a aVarA4 = com.realsil.sdk.bbpro.hearing.a.a(parameters);
                if (aVarA4 != null) {
                    if (ModelClient.VDBG) {
                        b.i(aVarA4.toString());
                    }
                    getDeviceInfo().updateListeningModeStatus(aVarA4);
                    updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                    a(48);
                } else if (ModelClient.VDBG) {
                    b.k(">> parse ListeningModeStateReport failed");
                }
                return true;
            case 3133:
                if (ModelClient.VDBG) {
                    b.i(">> EVENT_APT_TYPE_QUERY");
                }
                if (parameters == null || parameters.length < 2 || parameters[0] != 0) {
                    notifyOperationComplete(66, (byte) 5);
                } else {
                    getDeviceInfo().setAptFeatureType(parameters[1]);
                    updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                    notifyOperationComplete(66, (byte) 0);
                }
                return true;
            case 3134:
                if (parameters == null || parameters.length < 1) {
                    notifyOperationComplete(67, (byte) 5);
                } else {
                    getDeviceInfo().setAptFeatureType(parameters[0]);
                    notifyOperationComplete(67, (byte) 0);
                }
                return true;
            case 3140:
                com.realsil.sdk.bbpro.a.a aVarA5 = com.realsil.sdk.bbpro.a.a.a(parameters);
                if (aVarA5 != null) {
                    if (ModelClient.VDBG) {
                        b.i(aVarA5.toString());
                    }
                    getDeviceInfo().setAncScenarioChooseInfo(aVarA5.a());
                    a(57);
                }
                return true;
            case 3141:
                com.realsil.sdk.bbpro.a.c cVarA2 = com.realsil.sdk.bbpro.a.c.a(parameters);
                if (cVarA2 == null || !cVarA2.a()) {
                    notifyOperationComplete(58, (byte) 5);
                } else {
                    notifyOperationComplete(58, (byte) 0);
                }
                return true;
            case 3142:
                com.realsil.sdk.bbpro.a.b bVarA2 = com.realsil.sdk.bbpro.a.b.a(parameters);
                if (bVarA2 == null || !bVarA2.a()) {
                    notifyOperationComplete(59, (byte) 5);
                } else {
                    notifyOperationComplete(59, (byte) 0);
                    queryAnc((byte) 0);
                }
                return true;
            case 3584:
                com.realsil.sdk.bbpro.e.a aVarA6 = com.realsil.sdk.bbpro.e.a.a(parameters);
                if (aVarA6 != null) {
                    getDeviceInfo().updateLowLatencyInfo(aVarA6);
                    if (ModelClient.VDBG) {
                        b.i(aVarA6.toString());
                    }
                    a(21);
                }
                return true;
            case 3585:
                if (parameters != null && parameters.length > 0) {
                    getDeviceInfo().setEarDetectionStatus(parameters[0]);
                    if (ModelClient.VDBG) {
                        b.i("isEarDetectionOn=" + getDeviceInfo().isEarDetectionOn());
                    }
                    a(55);
                }
                return true;
            case 3586:
                com.realsil.sdk.bbpro.e.b bVarA3 = com.realsil.sdk.bbpro.e.b.a(parameters);
                if (bVarA3 != null) {
                    getDeviceInfo().updateLowLatencyLevelReport(bVarA3);
                    if (ModelClient.VDBG) {
                        b.i(bVarA3.toString());
                    }
                    a(22);
                }
                return true;
            case 8451:
                if (parameters != null && parameters.length >= 1) {
                    getDeviceInfo().setBrEdrName(new String(parameters, 0, parameters.length, StandardCharsets.UTF_8).trim());
                    a(2);
                }
                return true;
            case 33030:
                getDeviceInfo().setChargingCaseAddress(p058e3.a.f(parameters));
                a();
                return true;
            case 33842:
                if (parameters != null && parameters.length >= 1) {
                    this.j.f25269a = parameters[0];
                }
                updateUserTasks(ModelClient.UUID_IC_AUTHENTICATION, (byte) 0);
                updateAuthLock((byte) 0);
                return true;
            case 33843:
                if (parameters != null && parameters.length >= 49) {
                    System.arraycopy(parameters, 2, this.j.c, 0, 48);
                }
                updateUserTasks(ModelClient.UUID_IC_AUTHENTICATION, (byte) 0);
                updateAuthLock((byte) 0);
                return true;
            case 33844:
                if (parameters != null && parameters.length >= 24) {
                    System.arraycopy(parameters, 0, this.j.f25270b, 0, 24);
                    b();
                }
                return true;
            case 33845:
                if (parameters != null && parameters.length >= 32) {
                    System.arraycopy(parameters, 0, this.j.f25271d, 0, 32);
                }
                updateUserTasks(ModelClient.UUID_IC_AUTHENTICATION, (byte) 0);
                updateAuthLock((byte) 0);
                return true;
            default:
                switch (opcode) {
                    case 23:
                        com.realsil.sdk.bbpro.l.b bVarA4 = com.realsil.sdk.bbpro.l.b.a(payload);
                        if (bVarA4 != null) {
                            getDeviceInfo().setVpLanguage(bVarA4.a(getCmdSetVersion()));
                            a(67);
                        }
                        return true;
                    case 24:
                        com.realsil.sdk.bbpro.j.a aVarA7 = com.realsil.sdk.bbpro.j.a.a(parameters);
                        if (aVarA7 != null) {
                            if (ModelClient.VDBG) {
                                b.i(aVarA7.toString());
                            }
                            if (aVarA7.i() == 0) {
                                getDeviceInfo().setLeName(aVarA7.e());
                                a(3);
                            } else if (1 == aVarA7.i()) {
                                getDeviceInfo().setBrEdrName(aVarA7.f());
                                a(2);
                            } else if (2 == aVarA7.i()) {
                                getDeviceInfo().setIcName(aVarA7.c());
                                a(58);
                            } else if (3 == aVarA7.i()) {
                                getDeviceInfo().setCompanyId(aVarA7.a());
                                getDeviceInfo().setModelId(aVarA7.g());
                                a(59);
                            } else if (4 == aVarA7.i()) {
                                getDeviceInfo().setDeviceId(aVarA7.b());
                                a(60);
                            } else if (5 == aVarA7.i()) {
                                getDeviceInfo().setLchSingleDeviceId(aVarA7.d());
                                a(61);
                            } else if (6 == aVarA7.i()) {
                                getDeviceInfo().setRchSingleDeviceId(aVarA7.h());
                                a(62);
                            }
                        }
                        return true;
                    case 25:
                        processStatusReport(parameters);
                        return true;
                    default:
                        switch (opcode) {
                            case 1792:
                                if (parameters != null && parameters.length > 0) {
                                    int i3 = parameters[0] & 255;
                                    if (parameters.length >= i3 + 1) {
                                        byte[] bArr4 = new byte[i3];
                                        System.arraycopy(parameters, 1, bArr4, 0, i3);
                                        getDeviceInfo().setSupportedMmi(bArr4);
                                        a(35);
                                    }
                                }
                                return true;
                            case 1793:
                                if (parameters != null && parameters.length > 0) {
                                    int i10 = parameters[0] & 255;
                                    if (parameters.length >= i10 + 1) {
                                        byte[] bArr5 = new byte[i10];
                                        System.arraycopy(parameters, 1, bArr5, 0, i10);
                                        getDeviceInfo().setSupportedClickType(bArr5);
                                        a(36);
                                    }
                                }
                                return true;
                            case 1794:
                                if (parameters != null && parameters.length > 0) {
                                    int i11 = parameters[0] & 255;
                                    if (parameters.length >= i11 + 1) {
                                        byte[] bArr6 = new byte[i11];
                                        System.arraycopy(parameters, 1, bArr6, 0, i11);
                                        getDeviceInfo().setSupportedCallStatus(bArr6);
                                        a(37);
                                    }
                                }
                                return true;
                            case 1795:
                                List<KeyMmiSettings> listA2 = com.realsil.sdk.bbpro.f.a.a(parameters);
                                getDeviceInfo().setKeyMmiSettings(listA2);
                                List<MCB> list5 = this.mCallbacks;
                                if (list5 != 0 && !list5.isEmpty()) {
                                    Iterator it5 = this.mCallbacks.iterator();
                                    while (it5.hasNext()) {
                                        ((VendorModelCallback) it5.next()).onKeyMapSettingsReported(listA2);
                                    }
                                } else if (ModelClient.TDBG) {
                                    b.i("no callback registered");
                                }
                                return true;
                            default:
                                switch (opcode) {
                                    case 1808:
                                        if (getDeviceInfo().setMotorStatus(parameters)) {
                                            a(18);
                                        }
                                        return true;
                                    case 1809:
                                        if (getDeviceInfo().setVibrationStatus(parameters)) {
                                            a(20);
                                        }
                                        return true;
                                    case 1810:
                                        if (getDeviceInfo().updateMotoParameters(parameters)) {
                                            List<MCB> list6 = this.mCallbacks;
                                            if (list6 != 0 && !list6.isEmpty()) {
                                                a(19);
                                            } else if (ModelClient.TDBG) {
                                                b.i("no callback registered");
                                            }
                                        }
                                        return true;
                                    default:
                                        switch (opcode) {
                                            case 3072:
                                            case 3073:
                                            case 3074:
                                            case 3075:
                                            case 3076:
                                                List<MCB> list7 = this.mCallbacks;
                                                if (list7 != 0 && !list7.isEmpty()) {
                                                    Iterator it6 = this.mCallbacks.iterator();
                                                    while (it6.hasNext()) {
                                                        ((VendorModelCallback) it6.next()).onKeyeventReported(opcode);
                                                    }
                                                } else if (ModelClient.TDBG) {
                                                    b.i("no callback registered");
                                                }
                                                return true;
                                            default:
                                                switch (opcode) {
                                                    case 3104:
                                                        if (parameters != null && parameters.length > 0) {
                                                            getDeviceInfo().setAncGroup(AncGroup.builder(parameters));
                                                            updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                                                            a(16);
                                                        }
                                                        return true;
                                                    case 3105:
                                                        if (parameters != null && parameters.length > 1) {
                                                            if (ModelClient.VDBG) {
                                                                b.i(">> EVENT_ANC_SET_STATE");
                                                            }
                                                            if (parameters[1] != 0) {
                                                                notifyOperationComplete(14, (byte) 5);
                                                            }
                                                        }
                                                        return true;
                                                    case 3106:
                                                        if (parameters != null && parameters.length > 0) {
                                                            getDeviceInfo().setLlaptBasicInfo(LlAptBasicInfo.builder(parameters));
                                                            updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                                                            a(49);
                                                        }
                                                        return true;
                                                    case 3107:
                                                        if (parameters != null && parameters.length > 1 && parameters[1] != 0) {
                                                            notifyOperationComplete(33, (byte) 5);
                                                        }
                                                        return true;
                                                    case 3108:
                                                        if (parameters != null && parameters.length > 0) {
                                                            getDeviceInfo().setSpecialAncGroup(AncGroup.builder(parameters));
                                                            updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
                                                            a(65);
                                                        }
                                                        return true;
                                                    default:
                                                        switch (opcode) {
                                                            case 3126:
                                                                com.realsil.sdk.bbpro.g.b bVarA5 = com.realsil.sdk.bbpro.g.b.a(parameters);
                                                                if (bVarA5 != null) {
                                                                    if (ModelClient.VDBG) {
                                                                        b.i(bVarA5.toString());
                                                                    }
                                                                    getDeviceInfo().setLlaptScenarioChooseInfo(bVarA5.a());
                                                                    a(53);
                                                                }
                                                                return true;
                                                            case 3127:
                                                                com.realsil.sdk.bbpro.g.e eVarA = com.realsil.sdk.bbpro.g.e.a(parameters);
                                                                if (eVarA == null || !eVarA.a()) {
                                                                    notifyOperationComplete(50, (byte) 5);
                                                                } else {
                                                                    notifyOperationComplete(50, (byte) 0);
                                                                }
                                                                return true;
                                                            case 3128:
                                                                com.realsil.sdk.bbpro.g.d dVarA2 = com.realsil.sdk.bbpro.g.d.a(parameters);
                                                                if (dVarA2 == null || !dVarA2.a()) {
                                                                    notifyOperationComplete(51, (byte) 5);
                                                                } else {
                                                                    notifyOperationComplete(51, (byte) 0);
                                                                    queryLlApt((byte) 1);
                                                                }
                                                                return true;
                                                            case 3129:
                                                                com.realsil.sdk.bbpro.b.b bVarA6 = com.realsil.sdk.bbpro.b.b.a(parameters);
                                                                if (bVarA6 != null) {
                                                                    if (ModelClient.VDBG) {
                                                                        b.i(bVarA6.toString());
                                                                    }
                                                                    getDeviceInfo().setAptPowerOnDelayTime(bVarA6.a());
                                                                    a(34);
                                                                }
                                                                return true;
                                                            default:
                                                                return false;
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public boolean processStatusReport(byte b10, byte[] bArr) {
        byte b11;
        byte b12;
        if (bArr.length > 2) {
            b11 = bArr[1];
            b12 = bArr[2];
        } else if (bArr.length > 1) {
            b11 = bArr[1];
            b12 = 0;
        } else {
            b11 = 0;
            b12 = 0;
        }
        if (b10 == -95) {
            getDeviceInfo().setVolumeLevelInfo(b11 & 255, b12 & 255);
            a(54);
            return true;
        }
        if (b10 == 20) {
            getDeviceInfo().setSpatialAudioMode(b11);
            a(64);
            return true;
        }
        if (b10 == 0) {
            if (!getDeviceInfo().isBudInfoReqSupported()) {
                getDeviceInfo().setRwsState(b11);
                updateUserTasks(ModelClient.UUID_QUERY_BUD_INFO, (byte) 0);
                a(5);
            }
            return true;
        }
        if (b10 == 1) {
            getDeviceInfo().setRwsChannel(b11);
            a(6);
            return true;
        }
        if (b10 == 2) {
            getDeviceInfo().setBatteryStatus(b11 & 255, b12 & 255);
            updateUserTasks(ModelClient.UUID_QUERY_BUD_INFO, (byte) 0);
            a(8);
            return true;
        }
        if (b10 == 3) {
            getDeviceInfo().setAptStatus(b11);
            updateUserTasks(ModelClient.UUID_QUERY_LISTENING_MODE_INFO, (byte) 0);
            a(25);
            return true;
        }
        switch (b10) {
            case 5:
                getDeviceInfo().setRwsDefaultRole((byte) (b11 & 15));
                updateUserTasks(ModelClient.UUID_QUERY_BUD_INFO, (byte) 0);
                a(9);
                return true;
            case 6:
                getDeviceInfo().setAptNrEnabled(b11 == 1);
                a(32);
                return true;
            case 7:
                AptVolumeInfo aptVolumeInfoBuilderV1 = AptVolumeInfo.builderV1(bArr);
                if (aptVolumeInfoBuilderV1 != null) {
                    if (ModelClient.VDBG) {
                        b.i(aptVolumeInfoBuilderV1.toString());
                    }
                    getDeviceInfo().setAptVolumeInfo(aptVolumeInfoBuilderV1);
                    a(33);
                }
                return true;
            case 8:
                getDeviceInfo().setLockButtonStatus(b11);
                a(38);
                return true;
            case 9:
                getDeviceInfo().setFindMeStatus(b11, b12);
                a(23);
                return true;
            case 10:
                getDeviceInfo().setAncStatus(b11);
                a(17);
                if (b11 == 1) {
                    queryAnc((byte) 0);
                }
                return true;
            case 11:
                getDeviceInfo().setLlAptStatus(b11);
                a(25);
                if (b11 == 1) {
                    queryLlApt((byte) 1);
                }
                return true;
            case 12:
                getDeviceInfo().setRwsDefaultChannel((byte) ((b11 & Mmi.AU_MMI_START_ROLESWAP) >> 4), (byte) (b11 & 15));
                updateUserTasks(ModelClient.UUID_QUERY_BUD_INFO, (byte) 0);
                a(7);
                return true;
            case 13:
                getDeviceInfo().setRwsBudSide((byte) (b11 & 15));
                updateUserTasks(ModelClient.UUID_QUERY_BUD_INFO, (byte) 0);
                a(10);
                return true;
            case 14:
                getDeviceInfo().setAptVolumeSyncEnabled(b11 == 1);
                a(33);
                return true;
            default:
                return false;
        }
    }

    public BeeError queryAnc(byte b10) {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3104, new byte[]{b10}).eventId(3104).build());
    }

    public BeeError queryListeningModeStatus() {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3132, null).eventId(3132).build());
    }

    public BeeError queryLlApt(byte b10) {
        return sendAppReq(new com.realsil.sdk.bbpro.g.a.b(b10).a());
    }

    public BeeError querySpecialAnc(byte b10) {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(3108, new byte[]{b10}).eventId(3108).build());
    }

    public BeeError sendMmiReq(byte b10) {
        return sendAppReq(new MmiReq.Builder(b10).build());
    }

    public void setChargingCaseCallback(ChargingCaseCallback chargingCaseCallback) {
        this.f25799g = chargingCaseCallback;
    }

    public BeeError setVpLanguage(byte b10) {
        return sendVendorCommand(new Command.Builder().writeType(2).packet(22, new byte[]{com.realsil.sdk.bbpro.l.a.a(getCmdSetVersion(), b10)}).eventId(23).build());
    }

    public void setupAuthenticationConfigure(AuthenticationConfigure authenticationConfigure) {
        this.f25801i = authenticationConfigure;
    }

    public void startAuthLock(boolean z10) {
        this.f25803m = true;
    }

    public void updateAuthLock(byte b10) {
        synchronized (this.f25802l) {
            this.f25803m = false;
            this.f25802l.notifyAll();
        }
    }

    public void waitAuthLockComplete() {
        waitAuthLockComplete(3000L);
    }

    public BeeError authentication(AuthenticationConfigure authenticationConfigure) {
        return execute(new C0143a(0, ModelClient.UUID_IC_AUTHENTICATION, authenticationConfigure));
    }

    public final void b() {
        if (this.f25546a.sendAppReq(new com.realsil.sdk.bbpro.c.d.b().a(getDspConfig().encryptAuthData(this.j.f25270b)).a()).code != 0) {
            b.k("ExchangeAuthenticationDataReq failed");
        }
    }

    public void waitAuthLockComplete(long j) {
        synchronized (this.f25802l) {
            if (this.f25803m) {
                try {
                    this.f25802l.wait(j);
                } catch (InterruptedException unused) {
                }
            } else {
                b.j("task not processing", ModelClient.VDBG);
            }
        }
    }

    public void a(int i3) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            b.e(String.format(Locale.US, "dispatchDeviceInfoChanged: indicator=0x%02X to %d subscribers", Integer.valueOf(i3), Integer.valueOf(this.mCallbacks.size())), ModelClient.TDBG);
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((VendorModelCallback) it.next()).onDeviceInfoChanged(i3, getDeviceInfo());
            }
            return;
        }
        b.j("no callback registered", ModelClient.TDBG);
    }

    public void a(MultiLinkInfo multiLinkInfo) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            b.e("dispatchMultiLinkInfoChanged: " + multiLinkInfo.toString(), ModelClient.TDBG);
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((VendorModelCallback) it.next()).onMultiLinkInfoChanged(multiLinkInfo);
            }
            return;
        }
        b.j("no callback registered", ModelClient.TDBG);
    }

    public final void a() {
        a(66);
        ChargingCaseCallback chargingCaseCallback = this.f25799g;
        if (chargingCaseCallback != null) {
            chargingCaseCallback.onChargingCaseInfoReported();
        }
    }

    public void a(AuthenticationState authenticationState) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((VendorModelCallback) it.next()).onAuthenticationStateChanged(authenticationState);
            }
            return;
        }
        b.j("no callback registered", ModelClient.TDBG);
    }
}
