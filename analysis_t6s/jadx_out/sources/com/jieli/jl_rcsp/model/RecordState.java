package com.jieli.jl_rcsp.model;

import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RecordState {
    public static final int REASON_NORMAL = 0;
    public static final int REASON_STOP = 1;
    public static final int RECORD_STATE_IDLE = 0;
    public static final int RECORD_STATE_START = 1;
    public static final int RECORD_STATE_WORKING = 2;
    private String message;
    private RecordParam recordParam;
    private byte[] voiceData;
    private byte[] voiceDataBlock;
    private int state = 0;
    private int reason = 0;
    private boolean isSyncIatText = false;
    private boolean isSyncNlpText = false;
    private boolean isPlayTTS = false;

    public String getMessage() {
        return this.message;
    }

    public int getReason() {
        return this.reason;
    }

    public RecordParam getRecordParam() {
        return this.recordParam;
    }

    public int getState() {
        return this.state;
    }

    public byte[] getVoiceData() {
        return this.voiceData;
    }

    public byte[] getVoiceDataBlock() {
        return this.voiceDataBlock;
    }

    public boolean isPlayTTS() {
        return this.isPlayTTS;
    }

    public boolean isSyncIatText() {
        return this.isSyncIatText;
    }

    public boolean isSyncNlpText() {
        return this.isSyncNlpText;
    }

    public RecordState setMessage(String str) {
        this.message = str;
        return this;
    }

    public RecordState setPlayTTS(boolean z10) {
        this.isPlayTTS = z10;
        return this;
    }

    public RecordState setReason(int i3) {
        this.reason = i3;
        return this;
    }

    public RecordState setRecordParam(RecordParam recordParam) {
        this.recordParam = recordParam;
        return this;
    }

    public RecordState setState(int i3) {
        this.state = i3;
        return this;
    }

    public RecordState setSyncIatText(boolean z10) {
        this.isSyncIatText = z10;
        return this;
    }

    public RecordState setSyncNlpText(boolean z10) {
        this.isSyncNlpText = z10;
        return this;
    }

    public RecordState setVoiceData(byte[] bArr) {
        this.voiceData = bArr;
        return this;
    }

    public RecordState setVoiceDataBlock(byte[] bArr) {
        this.voiceDataBlock = bArr;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RecordState{state=");
        sb2.append(this.state);
        sb2.append(", recordParam=");
        sb2.append(this.recordParam);
        sb2.append(", voiceDataBlock=");
        sb2.append(CHexConver.byte2HexStr(this.voiceDataBlock));
        sb2.append(", reason=");
        sb2.append(this.reason);
        sb2.append(", voiceData=");
        sb2.append(CHexConver.byte2HexStr(this.voiceData));
        sb2.append(", message='");
        return d1.p(this.message, "'}", sb2);
    }
}
