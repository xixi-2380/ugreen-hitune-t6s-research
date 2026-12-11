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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/google/protobuf/MessageOptionsKt;", "", "()V", "Dsl", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MessageOptionsKt {
    public static final MessageOptionsKt INSTANCE = new MessageOptionsKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 g2\u00020\u0001:\u0002ghB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ'\u0010\u001f\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010!\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001aH\u0087\n¢\u0006\u0004\b \u0010\u001eJ-\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\"H\u0007¢\u0006\u0004\b$\u0010%J.\u0010!\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\"H\u0087\n¢\u0006\u0004\b'\u0010%J0\u0010,\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001aH\u0087\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0007¢\u0006\u0004\b-\u0010.J.\u00103\u001a\u00028\u0000\"\b\b\u0000\u00100*\u00020\u00012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u000001H\u0086\u0002¢\u0006\u0004\b3\u00104J@\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000607\"\b\b\u0000\u00105*\u00020\u00012\u0018\u00102\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000601H\u0087\u0002¢\u0006\u0004\b8\u00109J\"\u0010:\u001a\u00020\f2\u0010\u00102\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u000301H\u0086\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010/\u001a\u00020\t2\u0010\u00102\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u000301¢\u0006\u0004\b/\u0010<J3\u0010=\u001a\u00020\t\"\b\b\u0000\u00100*\u00020\u00012\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000012\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0004\b=\u0010>J<\u0010,\u001a\u00020\t\"\u000e\b\u0000\u00100*\b\u0012\u0004\u0012\u00028\u00000?2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000012\u0006\u0010\u001c\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b,\u0010@J,\u0010,\u001a\u00020\t2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020A012\u0006\u0010\u001c\u001a\u00020AH\u0086\n¢\u0006\u0004\b,\u0010BJ6\u0010,\u001a\u00020\t\"\b\b\u0000\u00100*\u00020C2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000012\u0006\u0010\u001c\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b,\u0010DJ/\u0010\u001f\u001a\u00020\t\"\b\b\u0000\u00105*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006072\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010EJ2\u0010!\u001a\u00020\t\"\b\b\u0000\u00105*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006072\u0006\u0010\u001c\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b!\u0010EJ5\u0010&\u001a\u00020\t\"\b\b\u0000\u00105*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006072\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"¢\u0006\u0004\b&\u0010FJ8\u0010!\u001a\u00020\t\"\b\b\u0000\u00105*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006072\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0086\n¢\u0006\u0004\b!\u0010FJ:\u0010,\u001a\u00020\t\"\b\b\u0000\u00105*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006072\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001c\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b,\u0010GJ\u001e\u0010/\u001a\u00020\t*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000607H\u0086\b¢\u0006\u0004\b/\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR$\u0010M\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u000e\"\u0004\bK\u0010LR$\u0010P\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010\u000e\"\u0004\bO\u0010LR$\u0010S\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u000e\"\u0004\bR\u0010LR$\u0010V\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bT\u0010\u000e\"\u0004\bU\u0010LR*\u0010Z\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f8G@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\bY\u0010\u000b\u001a\u0004\bW\u0010\u000e\"\u0004\bX\u0010LR$\u0010`\u001a\u00020[2\u0006\u0010\u001c\u001a\u00020[8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0017\u0010c\u001a\u0004\u0018\u00010[*\u00020\u00008F¢\u0006\u0006\u001a\u0004\ba\u0010bR\u001d\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00198F¢\u0006\u0006\u001a\u0004\bd\u0010e¨\u0006i"}, d2 = {"Lcom/google/protobuf/MessageOptionsKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$MessageOptions$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$MessageOptions$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$MessageOptions;", "_build", "()Lcom/google/protobuf/DescriptorProtos$MessageOptions;", "Lkotlin/m;", "clearMessageSetWireFormat", "()V", "", "hasMessageSetWireFormat", "()Z", "clearNoStandardDescriptorAccessor", "hasNoStandardDescriptorAccessor", "clearDeprecated", "hasDeprecated", "clearMapEntry", "hasMapEntry", "clearDeprecatedLegacyJsonFieldConflicts", "hasDeprecatedLegacyJsonFieldConflicts", "clearFeatures", "hasFeatures", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;", "Lcom/google/protobuf/MessageOptionsKt$Dsl$UninterpretedOptionProxy;", TmpConstant.PROPERTY_VALUE, "addUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$UninterpretedOption;)V", TmpConstant.GROUP_OP_ADD, "plusAssignUninterpretedOption", "plusAssign", "", "values", "addAllUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllUninterpretedOption", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "setUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$UninterpretedOption;)V", TmpConstant.PROPERTY_IDENTIFIER_SET, "clearUninterpretedOption", "(Lcom/google/protobuf/kotlin/DslList;)V", "clear", "T", "Lcom/google/protobuf/ExtensionLite;", "extension", TmpConstant.PROPERTY_IDENTIFIER_GET, "(Lcom/google/protobuf/ExtensionLite;)Ljava/lang/Object;", "E", "", "Lcom/google/protobuf/kotlin/ExtensionList;", "-getRepeatedExtension", "(Lcom/google/protobuf/ExtensionLite;)Lcom/google/protobuf/kotlin/ExtensionList;", "contains", "(Lcom/google/protobuf/ExtensionLite;)Z", "(Lcom/google/protobuf/ExtensionLite;)V", "setExtension", "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Object;)V", "", "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Comparable;)V", "Lcom/google/protobuf/ByteString;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/ByteString;)V", "Lcom/google/protobuf/MessageLite;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/MessageLite;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Object;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Iterable;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;ILjava/lang/Object;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;)V", "Lcom/google/protobuf/DescriptorProtos$MessageOptions$Builder;", "getMessageSetWireFormat", "setMessageSetWireFormat", "(Z)V", "messageSetWireFormat", "getNoStandardDescriptorAccessor", "setNoStandardDescriptorAccessor", "noStandardDescriptorAccessor", "getDeprecated", "setDeprecated", "deprecated", "getMapEntry", "setMapEntry", "mapEntry", "getDeprecatedLegacyJsonFieldConflicts", "setDeprecatedLegacyJsonFieldConflicts", "getDeprecatedLegacyJsonFieldConflicts$annotations", "deprecatedLegacyJsonFieldConflicts", "Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "getFeatures", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "setFeatures", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet;)V", "features", "getFeaturesOrNull", "(Lcom/google/protobuf/MessageOptionsKt$Dsl;)Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "featuresOrNull", "getUninterpretedOption", "()Lcom/google/protobuf/kotlin/DslList;", "uninterpretedOption", "Companion", "UninterpretedOptionProxy", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DescriptorProtos.MessageOptions.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/MessageOptionsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/MessageOptionsKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$MessageOptions$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DescriptorProtos.MessageOptions.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/MessageOptionsKt$Dsl$UninterpretedOptionProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class UninterpretedOptionProxy extends DslProxy {
            private UninterpretedOptionProxy() {
            }
        }

        public /* synthetic */ Dsl(DescriptorProtos.MessageOptions.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: renamed from: -getRepeatedExtension, reason: not valid java name */
        public final /* synthetic */ ExtensionList m457getRepeatedExtension(ExtensionLite extension) {
            h.g(extension, "extension");
            Object extension2 = this._builder.getExtension(extension);
            h.f(extension2, "getExtension(...)");
            return new ExtensionList(extension, (List) extension2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ DescriptorProtos.MessageOptions _build() {
            MessageType messagetypeBuild = this._builder.build();
            h.f(messagetypeBuild, "build(...)");
            return (DescriptorProtos.MessageOptions) messagetypeBuild;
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

        public final void clearDeprecated() {
            this._builder.clearDeprecated();
        }

        public final void clearDeprecatedLegacyJsonFieldConflicts() {
            this._builder.clearDeprecatedLegacyJsonFieldConflicts();
        }

        public final void clearFeatures() {
            this._builder.clearFeatures();
        }

        public final void clearMapEntry() {
            this._builder.clearMapEntry();
        }

        public final void clearMessageSetWireFormat() {
            this._builder.clearMessageSetWireFormat();
        }

        public final void clearNoStandardDescriptorAccessor() {
            this._builder.clearNoStandardDescriptorAccessor();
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
                h.e(obj, "null cannot be cast to non-null type T of com.google.protobuf.MessageOptionsKt.Dsl.get");
                return obj;
            }
            Object extension2 = this._builder.getExtension(extension);
            h.d(extension2);
            return extension2;
        }

        public final boolean getDeprecated() {
            return this._builder.getDeprecated();
        }

        public final boolean getDeprecatedLegacyJsonFieldConflicts() {
            return this._builder.getDeprecatedLegacyJsonFieldConflicts();
        }

        public final DescriptorProtos.FeatureSet getFeatures() {
            DescriptorProtos.FeatureSet features = this._builder.getFeatures();
            h.f(features, "getFeatures(...)");
            return features;
        }

        public final DescriptorProtos.FeatureSet getFeaturesOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return MessageOptionsKtKt.getFeaturesOrNull(dsl._builder);
        }

        public final boolean getMapEntry() {
            return this._builder.getMapEntry();
        }

        public final boolean getMessageSetWireFormat() {
            return this._builder.getMessageSetWireFormat();
        }

        public final boolean getNoStandardDescriptorAccessor() {
            return this._builder.getNoStandardDescriptorAccessor();
        }

        public final /* synthetic */ DslList getUninterpretedOption() {
            List<DescriptorProtos.UninterpretedOption> uninterpretedOptionList = this._builder.getUninterpretedOptionList();
            h.f(uninterpretedOptionList, "getUninterpretedOptionList(...)");
            return new DslList(uninterpretedOptionList);
        }

        public final boolean hasDeprecated() {
            return this._builder.hasDeprecated();
        }

        public final boolean hasDeprecatedLegacyJsonFieldConflicts() {
            return this._builder.hasDeprecatedLegacyJsonFieldConflicts();
        }

        public final boolean hasFeatures() {
            return this._builder.hasFeatures();
        }

        public final boolean hasMapEntry() {
            return this._builder.hasMapEntry();
        }

        public final boolean hasMessageSetWireFormat() {
            return this._builder.hasMessageSetWireFormat();
        }

        public final boolean hasNoStandardDescriptorAccessor() {
            return this._builder.hasNoStandardDescriptorAccessor();
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.MessageOptions> extensionList, E value) {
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

        public final /* synthetic */ <T extends Comparable<? super T>> void set(ExtensionLite<DescriptorProtos.MessageOptions, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final void setDeprecated(boolean z10) {
            this._builder.setDeprecated(z10);
        }

        public final void setDeprecatedLegacyJsonFieldConflicts(boolean z10) {
            this._builder.setDeprecatedLegacyJsonFieldConflicts(z10);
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

        public final void setMapEntry(boolean z10) {
            this._builder.setMapEntry(z10);
        }

        public final void setMessageSetWireFormat(boolean z10) {
            this._builder.setMessageSetWireFormat(z10);
        }

        public final void setNoStandardDescriptorAccessor(boolean z10) {
            this._builder.setNoStandardDescriptorAccessor(z10);
        }

        public final /* synthetic */ void setUninterpretedOption(DslList dslList, int i3, DescriptorProtos.UninterpretedOption value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setUninterpretedOption(i3, value);
        }

        private Dsl(DescriptorProtos.MessageOptions.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ void clear(ExtensionList<?, DescriptorProtos.MessageOptions> extensionList) {
            h.g(extensionList, "<this>");
            clear(extensionList.getExtension());
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.MessageOptions> extensionList, Iterable<? extends E> values) {
            h.g(extensionList, "<this>");
            h.g(values, "values");
            addAll(extensionList, values);
        }

        public final /* synthetic */ void set(ExtensionLite<DescriptorProtos.MessageOptions, ByteString> extension, ByteString value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ <T extends MessageLite> void set(ExtensionLite<DescriptorProtos.MessageOptions, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ void set(ExtensionList extensionList, int i3, Object value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            this._builder.setExtension(extensionList.getExtension(), i3, value);
        }

        public static /* synthetic */ void getDeprecatedLegacyJsonFieldConflicts$annotations() {
        }
    }

    private MessageOptionsKt() {
    }
}
