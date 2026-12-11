package p013b;

import Ba.c;
import C4.w;
import Ee.h;
import Ee.i;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.google.gson.Gson;
import com.google.protobuf.DescriptorProtos;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.BaseOpusDecoder;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.api.OnDeviceRecordStateListener;
import com.startburst.sdk.req.OpusExtraInfo;
import com.startburst.sdk.req.WsAsrReq;
import com.startburst.sdk.resp.DeviceAudioFile;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import okhttp3.WebSocket;
import p078fc.b;
import p144l1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f13729a;

    public e(c cVar) {
        this.f13729a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0483  */
    /* JADX WARN: Code duplicated, block: B:148:0x048d A[Catch: all -> 0x049f, Exception -> 0x04a3, TryCatch #3 {Exception -> 0x04a3, blocks: (B:146:0x0486, B:148:0x048d, B:150:0x0491, B:156:0x04a5, B:158:0x04a9, B:159:0x04b4, B:161:0x04b8), top: B:383:0x0486, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0491 A[Catch: all -> 0x049f, Exception -> 0x04a3, TryCatch #3 {Exception -> 0x04a3, blocks: (B:146:0x0486, B:148:0x048d, B:150:0x0491, B:156:0x04a5, B:158:0x04a9, B:159:0x04b4, B:161:0x04b8), top: B:383:0x0486, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x04a5 A[Catch: all -> 0x049f, Exception -> 0x04a3, TryCatch #3 {Exception -> 0x04a3, blocks: (B:146:0x0486, B:148:0x048d, B:150:0x0491, B:156:0x04a5, B:158:0x04a9, B:159:0x04b4, B:161:0x04b8), top: B:383:0x0486, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x04a9 A[Catch: all -> 0x049f, Exception -> 0x04a3, TryCatch #3 {Exception -> 0x04a3, blocks: (B:146:0x0486, B:148:0x048d, B:150:0x0491, B:156:0x04a5, B:158:0x04a9, B:159:0x04b4, B:161:0x04b8), top: B:383:0x0486, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x04b8 A[Catch: all -> 0x049f, Exception -> 0x04a3, TRY_LEAVE, TryCatch #3 {Exception -> 0x04a3, blocks: (B:146:0x0486, B:148:0x048d, B:150:0x0491, B:156:0x04a5, B:158:0x04a9, B:159:0x04b4, B:161:0x04b8), top: B:383:0x0486, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0525  */
    /* JADX WARN: Code duplicated, block: B:175:0x052b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0548  */
    /* JADX WARN: Code duplicated, block: B:182:0x055e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0599  */
    /* JADX WARN: Code duplicated, block: B:189:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:193:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:195:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:198:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:217:0x0651  */
    /* JADX WARN: Code duplicated, block: B:218:0x0653  */
    /* JADX WARN: Code duplicated, block: B:221:0x065e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x0664  */
    /* JADX WARN: Code duplicated, block: B:226:0x066c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0672  */
    /* JADX WARN: Code duplicated, block: B:230:0x067c  */
    /* JADX WARN: Code duplicated, block: B:233:0x06a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:236:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:348:0x0aa1 A[PHI: r0
  0x0aa1: PHI (r0v58 java.lang.StringBuilder) = (r0v57 java.lang.StringBuilder), (r0v65 java.lang.StringBuilder) binds: [B:347:0x0a9f, B:337:0x0a59] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:357:0x0ad3  */
    /* JADX WARN: Code duplicated, block: B:358:0x0ad8  */
    /* JADX WARN: Code duplicated, block: B:359:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:362:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:369:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:405:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:182:0x055e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x05a7, please report this as an issue */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i3;
        int i10;
        int i11;
        int iE;
        byte[] bArr;
        boolean z10;
        int i12;
        OnDeviceRecordStateListener onDeviceRecordStateListener;
        StringBuilder sb2;
        StringBuilder sb3;
        String strTrim;
        int i13;
        char c;
        int i14;
        int i15;
        OnDeviceRecordStateListener onDeviceRecordStateListener2;
        File file;
        String str;
        IAsrCallback iAsrCallback;
        h hVar;
        i iVar;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        Message message2 = message;
        f fVar = (f) this.f13729a.f378b;
        super.handleMessage(message);
        a aVar = (a) message2.obj;
        w wVar = aVar.f35446b;
        byte[] bArrJ = wVar != null ? wVar.f646b : null;
        int i16 = message2.what;
        if (i16 == 8) {
            p169n2.a.b("AsrBtDataManager", "MSG_START_TRANSLATE---");
            p094h1.a.a().e(72, aVar.a().a(), new byte[]{9, 0});
            return;
        }
        if (i16 == 10) {
            p169n2.a.b("AsrBtDataManager", "MSG_STOP_TRANSLATE---");
            Ee.a.a().getClass();
            p094h1.a.a().e(72, aVar.a().a(), new byte[]{11, (byte) 0});
            return;
        }
        if (i16 == 26) {
            p169n2.a.b("AsrBtDataManager", "MSG_GET_STATE---");
            return;
        }
        if (i16 != 49) {
            if (i16 != 51) {
                if (i16 == 31) {
                    if (bArrJ == null || bArrJ.length < 2) {
                        p058e3.a.c(new StringBuilder("MSG_GET_DEVICE_RECORD_REP invalid data length--"), bArrJ == null ? 0 : bArrJ.length, "AsrBtDataManager");
                        return;
                    }
                    if (b.e(bArrJ[1]) == 0) {
                        if (bArrJ.length < 10) {
                            p058e3.a.c(new StringBuilder("MSG_GET_DEVICE_RECORD_REP invalid header length--"), bArrJ.length, "AsrBtDataManager");
                            return;
                        }
                        int iE2 = b.e(bArrJ[2]);
                        System.arraycopy(bArrJ, 3, new byte[4], 0, 4);
                        int iE3 = b.e(bArrJ[7]);
                        byte[] bArr2 = new byte[2];
                        System.arraycopy(bArrJ, 8, bArr2, 0, 2);
                        int iV = b.v(bArr2);
                        p169n2.a.b("AsrBtDataManager", "size--" + iV);
                        ArrayList arrayList = new ArrayList();
                        if (iV > 0) {
                            int length = bArrJ.length - 10;
                            byte[] bArr3 = new byte[length];
                            System.arraycopy(bArrJ, 10, bArr3, 0, length);
                            p169n2.a.b("AsrBtDataManager", "fileData--" + length);
                            int i17 = 0;
                            for (int i18 = 0; i18 < iV; i18++) {
                                F0.a.c(i17, "tempLen--", "AsrBtDataManager");
                                if (i17 >= length) {
                                    p169n2.a.b("AsrBtDataManager", "MSG_GET_DEVICE_RECORD_REP invalid fileData offset--" + i17 + "--fileData--" + length);
                                    return;
                                }
                                int iE4 = b.e(bArr3[i17]);
                                p169n2.a.b("AsrBtDataManager", "nameLength--" + iE4);
                                int i19 = iE4 + 5;
                                if (iE4 < 0 || i19 + i17 > length) {
                                    p058e3.a.c(d.l(i17, iE4, "MSG_GET_DEVICE_RECORD_REP invalid file item--tempLen--", "--nameLength--", "--fileData--"), length, "AsrBtDataManager");
                                    return;
                                }
                                byte[] bArr4 = new byte[iE4];
                                System.arraycopy(bArr3, i17 + 1, bArr4, 0, iE4);
                                byte[] bArr5 = new byte[4];
                                int i20 = i17 + iE4;
                                System.arraycopy(bArr3, i20 + 1, bArr5, 0, 4);
                                String strS = b.s(bArr4);
                                p169n2.a.b("AsrBtDataManager", "nameB--" + b.f(bArr4) + "--" + iE3);
                                if (iE3 == 1) {
                                    if (bArr4.length < 4) {
                                        throw new IllegalArgumentException("The byte array must not be null and must be at least 4 bytes long.");
                                    }
                                    strS = String.format("%08x", Integer.valueOf(ByteBuffer.wrap(bArr4).order(ByteOrder.LITTLE_ENDIAN).getInt()));
                                }
                                p169n2.a.b("AsrBtDataManager", "name=".concat(strS));
                                DeviceAudioFile deviceAudioFile = new DeviceAudioFile(strS, b.v(bArr5));
                                new File(AiAgentSdk.getInstance().getSdkPath() + "device/" + strS + ".opus").exists();
                                deviceAudioFile.setFileType(iE3);
                                if (iE3 == 1) {
                                    deviceAudioFile.setFileId(bArr4);
                                }
                                deviceAudioFile.setFileChannel(iE2);
                                arrayList.add(deviceAudioFile);
                                i17 = i20 + 5;
                            }
                        }
                        p169n2.a.b("AsrBtDataManager", "audioFiles--" + new Gson().toJson(arrayList));
                        return;
                    }
                    return;
                }
                if (i16 == 32) {
                    p169n2.a.b("AsrBtDataManager", "MSG_DOWNLOAD_FILE_DATA-downLoadFile is null-");
                    return;
                }
                if (i16 != 0 && i16 != 1) {
                    if (i16 != 2 && i16 != 3) {
                        switch (i16) {
                            case 12:
                            case 13:
                                break;
                            case 14:
                            case 15:
                                break;
                            default:
                                switch (i16) {
                                    case 21:
                                        fVar.f13750n = new byte[0];
                                        return;
                                    case 22:
                                    case 23:
                                        int iE5 = b.e(bArrJ[1]);
                                        F0.a.c(iE5, "MSG_DOWNLOAD_END--", "AsrBtDataManager");
                                        if (iE5 != 0) {
                                            if (message2.what == 22) {
                                                p094h1.a.a().e(72, aVar.a().a(), new byte[]{BinaryMemcacheOpcodes.QUITQ, 0});
                                                fVar.f13750n = new byte[0];
                                                return;
                                            }
                                            return;
                                        }
                                        byte[] bArr6 = fVar.f13750n;
                                        fVar.getClass();
                                        new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date(System.currentTimeMillis()));
                                        AiAgentSdk.getInstance().getSdkPath();
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append(AiAgentSdk.getInstance().getSdkPath());
                                        sb4.append("device/");
                                        throw null;
                                    case 24:
                                        p169n2.a.b("AsrBtDataManager", "MSG_AUDIO_DATA---" + fVar.f13743e);
                                        int length2 = bArrJ.length - 1;
                                        byte[] bArr7 = new byte[length2];
                                        System.arraycopy(bArrJ, 1, bArr7, 0, length2);
                                        p058e3.a.c(new StringBuilder("MSG_AUDIO_DATA-all--"), fVar.f13744f.length, "AsrBtDataManager");
                                        if (fVar.f13743e) {
                                            try {
                                                FileOutputStream fileOutputStream4 = fVar.f13746h;
                                                if (fileOutputStream4 != null) {
                                                    fileOutputStream4.write(bArr7);
                                                }
                                            } catch (Exception e10) {
                                                p169n2.a.b("AsrBtDataManager", "write record stream failed" + e10.getMessage());
                                            }
                                            break;
                                        }
                                        fVar.f13744f = b.i(fVar.f13744f, bArr7);
                                        int i21 = fVar.f13756t;
                                        int i22 = i21 != 0 ? (fVar.f13757u * 2) / i21 : 16;
                                        int i23 = fVar.f13755s * ((fVar.f13758v * 16000) / 1000) * 2;
                                        int i24 = i23 / i22;
                                        p169n2.a.b("AsrBtDataManager", "audioChannels--" + fVar.f13755s);
                                        p169n2.a.b("AsrBtDataManager", "audioSendIntervalMs--" + fVar.f13758v);
                                        p169n2.a.b("AsrBtDataManager", "opusInputPackageSize--" + fVar.f13756t);
                                        p169n2.a.b("AsrBtDataManager", "opusOutputPackageSize--" + fVar.f13757u);
                                        p169n2.a.b("AsrBtDataManager", "pcmToOpusRate--" + i22);
                                        p169n2.a.b("AsrBtDataManager", "pcmThresholdSize--" + i23);
                                        p169n2.a.b("AsrBtDataManager", "opusThresholdSize--" + i24);
                                        if (fVar.f13755s == 1 && fVar.f13744f.length >= i24 && fVar.f13743e) {
                                            Ee.a.a().d(fVar.f13744f);
                                            BaseOpusDecoder.DecoderConfig decoderConfig = new BaseOpusDecoder.DecoderConfig();
                                            decoderConfig.sampleRate = 16000;
                                            decoderConfig.numChannels = 1;
                                            decoderConfig.encodedFrameLength = fVar.f13756t;
                                            decoderConfig.originalSamplesPerFrame = fVar.f13757u;
                                            if (fVar.f13754r != null) {
                                                p169n2.a.b("AsrBtDataManager", "MSG_AUDIO_DATA-录音单声道解码");
                                                fVar.f13754r.decode(decoderConfig, 1, 1, fVar.f13744f);
                                            }
                                            fVar.f13744f = new byte[0];
                                            return;
                                        }
                                        if (fVar.f13755s == 2 && fVar.f13744f.length >= i24 * 2 && fVar.f13743e) {
                                            BaseOpusDecoder.DecoderConfig decoderConfig2 = new BaseOpusDecoder.DecoderConfig();
                                            decoderConfig2.sampleRate = 16000;
                                            decoderConfig2.numChannels = 2;
                                            decoderConfig2.encodedFrameLength = fVar.f13756t;
                                            decoderConfig2.originalSamplesPerFrame = fVar.f13757u;
                                            if (fVar.f13754r != null) {
                                                p169n2.a.b("AsrBtDataManager", "MSG_AUDIO_DATA-录音立体声解码");
                                                fVar.f13754r.decode(decoderConfig2, 1, 1, fVar.f13744f);
                                            } else if (fVar.f13732B != null) {
                                                fVar.f13732B.onRecordError(2001, "opusDecoder is null");
                                            }
                                            fVar.f13744f = new byte[0];
                                            return;
                                        }
                                        return;
                                    default:
                                        return;
                                }
                        }
                    }
                }
            }
            fVar.f13744f = new byte[0];
            byte[] bArr8 = {3, 0};
            if (i16 == 2) {
                bArr8[0] = 3;
                fVar.f13753q = 1;
                c = 1;
            } else {
                if (i16 != 14) {
                    if (i16 != 15) {
                        i13 = 51;
                        if (i16 == 51) {
                            i14 = 3;
                            fVar.f13753q = 3;
                            c = 1;
                        } else {
                            c = 1;
                            i14 = 3;
                            fVar.f13753q = 1;
                        }
                    }
                    bArr8[c] = 0;
                    i15 = message2.what;
                    if (i15 != i14 && i15 != 15 && i15 != i13) {
                        p094h1.a.a().e(72, aVar.a().a(), bArr8);
                    }
                    p169n2.a.b("AsrBtDataManager", "MSG_STOP_RECORD---" + fVar.f13743e + "recordType = " + fVar.f13753q);
                    if (fVar.f13743e) {
                        fVar.f13743e = false;
                        try {
                            try {
                                if (fVar.f13755s == 1) {
                                    fileOutputStream3 = fVar.f13746h;
                                    if (fileOutputStream3 != null) {
                                        fileOutputStream3.flush();
                                        fVar.f13746h.close();
                                        fVar.f13746h = null;
                                    }
                                } else {
                                    fileOutputStream = fVar.f13747i;
                                    if (fileOutputStream != null) {
                                        fileOutputStream.flush();
                                        fVar.f13747i.close();
                                        fVar.f13747i = null;
                                    }
                                    fileOutputStream2 = fVar.j;
                                    if (fileOutputStream2 != null) {
                                        fileOutputStream2.flush();
                                        fVar.j.close();
                                        fVar.j = null;
                                    }
                                }
                            } catch (Exception e11) {
                                p169n2.a.b("AsrBtDataManager", "close record file error" + e11.getMessage());
                            }
                            fVar.f13731A = null;
                            file = new File(fVar.k);
                            if (file.exists() || file.length() <= 0) {
                                if (fVar.f13732B != null) {
                                    str = null;
                                    fVar.f13732B.onStop(null);
                                    p169n2.a.b("AsrBtDataManager", "onFileSaved = null");
                                    iAsrCallback = fVar.f13732B;
                                    iAsrCallback.onFileSaved(str);
                                }
                            } else if (fVar.f13732B != null) {
                                fVar.f13732B.onStop(fVar.k);
                                p169n2.a.b("AsrBtDataManager", "onFileSaved = " + fVar.k);
                                iAsrCallback = fVar.f13732B;
                                str = fVar.k;
                                iAsrCallback.onFileSaved(str);
                            }
                            Ee.a.a().e();
                            if (h.f1460q == null) {
                                h.f1460q = new h();
                            }
                            hVar = h.f1460q;
                            if (hVar.f1471n) {
                                hVar.f1463d.removeMessages(102);
                                WsAsrReq wsAsrReq = new WsAsrReq();
                                wsAsrReq.setType(WsAsrReq.TYPE_STOP);
                                String json = hVar.j.toJson(wsAsrReq);
                                p169n2.a.b("AsrWsRequestLeft", "send--stop--" + json);
                                hVar.a(json);
                                hVar.f1470m = true;
                                hVar.f1471n = false;
                                hVar.f1463d.removeMessages(101);
                                hVar.f1463d.sendEmptyMessageDelayed(101, 5000L);
                            }
                            if (i.f1474q == null) {
                                i.f1474q = new i();
                            }
                            iVar = i.f1474q;
                            if (iVar.f1485n) {
                                iVar.f1477d.removeMessages(102);
                                WsAsrReq wsAsrReq2 = new WsAsrReq();
                                wsAsrReq2.setType(WsAsrReq.TYPE_STOP);
                                String json2 = iVar.j.toJson(wsAsrReq2);
                                p169n2.a.b("AsrWsRequestRight", "send--stop--" + json2);
                                iVar.a(json2);
                                iVar.f1484m = true;
                                iVar.f1485n = false;
                                iVar.f1477d.removeMessages(101);
                                iVar.f1477d.sendEmptyMessageDelayed(101, 5000L);
                            }
                        } catch (Throwable th) {
                            fVar.f13731A = null;
                            throw th;
                        }
                    } else if (fVar.f13732B != null) {
                        fVar.f13732B.onStop(null);
                    }
                    fVar.f13751o = new byte[0];
                    onDeviceRecordStateListener2 = fVar.f13752p;
                    if (onDeviceRecordStateListener2 != null) {
                        onDeviceRecordStateListener2.onStateChange(fVar.f13753q, 2);
                        return;
                    }
                    return;
                }
                bArr8[0] = 15;
                fVar.f13753q = 2;
                c = 1;
            }
            i13 = 51;
            i14 = 3;
            bArr8[c] = 0;
            i15 = message2.what;
            if (i15 != i14) {
                p094h1.a.a().e(72, aVar.a().a(), bArr8);
            }
            p169n2.a.b("AsrBtDataManager", "MSG_STOP_RECORD---" + fVar.f13743e + "recordType = " + fVar.f13753q);
            if (fVar.f13743e) {
                fVar.f13743e = false;
                if (fVar.f13755s == 1) {
                    fileOutputStream3 = fVar.f13746h;
                    if (fileOutputStream3 != null) {
                        fileOutputStream3.flush();
                        fVar.f13746h.close();
                        fVar.f13746h = null;
                    }
                } else {
                    fileOutputStream = fVar.f13747i;
                    if (fileOutputStream != null) {
                        fileOutputStream.flush();
                        fVar.f13747i.close();
                        fVar.f13747i = null;
                    }
                    fileOutputStream2 = fVar.j;
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.flush();
                        fVar.j.close();
                        fVar.j = null;
                    }
                }
                fVar.f13731A = null;
                file = new File(fVar.k);
                if (file.exists()) {
                    if (fVar.f13732B != null) {
                        str = null;
                        fVar.f13732B.onStop(null);
                        p169n2.a.b("AsrBtDataManager", "onFileSaved = null");
                        iAsrCallback = fVar.f13732B;
                        iAsrCallback.onFileSaved(str);
                    }
                } else if (fVar.f13732B != null) {
                    str = null;
                    fVar.f13732B.onStop(null);
                    p169n2.a.b("AsrBtDataManager", "onFileSaved = null");
                    iAsrCallback = fVar.f13732B;
                    iAsrCallback.onFileSaved(str);
                }
                Ee.a.a().e();
                if (h.f1460q == null) {
                    h.f1460q = new h();
                }
                hVar = h.f1460q;
                if (hVar.f1471n) {
                    hVar.f1463d.removeMessages(102);
                    WsAsrReq wsAsrReq3 = new WsAsrReq();
                    wsAsrReq3.setType(WsAsrReq.TYPE_STOP);
                    String json3 = hVar.j.toJson(wsAsrReq3);
                    p169n2.a.b("AsrWsRequestLeft", "send--stop--" + json3);
                    hVar.a(json3);
                    hVar.f1470m = true;
                    hVar.f1471n = false;
                    hVar.f1463d.removeMessages(101);
                    hVar.f1463d.sendEmptyMessageDelayed(101, 5000L);
                }
                if (i.f1474q == null) {
                    i.f1474q = new i();
                }
                iVar = i.f1474q;
                if (iVar.f1485n) {
                    iVar.f1477d.removeMessages(102);
                    WsAsrReq wsAsrReq4 = new WsAsrReq();
                    wsAsrReq4.setType(WsAsrReq.TYPE_STOP);
                    String json4 = iVar.j.toJson(wsAsrReq4);
                    p169n2.a.b("AsrWsRequestRight", "send--stop--" + json4);
                    iVar.a(json4);
                    iVar.f1484m = true;
                    iVar.f1485n = false;
                    iVar.f1477d.removeMessages(101);
                    iVar.f1477d.sendEmptyMessageDelayed(101, 5000L);
                }
            } else if (fVar.f13732B != null) {
                fVar.f13732B.onStop(null);
            }
            fVar.f13751o = new byte[0];
            onDeviceRecordStateListener2 = fVar.f13752p;
            if (onDeviceRecordStateListener2 != null) {
                onDeviceRecordStateListener2.onStateChange(fVar.f13753q, 2);
                return;
            }
            return;
        }
        p169n2.a.b("AsrBtDataManager", "MSG_START_RECORD---");
        fVar.f13744f = new byte[0];
        fVar.f13745g = new byte[0];
        byte[] bArr9 = new byte[2];
        BaseOpusDecoder baseOpusDecoder = fVar.f13754r;
        if (baseOpusDecoder == null) {
            p169n2.a.b("AsrBtDataManager", "opusDecoder is null");
        } else {
            baseOpusDecoder.setPCMDataListener(new d(fVar));
        }
        int i25 = message2.what;
        if (i25 != 0) {
            if (i25 != 12 && i25 != 13) {
                i3 = i25 == 49 ? 3 : 2;
                if (Ee.a.a().f1439n) {
                    i10 = 2;
                } else {
                    i10 = 0;
                }
                bArr9[1] = (byte) (i10 & 255);
                i11 = message2.what;
                if (i11 != 1 || i11 == 13 || i11 == 49) {
                    iE = b.e(bArrJ[1]);
                    if (iE != 0) {
                        if (fVar.f13732B != null) {
                            fVar.f13732B.onRecordError(iE, "device error");
                            return;
                        }
                        return;
                    } else {
                        byte[] bArr10 = {bArrJ[1]};
                        int length3 = bArrJ.length - 2;
                        byte[] bArr11 = new byte[length3];
                        System.arraycopy(bArrJ, 2, bArr11, 0, length3);
                        bArrJ = b.j(bArr10, bArr11);
                    }
                }
                if (!StartBurstSdk.getInstance().getApi().hasAuthentication()) {
                    bArr = bArr9;
                    z10 = true;
                    bArr[1] = 3;
                    p169n2.a.b("AsrBtDataManager", "not connect--");
                } else if (bArrJ != null) {
                    z10 = true;
                    if (bArrJ.length > 1 || b.e(bArrJ[1]) != 1) {
                        bArr = bArr9;
                    } else {
                        fVar.f13733C.clear();
                        int iE6 = b.e(bArrJ[2]);
                        boolean z11 = iE6 == 1 || iE6 == 2;
                        int iE7 = b.e(bArrJ[3]);
                        byte[] bArr12 = new byte[2];
                        System.arraycopy(bArrJ, 4, bArr12, 0, 2);
                        int iV2 = b.v(bArr12);
                        fVar.f13755s = 1;
                        fVar.f13756t = iE7;
                        fVar.f13757u = iV2;
                        int i26 = message2.what;
                        if ((i26 == 12 || i26 == 13) && com.bumptech.glide.c.f19262d.callRecordChannel == 2) {
                            fVar.f13755s = 2;
                        }
                        p169n2.a.b("AsrBtDataManager", "current audio channels = " + fVar.f13755s);
                        try {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
                            String str2 = AiAgentSdk.getInstance().getSdkPath() + "cache/";
                            String str3 = simpleDateFormat.format(new Date());
                            new File(str2).mkdirs();
                            fVar.k = TextUtils.isEmpty(fVar.f13731A) ? str2 + str3 + "_raw.opus" : fVar.f13731A;
                            bArr = bArr9;
                            try {
                                fVar.f13746h = new FileOutputStream(fVar.k, true);
                                if (fVar.f13755s == 2) {
                                    fVar.f13748l = str2 + str3 + "_left.pcm";
                                    fVar.f13749m = str2 + str3 + "_right.pcm";
                                    fVar.f13747i = new FileOutputStream(fVar.f13748l, true);
                                    fVar.j = new FileOutputStream(fVar.f13749m, true);
                                }
                                p169n2.a.b("AsrBtDataManager", "record files created: " + fVar.k);
                            } catch (Exception e12) {
                                e = e12;
                                p169n2.a.b("AsrBtDataManager", "file create failed" + e.getMessage());
                            }
                        } catch (Exception e13) {
                            e = e13;
                            bArr = bArr9;
                        }
                        if (fVar.f13755s == 1) {
                            OpusExtraInfo opusExtraInfo = new OpusExtraInfo();
                            opusExtraInfo.setDecodeOpus(z11);
                            opusExtraInfo.setOpusInputPackageSize(iE7);
                            opusExtraInfo.setOpusOutputPackageSize(iV2);
                            p169n2.a.b("AsrBtDataManager", "extraInfo--" + new Gson().toJson(opusExtraInfo));
                            fVar.f13736F = "";
                            Log.d("AsrBtDataManager", "recordType1111 = " + fVar.f13753q);
                            Ee.a.a().c(fVar.x || fVar.f13753q == 3, fVar.c, fVar.f13742d, fVar.w, fVar.f13760z.getValue(), fVar.f13759y.getType(), null, "opus", opusExtraInfo, 1.0f, fVar.f13737G);
                            z10 = true;
                            fVar.f13751o = new byte[bArrJ.length - 1];
                            System.arraycopy(bArrJ, 1, fVar.f13751o, 0, fVar.f13751o.length);
                        } else {
                            p169n2.a.b("AsrBtDataManager", "audioChannels--" + fVar.f13755s);
                            if (h.f1460q == null) {
                                h.f1460q = new h();
                            }
                            h hVar2 = h.f1460q;
                            boolean z12 = fVar.x || fVar.f13753q == 3;
                            String str4 = fVar.c;
                            String str5 = fVar.f13742d;
                            boolean z13 = fVar.w;
                            String value = fVar.f13760z.getValue();
                            String type = fVar.f13759y.getType();
                            b bVar = fVar.f13738H;
                            byte[] bArr13 = bArrJ;
                            if (hVar2.f1471n) {
                                p169n2.a.b("AsrWsRequestLeft", "is starting");
                            } else {
                                WebSocket webSocket = hVar2.f1468i;
                                if (webSocket != null) {
                                    try {
                                        hVar2.f1470m = false;
                                        webSocket.close(1000, "close");
                                        p169n2.a.a("start---close socket.");
                                        hVar2.f1468i = null;
                                        hVar2.f1462b = null;
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                hVar2.f1465f = false;
                                hVar2.f1463d.removeMessages(101);
                                hVar2.f1462b = bVar;
                                hVar2.f1470m = false;
                                hVar2.f1471n = true;
                                p169n2.a.b("AsrWsRequestLeft", "send start...");
                                WsAsrReq wsAsrReq5 = new WsAsrReq();
                                wsAsrReq5.setType("start");
                                wsAsrReq5.setTranslate(z12);
                                wsAsrReq5.setTargetLanguage(str5);
                                wsAsrReq5.setTtsSpeaker(null);
                                wsAsrReq5.setTtsAudioFormat(type);
                                wsAsrReq5.setLanguage(str4);
                                wsAsrReq5.setTtsType(value);
                                wsAsrReq5.setTtsSpeed(1.0f);
                                wsAsrReq5.setTts(z13);
                                if (!hVar2.f1466g) {
                                    wsAsrReq5.setEndWindowSize(DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
                                }
                                if (!z13) {
                                    wsAsrReq5.setEnableTranslateImprove(true);
                                }
                                wsAsrReq5.setCodec("raw");
                                wsAsrReq5.setFormat("raw");
                                wsAsrReq5.setSpeakerSeparate(hVar2.f1466g);
                                hVar2.f1469l = hVar2.j.toJson(wsAsrReq5);
                                p169n2.a.a("start ==> " + hVar2.f1469l);
                                hVar2.a(hVar2.f1469l);
                            }
                            if (i.f1474q == null) {
                                i.f1474q = new i();
                            }
                            i iVar2 = i.f1474q;
                            boolean z14 = fVar.x || fVar.f13753q == 3;
                            String str6 = fVar.c;
                            String str7 = fVar.f13742d;
                            boolean z15 = fVar.w;
                            String value2 = fVar.f13760z.getValue();
                            String type2 = fVar.f13759y.getType();
                            c cVar = fVar.f13739I;
                            if (iVar2.f1485n) {
                                p169n2.a.b("AsrWsRequestRight", "is starting");
                            } else {
                                WebSocket webSocket2 = iVar2.f1482i;
                                if (webSocket2 != null) {
                                    try {
                                        iVar2.f1484m = false;
                                        webSocket2.close(1000, "close");
                                        p169n2.a.a("start---close socket.");
                                        iVar2.f1482i = null;
                                        iVar2.f1476b = null;
                                    } catch (Exception e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                iVar2.f1479f = false;
                                iVar2.f1477d.removeMessages(101);
                                iVar2.f1476b = cVar;
                                iVar2.f1484m = false;
                                iVar2.f1485n = true;
                                p169n2.a.b("AsrWsRequestRight", "send start...");
                                WsAsrReq wsAsrReq6 = new WsAsrReq();
                                wsAsrReq6.setType("start");
                                wsAsrReq6.setTranslate(z14);
                                wsAsrReq6.setTargetLanguage(str7);
                                wsAsrReq6.setTtsSpeaker(null);
                                wsAsrReq6.setTtsAudioFormat(type2);
                                wsAsrReq6.setLanguage(str6);
                                wsAsrReq6.setTtsType(value2);
                                wsAsrReq6.setTtsSpeed(1.0f);
                                wsAsrReq6.setTts(z15);
                                if (!iVar2.f1480g) {
                                    wsAsrReq6.setEndWindowSize(DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
                                }
                                if (!z15) {
                                    wsAsrReq6.setEnableTranslateImprove(true);
                                }
                                wsAsrReq6.setCodec("raw");
                                wsAsrReq6.setFormat("raw");
                                wsAsrReq6.setSpeakerSeparate(iVar2.f1480g);
                                iVar2.f1483l = iVar2.j.toJson(wsAsrReq6);
                                p169n2.a.a("start ==> " + iVar2.f1483l);
                                iVar2.a(iVar2.f1483l);
                            }
                            message2 = message;
                            int i27 = message2.what;
                            if (i27 == 12 && bArr13.length >= 2) {
                                fVar.f13751o = new byte[bArr13.length - 1];
                                System.arraycopy(bArr13, 1, fVar.f13751o, 0, fVar.f13751o.length);
                                sb2 = new StringBuilder("MSG_START_CALL_RECORD-- ");
                                byte[] bArr14 = fVar.f13751o;
                                if (bArr14 == null) {
                                    strTrim = TmpConstant.GROUP_ROLE_UNKNOWN;
                                } else {
                                    sb3 = new StringBuilder();
                                    for (byte b10 : bArr14) {
                                        sb3.append(String.format("%02X ", Byte.valueOf(b10)));
                                    }
                                    strTrim = sb3.toString().trim();
                                }
                                b.g(strTrim, "AsrBtDataManager", sb2);
                            } else if (i27 == 13 && bArr13.length >= 2) {
                                fVar.f13751o = new byte[bArr13.length - 2];
                                System.arraycopy(bArr13, 2, fVar.f13751o, 0, fVar.f13751o.length);
                                sb2 = new StringBuilder("MSG_START_CALL_RECORD_REP-- ");
                                byte[] bArr15 = fVar.f13751o;
                                if (bArr15 == null) {
                                    strTrim = TmpConstant.GROUP_ROLE_UNKNOWN;
                                } else {
                                    sb3 = new StringBuilder();
                                    for (byte b11 : bArr15) {
                                        sb3.append(String.format("%02X ", Byte.valueOf(b11)));
                                    }
                                    strTrim = sb3.toString().trim();
                                }
                                b.g(strTrim, "AsrBtDataManager", sb2);
                            }
                            z10 = true;
                        }
                        fVar.f13743e = z10;
                    }
                } else {
                    bArr = bArr9;
                    z10 = true;
                }
                i12 = message2.what;
                if (i12 != z10 && i12 != 13 && i12 != 49) {
                    p094h1.a.a().e(72, aVar.a().a(), bArr);
                }
                onDeviceRecordStateListener = fVar.f13752p;
                if (onDeviceRecordStateListener != null) {
                    onDeviceRecordStateListener.onStateChange(fVar.f13753q, 1);
                }
            }
            bArr9[0] = 13;
            fVar.f13753q = i3;
            if (Ee.a.a().f1439n) {
                i10 = 0;
            } else {
                i10 = 2;
            }
            bArr9[1] = (byte) (i10 & 255);
            i11 = message2.what;
            if (i11 != 1) {
                iE = b.e(bArrJ[1]);
                if (iE != 0) {
                    if (fVar.f13732B != null) {
                        fVar.f13732B.onRecordError(iE, "device error");
                        return;
                    }
                    return;
                } else {
                    byte[] bArr16 = {bArrJ[1]};
                    int length4 = bArrJ.length - 2;
                    byte[] bArr17 = new byte[length4];
                    System.arraycopy(bArrJ, 2, bArr17, 0, length4);
                    bArrJ = b.j(bArr16, bArr17);
                }
            } else {
                iE = b.e(bArrJ[1]);
                if (iE != 0) {
                    if (fVar.f13732B != null) {
                        fVar.f13732B.onRecordError(iE, "device error");
                        return;
                    }
                    return;
                } else {
                    byte[] bArr18 = {bArrJ[1]};
                    int length5 = bArrJ.length - 2;
                    byte[] bArr19 = new byte[length5];
                    System.arraycopy(bArrJ, 2, bArr19, 0, length5);
                    bArrJ = b.j(bArr18, bArr19);
                }
            }
            if (!StartBurstSdk.getInstance().getApi().hasAuthentication()) {
                bArr = bArr9;
                z10 = true;
                bArr[1] = 3;
                p169n2.a.b("AsrBtDataManager", "not connect--");
            } else if (bArrJ != null) {
                z10 = true;
                if (bArrJ.length > 1) {
                    bArr = bArr9;
                } else {
                    bArr = bArr9;
                }
            } else {
                bArr = bArr9;
                z10 = true;
            }
            i12 = message2.what;
            if (i12 != z10) {
                p094h1.a.a().e(72, aVar.a().a(), bArr);
            }
            onDeviceRecordStateListener = fVar.f13752p;
            if (onDeviceRecordStateListener != null) {
                onDeviceRecordStateListener.onStateChange(fVar.f13753q, 1);
            }
        }
        bArr9[0] = 1;
        fVar.f13753q = 1;
        if (Ee.a.a().f1439n) {
            i10 = 0;
        } else {
            i10 = 2;
        }
        bArr9[1] = (byte) (i10 & 255);
        i11 = message2.what;
        if (i11 != 1) {
            iE = b.e(bArrJ[1]);
            if (iE != 0) {
                if (fVar.f13732B != null) {
                    fVar.f13732B.onRecordError(iE, "device error");
                    return;
                }
                return;
            } else {
                byte[] bArr110 = {bArrJ[1]};
                int length6 = bArrJ.length - 2;
                byte[] bArr111 = new byte[length6];
                System.arraycopy(bArrJ, 2, bArr111, 0, length6);
                bArrJ = b.j(bArr110, bArr111);
            }
        } else {
            iE = b.e(bArrJ[1]);
            if (iE != 0) {
                if (fVar.f13732B != null) {
                    fVar.f13732B.onRecordError(iE, "device error");
                    return;
                }
                return;
            } else {
                byte[] bArr112 = {bArrJ[1]};
                int length7 = bArrJ.length - 2;
                byte[] bArr113 = new byte[length7];
                System.arraycopy(bArrJ, 2, bArr113, 0, length7);
                bArrJ = b.j(bArr112, bArr113);
            }
        }
        if (!StartBurstSdk.getInstance().getApi().hasAuthentication()) {
            bArr = bArr9;
            z10 = true;
            bArr[1] = 3;
            p169n2.a.b("AsrBtDataManager", "not connect--");
        } else if (bArrJ != null) {
            z10 = true;
            if (bArrJ.length > 1) {
                bArr = bArr9;
            } else {
                bArr = bArr9;
            }
        } else {
            bArr = bArr9;
            z10 = true;
        }
        i12 = message2.what;
        if (i12 != z10) {
            p094h1.a.a().e(72, aVar.a().a(), bArr);
        }
        onDeviceRecordStateListener = fVar.f13752p;
        if (onDeviceRecordStateListener != null) {
            onDeviceRecordStateListener.onStateChange(fVar.f13753q, 1);
        }
    }
}
