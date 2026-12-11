package com.iflytek.sparkchain.core.tts;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class OnlineTTS extends TTS {
    public OnlineTTS(String str) {
        super(str);
    }

    private native int onlineTTSCreate(String str);

    private native int setAue(int i3, String str);

    private native int setAuf(int i3, String str);

    private native int setSfl(int i3, int i10);

    private native int setTte(int i3, String str);

    public void aue(String str) {
        setAue(this.sid, str);
    }

    public void auf(String str) {
        setAuf(this.sid, str);
    }

    @Override // com.iflytek.sparkchain.core.tts.TTS
    public int create(String str) {
        return onlineTTSCreate(str);
    }

    public void sfl(int i3) {
        setSfl(this.sid, i3);
    }

    public void tte(String str) {
        setTte(this.sid, str);
    }
}
