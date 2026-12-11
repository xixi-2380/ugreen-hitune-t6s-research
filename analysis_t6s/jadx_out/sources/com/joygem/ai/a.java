package com.joygem.ai;

import com.startburst.sdk.api.ISpeekerListCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ISpeekerListCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ISpeekerListCallback f23677b;

    public /* synthetic */ a(ISpeekerListCallback iSpeekerListCallback, int i3) {
        this.f23676a = i3;
        this.f23677b = iSpeekerListCallback;
    }

    @Override // com.startburst.sdk.api.ISpeekerListCallback
    public final void onResult(List list) {
        switch (this.f23676a) {
            case 0:
                JoyGemChatOperate.getSpeakerList$lambda$0(this.f23677b, list);
                break;
            default:
                JoyGemSpokenPracticeOperate.getSpeakerList$lambda$1(this.f23677b, list);
                break;
        }
    }
}
