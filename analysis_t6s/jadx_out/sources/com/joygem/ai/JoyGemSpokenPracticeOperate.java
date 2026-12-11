package com.joygem.ai;

import com.google.gson.Gson;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.ISpeekerListCallback;
import com.startburst.sdk.req.VcSpeeker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/joygem/ai/JoyGemSpokenPracticeOperate;", "", "<init>", "()V", "Lcom/startburst/sdk/api/ISpeekerListCallback;", "iSpeakerListCallback", "Lkotlin/m;", "getSpeakerList", "(Lcom/startburst/sdk/api/ISpeekerListCallback;)V", "Lcom/startburst/sdk/req/VcSpeeker;", "vcSpeaker", "setSpeaker", "(Lcom/startburst/sdk/req/VcSpeeker;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemSpokenPracticeOperate {
    public static final JoyGemSpokenPracticeOperate INSTANCE = new JoyGemSpokenPracticeOperate();

    private JoyGemSpokenPracticeOperate() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSpeakerList$lambda$1(ISpeekerListCallback iSpeekerListCallback, List list) {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate getSpeakerList(): " + new Gson().toJson(list));
        h.d(list);
        if (list.isEmpty()) {
            if (iSpeekerListCallback != null) {
                iSpeekerListCallback.onResult(list);
                return;
            }
            return;
        }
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
        }
    }

    public final void getSpeakerList(ISpeekerListCallback iSpeakerListCallback) {
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate getSpeakerList StartBurstSdk.getInstance().api.getVcSpeekerList");
        StartBurstSdk.getInstance().getApi().getVcSpeekerList(new a(iSpeakerListCallback, 1));
    }

    public final void setSpeaker(VcSpeeker vcSpeaker) {
        h.g(vcSpeaker, "vcSpeaker");
        JoyGemOperate.INSTANCE.showLog("JoyGemChatOperate setSpeaker(): " + new Gson().toJson(vcSpeaker));
        StartBurstSdk.getInstance().getApi().setVcSpeeker(vcSpeaker);
    }
}
