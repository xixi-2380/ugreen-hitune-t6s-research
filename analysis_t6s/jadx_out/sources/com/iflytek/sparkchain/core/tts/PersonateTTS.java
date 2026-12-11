package com.iflytek.sparkchain.core.tts;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PersonateTTS extends TTS {
    public PersonateTTS(String str) {
        super(str);
    }

    private native int initEngine(int i3);

    private native int personateTTSCreate(String str, int i3);

    private native void setAbilityId(int i3, String str);

    private native void setTTSMaxTokens(int i3, int i10);

    private native void setTTSOralLevel(int i3, String str);

    private native void setTTSSparkAssist(int i3, boolean z10);

    private native void setTTSTopK(int i3, int i10);

    private native void setUrl(int i3, String str);

    public void abilityId(String str) {
        setAbilityId(this.sid, str);
    }

    @Override // com.iflytek.sparkchain.core.tts.TTS
    public int create(String str) {
        return create(str, TTS.RequestType.Online.getValue());
    }

    public int init() {
        return initEngine(this.sid);
    }

    public void maxTokens(int i3) {
        setTTSMaxTokens(this.sid, i3);
    }

    public void oralLevel(String str) {
        setTTSOralLevel(this.sid, str);
    }

    public void sparkAssist(boolean z10) {
        setTTSSparkAssist(this.sid, z10);
    }

    public void topK(int i3) {
        setTTSTopK(this.sid, i3);
    }

    public void url(String str) {
        setUrl(this.sid, str);
    }

    public PersonateTTS(String str, TTS.RequestType requestType) {
        super(str, requestType.getValue());
    }

    @Override // com.iflytek.sparkchain.core.tts.TTS
    public int create(String str, int i3) {
        return personateTTSCreate(str, i3);
    }

    public PersonateTTS(String str, String str2, TTS.RequestType requestType) {
        super(str, str2, requestType.getValue());
    }
}
