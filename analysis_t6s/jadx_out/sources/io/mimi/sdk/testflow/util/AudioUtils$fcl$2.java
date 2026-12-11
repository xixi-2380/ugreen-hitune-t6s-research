package io.mimi.sdk.testflow.util;

import android.media.AudioManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AudioUtils$fcl$2 extends Lambda implements p051dc.a {
    public static final AudioUtils$fcl$2 INSTANCE = new AudioUtils$fcl$2();

    public AudioUtils$fcl$2() {
        super(0);
    }

    @Override // p051dc.a
    public final AudioManager.OnAudioFocusChangeListener invoke() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(int i3) {
    }
}
