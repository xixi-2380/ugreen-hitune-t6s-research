package org.apache.commons.text;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.io.IOException;
import java.io.StringWriter;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.text.translate.NumericEntityUnescaper$OPTION;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p120id.a f36519a;

    static {
        p120id.f fVar = new p120id.f(Collections.unmodifiableMap(androidx.media3.common.d.r("\"", "\\\"", "\\", "\\\\")));
        Map map = p120id.d.f31173i;
        p120id.b[] bVarArr = {fVar, new p120id.f(map), new p120id.e(127)};
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 3; i3++) {
            p120id.b bVar = bVarArr[i3];
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        HashMap mapR = androidx.media3.common.d.r("'", "\\'", "\"", "\\\"");
        mapR.put("\\", "\\\\");
        mapR.put("/", "\\/");
        int i10 = 0;
        p120id.b[] bVarArr2 = {new p120id.f(Collections.unmodifiableMap(mapR)), new p120id.f(map), new p120id.e(127)};
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < 3; i11++) {
            p120id.b bVar2 = bVarArr2[i11];
            if (bVar2 != null) {
                arrayList2.add(bVar2);
            }
        }
        HashMap mapR2 = androidx.media3.common.d.r("\"", "\\\"", "\\", "\\\\");
        mapR2.put("/", "\\/");
        p120id.b[] bVarArr3 = {new p120id.f(Collections.unmodifiableMap(mapR2)), new p120id.f(map), new p120id.e(126)};
        ArrayList arrayList3 = new ArrayList();
        for (int i12 = 0; i12 < 3; i12++) {
            p120id.b bVar3 = bVarArr3[i12];
            if (bVar3 != null) {
                arrayList3.add(bVar3);
            }
        }
        HashMap mapR3 = androidx.media3.common.d.r(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "", "\u0001", "");
        mapR3.put("\u0002", "");
        mapR3.put("\u0003", "");
        mapR3.put("\u0004", "");
        mapR3.put("\u0005", "");
        mapR3.put("\u0006", "");
        mapR3.put("\u0007", "");
        mapR3.put("\b", "");
        mapR3.put("\u000b", "");
        mapR3.put("\f", "");
        mapR3.put("\u000e", "");
        mapR3.put("\u000f", "");
        mapR3.put("\u0010", "");
        mapR3.put("\u0011", "");
        mapR3.put("\u0012", "");
        mapR3.put("\u0013", "");
        mapR3.put("\u0014", "");
        mapR3.put("\u0015", "");
        mapR3.put("\u0016", "");
        mapR3.put("\u0017", "");
        mapR3.put("\u0018", "");
        mapR3.put("\u0019", "");
        mapR3.put("\u001a", "");
        mapR3.put("\u001b", "");
        mapR3.put("\u001c", "");
        mapR3.put("\u001d", "");
        mapR3.put("\u001e", "");
        mapR3.put("\u001f", "");
        mapR3.put("\ufffe", "");
        mapR3.put("\uffff", "");
        Map map2 = p120id.d.f31169e;
        p120id.f fVar2 = new p120id.f(map2);
        Map map3 = p120id.d.f31171g;
        p120id.b[] bVarArr4 = {fVar2, new p120id.f(map3), new p120id.f(Collections.unmodifiableMap(mapR3)), new p120id.g(127, OptionNumberRegistry.RESERVED_2), new p120id.g(134, Opcodes.IF_ICMPEQ), new p120id.i()};
        ArrayList arrayList4 = new ArrayList();
        for (int i13 = 0; i13 < 6; i13++) {
            p120id.b bVar4 = bVarArr4[i13];
            if (bVar4 != null) {
                arrayList4.add(bVar4);
            }
        }
        HashMap mapR4 = androidx.media3.common.d.r(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "", "\u000b", "&#11;");
        mapR4.put("\f", "&#12;");
        mapR4.put("\ufffe", "");
        mapR4.put("\uffff", "");
        p120id.b[] bVarArr5 = {new p120id.f(map2), new p120id.f(map3), new p120id.f(Collections.unmodifiableMap(mapR4)), new p120id.g(1, 8), new p120id.g(14, 31), new p120id.g(127, OptionNumberRegistry.RESERVED_2), new p120id.g(134, Opcodes.IF_ICMPEQ), new p120id.i()};
        ArrayList arrayList5 = new ArrayList();
        for (int i14 = 0; i14 < 8; i14++) {
            p120id.b bVar5 = bVarArr5[i14];
            if (bVar5 != null) {
                arrayList5.add(bVar5);
            }
        }
        p120id.f fVar3 = new p120id.f(map2);
        Map map4 = p120id.d.f31166a;
        p120id.b[] bVarArr6 = {fVar3, new p120id.f(map4)};
        ArrayList arrayList6 = new ArrayList();
        int i15 = 0;
        for (int i16 = 2; i15 < i16; i16 = 2) {
            p120id.b bVar6 = bVarArr6[i15];
            if (bVar6 != null) {
                arrayList6.add(bVar6);
            }
            i15++;
        }
        p120id.b[] bVarArr7 = {new p120id.f(map2), new p120id.f(map4), new p120id.f(p120id.d.c)};
        ArrayList arrayList7 = new ArrayList();
        int i17 = 0;
        for (int i18 = 3; i17 < i18; i18 = 3) {
            p120id.b bVar7 = bVarArr7[i17];
            if (bVar7 != null) {
                arrayList7.add(bVar7);
            }
            i17++;
        }
        HashMap mapR5 = androidx.media3.common.d.r("|", "\\|", "&", "\\&");
        mapR5.put(";", "\\;");
        mapR5.put("<", "\\<");
        mapR5.put(">", "\\>");
        mapR5.put("(", "\\(");
        mapR5.put(")", "\\)");
        mapR5.put("$", "\\$");
        mapR5.put("`", "\\`");
        mapR5.put("\\", "\\\\");
        mapR5.put("\"", "\\\"");
        mapR5.put("'", "\\'");
        mapR5.put(" ", "\\ ");
        mapR5.put("\t", "\\\t");
        mapR5.put("\r\n", "");
        mapR5.put(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "");
        mapR5.put(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD, "\\*");
        mapR5.put("?", "\\?");
        mapR5.put("[", "\\[");
        mapR5.put(MqttTopic.MULTI_LEVEL_WILDCARD, "\\#");
        mapR5.put("~", "\\~");
        mapR5.put("=", "\\=");
        mapR5.put("%", "\\%");
        Map mapUnmodifiableMap = Collections.unmodifiableMap(mapR5);
        if (mapUnmodifiableMap == null) {
            throw new InvalidParameterException("lookupMap cannot be null");
        }
        HashMap map5 = new HashMap();
        BitSet bitSet = new BitSet();
        int i19 = Integer.MAX_VALUE;
        int i20 = 0;
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            map5.put(((CharSequence) entry.getKey()).toString(), ((CharSequence) entry.getValue()).toString());
            bitSet.set(((CharSequence) entry.getKey()).charAt(i10));
            int length = ((CharSequence) entry.getKey()).length();
            if (length < i19) {
                i19 = length;
            }
            if (length > i20) {
                i20 = length;
            }
            i10 = 0;
        }
        HashMap mapR6 = androidx.media3.common.d.r("\\\\", "\\", "\\\"", "\"");
        mapR6.put("\\'", "'");
        mapR6.put("\\", "");
        f36519a = new p120id.a(new p120id.b[]{new p120id.h(0), new p120id.h(1), new p120id.f(p120id.d.j), new p120id.f(Collections.unmodifiableMap(mapR6))});
        Map map6 = p120id.d.f31170f;
        p120id.f fVar4 = new p120id.f(map6);
        Map map7 = p120id.d.f31167b;
        p120id.b[] bVarArr8 = {fVar4, new p120id.f(map7), new p120id.a(new NumericEntityUnescaper$OPTION[0])};
        ArrayList arrayList8 = new ArrayList();
        int i21 = 0;
        for (int i22 = 3; i21 < i22; i22 = 3) {
            p120id.b bVar8 = bVarArr8[i21];
            if (bVar8 != null) {
                arrayList8.add(bVar8);
            }
            i21++;
        }
        p120id.b[] bVarArr9 = {new p120id.f(map6), new p120id.f(map7), new p120id.f(p120id.d.f31168d), new p120id.a(new NumericEntityUnescaper$OPTION[0])};
        ArrayList arrayList9 = new ArrayList();
        for (int i23 = 0; i23 < 4; i23++) {
            p120id.b bVar9 = bVarArr9[i23];
            if (bVar9 != null) {
                arrayList9.add(bVar9);
            }
        }
        p120id.b[] bVarArr10 = {new p120id.f(map6), new p120id.f(p120id.d.f31172h), new p120id.a(new NumericEntityUnescaper$OPTION[0])};
        ArrayList arrayList10 = new ArrayList();
        for (int i24 = 0; i24 < 3; i24++) {
            p120id.b bVar10 = bVarArr10[i24];
            if (bVar10 != null) {
                arrayList10.add(bVar10);
            }
        }
    }

    public static final void a(String str) {
        p120id.a aVar = f36519a;
        aVar.getClass();
        if (str == null) {
            return;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length() * 2);
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iA = aVar.a(str, iCharCount, stringWriter);
                if (iA == 0) {
                    char cCharAt = str.charAt(iCharCount);
                    stringWriter.write(cCharAt);
                    int i3 = iCharCount + 1;
                    if (Character.isHighSurrogate(cCharAt) && i3 < length) {
                        char cCharAt2 = str.charAt(i3);
                        if (Character.isLowSurrogate(cCharAt2)) {
                            stringWriter.write(cCharAt2);
                            iCharCount += 2;
                        }
                    }
                    iCharCount = i3;
                } else {
                    for (int i10 = 0; i10 < iA; i10++) {
                        iCharCount += Character.charCount(Character.codePointAt(str, iCharCount));
                    }
                }
            }
            stringWriter.toString();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
