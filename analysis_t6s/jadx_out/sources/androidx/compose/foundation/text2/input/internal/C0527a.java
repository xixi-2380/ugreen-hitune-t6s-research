package androidx.compose.foundation.text2.input.internal;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.platform.InterfaceC0836v0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0527a implements InterfaceC0836v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f9582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.l f9583b;
    public final /* synthetic */ e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f9584d;

    public /* synthetic */ C0527a(C c, androidx.compose.ui.text.input.l lVar, e eVar, Function1 function1) {
        this.f9582a = c;
        this.f9583b = lVar;
        this.c = eVar;
        this.f9584d = function1;
    }

    public final InputConnection a(EditorInfo editorInfo) {
        return AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2.invokeSuspend$lambda$0(this.f9582a, this.f9583b, this.c, this.f9584d, editorInfo);
    }
}
