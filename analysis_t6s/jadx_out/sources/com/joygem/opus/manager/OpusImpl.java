package com.joygem.opus.manager;

import androidx.media3.common.d;
import com.joygem.opus.OpusOperate;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0017\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJE\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015JM\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018J;\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\b\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJE\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0015JM\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u0018JE\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00192\b\b\u0002\u0010\b\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0003R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010(R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/joygem/opus/manager/OpusImpl;", "", "<init>", "()V", "Lkotlin/m;", "releaseDecoderResources", "releaseEncoderResources", "", "sampleRate", "channels", "initDecodeOpus", "(II)V", "initEncodeOpus", "", "opusFile", "pcmFile", "", "frameSize", "packetSize", "", "decodeOpusFileToPcmFile", "(Ljava/lang/String;Ljava/lang/String;JIII)Z", "Lcom/joygem/opus/manager/OpusFileOperateCallback;", "opusFileCallback", "(Ljava/lang/String;Ljava/lang/String;JIIILcom/joygem/opus/manager/OpusFileOperateCallback;)V", "", "opusData", "Lcom/joygem/opus/manager/OpusDataCallback;", "opusDataCallback", "decodeOpusDataToPcmData", "([BJIILcom/joygem/opus/manager/OpusDataCallback;)V", "encodePcmFileToOpusFile", "pcmData", "encodePcmDataToOpusData", "([BJIIILcom/joygem/opus/manager/OpusDataCallback;)V", "release", "Lcom/joygem/opus/manager/OpusManager;", "opusManager", "Lcom/joygem/opus/manager/OpusManager;", "decodeOpus", "[B", "", "decodePcm", "[S", "encodePcm", "encodeOpus", "", "Ljava/nio/ByteBuffer;", "bufferPool", "Ljava/util/List;", "", "progressSpace", "F", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpusImpl {
    private byte[] decodeOpus;
    private short[] decodePcm;
    private byte[] encodeOpus;
    private short[] encodePcm;
    private OpusManager opusManager = new OpusManager();
    private final List<ByteBuffer> bufferPool = new ArrayList();
    private final float progressSpace = 0.6f;

    public static /* synthetic */ void decodeOpusDataToPcmData$default(OpusImpl opusImpl, byte[] bArr, long j, int i3, int i10, OpusDataCallback opusDataCallback, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i11 & 4) != 0) {
            i3 = 1;
        }
        int i12 = i3;
        if ((i11 & 8) != 0) {
            i10 = 960;
        }
        opusImpl.decodeOpusDataToPcmData(bArr, j2, i12, i10, opusDataCallback);
    }

    public static /* synthetic */ boolean decodeOpusFileToPcmFile$default(OpusImpl opusImpl, String str, String str2, long j, int i3, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i12 & 8) != 0) {
            i3 = 1;
        }
        return opusImpl.decodeOpusFileToPcmFile(str, str2, j2, i3, (i12 & 16) != 0 ? 960 : i10, (i12 & 32) != 0 ? 40 : i11);
    }

    public static /* synthetic */ void encodePcmDataToOpusData$default(OpusImpl opusImpl, byte[] bArr, long j, int i3, int i10, int i11, OpusDataCallback opusDataCallback, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i12 & 4) != 0) {
            i3 = 1;
        }
        int i13 = i3;
        if ((i12 & 8) != 0) {
            i10 = 320;
        }
        opusImpl.encodePcmDataToOpusData(bArr, j2, i13, i10, (i12 & 16) != 0 ? 40 : i11, opusDataCallback);
    }

    public static /* synthetic */ boolean encodePcmFileToOpusFile$default(OpusImpl opusImpl, String str, String str2, long j, int i3, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i12 & 8) != 0) {
            i3 = 1;
        }
        return opusImpl.encodePcmFileToOpusFile(str, str2, j2, i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11);
    }

    public static /* synthetic */ void initDecodeOpus$default(OpusImpl opusImpl, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 16000;
        }
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        opusImpl.initDecodeOpus(i3, i10);
    }

    public static /* synthetic */ void initEncodeOpus$default(OpusImpl opusImpl, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 16000;
        }
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        opusImpl.initEncodeOpus(i3, i10);
    }

    private final void releaseDecoderResources() {
        this.decodeOpus = null;
        this.decodePcm = null;
    }

    private final void releaseEncoderResources() {
        this.encodePcm = null;
        this.encodeOpus = null;
    }

    public final void decodeOpusDataToPcmData(byte[] opusData, long sampleRate, int channels, int frameSize, OpusDataCallback opusDataCallback) {
        h.g(opusData, "opusData");
        h.g(opusDataCallback, "opusDataCallback");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(p.O0(opusData));
        int i3 = channels * 40;
        ArrayList arrayList2 = new ArrayList();
        while (arrayList.size() >= i3) {
            byte[] bArrA1 = s.a1(s.Z0(arrayList, i3));
            try {
                try {
                    short[] sArr = new short[channels * 5760];
                    this.decodePcm = sArr;
                    OpusManager opusManager = this.opusManager;
                    int iDecodeData = opusManager != null ? opusManager.decodeData(bArrA1, sArr, frameSize, 0) : 0;
                    if (iDecodeData <= 0) {
                        String str = "解码数据失败，错误码 " + iDecodeData;
                        arrayList.clear();
                        opusDataCallback.onFailed(2, str);
                        OpusOperate.INSTANCE.showLog(str);
                        for (int i10 = 0; i10 < i3; i10++) {
                            arrayList.remove(0);
                        }
                        break;
                    }
                    byte[] bArr = new byte[iDecodeData * 2 * channels];
                    int i11 = iDecodeData * channels;
                    for (int i12 = 0; i12 < i11; i12++) {
                        int i13 = i12 * 2;
                        short[] sArr2 = this.decodePcm;
                        h.d(sArr2);
                        bArr[i13] = (byte) sArr2[i12];
                        short[] sArr3 = this.decodePcm;
                        h.d(sArr3);
                        bArr[i13 + 1] = (byte) ((sArr3[i12] >> 8) & 255);
                    }
                    arrayList2.add(bArr);
                    for (int i14 = 0; i14 < i3; i14++) {
                        arrayList.remove(0);
                    }
                } catch (Exception e10) {
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "未知错误";
                    }
                    opusDataCallback.onFailed(3, message);
                    OpusOperate.INSTANCE.showLog("decodeOpusDataToPcmData failed: " + message);
                    for (int i15 = 0; i15 < i3; i15++) {
                        arrayList.remove(0);
                    }
                }
            } catch (Throwable th) {
                for (int i16 = 0; i16 < i3; i16++) {
                    arrayList.remove(0);
                }
                throw th;
            }
        }
        byte[] bArrH0 = new byte[0];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            bArrH0 = p.H0(bArrH0, (byte[]) it.next());
        }
        opusDataCallback.onSuccess(bArrH0);
    }

    public final boolean decodeOpusFileToPcmFile(String opusFile, String pcmFile, long sampleRate, int channels, int frameSize, int packetSize) {
        h.g(opusFile, "opusFile");
        h.g(pcmFile, "pcmFile");
        OpusOperate opusOperate = OpusOperate.INSTANCE;
        StringBuilder sbO = d.o("Decoding started: ", opusFile, " -> ", pcmFile, " sampleRate: ");
        sbO.append(sampleRate);
        sbO.append(" channels: ");
        sbO.append(channels);
        sbO.append(" frameSize: ");
        sbO.append(frameSize);
        sbO.append(" packetSize: ");
        sbO.append(packetSize);
        opusOperate.showLog(sbO.toString());
        try {
            OpusManager opusManager = this.opusManager;
            String strNativeDecodeOpusFile = opusManager != null ? opusManager.nativeDecodeOpusFile(opusFile, pcmFile, channels, (int) sampleRate, packetSize, frameSize) : null;
            if (strNativeDecodeOpusFile == null || strNativeDecodeOpusFile.length() == 0) {
                opusOperate.showLog("Decoding failed: " + strNativeDecodeOpusFile);
            } else {
                opusOperate.showLog("Decoding completed: " + strNativeDecodeOpusFile);
            }
            return strNativeDecodeOpusFile != null && strNativeDecodeOpusFile.length() > 0;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "未知错误";
            }
            OpusOperate.INSTANCE.showLog("decodeOpusFileToPcmFile failed: ".concat(message));
            return false;
        }
    }

    public final void encodePcmDataToOpusData(byte[] pcmData, long sampleRate, int channels, int frameSize, int packetSize, OpusDataCallback opusDataCallback) {
        int iEncodeData;
        byte[] pcmData2 = pcmData;
        int i3 = channels;
        h.g(pcmData2, "pcmData");
        h.g(opusDataCallback, "opusDataCallback");
        try {
            try {
                initEncodeOpus((int) sampleRate, i3);
                this.encodePcm = new short[frameSize * i3];
                this.encodeOpus = new byte[packetSize];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int i10 = i3 * 640;
                int i11 = 0;
                while (i11 < pcmData2.length) {
                    int iMin = Math.min(i10, pcmData2.length - i11) + i11;
                    byte[] bArrM0 = p.m0(i11, iMin, pcmData2);
                    int length = bArrM0.length / 2;
                    int i12 = 0;
                    while (i12 < length) {
                        int iMin2 = Math.min(length - i12, frameSize);
                        int i13 = iMin2 * i3;
                        short[] sArr = new short[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int i15 = (i14 * 2) + (i12 * 2 * i3);
                            int i16 = i15 + 1;
                            if (i16 >= bArrM0.length) {
                                break;
                            }
                            sArr[i14] = (short) (((bArrM0[i16] & 255) << 8) | (bArrM0[i15] & 255));
                            i14++;
                            i3 = channels;
                        }
                        if (iMin2 < frameSize) {
                            int i17 = (frameSize - iMin2) * channels;
                            short[] sArrCopyOf = Arrays.copyOf(sArr, i13 + i17);
                            System.arraycopy(new short[i17], 0, sArrCopyOf, i13, i17);
                            h.d(sArrCopyOf);
                            this.encodePcm = sArrCopyOf;
                        } else {
                            this.encodePcm = sArr;
                        }
                        OpusManager opusManager = this.opusManager;
                        if (opusManager != null) {
                            short[] sArr2 = this.encodePcm;
                            h.d(sArr2);
                            byte[] bArr = this.encodeOpus;
                            h.d(bArr);
                            iEncodeData = opusManager.encodeData(sArr2, bArr, frameSize, packetSize);
                        } else {
                            iEncodeData = 0;
                        }
                        if (iEncodeData <= 0) {
                            opusDataCallback.onFailed(5, "Encode error: " + iEncodeData);
                            releaseEncoderResources();
                            return;
                        }
                        byte[] bArr2 = new byte[packetSize];
                        byte[] bArr3 = this.encodeOpus;
                        h.d(bArr3);
                        System.arraycopy(bArr3, 0, bArr2, 0, iEncodeData);
                        byteArrayOutputStream.write(bArr2);
                        i12 += iMin2;
                        i3 = channels;
                    }
                    pcmData2 = pcmData;
                    i3 = channels;
                    i11 = iMin;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                h.f(byteArray, "toByteArray(...)");
                opusDataCallback.onSuccess(byteArray);
                releaseEncoderResources();
            } catch (Exception e10) {
                opusDataCallback.onFailed(-1, "encodePcmDataToOpusData error: " + e10.getMessage());
                releaseEncoderResources();
            }
        } catch (Throwable th) {
            releaseEncoderResources();
            throw th;
        }
    }

    public final boolean encodePcmFileToOpusFile(String pcmFile, String opusFile, long sampleRate, int channels, int frameSize, int packetSize) {
        h.g(pcmFile, "pcmFile");
        h.g(opusFile, "opusFile");
        OpusOperate opusOperate = OpusOperate.INSTANCE;
        StringBuilder sbO = d.o("Encoding started: ", pcmFile, " -> ", opusFile, " sampleRate: ");
        sbO.append(sampleRate);
        sbO.append(" channels: ");
        sbO.append(channels);
        sbO.append(" frameSize: ");
        sbO.append(frameSize);
        sbO.append(" packetSize: ");
        sbO.append(packetSize);
        opusOperate.showLog(sbO.toString());
        try {
            OpusManager opusManager = this.opusManager;
            String strNativeEncodePcmFile = opusManager != null ? opusManager.nativeEncodePcmFile(pcmFile, opusFile, channels, (int) sampleRate, packetSize, frameSize) : null;
            return strNativeEncodePcmFile != null && strNativeEncodePcmFile.length() > 0;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "未知错误";
            }
            OpusOperate.INSTANCE.showLog("encodePcmFileToOpusFile failed: ".concat(message));
            return false;
        }
    }

    public final void initDecodeOpus(int sampleRate, int channels) {
        OpusManager opusManager = this.opusManager;
        if (opusManager != null) {
            opusManager.initializeDecoder(sampleRate, channels);
        }
        OpusOperate.INSTANCE.showLog("Decoder initialized sampleRate: " + sampleRate + " channels: " + channels);
    }

    public final void initEncodeOpus(int sampleRate, int channels) {
        OpusManager opusManager = this.opusManager;
        if (opusManager != null) {
            opusManager.initializeEncoder(sampleRate, channels);
        }
        OpusOperate.INSTANCE.showLog("Encoder initialized sampleRate: " + sampleRate + " channels: " + channels);
    }

    public final void release() {
        OpusManager opusManager = this.opusManager;
        if (opusManager != null) {
            opusManager.release();
        }
        this.opusManager = null;
        this.bufferPool.clear();
        OpusOperate.INSTANCE.showLog("Encoder and decoder resources released");
    }

    public static /* synthetic */ void decodeOpusFileToPcmFile$default(OpusImpl opusImpl, String str, String str2, long j, int i3, int i10, int i11, OpusFileOperateCallback opusFileOperateCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusImpl.decodeOpusFileToPcmFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 960 : i10, (i12 & 32) != 0 ? 40 : i11, opusFileOperateCallback);
    }

    public static /* synthetic */ void encodePcmFileToOpusFile$default(OpusImpl opusImpl, String str, String str2, long j, int i3, int i10, int i11, OpusFileOperateCallback opusFileOperateCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusImpl.encodePcmFileToOpusFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11, opusFileOperateCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void encodePcmFileToOpusFile(String pcmFile, String opusFile, long sampleRate, int channels, int frameSize, int packetSize, OpusFileOperateCallback opusFileCallback) {
        String str;
        String str2;
        OpusOperate opusOperate;
        OpusOperate opusOperate2;
        int iEncodeData;
        byte b10;
        String pcmFile2 = pcmFile;
        String str3 = "Encoding finished";
        h.g(pcmFile2, "pcmFile");
        h.g(opusFile, "opusFile");
        h.g(opusFileCallback, "opusFileCallback");
        OpusOperate opusOperate3 = OpusOperate.INSTANCE;
        StringBuilder sbO = d.o("Encoding started: ", pcmFile2, " -> ", opusFile, " sampleRate: ");
        sbO.append(sampleRate);
        sbO.append(" channels: ");
        sbO.append(channels);
        sbO.append(" frameSize: ");
        sbO.append(frameSize);
        sbO.append(" packetSize: ");
        sbO.append(packetSize);
        opusOperate3.showLog(sbO.toString());
        try {
            try {
                try {
                    float length = new File(pcmFile2).length();
                    initEncodeOpus((int) sampleRate, channels);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(pcmFile2));
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(opusFile));
                    int i3 = channels * frameSize;
                    this.encodePcm = new short[i3];
                    this.encodeOpus = new byte[packetSize];
                    int i10 = i3 * 2;
                    byte[] bArr = new byte[i10];
                    opusFileCallback.onProgress(CropImageView.DEFAULT_ASPECT_RATIO);
                    long j = 0;
                    float f10 = -1.0f;
                    short s10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        int i13 = bufferedInputStream.read(bArr);
                        bufferedInputStream = bufferedInputStream;
                        float f11 = length;
                        if (i13 != -1) {
                            int i14 = i10;
                            long j2 = j + ((long) i13);
                            try {
                                try {
                                    int i15 = i13 / 2;
                                    if (i15 > 0) {
                                        short[] sArr = this.encodePcm;
                                        bArr = bArr;
                                        if (sArr == null) {
                                            OpusOperate.INSTANCE.showLog("encodePcm buffer is null, cannot process PCM data");
                                            opusFileCallback.onFailed(5, "编码缓冲区未初始化");
                                        } else {
                                            h.d(sArr);
                                            if (sArr.length < i3) {
                                                OpusOperate opusOperate4 = OpusOperate.INSTANCE;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append("encodePcm buffer size (");
                                                short[] sArr2 = this.encodePcm;
                                                h.d(sArr2);
                                                sb2.append(sArr2.length);
                                                sb2.append(") is smaller than required (");
                                                sb2.append(i3);
                                                sb2.append(')');
                                                opusOperate4.showLog(sb2.toString());
                                                this.encodePcm = new short[i3];
                                            }
                                            int iMin = Math.min(i15, i3);
                                            if (iMin <= 0) {
                                                OpusOperate.INSTANCE.showLog("No valid PCM samples to process");
                                            } else {
                                                int i16 = s10;
                                                while (i16 < iMin) {
                                                    int i17 = i16 * 2;
                                                    int i18 = i17 + 1;
                                                    i14 = i14;
                                                    if (i18 >= i14) {
                                                        try {
                                                            OpusOperate opusOperate5 = OpusOperate.INSTANCE;
                                                            StringBuilder sb3 = new StringBuilder();
                                                            str3 = str3;
                                                            try {
                                                                try {
                                                                    sb3.append("Insufficient bytes in pcmBuffer at index ");
                                                                    sb3.append(i16);
                                                                    sb3.append(", filling with 0");
                                                                    opusOperate5.showLog(sb3.toString());
                                                                    short[] sArr3 = this.encodePcm;
                                                                    h.d(sArr3);
                                                                    sArr3[i16] = s10;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    pcmFile2 = str3;
                                                                    releaseEncoderResources();
                                                                    OpusOperate.INSTANCE.showLog(pcmFile2);
                                                                    throw th;
                                                                }
                                                            } catch (IndexOutOfBoundsException e10) {
                                                                e = e10;
                                                                OpusOperate.INSTANCE.showLog("Index out of bounds while processing PCM data: " + e.getMessage());
                                                                opusFileCallback.onFailed(5, "数据处理越界错误");
                                                                bufferedOutputStream.flush();
                                                                bufferedInputStream.close();
                                                                bufferedOutputStream.close();
                                                                opusFileCallback.onProgress(100.0f);
                                                                opusFileCallback.onSuccess(opusFile);
                                                                opusOperate2 = OpusOperate.INSTANCE;
                                                                opusOperate2.showLog("Encoding completed: Total frames " + i11 + ", Total bytes " + i12);
                                                                releaseEncoderResources();
                                                                str2 = str3;
                                                                opusOperate2.showLog(str2);
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                OpusOperate.INSTANCE.showLog("Error processing PCM data: " + e.getMessage());
                                                                opusFileCallback.onFailed(5, "数据转换失败");
                                                                bufferedOutputStream.flush();
                                                                bufferedInputStream.close();
                                                                bufferedOutputStream.close();
                                                                opusFileCallback.onProgress(100.0f);
                                                                opusFileCallback.onSuccess(opusFile);
                                                                opusOperate2 = OpusOperate.INSTANCE;
                                                                opusOperate2.showLog("Encoding completed: Total frames " + i11 + ", Total bytes " + i12);
                                                                releaseEncoderResources();
                                                                str2 = str3;
                                                                opusOperate2.showLog(str2);
                                                            }
                                                        } catch (IndexOutOfBoundsException e12) {
                                                            e = e12;
                                                            str3 = str3;
                                                        } catch (Exception e13) {
                                                            e = e13;
                                                            str3 = str3;
                                                        }
                                                    } else {
                                                        str3 = str3;
                                                        int i19 = bArr[i17] & 255;
                                                        int i20 = bArr[i18] & 255;
                                                        short[] sArr4 = this.encodePcm;
                                                        h.d(sArr4);
                                                        sArr4[i16] = (short) (i19 | (i20 << 8));
                                                    }
                                                    i16++;
                                                    str3 = str3;
                                                }
                                                str3 = str3;
                                                if (iMin < i3) {
                                                    while (iMin < i3) {
                                                        try {
                                                            short[] sArr5 = this.encodePcm;
                                                            h.d(sArr5);
                                                            sArr5[iMin] = s10;
                                                            iMin++;
                                                        } catch (FileNotFoundException unused) {
                                                            str2 = str3;
                                                            opusFileCallback.onFailed(4, "文件未找到");
                                                            opusOperate2 = OpusOperate.INSTANCE;
                                                            opusOperate2.showLog("encodePcmFileToOpusFile failed: File not found " + pcmFile);
                                                            releaseEncoderResources();
                                                            opusOperate2.showLog(str2);
                                                        } catch (IOException e14) {
                                                            e = e14;
                                                            str = str3;
                                                            opusFileCallback.onFailed(4, "I/O 错误");
                                                            opusOperate = OpusOperate.INSTANCE;
                                                            opusOperate.showLog("encodePcmFileToOpusFile failed: I/O error " + e.getMessage());
                                                            releaseEncoderResources();
                                                            opusOperate.showLog(str);
                                                            return;
                                                        } catch (Exception e15) {
                                                            e = e15;
                                                            str = str3;
                                                            opusFileCallback.onFailed(4, "编码失败");
                                                            opusOperate = OpusOperate.INSTANCE;
                                                            opusOperate.showLog("encodePcmFileToOpusFile failed: " + e.getMessage());
                                                            releaseEncoderResources();
                                                            opusOperate.showLog(str);
                                                            return;
                                                        }
                                                    }
                                                }
                                                OpusManager opusManager = this.opusManager;
                                                if (opusManager != null) {
                                                    short[] sArr6 = this.encodePcm;
                                                    h.d(sArr6);
                                                    byte[] bArr2 = this.encodeOpus;
                                                    h.d(bArr2);
                                                    iEncodeData = opusManager.encodeData(sArr6, bArr2, frameSize, packetSize);
                                                } else {
                                                    iEncodeData = s10;
                                                }
                                                if (iEncodeData > 0) {
                                                    byte[] bArr3 = new byte[packetSize];
                                                    if (iEncodeData < packetSize) {
                                                        byte[] bArr4 = this.encodeOpus;
                                                        h.d(bArr4);
                                                        int i21 = s10;
                                                        System.arraycopy(bArr4, i21, bArr3, i21, iEncodeData);
                                                        while (iEncodeData < packetSize) {
                                                            b10 = i21;
                                                            bArr3[iEncodeData] = b10;
                                                            iEncodeData++;
                                                            b10 = 0;
                                                        }
                                                        b10 = i21;
                                                    } else {
                                                        byte[] bArr5 = this.encodeOpus;
                                                        h.d(bArr5);
                                                        b10 = 0;
                                                        System.arraycopy(bArr5, 0, bArr3, 0, packetSize);
                                                    }
                                                    bufferedOutputStream.write(bArr3);
                                                    i12 += packetSize;
                                                    i11++;
                                                    float fO = p000a.a.o((j2 * 100.0f) / f11, CropImageView.DEFAULT_ASPECT_RATIO, 100.0f);
                                                    if (fO - f10 >= this.progressSpace) {
                                                        opusFileCallback.onProgress(fO);
                                                        f10 = fO;
                                                    }
                                                    j = j2;
                                                    length = f11;
                                                    i10 = i14;
                                                    s10 = b10;
                                                } else {
                                                    String str4 = "Encode error: " + iEncodeData;
                                                    OpusOperate.INSTANCE.showLog(str4);
                                                    opusFileCallback.onFailed(5, str4);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str3 = str3;
                                    pcmFile2 = str3;
                                    releaseEncoderResources();
                                    OpusOperate.INSTANCE.showLog(pcmFile2);
                                    throw th;
                                }
                            } catch (IOException e16) {
                                e = e16;
                                str3 = str3;
                                str = str3;
                                opusFileCallback.onFailed(4, "I/O 错误");
                                opusOperate = OpusOperate.INSTANCE;
                                opusOperate.showLog("encodePcmFileToOpusFile failed: I/O error " + e.getMessage());
                                releaseEncoderResources();
                                opusOperate.showLog(str);
                                return;
                            } catch (Exception e17) {
                                e = e17;
                                str3 = str3;
                                str = str3;
                                opusFileCallback.onFailed(4, "编码失败");
                                opusOperate = OpusOperate.INSTANCE;
                                opusOperate.showLog("encodePcmFileToOpusFile failed: " + e.getMessage());
                                releaseEncoderResources();
                                opusOperate.showLog(str);
                                return;
                            }
                        }
                        str3 = str3;
                        break;
                    }
                    bufferedOutputStream.flush();
                    bufferedInputStream.close();
                    bufferedOutputStream.close();
                    opusFileCallback.onProgress(100.0f);
                    opusFileCallback.onSuccess(opusFile);
                    opusOperate2 = OpusOperate.INSTANCE;
                    opusOperate2.showLog("Encoding completed: Total frames " + i11 + ", Total bytes " + i12);
                    releaseEncoderResources();
                    str2 = str3;
                } catch (FileNotFoundException unused2) {
                    str2 = "Encoding finished";
                }
                opusOperate2.showLog(str2);
            } catch (IOException e18) {
                e = e18;
                str = "Encoding finished";
            } catch (Exception e19) {
                e = e19;
                str = "Encoding finished";
            } catch (Throwable th3) {
                th = th3;
                pcmFile2 = "Encoding finished";
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void decodeOpusFileToPcmFile(String opusFile, String pcmFile, long sampleRate, int channels, int frameSize, int packetSize, OpusFileOperateCallback opusFileCallback) {
        int i3;
        OpusOperate opusOperate;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        int i10;
        int iDecodeData;
        h.g(opusFile, "opusFile");
        h.g(pcmFile, "pcmFile");
        h.g(opusFileCallback, "opusFileCallback");
        OpusOperate opusOperate2 = OpusOperate.INSTANCE;
        StringBuilder sbO = d.o("Decoding started: ", opusFile, " -> ", pcmFile, " sampleRate: ");
        sbO.append(sampleRate);
        sbO.append(" channels: ");
        sbO.append(channels);
        sbO.append(" frameSize: ");
        sbO.append(frameSize);
        sbO.append(" packetSize: ");
        sbO.append(packetSize);
        opusOperate2.showLog(sbO.toString());
        try {
            try {
                try {
                    try {
                        try {
                            float length = new File(opusFile).length();
                            initDecodeOpus((int) sampleRate, channels);
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(opusFile));
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(pcmFile));
                            this.decodeOpus = new byte[packetSize];
                            this.decodePcm = new short[channels * 5760];
                            opusFileCallback.onProgress(CropImageView.DEFAULT_ASPECT_RATIO);
                            long j = 0;
                            float f10 = -1.0f;
                            int i11 = 0;
                            int i12 = 0;
                            i3 = 1;
                            while (true) {
                                try {
                                    byte[] bArr = this.decodeOpus;
                                    h.d(bArr);
                                    int i13 = bufferedInputStream2.read(bArr);
                                    bufferedInputStream = bufferedInputStream2;
                                    if (i13 == -1 || i13 == 0) {
                                        bufferedOutputStream = bufferedOutputStream2;
                                        break;
                                    }
                                    bufferedOutputStream = bufferedOutputStream2;
                                    j += (long) i13;
                                    int i14 = i12 + 1;
                                    OpusManager opusManager = this.opusManager;
                                    if (opusManager != null) {
                                        byte[] bArr2 = this.decodeOpus;
                                        h.d(bArr2);
                                        byte[] bArrCopyOf = Arrays.copyOf(bArr2, i13);
                                        h.f(bArrCopyOf, "copyOf(this, newSize)");
                                        short[] sArr = this.decodePcm;
                                        h.d(sArr);
                                        i10 = 0;
                                        iDecodeData = opusManager.decodeData(bArrCopyOf, sArr, frameSize, 0);
                                    } else {
                                        i10 = 0;
                                        iDecodeData = 0;
                                    }
                                    if (iDecodeData < 0) {
                                        String str = "Decode error in packet " + i14 + ": " + iDecodeData + '}';
                                        OpusOperate.INSTANCE.showLog(str);
                                        opusFileCallback.onFailed(5, str);
                                        break;
                                    }
                                    byte[] bArr3 = new byte[iDecodeData * 2 * channels];
                                    int i15 = iDecodeData * channels;
                                    while (i10 < i15) {
                                        int i16 = i10 * 2;
                                        int i17 = i14;
                                        short[] sArr2 = this.decodePcm;
                                        h.d(sArr2);
                                        bArr3[i16] = (byte) sArr2[i10];
                                        short[] sArr3 = this.decodePcm;
                                        h.d(sArr3);
                                        bArr3[i16 + 1] = (byte) ((sArr3[i10] >> 8) & 255);
                                        i10++;
                                        i14 = i17;
                                    }
                                    int i18 = i14;
                                    bufferedOutputStream.write(bArr3);
                                    i11 += iDecodeData;
                                    float fO = p000a.a.o((j * 100.0f) / length, CropImageView.DEFAULT_ASPECT_RATIO, 100.0f);
                                    if (fO - f10 >= this.progressSpace) {
                                        opusFileCallback.onProgress(fO);
                                        f10 = fO;
                                    }
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    length = length;
                                    bufferedInputStream2 = bufferedInputStream;
                                    i12 = i18;
                                } catch (Exception e10) {
                                    e = e10;
                                    opusFileCallback.onFailed(i3, "解码失败");
                                    opusOperate = OpusOperate.INSTANCE;
                                    opusOperate.showLog("decodeOpusFileToPcmFile failed: " + e.getMessage());
                                    releaseDecoderResources();
                                    opusOperate.showLog("Decoding finished");
                                }
                            }
                            bufferedOutputStream.flush();
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                            opusFileCallback.onProgress(100.0f);
                            opusFileCallback.onSuccess(pcmFile);
                            OpusOperate opusOperate3 = OpusOperate.INSTANCE;
                            opusOperate3.showLog("Decoding completed: Total samples " + i11);
                            releaseDecoderResources();
                            opusOperate3.showLog("Decoding finished");
                        } catch (IOException e11) {
                            e = e11;
                            opusFileCallback.onFailed(1, "I/O 错误");
                            opusOperate = OpusOperate.INSTANCE;
                            opusOperate.showLog("decodeOpusFileToPcmFile failed: I/O error " + e.getMessage());
                            releaseDecoderResources();
                            opusOperate.showLog("Decoding finished");
                        }
                    } catch (FileNotFoundException unused) {
                        opusFileCallback.onFailed(1, "文件未找到");
                        opusOperate = OpusOperate.INSTANCE;
                        opusOperate.showLog("decodeOpusFileToPcmFile failed: File not found " + opusFile);
                        releaseDecoderResources();
                        opusOperate.showLog("Decoding finished");
                    }
                } catch (Exception e12) {
                    e = e12;
                    i3 = 1;
                }
            } catch (IOException e13) {
                e = e13;
            }
        } catch (Throwable th) {
            releaseDecoderResources();
            OpusOperate.INSTANCE.showLog("Decoding finished");
            throw th;
        }
    }
}
