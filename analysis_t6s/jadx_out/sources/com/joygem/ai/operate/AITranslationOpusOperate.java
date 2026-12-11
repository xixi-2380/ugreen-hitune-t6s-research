package com.joygem.ai.operate;

import com.joygem.ai.JoyGemOperate;
import com.joygem.ai.cmd.JoyGemDeviceControlOperate;
import com.joygem.opus.OpusOperate;
import com.joygem.opus.manager.OpusEncodeStreamCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/joygem/ai/operate/AITranslationOpusOperate;", "", "<init>", "()V", "", "data", "Lkotlin/m;", "sendAITranslationOpusData", "([B)V", "startTask", "", "clearPending", "stopTask", "(Z)V", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "opusSendQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/joygem/ai/operate/AITranslationOpusOperate$SendThread;", "sendThread", "Lcom/joygem/ai/operate/AITranslationOpusOperate$SendThread;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "threadStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "SendThread", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AITranslationOpusOperate {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int FRAME_SIZE = 200;
    private SendThread sendThread;
    private final ConcurrentLinkedQueue<byte[]> opusSendQueue = new ConcurrentLinkedQueue<>();
    private final AtomicBoolean threadStarted = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/joygem/ai/operate/AITranslationOpusOperate$Companion;", "", "()V", "FRAME_SIZE", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0005\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/joygem/ai/operate/AITranslationOpusOperate$SendThread;", "Ljava/lang/Thread;", "<init>", "(Lcom/joygem/ai/operate/AITranslationOpusOperate;)V", "Lkotlin/m;", "run", "()V", "", "", "tempBuffer", "Ljava/util/List;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class SendThread extends Thread {
        private final List<Byte> tempBuffer;

        public SendThread() {
            super("OpusSendThread");
            this.tempBuffer = new ArrayList();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!isInterrupted()) {
                try {
                    try {
                        byte[] bArr = (byte[]) AITranslationOpusOperate.this.opusSendQueue.poll();
                        if (bArr != null) {
                            List<Byte> list = this.tempBuffer;
                            Byte[] bArr2 = new Byte[bArr.length];
                            int length = bArr.length;
                            for (int i3 = 0; i3 < length; i3++) {
                                bArr2[i3] = Byte.valueOf(bArr[i3]);
                            }
                            y.m0(list, bArr2);
                            while (this.tempBuffer.size() >= 200) {
                                JoyGemDeviceControlOperate.INSTANCE.sendAITranslationOpusData(s.a1(s.Z0(this.tempBuffer, 200)));
                                for (int i10 = 0; i10 < 200; i10++) {
                                    this.tempBuffer.remove(0);
                                }
                                Thread.sleep(60L);
                            }
                        } else if (this.tempBuffer.isEmpty()) {
                            Thread.sleep(20L);
                        } else {
                            Thread.sleep(10L);
                        }
                    } catch (InterruptedException unused) {
                        JoyGemOperate.INSTANCE.showLog("SendThread interrupted, exiting safely.");
                    }
                } catch (Throwable th) {
                    this.tempBuffer.clear();
                    throw th;
                }
            }
            this.tempBuffer.clear();
        }
    }

    public static /* synthetic */ void stopTask$default(AITranslationOpusOperate aITranslationOpusOperate, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = true;
        }
        aITranslationOpusOperate.stopTask(z10);
    }

    public final void sendAITranslationOpusData(byte[] data) {
        h.g(data, "data");
        JoyGemOperate.INSTANCE.showLog("AITranslationOpusOperate putPcmDataToEncodeTask: " + data.length);
        OpusOperate.INSTANCE.putPcmDataToEncodeTask(data);
    }

    public final void startTask() {
        JoyGemOperate.INSTANCE.showLog("AITranslationOpusOperate startTask");
        if (this.threadStarted.compareAndSet(false, true)) {
            OpusOperate.startEncodePcmToOpusDataTask$default(OpusOperate.INSTANCE, 0L, 1, 0, 40, new OpusEncodeStreamCallback() { // from class: com.joygem.ai.operate.AITranslationOpusOperate.startTask.1
                private final List<Byte> localBuffer = new ArrayList();

                public final List<Byte> getLocalBuffer() {
                    return this.localBuffer;
                }

                @Override // com.joygem.opus.manager.OpusEncodeStreamCallback
                public void onEncodedData(byte[] opusData) {
                    h.g(opusData, "opusData");
                    JoyGemOperate.INSTANCE.showLog("AITranslationOpusOperate onEncodedData: " + opusData.length);
                    if (opusData.length == 0) {
                        return;
                    }
                    this.localBuffer.addAll(p.R0(opusData));
                    while (this.localBuffer.size() >= 200) {
                        AITranslationOpusOperate.this.opusSendQueue.add(s.a1(s.Z0(this.localBuffer, 200)));
                        for (int i3 = 0; i3 < 200; i3++) {
                            this.localBuffer.remove(0);
                        }
                    }
                }

                @Override // com.joygem.opus.manager.OpusEncodeStreamCallback
                public void onError(int code, String message) {
                    h.g(message, "message");
                    JoyGemOperate.INSTANCE.showLog("pcmToOpusData Error: " + code + ' ' + message);
                }
            }, 5, null);
            SendThread sendThread = new SendThread();
            this.sendThread = sendThread;
            sendThread.start();
        }
    }

    public final void stopTask(boolean clearPending) {
        JoyGemOperate.INSTANCE.showLog("AITranslationOpusOperate stopTask");
        if (clearPending) {
            this.opusSendQueue.clear();
        }
        SendThread sendThread = this.sendThread;
        if (sendThread != null) {
            sendThread.interrupt();
        }
        this.sendThread = null;
        this.threadStarted.set(false);
        OpusOperate.INSTANCE.stopEncodePcmToOpusDataTask();
    }
}
