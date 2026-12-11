package com.joygem.opus.manager;

import com.joygem.opus.OpusOperate;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0003JM\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 JM\u0010!\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 JM\u0010\"\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010 JM\u0010#\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b#\u0010 J\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u0003R\u001c\u0010'\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00130,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101¨\u00064"}, d2 = {"Lcom/joygem/opus/manager/OpusController;", "", "<init>", "()V", "", "sampleRate", "", "channels", "frameSize", "packetSize", "Lcom/joygem/opus/manager/OpusEncodeStreamCallback;", "opusEncodeStreamCallback", "Lkotlin/m;", "startEncodePcmToOpusDataTask", "(JIIILcom/joygem/opus/manager/OpusEncodeStreamCallback;)V", "Lcom/joygem/opus/manager/OpusDecodeStreamCallback;", "opusDecodeStreamCallback", "startDecodeOpusToPcmDataTask", "(JIILcom/joygem/opus/manager/OpusDecodeStreamCallback;)V", "", "data", "putPcmDataStream", "([B)V", "putOpusDataStream", "stopDecodeOpusToPcmDataTask", "stopEncodePcmToOpusDataTask", "", "inputPath", "outputPath", "Lcom/joygem/opus/manager/OpusSwitchFileCallback;", "opusSwitchFileCallback", "nativeEncodePcmFileToOpusFile", "(Ljava/lang/String;Ljava/lang/String;JIIILcom/joygem/opus/manager/OpusSwitchFileCallback;)V", "encodePcmFileToOpusFile", "nativeDecodeOpusFileToPcmFile", "decodeOpusFileToPcmFile", "release", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "executor", "Ljava/util/concurrent/ExecutorService;", "Lcom/joygem/opus/manager/OpusImpl;", "controller", "Lcom/joygem/opus/manager/OpusImpl;", "Ljava/util/concurrent/BlockingQueue;", "encodeStreamQueue", "Ljava/util/concurrent/BlockingQueue;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "encodeRunningFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "decodeStreamQueue", "decodeRunningFlag", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpusController {
    private final ExecutorService executor = Executors.newCachedThreadPool();
    private final OpusImpl controller = new OpusImpl();
    private final BlockingQueue<byte[]> encodeStreamQueue = new LinkedBlockingQueue();
    private final AtomicBoolean encodeRunningFlag = new AtomicBoolean(false);
    private final BlockingQueue<byte[]> decodeStreamQueue = new LinkedBlockingQueue();
    private final AtomicBoolean decodeRunningFlag = new AtomicBoolean(false);

    public static /* synthetic */ void decodeOpusFileToPcmFile$default(OpusController opusController, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusController.decodeOpusFileToPcmFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 960 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void decodeOpusFileToPcmFile$lambda$5(OpusController this$0, String inputPath, String outputPath, long j, int i3, int i10, int i11, final OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(this$0, "this$0");
        h.g(inputPath, "$inputPath");
        h.g(outputPath, "$outputPath");
        h.g(opusSwitchFileCallback, "$opusSwitchFileCallback");
        this$0.controller.decodeOpusFileToPcmFile(inputPath, outputPath, j, i3, i10, i11, new OpusFileOperateCallback() { // from class: com.joygem.opus.manager.OpusController$decodeOpusFileToPcmFile$1$1
            @Override // com.joygem.opus.manager.OpusFileOperateCallback
            public void onFailed(int code, String msg) {
                h.g(msg, "msg");
                opusSwitchFileCallback.onFailed(code, msg);
            }

            @Override // com.joygem.opus.manager.OpusFileOperateCallback
            public void onProgress(float progress) {
                opusSwitchFileCallback.onProgress(progress);
            }

            @Override // com.joygem.opus.manager.OpusFileOperateCallback
            public void onSuccess(String filePath) {
                h.g(filePath, "filePath");
                opusSwitchFileCallback.onSuccess(filePath);
            }
        });
    }

    public static /* synthetic */ void encodePcmFileToOpusFile$default(OpusController opusController, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusController.encodePcmFileToOpusFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void encodePcmFileToOpusFile$lambda$3(OpusController this$0, String inputPath, String outputPath, long j, int i3, int i10, int i11, final OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(this$0, "this$0");
        h.g(inputPath, "$inputPath");
        h.g(outputPath, "$outputPath");
        h.g(opusSwitchFileCallback, "$opusSwitchFileCallback");
        this$0.controller.encodePcmFileToOpusFile(inputPath, outputPath, j, i3, i10, i11, new OpusFileOperateCallback() { // from class: com.joygem.opus.manager.OpusController$encodePcmFileToOpusFile$1$1
            @Override // com.joygem.opus.manager.OpusFileOperateCallback
            public void onFailed(int code, String msg) {
                h.g(msg, "msg");
                opusSwitchFileCallback.onFailed(code, msg);
            }

            @Override // com.joygem.opus.manager.OpusFileOperateCallback
            public void onProgress(float progress) {
                opusSwitchFileCallback.onProgress(progress);
            }

            @Override // com.joygem.opus.manager.OpusFileOperateCallback
            public void onSuccess(String filePath) {
                h.g(filePath, "filePath");
                opusSwitchFileCallback.onSuccess(filePath);
            }
        });
    }

    public static /* synthetic */ void nativeDecodeOpusFileToPcmFile$default(OpusController opusController, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusController.nativeDecodeOpusFileToPcmFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 960 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nativeDecodeOpusFileToPcmFile$lambda$4(OpusController this$0, String inputPath, String outputPath, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(this$0, "this$0");
        h.g(inputPath, "$inputPath");
        h.g(outputPath, "$outputPath");
        h.g(opusSwitchFileCallback, "$opusSwitchFileCallback");
        if (this$0.controller.decodeOpusFileToPcmFile(inputPath, outputPath, j, i3, i10, i11)) {
            opusSwitchFileCallback.onSuccess(outputPath);
        } else {
            opusSwitchFileCallback.onFailed(-1, "decodeOpusFileToPcmFile failed");
        }
    }

    public static /* synthetic */ void nativeEncodePcmFileToOpusFile$default(OpusController opusController, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusController.nativeEncodePcmFileToOpusFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nativeEncodePcmFileToOpusFile$lambda$2(OpusController this$0, String inputPath, String outputPath, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(this$0, "this$0");
        h.g(inputPath, "$inputPath");
        h.g(outputPath, "$outputPath");
        h.g(opusSwitchFileCallback, "$opusSwitchFileCallback");
        if (this$0.controller.encodePcmFileToOpusFile(inputPath, outputPath, j, i3, i10, i11)) {
            opusSwitchFileCallback.onSuccess(outputPath);
        } else {
            opusSwitchFileCallback.onFailed(-1, "encodePcmFileToOpusFile failed");
        }
    }

    public static /* synthetic */ void startDecodeOpusToPcmDataTask$default(OpusController opusController, long j, int i3, int i10, OpusDecodeStreamCallback opusDecodeStreamCallback, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i11 & 2) != 0) {
            i3 = 1;
        }
        int i12 = i3;
        if ((i11 & 4) != 0) {
            i10 = 960;
        }
        opusController.startDecodeOpusToPcmDataTask(j2, i12, i10, opusDecodeStreamCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startDecodeOpusToPcmDataTask$lambda$1(long j, int i3, int i10, final OpusDecodeStreamCallback opusDecodeStreamCallback, OpusController this$0) {
        long j2;
        int i11;
        int i12;
        h.g(opusDecodeStreamCallback, "$opusDecodeStreamCallback");
        h.g(this$0, "this$0");
        OpusOperate.INSTANCE.showLog("Stream decoding started: " + j + ' ' + i3 + ' ' + i10 + ' ' + opusDecodeStreamCallback);
        while (this$0.decodeRunningFlag.get()) {
            try {
                try {
                    byte[] bArrPoll = this$0.decodeStreamQueue.poll(1L, TimeUnit.SECONDS);
                    if (bArrPoll != null) {
                        j2 = j;
                        i11 = i3;
                        i12 = i10;
                        try {
                            this$0.controller.decodeOpusDataToPcmData(bArrPoll, j2, i11, i12, new OpusDataCallback() { // from class: com.joygem.opus.manager.OpusController$startDecodeOpusToPcmDataTask$1$1
                                @Override // com.joygem.opus.manager.OpusDataCallback
                                public void onFailed(int code, String msg) {
                                    h.g(msg, "msg");
                                    opusDecodeStreamCallback.onError(code, msg);
                                }

                                @Override // com.joygem.opus.manager.OpusDataCallback
                                public void onSuccess(byte[] data) {
                                    h.g(data, "data");
                                    opusDecodeStreamCallback.onDecodedData(data);
                                }
                            });
                        } catch (Exception e10) {
                            e = e10;
                            opusDecodeStreamCallback.onError(-1, "Stream decode error: " + e.getMessage());
                        }
                        j = j2;
                        i3 = i11;
                        i10 = i12;
                    }
                } catch (Exception e11) {
                    e = e11;
                    j2 = j;
                    i11 = i3;
                    i12 = i10;
                }
            } catch (InterruptedException unused) {
                OpusOperate.INSTANCE.showLog("Stream decode interrupted:");
            }
        }
        OpusOperate.INSTANCE.showLog("Stream decoding stopped:");
    }

    public static /* synthetic */ void startEncodePcmToOpusDataTask$default(OpusController opusController, long j, int i3, int i10, int i11, OpusEncodeStreamCallback opusEncodeStreamCallback, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i12 & 2) != 0) {
            i3 = 1;
        }
        int i13 = i3;
        if ((i12 & 4) != 0) {
            i10 = 320;
        }
        int i14 = i10;
        if ((i12 & 8) != 0) {
            i11 = 40;
        }
        opusController.startEncodePcmToOpusDataTask(j2, i13, i14, i11, opusEncodeStreamCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startEncodePcmToOpusDataTask$lambda$0(long j, int i3, int i10, int i11, final OpusEncodeStreamCallback opusEncodeStreamCallback, OpusController this$0) {
        long j2;
        int i12;
        int i13;
        int i14;
        h.g(opusEncodeStreamCallback, "$opusEncodeStreamCallback");
        h.g(this$0, "this$0");
        OpusOperate.INSTANCE.showLog("Stream encoding started: " + j + ' ' + i3 + ' ' + i10 + ' ' + i11 + ' ' + opusEncodeStreamCallback);
        while (this$0.encodeRunningFlag.get()) {
            try {
                try {
                    byte[] bArrPoll = this$0.encodeStreamQueue.poll(1L, TimeUnit.SECONDS);
                    if (bArrPoll != null) {
                        j2 = j;
                        i12 = i3;
                        i13 = i10;
                        i14 = i11;
                        try {
                            this$0.controller.encodePcmDataToOpusData(bArrPoll, j2, i12, i13, i14, new OpusDataCallback() { // from class: com.joygem.opus.manager.OpusController$startEncodePcmToOpusDataTask$1$1
                                @Override // com.joygem.opus.manager.OpusDataCallback
                                public void onFailed(int code, String msg) {
                                    h.g(msg, "msg");
                                    opusEncodeStreamCallback.onError(code, msg);
                                }

                                @Override // com.joygem.opus.manager.OpusDataCallback
                                public void onSuccess(byte[] data) {
                                    h.g(data, "data");
                                    opusEncodeStreamCallback.onEncodedData(data);
                                }
                            });
                        } catch (Exception e10) {
                            e = e10;
                            opusEncodeStreamCallback.onError(-1, "Stream encode error: " + e.getMessage());
                        }
                        j = j2;
                        i3 = i12;
                        i10 = i13;
                        i11 = i14;
                    }
                } catch (InterruptedException unused) {
                    OpusOperate.INSTANCE.showLog("Stream encode interrupted");
                }
            } catch (Exception e11) {
                e = e11;
                j2 = j;
                i12 = i3;
                i13 = i10;
                i14 = i11;
            }
        }
        OpusOperate.INSTANCE.showLog("Stream encoding stopped");
    }

    public final void decodeOpusFileToPcmFile(String inputPath, String outputPath, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(inputPath, "inputPath");
        h.g(outputPath, "outputPath");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        OpusOperate.INSTANCE.showLog("decodeOpusFileToPcmFile " + inputPath + ' ' + outputPath + ' ' + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + packetSize + ' ' + opusSwitchFileCallback);
        this.executor.submit(new b(this, inputPath, outputPath, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback, 2));
    }

    public final void encodePcmFileToOpusFile(String inputPath, String outputPath, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(inputPath, "inputPath");
        h.g(outputPath, "outputPath");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        OpusOperate.INSTANCE.showLog("encodePcmFileToOpusFile " + inputPath + ' ' + outputPath + ' ' + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + packetSize + ' ' + opusSwitchFileCallback);
        this.executor.submit(new b(this, inputPath, outputPath, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback, 1));
    }

    public final void nativeDecodeOpusFileToPcmFile(String inputPath, String outputPath, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(inputPath, "inputPath");
        h.g(outputPath, "outputPath");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        OpusOperate.INSTANCE.showLog("nativeDecodeOpusFileToPcmFile " + inputPath + ' ' + outputPath + ' ' + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + packetSize + ' ' + opusSwitchFileCallback);
        this.executor.submit(new b(this, inputPath, outputPath, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback, 3));
    }

    public final void nativeEncodePcmFileToOpusFile(String inputPath, String outputPath, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(inputPath, "inputPath");
        h.g(outputPath, "outputPath");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        OpusOperate.INSTANCE.showLog("nativeEncodePcmFileToOpusFile " + inputPath + ' ' + outputPath + ' ' + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + packetSize + ' ' + opusSwitchFileCallback);
        this.executor.submit(new b(this, inputPath, outputPath, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback, 0));
    }

    public final void putOpusDataStream(byte[] data) throws InterruptedException {
        h.g(data, "data");
        this.decodeStreamQueue.put(data);
    }

    public final void putPcmDataStream(byte[] data) throws InterruptedException {
        h.g(data, "data");
        this.encodeStreamQueue.put(data);
    }

    public final void release() {
        this.executor.shutdownNow();
        this.encodeRunningFlag.set(false);
        this.decodeRunningFlag.set(false);
        this.encodeStreamQueue.clear();
        this.decodeStreamQueue.clear();
        this.controller.release();
        OpusOperate.INSTANCE.showLog("OpusController released");
    }

    public final void startDecodeOpusToPcmDataTask(final long sampleRate, final int channels, final int frameSize, final OpusDecodeStreamCallback opusDecodeStreamCallback) {
        h.g(opusDecodeStreamCallback, "opusDecodeStreamCallback");
        OpusOperate opusOperate = OpusOperate.INSTANCE;
        opusOperate.showLog("startDecodeOpusToPcmDataTask " + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + opusDecodeStreamCallback);
        this.decodeStreamQueue.clear();
        this.decodeRunningFlag.set(true);
        this.controller.initDecodeOpus((int) sampleRate, channels);
        opusOperate.showLog("initDecodeOpus " + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + opusDecodeStreamCallback);
        this.executor.submit(new Runnable() { // from class: com.joygem.opus.manager.a
            @Override // java.lang.Runnable
            public final void run() {
                OpusController.startDecodeOpusToPcmDataTask$lambda$1(sampleRate, channels, frameSize, opusDecodeStreamCallback, this);
            }
        });
    }

    public final void startEncodePcmToOpusDataTask(final long sampleRate, final int channels, final int frameSize, final int packetSize, final OpusEncodeStreamCallback opusEncodeStreamCallback) {
        h.g(opusEncodeStreamCallback, "opusEncodeStreamCallback");
        OpusOperate opusOperate = OpusOperate.INSTANCE;
        opusOperate.showLog("startEncodePcmToOpusDataTask " + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + packetSize + ' ' + opusEncodeStreamCallback);
        this.encodeStreamQueue.clear();
        this.encodeRunningFlag.set(true);
        this.controller.initEncodeOpus((int) sampleRate, channels);
        opusOperate.showLog("initEncodeOpus " + sampleRate + ' ' + channels + ' ' + frameSize + ' ' + opusEncodeStreamCallback);
        this.executor.submit(new Runnable() { // from class: com.joygem.opus.manager.c
            @Override // java.lang.Runnable
            public final void run() {
                OpusController.startEncodePcmToOpusDataTask$lambda$0(sampleRate, channels, frameSize, packetSize, opusEncodeStreamCallback, this);
            }
        });
    }

    public final void stopDecodeOpusToPcmDataTask() {
        OpusOperate.INSTANCE.showLog("stopDecodeOpusToPcmDataTask");
        this.decodeRunningFlag.set(false);
        this.decodeStreamQueue.clear();
    }

    public final void stopEncodePcmToOpusDataTask() {
        OpusOperate.INSTANCE.showLog("stopEncodePcmToOpusDataTask");
        this.encodeRunningFlag.set(false);
        this.encodeStreamQueue.clear();
    }
}
