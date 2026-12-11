package androidx.compose.ui.text.input;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f12317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Y3.e f12318b;

    public final w a(List list) throws IOException {
        final h hVar = null;
        try {
            int size = list.size();
            int i3 = 0;
            h hVar2 = null;
            while (i3 < size) {
                try {
                    h hVar3 = (h) list.get(i3);
                    try {
                        hVar3.a(this.f12318b);
                        i3++;
                        hVar2 = hVar3;
                    } catch (Exception e10) {
                        e = e10;
                        hVar = hVar3;
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb3.append(((C4.D) this.f12318b.f6072f).e());
                        sb3.append(", composition=");
                        sb3.append(this.f12318b.e());
                        sb3.append(", selection=");
                        Y3.e eVar = this.f12318b;
                        sb3.append((Object) androidx.compose.ui.text.A.h(androidx.compose.ui.text.x.b(eVar.f6069b, eVar.c)));
                        sb3.append("):");
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        kotlin.collections.s.H0(list, sb2, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, new Function1() { // from class: androidx.compose.ui.text.input.EditProcessor$generateBatchErrorMessage$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final CharSequence invoke(h hVar4) {
                                String strConcat;
                                StringBuilder sbW = androidx.compose.foundation.text.o.w(hVar == hVar4 ? " > " : "   ");
                                this.getClass();
                                if (hVar4 instanceof C0854a) {
                                    StringBuilder sb4 = new StringBuilder("CommitTextCommand(text.length=");
                                    C0854a c0854a = (C0854a) hVar4;
                                    sb4.append(c0854a.f12296a.f12237a.length());
                                    sb4.append(", newCursorPosition=");
                                    strConcat = D0.c.m(sb4, c0854a.f12297b, ')');
                                } else if (hVar4 instanceof u) {
                                    StringBuilder sb5 = new StringBuilder("SetComposingTextCommand(text.length=");
                                    u uVar = (u) hVar4;
                                    sb5.append(uVar.f12339a.f12237a.length());
                                    sb5.append(", newCursorPosition=");
                                    strConcat = D0.c.m(sb5, uVar.f12340b, ')');
                                } else if ((hVar4 instanceof t) || (hVar4 instanceof C0859f) || (hVar4 instanceof C0860g) || (hVar4 instanceof v)) {
                                    strConcat = hVar4.toString();
                                } else if (hVar4 instanceof j) {
                                    strConcat = "FinishComposingTextCommand()";
                                } else if (hVar4 instanceof C0858e) {
                                    strConcat = "DeleteAllCommand()";
                                } else {
                                    String strW = kotlin.jvm.internal.k.f33897a.b(hVar4.getClass()).w();
                                    if (strW == null) {
                                        strW = "{anonymous EditCommand}";
                                    }
                                    strConcat = "Unknown EditCommand: ".concat(strW);
                                }
                                sbW.append(strConcat);
                                return sbW.toString();
                            }
                        }, 60);
                        String string = sb2.toString();
                        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
                        throw new RuntimeException(string, e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    hVar = hVar2;
                }
            }
            androidx.compose.ui.text.f fVar = new androidx.compose.ui.text.f(6, ((C4.D) this.f12318b.f6072f).toString(), null);
            Y3.e eVar2 = this.f12318b;
            long jB = androidx.compose.ui.text.x.b(eVar2.f6069b, eVar2.c);
            androidx.compose.ui.text.A a2 = androidx.compose.ui.text.A.g(this.f12317a.f12345b) ? null : new androidx.compose.ui.text.A(jB);
            w wVar = new w(fVar, a2 != null ? a2.f12168a : androidx.compose.ui.text.x.b(androidx.compose.ui.text.A.e(jB), androidx.compose.ui.text.A.f(jB)), this.f12318b.e());
            this.f12317a = wVar;
            return wVar;
        } catch (Exception e12) {
            e = e12;
        }
    }
}
