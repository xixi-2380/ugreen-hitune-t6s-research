package io.mimi.sdk.profile.cards;

import androidx.p011lifecycle.A;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.y;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class YourAccountCardFragment$onViewCreated$2$1$1 extends FunctionReferenceImpl implements p051dc.a {
    public YourAccountCardFragment$onViewCreated$2$1$1(Object obj) {
        super(0, obj, YourAccountCardFragment.class, "loadUserAccountPortalUrl", "loadUserAccountPortalUrl()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m591invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m591invoke() {
        YourAccountCardFragment yourAccountCardFragment = (YourAccountCardFragment) this.receiver;
        y[] yVarArr = YourAccountCardFragment.f31734e;
        yourAccountCardFragment.getClass();
        D.A(A.h(yourAccountCardFragment), null, null, new YourAccountCardFragment$loadUserAccountPortalUrl$1(yourAccountCardFragment, null), 3);
    }
}
