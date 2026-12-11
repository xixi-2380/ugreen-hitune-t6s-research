package com.caverock.androidsvg;

import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.caverock.androidsvg.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1063l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CSSParser$Combinator f19777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19778b;
    public ArrayList c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f19779d = null;

    public C1063l(CSSParser$Combinator cSSParser$Combinator, String str) {
        this.f19777a = null;
        this.f19778b = null;
        this.f19777a = cSSParser$Combinator == null ? CSSParser$Combinator.DESCENDANT : cSSParser$Combinator;
        this.f19778b = str;
    }

    public final void a(String str, CSSParser$AttribOp cSSParser$AttribOp, String str2) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(new C1045b(str, cSSParser$AttribOp, str2));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        CSSParser$Combinator cSSParser$Combinator = CSSParser$Combinator.CHILD;
        CSSParser$Combinator cSSParser$Combinator2 = this.f19777a;
        if (cSSParser$Combinator2 == cSSParser$Combinator) {
            sb2.append("> ");
        } else if (cSSParser$Combinator2 == CSSParser$Combinator.FOLLOWS) {
            sb2.append("+ ");
        }
        String str = this.f19778b;
        if (str == null) {
            str = WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD;
        }
        sb2.append(str);
        ArrayList<C1045b> arrayList = this.c;
        if (arrayList != null) {
            for (C1045b c1045b : arrayList) {
                sb2.append('[');
                String str2 = c1045b.f19749a;
                String str3 = c1045b.c;
                sb2.append(str2);
                int i3 = AbstractC1043a.f19746a[c1045b.f19750b.ordinal()];
                if (i3 == 1) {
                    sb2.append('=');
                    sb2.append(str3);
                } else if (i3 == 2) {
                    sb2.append("~=");
                    sb2.append(str3);
                } else if (i3 == 3) {
                    sb2.append("|=");
                    sb2.append(str3);
                }
                sb2.append(']');
            }
        }
        ArrayList<InterfaceC1049d> arrayList2 = this.f19779d;
        if (arrayList2 != null) {
            for (InterfaceC1049d interfaceC1049d : arrayList2) {
                sb2.append(':');
                sb2.append(interfaceC1049d);
            }
        }
        return sb2.toString();
    }
}
