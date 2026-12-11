package Sc;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.J;
import kotlin.text.Regex;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Set f4741A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Object f4742B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4744b;
    public static final kotlin.reflect.jvm.internal.impl.name.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4750i;
    public static final kotlin.reflect.jvm.internal.impl.name.h j;
    public static final kotlin.reflect.jvm.internal.impl.name.h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Regex f4752m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4753n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4754o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4755p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f4756q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Set f4757r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Set f4758s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Set f4759t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Set f4760u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Set f4761v;
    public static final Set w;
    public static final Set x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Set f4762y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Object f4763z;

    static {
        kotlin.reflect.jvm.internal.impl.name.h hVarE = kotlin.reflect.jvm.internal.impl.name.h.e("getValue");
        f4743a = hVarE;
        kotlin.reflect.jvm.internal.impl.name.h hVarE2 = kotlin.reflect.jvm.internal.impl.name.h.e("setValue");
        f4744b = hVarE2;
        kotlin.reflect.jvm.internal.impl.name.h hVarE3 = kotlin.reflect.jvm.internal.impl.name.h.e("provideDelegate");
        c = hVarE3;
        kotlin.reflect.jvm.internal.impl.name.h hVarE4 = kotlin.reflect.jvm.internal.impl.name.h.e("equals");
        f4745d = hVarE4;
        kotlin.reflect.jvm.internal.impl.name.h.e("hashCode");
        kotlin.reflect.jvm.internal.impl.name.h hVarE5 = kotlin.reflect.jvm.internal.impl.name.h.e("compareTo");
        f4746e = hVarE5;
        kotlin.reflect.jvm.internal.impl.name.h hVarE6 = kotlin.reflect.jvm.internal.impl.name.h.e("contains");
        f4747f = hVarE6;
        f4748g = kotlin.reflect.jvm.internal.impl.name.h.e("invoke");
        f4749h = kotlin.reflect.jvm.internal.impl.name.h.e("iterator");
        f4750i = kotlin.reflect.jvm.internal.impl.name.h.e(TmpConstant.PROPERTY_IDENTIFIER_GET);
        kotlin.reflect.jvm.internal.impl.name.h hVarE7 = kotlin.reflect.jvm.internal.impl.name.h.e(TmpConstant.PROPERTY_IDENTIFIER_SET);
        j = hVarE7;
        k = kotlin.reflect.jvm.internal.impl.name.h.e("next");
        f4751l = kotlin.reflect.jvm.internal.impl.name.h.e("hasNext");
        kotlin.reflect.jvm.internal.impl.name.h.e("toString");
        f4752m = new Regex("component\\d+");
        kotlin.reflect.jvm.internal.impl.name.h hVarE8 = kotlin.reflect.jvm.internal.impl.name.h.e("and");
        kotlin.reflect.jvm.internal.impl.name.h hVarE9 = kotlin.reflect.jvm.internal.impl.name.h.e("or");
        kotlin.reflect.jvm.internal.impl.name.h hVarE10 = kotlin.reflect.jvm.internal.impl.name.h.e("xor");
        kotlin.reflect.jvm.internal.impl.name.h hVarE11 = kotlin.reflect.jvm.internal.impl.name.h.e("inv");
        kotlin.reflect.jvm.internal.impl.name.h hVarE12 = kotlin.reflect.jvm.internal.impl.name.h.e("shl");
        kotlin.reflect.jvm.internal.impl.name.h hVarE13 = kotlin.reflect.jvm.internal.impl.name.h.e("shr");
        kotlin.reflect.jvm.internal.impl.name.h hVarE14 = kotlin.reflect.jvm.internal.impl.name.h.e("ushr");
        kotlin.reflect.jvm.internal.impl.name.h hVarE15 = kotlin.reflect.jvm.internal.impl.name.h.e("inc");
        f4753n = hVarE15;
        kotlin.reflect.jvm.internal.impl.name.h hVarE16 = kotlin.reflect.jvm.internal.impl.name.h.e("dec");
        f4754o = hVarE16;
        kotlin.reflect.jvm.internal.impl.name.h hVarE17 = kotlin.reflect.jvm.internal.impl.name.h.e("plus");
        kotlin.reflect.jvm.internal.impl.name.h hVarE18 = kotlin.reflect.jvm.internal.impl.name.h.e("minus");
        kotlin.reflect.jvm.internal.impl.name.h hVarE19 = kotlin.reflect.jvm.internal.impl.name.h.e("not");
        kotlin.reflect.jvm.internal.impl.name.h hVarE20 = kotlin.reflect.jvm.internal.impl.name.h.e("unaryMinus");
        kotlin.reflect.jvm.internal.impl.name.h hVarE21 = kotlin.reflect.jvm.internal.impl.name.h.e("unaryPlus");
        kotlin.reflect.jvm.internal.impl.name.h hVarE22 = kotlin.reflect.jvm.internal.impl.name.h.e("times");
        kotlin.reflect.jvm.internal.impl.name.h hVarE23 = kotlin.reflect.jvm.internal.impl.name.h.e("div");
        kotlin.reflect.jvm.internal.impl.name.h hVarE24 = kotlin.reflect.jvm.internal.impl.name.h.e("mod");
        kotlin.reflect.jvm.internal.impl.name.h hVarE25 = kotlin.reflect.jvm.internal.impl.name.h.e("rem");
        kotlin.reflect.jvm.internal.impl.name.h hVarE26 = kotlin.reflect.jvm.internal.impl.name.h.e("rangeTo");
        f4755p = hVarE26;
        kotlin.reflect.jvm.internal.impl.name.h hVarE27 = kotlin.reflect.jvm.internal.impl.name.h.e("rangeUntil");
        f4756q = hVarE27;
        kotlin.reflect.jvm.internal.impl.name.h hVarE28 = kotlin.reflect.jvm.internal.impl.name.h.e("timesAssign");
        kotlin.reflect.jvm.internal.impl.name.h hVarE29 = kotlin.reflect.jvm.internal.impl.name.h.e("divAssign");
        kotlin.reflect.jvm.internal.impl.name.h hVarE30 = kotlin.reflect.jvm.internal.impl.name.h.e("modAssign");
        kotlin.reflect.jvm.internal.impl.name.h hVarE31 = kotlin.reflect.jvm.internal.impl.name.h.e("remAssign");
        kotlin.reflect.jvm.internal.impl.name.h hVarE32 = kotlin.reflect.jvm.internal.impl.name.h.e("plusAssign");
        kotlin.reflect.jvm.internal.impl.name.h hVarE33 = kotlin.reflect.jvm.internal.impl.name.h.e("minusAssign");
        kotlin.reflect.jvm.internal.impl.name.h hVarE34 = kotlin.reflect.jvm.internal.impl.name.h.e("toDouble");
        kotlin.reflect.jvm.internal.impl.name.h hVarE35 = kotlin.reflect.jvm.internal.impl.name.h.e("toFloat");
        kotlin.reflect.jvm.internal.impl.name.h hVarE36 = kotlin.reflect.jvm.internal.impl.name.h.e("toLong");
        kotlin.reflect.jvm.internal.impl.name.h hVarE37 = kotlin.reflect.jvm.internal.impl.name.h.e("toInt");
        kotlin.reflect.jvm.internal.impl.name.h hVarE38 = kotlin.reflect.jvm.internal.impl.name.h.e("toChar");
        kotlin.reflect.jvm.internal.impl.name.h hVarE39 = kotlin.reflect.jvm.internal.impl.name.h.e("toShort");
        kotlin.reflect.jvm.internal.impl.name.h hVarE40 = kotlin.reflect.jvm.internal.impl.name.h.e("toByte");
        f4757r = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE15, hVarE16, hVarE21, hVarE20, hVarE19, hVarE11});
        f4758s = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE21, hVarE20, hVarE19, hVarE11});
        Set setU0 = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE22, hVarE17, hVarE18, hVarE23, hVarE24, hVarE25, hVarE26, hVarE27});
        f4759t = setU0;
        f4760u = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE22, hVarE17, hVarE18, hVarE23, hVarE24, hVarE25});
        Set setU1 = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE8, hVarE9, hVarE10, hVarE11, hVarE12, hVarE13, hVarE14});
        f4761v = setU1;
        w = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE8, hVarE9, hVarE10, hVarE12, hVarE13, hVarE14});
        J.V(J.V(setU0, setU1), kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE4, hVarE6, hVarE5}));
        Set setU2 = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE28, hVarE29, hVarE30, hVarE31, hVarE32, hVarE33});
        x = setU2;
        f4762y = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE, hVarE2, hVarE3});
        f4763z = E.O(new Pair(hVarE24, hVarE25), new Pair(hVarE30, hVarE31));
        J.V(ve.a.S(hVarE7), setU2);
        f4741A = kotlin.collections.p.U0(new kotlin.reflect.jvm.internal.impl.name.h[]{hVarE34, hVarE35, hVarE36, hVarE37, hVarE39, hVarE40, hVarE38});
        f4742B = E.O(new Pair(hVarE15, "++"), new Pair(hVarE16, "--"), new Pair(hVarE21, MqttTopic.SINGLE_LEVEL_WILDCARD), new Pair(hVarE20, "-"), new Pair(hVarE19, "!"), new Pair(hVarE22, WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD), new Pair(hVarE17, MqttTopic.SINGLE_LEVEL_WILDCARD), new Pair(hVarE18, "-"), new Pair(hVarE23, "/"), new Pair(hVarE25, "%"), new Pair(hVarE26, ".."), new Pair(hVarE27, "..<"));
    }
}
