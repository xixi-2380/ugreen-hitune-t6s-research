package com.joygem.ai;

import com.google.gson.Gson;
import com.jieli.jl_rcsp.tool.callback.b;
import com.joygem.ai.callback.VoiceChatCallback;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.ISpeekerListCallback;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.core.model.VoiceChatIntent;
import com.startburst.sdk.req.VcSpeeker;
import com.startburst.sdk.req.WsAsrReq;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0016¨\u0006'"}, d2 = {"Lcom/joygem/ai/JoyGemChatOperate;", "", "<init>", "()V", "Lcom/startburst/sdk/api/ISpeekerListCallback;", "iSpeakerListCallback", "Lkotlin/m;", "getSpeakerList", "(Lcom/startburst/sdk/api/ISpeekerListCallback;)V", "", "needFilter", "(Lcom/startburst/sdk/api/ISpeekerListCallback;Z)V", "Lcom/startburst/sdk/req/VcSpeeker;", "vcSpeaker", "setSpeaker", "(Lcom/startburst/sdk/req/VcSpeeker;)V", "startPlayTtsAudio", "stopPlayTtsAudio", "stopVoiceChat", "Lcom/joygem/ai/callback/VoiceChatCallback;", "voiceChatCallback", "setupVoiceChatCallback", "(Lcom/joygem/ai/callback/VoiceChatCallback;)V", "", "currentDialogId", "I", "getCurrentDialogId", "()I", "setCurrentDialogId", "(I)V", "isVoiceChatStart", "Z", "()Z", "setVoiceChatStart", "(Z)V", "Lcom/joygem/ai/callback/VoiceChatCallback;", "getVoiceChatCallback", "()Lcom/joygem/ai/callback/VoiceChatCallback;", "setVoiceChatCallback", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemChatOperate {
    public static final JoyGemChatOperate INSTANCE = new JoyGemChatOperate();
    private static volatile int currentDialogId;
    private static volatile boolean isVoiceChatStart;
    private static volatile VoiceChatCallback voiceChatCallback;

    private JoyGemChatOperate() {
    }

    public static /* synthetic */ void getSpeakerList$default(JoyGemChatOperate joyGemChatOperate, ISpeekerListCallback iSpeekerListCallback, boolean z10, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z10 = false;
        }
        joyGemChatOperate.getSpeakerList(iSpeekerListCallback, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSpeakerList$lambda$0(ISpeekerListCallback iSpeekerListCallback, List list) {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate getSpeakerList(): " + new Gson().toJson(list));
        if (iSpeekerListCallback != null) {
            iSpeekerListCallback.onResult(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSpeakerList$lambda$2(boolean z10, ISpeekerListCallback iSpeekerListCallback, List list) {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate getSpeakerList(): " + new Gson().toJson(list));
        if (z10) {
            h.d(list);
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    VcSpeeker vcSpeeker = (VcSpeeker) obj;
                    String role = vcSpeeker.getRole();
                    h.f(role, "getRole(...)");
                    if (!x.v0(role, "test", false)) {
                        String role2 = vcSpeeker.getRole();
                        h.f(role2, "getRole(...)");
                        if (!x.v0(role2, "default", false)) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (iSpeekerListCallback != null) {
                    iSpeekerListCallback.onResult(arrayList);
                    return;
                }
                return;
            }
        }
        if (iSpeekerListCallback != null) {
            iSpeekerListCallback.onResult(list);
        }
    }

    public final int getCurrentDialogId() {
        return currentDialogId;
    }

    public final void getSpeakerList(ISpeekerListCallback iSpeakerListCallback) {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate getSpeakerList StartBurstSdk.getInstance().api.getVcSpeekerList");
        StartBurstSdk.getInstance().getApi().getVcSpeekerList(new a(iSpeakerListCallback, 0));
    }

    public final VoiceChatCallback getVoiceChatCallback() {
        return voiceChatCallback;
    }

    public final boolean isVoiceChatStart() {
        return isVoiceChatStart;
    }

    public final void setCurrentDialogId(int i3) {
        currentDialogId = i3;
    }

    public final void setSpeaker(VcSpeeker vcSpeaker) {
        h.g(vcSpeaker, "vcSpeaker");
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate setSpeaker(): " + new Gson().toJson(vcSpeaker));
        StartBurstSdk.getInstance().getApi().setVcSpeeker(vcSpeaker);
    }

    public final void setVoiceChatCallback(VoiceChatCallback voiceChatCallback2) {
        voiceChatCallback = voiceChatCallback2;
    }

    public final void setVoiceChatStart(boolean z10) {
        isVoiceChatStart = z10;
    }

    public final void setupVoiceChatCallback(final VoiceChatCallback voiceChatCallback2) {
        voiceChatCallback = voiceChatCallback2;
        StartBurstSdk.getInstance().getApi().setupVoiceChatCallback(new IVoiceChatCallback() { // from class: com.joygem.ai.JoyGemChatOperate.setupVoiceChatCallback.1
            private final Gson gson = new Gson();

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void OnAsr(int p3, boolean p10, boolean p11, String p12) {
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback OnAsr: " + p3 + ' ' + p10 + ' ' + p11 + ' ' + p12);
                VoiceChatCallback voiceChatCallback3 = voiceChatCallback2;
                if (voiceChatCallback3 != null) {
                    voiceChatCallback3.onAsr(p3, p12);
                }
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void OnRespond(int p3, boolean p10, String p11) {
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback OnRespond: " + p3 + ' ' + p10 + ' ' + p11);
                VoiceChatCallback voiceChatCallback3 = voiceChatCallback2;
                if (voiceChatCallback3 != null) {
                    voiceChatCallback3.onRespond(p3, p10, p11);
                }
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void OnSpeech(int index, int dialogId, int sampleRate, byte[] data) {
                JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
                StringBuilder sb2 = new StringBuilder("setupVoiceChatCallback OnSpeech: ");
                sb2.append(index);
                sb2.append(' ');
                sb2.append(dialogId);
                sb2.append(' ');
                sb2.append(sampleRate);
                sb2.append(' ');
                sb2.append(data != null ? Integer.valueOf(data.length) : null);
                sb2.append(' ');
                sb2.append(data != null && data.length == 8);
                joyGemOperate.showLog(sb2.toString());
                VoiceChatCallback voiceChatCallback3 = voiceChatCallback2;
                if (voiceChatCallback3 != null) {
                    voiceChatCallback3.onSpeech(index, dialogId, sampleRate, data, data != null && data.length == 8);
                }
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void OnStateChange(String p3, int p10) {
                JoyGemChatOperate joyGemChatOperate = JoyGemChatOperate.INSTANCE;
                joyGemChatOperate.setCurrentDialogId(p10);
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback OnStateChange: " + p10 + ' ' + p3 + ' ');
                VoiceChatCallback voiceChatCallback3 = voiceChatCallback2;
                if (voiceChatCallback3 != null) {
                    voiceChatCallback3.onStateChange(p3);
                }
                if (p3 != null) {
                    int iHashCode = p3.hashCode();
                    if (iHashCode == 3540994) {
                        p3.equals(WsAsrReq.TYPE_STOP);
                        return;
                    }
                    if (iHashCode != 109757538) {
                        if (iHashCode != 503000675) {
                            return;
                        }
                        p3.equals("interrupt");
                    } else if (p3.equals("start")) {
                        OnAsr(p10, false, false, "");
                        joyGemChatOperate.setVoiceChatStart(true);
                    }
                }
            }

            public final Gson getGson() {
                return this.gson;
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void onAudioFileSave(String p3) {
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback onAudioFileSave: " + p3);
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void onError(int p3, String p10) {
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback onError: " + p3 + ' ' + p10);
                JoyGemChatOperate.INSTANCE.stopVoiceChat();
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void onIntensityData(int channelCount, float[][] intensities) {
                VoiceChatCallback voiceChatCallback3 = voiceChatCallback2;
                if (voiceChatCallback3 != null) {
                    voiceChatCallback3.onIntensityData(channelCount, intensities);
                }
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void onIntent(VoiceChatIntent intent, int dialogId, String rawMessage) {
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback onIntent: " + this.gson.toJson(intent) + " dialogId:" + dialogId + " msg:" + rawMessage);
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void onOpen() {
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback onOpen");
            }

            @Override // com.startburst.sdk.api.IVoiceChatCallback
            public void onTtsSampleRate(int dialogId, int sampleRate) {
                JoyGemOperate.INSTANCE.showLog("setupVoiceChatCallback onTtsSampleRate: " + dialogId + ' ' + sampleRate);
                VoiceChatCallback voiceChatCallback3 = voiceChatCallback2;
                if (voiceChatCallback3 != null) {
                    voiceChatCallback3.onTtsSampleRate(dialogId, sampleRate);
                }
            }
        });
    }

    public final void startPlayTtsAudio() {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate startPlayTtsAudio(" + currentDialogId + ')');
        StartBurstSdk.getInstance().getApi().startPlayTtsAudio(currentDialogId);
    }

    public final void stopPlayTtsAudio() {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate stopPlayTtsAudio(" + currentDialogId + ')');
        StartBurstSdk.getInstance().getApi().stopPlayTtsAudio(currentDialogId);
    }

    public final void stopVoiceChat() {
        if (isVoiceChatStart) {
            isVoiceChatStart = false;
            JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate stopVoiceChat(" + currentDialogId + ')');
            StartBurstSdk.getInstance().getApi().stopVoiceChat(currentDialogId);
            VoiceChatCallback voiceChatCallback2 = voiceChatCallback;
            if (voiceChatCallback2 != null) {
                voiceChatCallback2.onStop();
            }
        }
    }

    public final void getSpeakerList(ISpeekerListCallback iSpeakerListCallback, boolean needFilter) {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate getSpeakerList StartBurstSdk.getInstance().api.getVcSpeekerList");
        StartBurstSdk.getInstance().getApi().getVcSpeekerList(new b(iSpeakerListCallback, needFilter));
    }
}
