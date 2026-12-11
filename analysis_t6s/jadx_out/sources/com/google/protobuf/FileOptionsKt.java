package com.google.protobuf;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import com.google.protobuf.kotlin.ExtensionList;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/google/protobuf/FileOptionsKt;", "", "()V", "Dsl", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FileOptionsKt {
    public static final FileOptionsKt INSTANCE = new FileOptionsKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 ³\u00012\u00020\u0001:\u0004³\u0001´\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\u000bJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJ\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000eJ\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u000bJ\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000eJ\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u000bJ\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eJ\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000bJ\r\u0010*\u001a\u00020\f¢\u0006\u0004\b*\u0010\u000eJ\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\u000bJ\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010\u000eJ\r\u0010-\u001a\u00020\t¢\u0006\u0004\b-\u0010\u000bJ\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u000eJ\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u000bJ\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\u000eJ\r\u00101\u001a\u00020\t¢\u0006\u0004\b1\u0010\u000bJ\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u0010\u000eJ\r\u00103\u001a\u00020\t¢\u0006\u0004\b3\u0010\u000bJ\r\u00104\u001a\u00020\f¢\u0006\u0004\b4\u0010\u000eJ'\u0010;\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207052\u0006\u00108\u001a\u000206H\u0007¢\u0006\u0004\b9\u0010:J(\u0010=\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207052\u0006\u00108\u001a\u000206H\u0087\n¢\u0006\u0004\b<\u0010:J-\u0010B\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207052\f\u0010?\u001a\b\u0012\u0004\u0012\u0002060>H\u0007¢\u0006\u0004\b@\u0010AJ.\u0010=\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207052\f\u0010?\u001a\b\u0012\u0004\u0012\u0002060>H\u0087\n¢\u0006\u0004\bC\u0010AJ0\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207052\u0006\u0010E\u001a\u00020D2\u0006\u00108\u001a\u000206H\u0087\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010K\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020705H\u0007¢\u0006\u0004\bI\u0010JJ.\u0010O\u001a\u00028\u0000\"\b\b\u0000\u0010L*\u00020\u00012\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000MH\u0086\u0002¢\u0006\u0004\bO\u0010PJ@\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060S\"\b\b\u0000\u0010Q*\u00020\u00012\u0018\u0010N\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000R0MH\u0087\u0002¢\u0006\u0004\bT\u0010UJ\"\u0010V\u001a\u00020\f2\u0010\u0010N\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030MH\u0086\u0002¢\u0006\u0004\bV\u0010WJ\u001f\u0010K\u001a\u00020\t2\u0010\u0010N\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030M¢\u0006\u0004\bK\u0010XJ3\u0010Y\u001a\u00020\t\"\b\b\u0000\u0010L*\u00020\u00012\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000M2\u0006\u00108\u001a\u00028\u0000¢\u0006\u0004\bY\u0010ZJ<\u0010H\u001a\u00020\t\"\u000e\b\u0000\u0010L*\b\u0012\u0004\u0012\u00028\u00000[2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000M2\u0006\u00108\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\bH\u0010\\J,\u0010H\u001a\u00020\t2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020]0M2\u0006\u00108\u001a\u00020]H\u0086\n¢\u0006\u0004\bH\u0010^J6\u0010H\u001a\u00020\t\"\b\b\u0000\u0010L*\u00020_2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000M2\u0006\u00108\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\bH\u0010`J/\u0010;\u001a\u00020\t\"\b\b\u0000\u0010Q*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060S2\u0006\u00108\u001a\u00028\u0000¢\u0006\u0004\b;\u0010aJ2\u0010=\u001a\u00020\t\"\b\b\u0000\u0010Q*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060S2\u0006\u00108\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b=\u0010aJ5\u0010B\u001a\u00020\t\"\b\b\u0000\u0010Q*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060S2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>¢\u0006\u0004\bB\u0010bJ8\u0010=\u001a\u00020\t\"\b\b\u0000\u0010Q*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060S2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0086\n¢\u0006\u0004\b=\u0010bJ:\u0010H\u001a\u00020\t\"\b\b\u0000\u0010Q*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060S2\u0006\u0010E\u001a\u00020D2\u0006\u00108\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bH\u0010cJ\u001e\u0010K\u001a\u00020\t*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00060SH\u0086\b¢\u0006\u0004\bK\u0010dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010eR$\u0010k\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010n\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010h\"\u0004\bm\u0010jR$\u0010r\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010\u000e\"\u0004\bp\u0010qR*\u0010v\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\bu\u0010\u000b\u001a\u0004\bs\u0010\u000e\"\u0004\bt\u0010qR$\u0010y\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010\u000e\"\u0004\bx\u0010qR$\u0010\u007f\u001a\u00020z2\u0006\u00108\u001a\u00020z8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R'\u0010\u0082\u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010h\"\u0005\b\u0081\u0001\u0010jR'\u0010\u0085\u0001\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010\u000e\"\u0005\b\u0084\u0001\u0010qR'\u0010\u0088\u0001\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0086\u0001\u0010\u000e\"\u0005\b\u0087\u0001\u0010qR'\u0010\u008b\u0001\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u0010\u000e\"\u0005\b\u008a\u0001\u0010qR'\u0010\u008e\u0001\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008c\u0001\u0010\u000e\"\u0005\b\u008d\u0001\u0010qR'\u0010\u0091\u0001\u001a\u00020\f2\u0006\u00108\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008f\u0001\u0010\u000e\"\u0005\b\u0090\u0001\u0010qR'\u0010\u0094\u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0092\u0001\u0010h\"\u0005\b\u0093\u0001\u0010jR'\u0010\u0097\u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0095\u0001\u0010h\"\u0005\b\u0096\u0001\u0010jR'\u0010\u009a\u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0001\u0010h\"\u0005\b\u0099\u0001\u0010jR'\u0010\u009d\u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009b\u0001\u0010h\"\u0005\b\u009c\u0001\u0010jR'\u0010 \u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009e\u0001\u0010h\"\u0005\b\u009f\u0001\u0010jR'\u0010£\u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¡\u0001\u0010h\"\u0005\b¢\u0001\u0010jR'\u0010¦\u0001\u001a\u00020f2\u0006\u00108\u001a\u00020f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¤\u0001\u0010h\"\u0005\b¥\u0001\u0010jR+\u0010¬\u0001\u001a\u00030§\u00012\u0007\u00108\u001a\u00030§\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R\u001b\u0010¯\u0001\u001a\u0005\u0018\u00010§\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R \u0010²\u0001\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207058F¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001¨\u0006µ\u0001"}, d2 = {"Lcom/google/protobuf/FileOptionsKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$FileOptions$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$FileOptions$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$FileOptions;", "_build", "()Lcom/google/protobuf/DescriptorProtos$FileOptions;", "Lkotlin/m;", "clearJavaPackage", "()V", "", "hasJavaPackage", "()Z", "clearJavaOuterClassname", "hasJavaOuterClassname", "clearJavaMultipleFiles", "hasJavaMultipleFiles", "clearJavaGenerateEqualsAndHash", "hasJavaGenerateEqualsAndHash", "clearJavaStringCheckUtf8", "hasJavaStringCheckUtf8", "clearOptimizeFor", "hasOptimizeFor", "clearGoPackage", "hasGoPackage", "clearCcGenericServices", "hasCcGenericServices", "clearJavaGenericServices", "hasJavaGenericServices", "clearPyGenericServices", "hasPyGenericServices", "clearDeprecated", "hasDeprecated", "clearCcEnableArenas", "hasCcEnableArenas", "clearObjcClassPrefix", "hasObjcClassPrefix", "clearCsharpNamespace", "hasCsharpNamespace", "clearSwiftPrefix", "hasSwiftPrefix", "clearPhpClassPrefix", "hasPhpClassPrefix", "clearPhpNamespace", "hasPhpNamespace", "clearPhpMetadataNamespace", "hasPhpMetadataNamespace", "clearRubyPackage", "hasRubyPackage", "clearFeatures", "hasFeatures", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;", "Lcom/google/protobuf/FileOptionsKt$Dsl$UninterpretedOptionProxy;", TmpConstant.PROPERTY_VALUE, "addUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;)V", TmpConstant.GROUP_OP_ADD, "plusAssignUninterpretedOption", "plusAssign", "", "values", "addAllUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllUninterpretedOption", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "setUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$UninterpretedOption;)V", TmpConstant.PROPERTY_IDENTIFIER_SET, "clearUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;)V", "clear", "T", "Lcom/google/protobuf/ExtensionLite;", "extension", TmpConstant.PROPERTY_IDENTIFIER_GET, "(Lcom/google/protobuf/ExtensionLite;)Ljava/lang/Object;", "E", "", "Lcom/google/protobuf/kotlin/ExtensionList;", "-getRepeatedExtension", "(Lcom/google/protobuf/ExtensionLite;)Lcom/google/protobuf/kotlin/ExtensionList;", "contains", "(Lcom/google/protobuf/ExtensionLite;)Z", "(Lcom/google/protobuf/ExtensionLite;)V", "setExtension", "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Object;)V", "", "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Comparable;)V", "Lcom/google/protobuf/ByteString;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/ByteString;)V", "Lcom/google/protobuf/MessageLite;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/MessageLite;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Object;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Iterable;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;ILjava/lang/Object;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;)V", "Lcom/google/protobuf/DescriptorProtos$FileOptions$Builder;", "", "getJavaPackage", "()Ljava/lang/String;", "setJavaPackage", "(Ljava/lang/String;)V", "javaPackage", "getJavaOuterClassname", "setJavaOuterClassname", "javaOuterClassname", "getJavaMultipleFiles", "setJavaMultipleFiles", "(Z)V", "javaMultipleFiles", "getJavaGenerateEqualsAndHash", "setJavaGenerateEqualsAndHash", "getJavaGenerateEqualsAndHash$annotations", "javaGenerateEqualsAndHash", "getJavaStringCheckUtf8", "setJavaStringCheckUtf8", "javaStringCheckUtf8", "Lcom/google/protobuf/DescriptorProtos$FileOptions$OptimizeMode;", "getOptimizeFor", "()Lcom/google/protobuf/DescriptorProtos$FileOptions$OptimizeMode;", "setOptimizeFor", "(Lcom/google/protobuf/DescriptorProtos$FileOptions$OptimizeMode;)V", "optimizeFor", "getGoPackage", "setGoPackage", "goPackage", "getCcGenericServices", "setCcGenericServices", "ccGenericServices", "getJavaGenericServices", "setJavaGenericServices", "javaGenericServices", "getPyGenericServices", "setPyGenericServices", "pyGenericServices", "getDeprecated", "setDeprecated", "deprecated", "getCcEnableArenas", "setCcEnableArenas", "ccEnableArenas", "getObjcClassPrefix", "setObjcClassPrefix", "objcClassPrefix", "getCsharpNamespace", "setCsharpNamespace", "csharpNamespace", "getSwiftPrefix", "setSwiftPrefix", "swiftPrefix", "getPhpClassPrefix", "setPhpClassPrefix", "phpClassPrefix", "getPhpNamespace", "setPhpNamespace", "phpNamespace", "getPhpMetadataNamespace", "setPhpMetadataNamespace", "phpMetadataNamespace", "getRubyPackage", "setRubyPackage", "rubyPackage", "Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "getFeatures", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "setFeatures", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet;)V", "features", "getFeaturesOrNull", "(Lcom/google/protobuf/FileOptionsKt$Dsl;)Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "featuresOrNull", "getUninterpretedOption", "()Lcom/google/protobuf/kotlin/DslList;", "uninterpretedOption", "Companion", "UninterpretedOptionProxy", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DescriptorProtos.FileOptions.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/FileOptionsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FileOptionsKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$FileOptions$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DescriptorProtos.FileOptions.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileOptionsKt$Dsl$UninterpretedOptionProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class UninterpretedOptionProxy extends DslProxy {
            private UninterpretedOptionProxy() {
            }
        }

        public /* synthetic */ Dsl(DescriptorProtos.FileOptions.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: renamed from: -getRepeatedExtension, reason: not valid java name */
        public final /* synthetic */ ExtensionList m448getRepeatedExtension(ExtensionLite extension) {
            h.g(extension, "extension");
            Object extension2 = this._builder.getExtension(extension);
            h.f(extension2, "getExtension(...)");
            return new ExtensionList(extension, (List) extension2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ DescriptorProtos.FileOptions _build() {
            MessageType messagetypeBuild = this._builder.build();
            h.f(messagetypeBuild, "build(...)");
            return (DescriptorProtos.FileOptions) messagetypeBuild;
        }

        public final /* synthetic */ void add(ExtensionList extensionList, Object value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            this._builder.addExtension(extensionList.getExtension(), value);
        }

        public final /* synthetic */ void addAll(ExtensionList extensionList, Iterable values) {
            h.g(extensionList, "<this>");
            h.g(values, "values");
            Iterator it = values.iterator();
            while (it.hasNext()) {
                add(extensionList, it.next());
            }
        }

        public final /* synthetic */ void addAllUninterpretedOption(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllUninterpretedOption(values);
        }

        public final /* synthetic */ void addUninterpretedOption(DslList dslList, DescriptorProtos.UninterpretedOption value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addUninterpretedOption(value);
        }

        public final /* synthetic */ void clear(ExtensionLite extension) {
            h.g(extension, "extension");
            this._builder.clearExtension(extension);
        }

        public final void clearCcEnableArenas() {
            this._builder.clearCcEnableArenas();
        }

        public final void clearCcGenericServices() {
            this._builder.clearCcGenericServices();
        }

        public final void clearCsharpNamespace() {
            this._builder.clearCsharpNamespace();
        }

        public final void clearDeprecated() {
            this._builder.clearDeprecated();
        }

        public final void clearFeatures() {
            this._builder.clearFeatures();
        }

        public final void clearGoPackage() {
            this._builder.clearGoPackage();
        }

        public final void clearJavaGenerateEqualsAndHash() {
            this._builder.clearJavaGenerateEqualsAndHash();
        }

        public final void clearJavaGenericServices() {
            this._builder.clearJavaGenericServices();
        }

        public final void clearJavaMultipleFiles() {
            this._builder.clearJavaMultipleFiles();
        }

        public final void clearJavaOuterClassname() {
            this._builder.clearJavaOuterClassname();
        }

        public final void clearJavaPackage() {
            this._builder.clearJavaPackage();
        }

        public final void clearJavaStringCheckUtf8() {
            this._builder.clearJavaStringCheckUtf8();
        }

        public final void clearObjcClassPrefix() {
            this._builder.clearObjcClassPrefix();
        }

        public final void clearOptimizeFor() {
            this._builder.clearOptimizeFor();
        }

        public final void clearPhpClassPrefix() {
            this._builder.clearPhpClassPrefix();
        }

        public final void clearPhpMetadataNamespace() {
            this._builder.clearPhpMetadataNamespace();
        }

        public final void clearPhpNamespace() {
            this._builder.clearPhpNamespace();
        }

        public final void clearPyGenericServices() {
            this._builder.clearPyGenericServices();
        }

        public final void clearRubyPackage() {
            this._builder.clearRubyPackage();
        }

        public final void clearSwiftPrefix() {
            this._builder.clearSwiftPrefix();
        }

        public final /* synthetic */ void clearUninterpretedOption(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearUninterpretedOption();
        }

        public final /* synthetic */ boolean contains(ExtensionLite extension) {
            h.g(extension, "extension");
            return this._builder.hasExtension(extension);
        }

        public final /* synthetic */ Object get(ExtensionLite extension) {
            h.g(extension, "extension");
            if (extension.isRepeated()) {
                Object obj = get(extension);
                h.e(obj, "null cannot be cast to non-null type T of com.google.protobuf.FileOptionsKt.Dsl.get");
                return obj;
            }
            Object extension2 = this._builder.getExtension(extension);
            h.d(extension2);
            return extension2;
        }

        public final boolean getCcEnableArenas() {
            return this._builder.getCcEnableArenas();
        }

        public final boolean getCcGenericServices() {
            return this._builder.getCcGenericServices();
        }

        public final String getCsharpNamespace() {
            String csharpNamespace = this._builder.getCsharpNamespace();
            h.f(csharpNamespace, "getCsharpNamespace(...)");
            return csharpNamespace;
        }

        public final boolean getDeprecated() {
            return this._builder.getDeprecated();
        }

        public final DescriptorProtos.FeatureSet getFeatures() {
            DescriptorProtos.FeatureSet features = this._builder.getFeatures();
            h.f(features, "getFeatures(...)");
            return features;
        }

        public final DescriptorProtos.FeatureSet getFeaturesOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return FileOptionsKtKt.getFeaturesOrNull(dsl._builder);
        }

        public final String getGoPackage() {
            String goPackage = this._builder.getGoPackage();
            h.f(goPackage, "getGoPackage(...)");
            return goPackage;
        }

        public final boolean getJavaGenerateEqualsAndHash() {
            return this._builder.getJavaGenerateEqualsAndHash();
        }

        public final boolean getJavaGenericServices() {
            return this._builder.getJavaGenericServices();
        }

        public final boolean getJavaMultipleFiles() {
            return this._builder.getJavaMultipleFiles();
        }

        public final String getJavaOuterClassname() {
            String javaOuterClassname = this._builder.getJavaOuterClassname();
            h.f(javaOuterClassname, "getJavaOuterClassname(...)");
            return javaOuterClassname;
        }

        public final String getJavaPackage() {
            String javaPackage = this._builder.getJavaPackage();
            h.f(javaPackage, "getJavaPackage(...)");
            return javaPackage;
        }

        public final boolean getJavaStringCheckUtf8() {
            return this._builder.getJavaStringCheckUtf8();
        }

        public final String getObjcClassPrefix() {
            String objcClassPrefix = this._builder.getObjcClassPrefix();
            h.f(objcClassPrefix, "getObjcClassPrefix(...)");
            return objcClassPrefix;
        }

        public final DescriptorProtos.FileOptions.OptimizeMode getOptimizeFor() {
            DescriptorProtos.FileOptions.OptimizeMode optimizeFor = this._builder.getOptimizeFor();
            h.f(optimizeFor, "getOptimizeFor(...)");
            return optimizeFor;
        }

        public final String getPhpClassPrefix() {
            String phpClassPrefix = this._builder.getPhpClassPrefix();
            h.f(phpClassPrefix, "getPhpClassPrefix(...)");
            return phpClassPrefix;
        }

        public final String getPhpMetadataNamespace() {
            String phpMetadataNamespace = this._builder.getPhpMetadataNamespace();
            h.f(phpMetadataNamespace, "getPhpMetadataNamespace(...)");
            return phpMetadataNamespace;
        }

        public final String getPhpNamespace() {
            String phpNamespace = this._builder.getPhpNamespace();
            h.f(phpNamespace, "getPhpNamespace(...)");
            return phpNamespace;
        }

        public final boolean getPyGenericServices() {
            return this._builder.getPyGenericServices();
        }

        public final String getRubyPackage() {
            String rubyPackage = this._builder.getRubyPackage();
            h.f(rubyPackage, "getRubyPackage(...)");
            return rubyPackage;
        }

        public final String getSwiftPrefix() {
            String swiftPrefix = this._builder.getSwiftPrefix();
            h.f(swiftPrefix, "getSwiftPrefix(...)");
            return swiftPrefix;
        }

        public final /* synthetic */ DslList getUninterpretedOption() {
            List<DescriptorProtos.UninterpretedOption> uninterpretedOptionList = this._builder.getUninterpretedOptionList();
            h.f(uninterpretedOptionList, "getUninterpretedOptionList(...)");
            return new DslList(uninterpretedOptionList);
        }

        public final boolean hasCcEnableArenas() {
            return this._builder.hasCcEnableArenas();
        }

        public final boolean hasCcGenericServices() {
            return this._builder.hasCcGenericServices();
        }

        public final boolean hasCsharpNamespace() {
            return this._builder.hasCsharpNamespace();
        }

        public final boolean hasDeprecated() {
            return this._builder.hasDeprecated();
        }

        public final boolean hasFeatures() {
            return this._builder.hasFeatures();
        }

        public final boolean hasGoPackage() {
            return this._builder.hasGoPackage();
        }

        public final boolean hasJavaGenerateEqualsAndHash() {
            return this._builder.hasJavaGenerateEqualsAndHash();
        }

        public final boolean hasJavaGenericServices() {
            return this._builder.hasJavaGenericServices();
        }

        public final boolean hasJavaMultipleFiles() {
            return this._builder.hasJavaMultipleFiles();
        }

        public final boolean hasJavaOuterClassname() {
            return this._builder.hasJavaOuterClassname();
        }

        public final boolean hasJavaPackage() {
            return this._builder.hasJavaPackage();
        }

        public final boolean hasJavaStringCheckUtf8() {
            return this._builder.hasJavaStringCheckUtf8();
        }

        public final boolean hasObjcClassPrefix() {
            return this._builder.hasObjcClassPrefix();
        }

        public final boolean hasOptimizeFor() {
            return this._builder.hasOptimizeFor();
        }

        public final boolean hasPhpClassPrefix() {
            return this._builder.hasPhpClassPrefix();
        }

        public final boolean hasPhpMetadataNamespace() {
            return this._builder.hasPhpMetadataNamespace();
        }

        public final boolean hasPhpNamespace() {
            return this._builder.hasPhpNamespace();
        }

        public final boolean hasPyGenericServices() {
            return this._builder.hasPyGenericServices();
        }

        public final boolean hasRubyPackage() {
            return this._builder.hasRubyPackage();
        }

        public final boolean hasSwiftPrefix() {
            return this._builder.hasSwiftPrefix();
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.FileOptions> extensionList, E value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            add(extensionList, value);
        }

        public final /* synthetic */ void plusAssignAllUninterpretedOption(DslList<DescriptorProtos.UninterpretedOption, UninterpretedOptionProxy> dslList, Iterable<DescriptorProtos.UninterpretedOption> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllUninterpretedOption(dslList, values);
        }

        public final /* synthetic */ void plusAssignUninterpretedOption(DslList<DescriptorProtos.UninterpretedOption, UninterpretedOptionProxy> dslList, DescriptorProtos.UninterpretedOption value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addUninterpretedOption(dslList, value);
        }

        public final /* synthetic */ <T extends Comparable<? super T>> void set(ExtensionLite<DescriptorProtos.FileOptions, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final void setCcEnableArenas(boolean z10) {
            this._builder.setCcEnableArenas(z10);
        }

        public final void setCcGenericServices(boolean z10) {
            this._builder.setCcGenericServices(z10);
        }

        public final void setCsharpNamespace(String value) {
            h.g(value, "value");
            this._builder.setCsharpNamespace(value);
        }

        public final void setDeprecated(boolean z10) {
            this._builder.setDeprecated(z10);
        }

        public final /* synthetic */ void setExtension(ExtensionLite extension, Object value) {
            h.g(extension, "extension");
            h.g(value, "value");
            this._builder.setExtension(extension, value);
        }

        public final void setFeatures(DescriptorProtos.FeatureSet value) {
            h.g(value, "value");
            this._builder.setFeatures(value);
        }

        public final void setGoPackage(String value) {
            h.g(value, "value");
            this._builder.setGoPackage(value);
        }

        public final void setJavaGenerateEqualsAndHash(boolean z10) {
            this._builder.setJavaGenerateEqualsAndHash(z10);
        }

        public final void setJavaGenericServices(boolean z10) {
            this._builder.setJavaGenericServices(z10);
        }

        public final void setJavaMultipleFiles(boolean z10) {
            this._builder.setJavaMultipleFiles(z10);
        }

        public final void setJavaOuterClassname(String value) {
            h.g(value, "value");
            this._builder.setJavaOuterClassname(value);
        }

        public final void setJavaPackage(String value) {
            h.g(value, "value");
            this._builder.setJavaPackage(value);
        }

        public final void setJavaStringCheckUtf8(boolean z10) {
            this._builder.setJavaStringCheckUtf8(z10);
        }

        public final void setObjcClassPrefix(String value) {
            h.g(value, "value");
            this._builder.setObjcClassPrefix(value);
        }

        public final void setOptimizeFor(DescriptorProtos.FileOptions.OptimizeMode value) {
            h.g(value, "value");
            this._builder.setOptimizeFor(value);
        }

        public final void setPhpClassPrefix(String value) {
            h.g(value, "value");
            this._builder.setPhpClassPrefix(value);
        }

        public final void setPhpMetadataNamespace(String value) {
            h.g(value, "value");
            this._builder.setPhpMetadataNamespace(value);
        }

        public final void setPhpNamespace(String value) {
            h.g(value, "value");
            this._builder.setPhpNamespace(value);
        }

        public final void setPyGenericServices(boolean z10) {
            this._builder.setPyGenericServices(z10);
        }

        public final void setRubyPackage(String value) {
            h.g(value, "value");
            this._builder.setRubyPackage(value);
        }

        public final void setSwiftPrefix(String value) {
            h.g(value, "value");
            this._builder.setSwiftPrefix(value);
        }

        public final /* synthetic */ void setUninterpretedOption(DslList dslList, int i3, DescriptorProtos.UninterpretedOption value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setUninterpretedOption(i3, value);
        }

        private Dsl(DescriptorProtos.FileOptions.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ void clear(ExtensionList<?, DescriptorProtos.FileOptions> extensionList) {
            h.g(extensionList, "<this>");
            clear(extensionList.getExtension());
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.FileOptions> extensionList, Iterable<? extends E> values) {
            h.g(extensionList, "<this>");
            h.g(values, "values");
            addAll(extensionList, values);
        }

        public final /* synthetic */ void set(ExtensionLite<DescriptorProtos.FileOptions, ByteString> extension, ByteString value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ <T extends MessageLite> void set(ExtensionLite<DescriptorProtos.FileOptions, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ void set(ExtensionList extensionList, int i3, Object value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            this._builder.setExtension(extensionList.getExtension(), i3, value);
        }

        public static /* synthetic */ void getJavaGenerateEqualsAndHash$annotations() {
        }
    }

    private FileOptionsKt() {
    }
}
