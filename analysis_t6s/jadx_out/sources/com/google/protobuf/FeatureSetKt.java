package com.google.protobuf;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.protobuf.kotlin.ExtensionList;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/google/protobuf/FeatureSetKt;", "", "()V", "Dsl", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FeatureSetKt {
    public static final FeatureSetKt INSTANCE = new FeatureSetKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001iB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ.\u0010\u001e\u001a\u00028\u0000\"\b\b\u0000\u0010\u001b*\u00020\u00012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u001cH\u0086\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\"\"\b\b\u0000\u0010 *\u00020\u00012\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!0\u001cH\u0087\u0002¢\u0006\u0004\b#\u0010$J\"\u0010%\u001a\u00020\f2\u0010\u0010\u001d\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u001cH\u0086\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\t2\u0010\u0010\u001d\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u001c¢\u0006\u0004\b'\u0010(J3\u0010*\u001a\u00020\t\"\b\b\u0000\u0010\u001b*\u00020\u00012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b*\u0010+J<\u0010-\u001a\u00020\t\"\u000e\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u00028\u00000,2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010)\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b-\u0010.J,\u0010-\u001a\u00020\t2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020/0\u001c2\u0006\u0010)\u001a\u00020/H\u0086\n¢\u0006\u0004\b-\u00100J6\u0010-\u001a\u00020\t\"\b\b\u0000\u0010\u001b*\u0002012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010)\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b-\u00102J/\u00103\u001a\u00020\t\"\b\b\u0000\u0010 *\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b3\u00104J2\u00105\u001a\u00020\t\"\b\b\u0000\u0010 *\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010)\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b5\u00104J5\u00108\u001a\u00020\t\"\b\b\u0000\u0010 *\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\"2\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006¢\u0006\u0004\b8\u00109J8\u00105\u001a\u00020\t\"\b\b\u0000\u0010 *\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\"2\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0086\n¢\u0006\u0004\b5\u00109J:\u0010-\u001a\u00020\t\"\b\b\u0000\u0010 *\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010;\u001a\u00020:2\u0006\u0010)\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b-\u0010<J\u001e\u0010'\u001a\u00020\t*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00060\"H\u0086\b¢\u0006\u0004\b'\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>R$\u0010D\u001a\u00020?2\u0006\u0010)\u001a\u00020?8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010J\u001a\u00020E2\u0006\u0010)\u001a\u00020E8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010P\u001a\u00020K2\u0006\u0010)\u001a\u00020K8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010V\u001a\u00020Q2\u0006\u0010)\u001a\u00020Q8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\\\u001a\u00020W2\u0006\u0010)\u001a\u00020W8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010b\u001a\u00020]2\u0006\u0010)\u001a\u00020]8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010h\u001a\u00020c2\u0006\u0010)\u001a\u00020c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lcom/google/protobuf/FeatureSetKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "_build", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "Lkotlin/m;", "clearFieldPresence", "()V", "", "hasFieldPresence", "()Z", "clearEnumType", "hasEnumType", "clearRepeatedFieldEncoding", "hasRepeatedFieldEncoding", "clearUtf8Validation", "hasUtf8Validation", "clearMessageEncoding", "hasMessageEncoding", "clearJsonFormat", "hasJsonFormat", "clearEnforceNamingStyle", "hasEnforceNamingStyle", "T", "Lcom/google/protobuf/ExtensionLite;", "extension", TmpConstant.PROPERTY_IDENTIFIER_GET, "(Lcom/google/protobuf/ExtensionLite;)Ljava/lang/Object;", "E", "", "Lcom/google/protobuf/kotlin/ExtensionList;", "-getRepeatedExtension", "(Lcom/google/protobuf/ExtensionLite;)Lcom/google/protobuf/kotlin/ExtensionList;", "contains", "(Lcom/google/protobuf/ExtensionLite;)Z", "clear", "(Lcom/google/protobuf/ExtensionLite;)V", TmpConstant.PROPERTY_VALUE, "setExtension", "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Object;)V", "", TmpConstant.PROPERTY_IDENTIFIER_SET, "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Comparable;)V", "Lcom/google/protobuf/ByteString;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/ByteString;)V", "Lcom/google/protobuf/MessageLite;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/MessageLite;)V", TmpConstant.GROUP_OP_ADD, "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Object;)V", "plusAssign", "", "values", "addAll", "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Iterable;)V", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "(Lcom/google/protobuf/kotlin/ExtensionList;ILjava/lang/Object;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;)V", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$Builder;", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$FieldPresence;", "getFieldPresence", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet$FieldPresence;", "setFieldPresence", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$FieldPresence;)V", "fieldPresence", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$EnumType;", "getEnumType", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet$EnumType;", "setEnumType", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$EnumType;)V", "enumType", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$RepeatedFieldEncoding;", "getRepeatedFieldEncoding", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet$RepeatedFieldEncoding;", "setRepeatedFieldEncoding", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$RepeatedFieldEncoding;)V", "repeatedFieldEncoding", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$Utf8Validation;", "getUtf8Validation", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet$Utf8Validation;", "setUtf8Validation", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$Utf8Validation;)V", "utf8Validation", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$MessageEncoding;", "getMessageEncoding", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet$MessageEncoding;", "setMessageEncoding", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$MessageEncoding;)V", "messageEncoding", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$JsonFormat;", "getJsonFormat", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet$JsonFormat;", "setJsonFormat", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$JsonFormat;)V", "jsonFormat", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$EnforceNamingStyle;", "getEnforceNamingStyle", "()Lcom/google/protobuf/DescriptorProtos$FeatureSet$EnforceNamingStyle;", "setEnforceNamingStyle", "(Lcom/google/protobuf/DescriptorProtos$FeatureSet$EnforceNamingStyle;)V", "enforceNamingStyle", "Companion", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DescriptorProtos.FeatureSet.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/FeatureSetKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FeatureSetKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$FeatureSet$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DescriptorProtos.FeatureSet.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(DescriptorProtos.FeatureSet.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: renamed from: -getRepeatedExtension, reason: not valid java name */
        public final /* synthetic */ ExtensionList m435getRepeatedExtension(ExtensionLite extension) {
            h.g(extension, "extension");
            Object extension2 = this._builder.getExtension(extension);
            h.f(extension2, "getExtension(...)");
            return new ExtensionList(extension, (List) extension2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ DescriptorProtos.FeatureSet _build() {
            MessageType messagetypeBuild = this._builder.build();
            h.f(messagetypeBuild, "build(...)");
            return (DescriptorProtos.FeatureSet) messagetypeBuild;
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

        public final /* synthetic */ void clear(ExtensionLite extension) {
            h.g(extension, "extension");
            this._builder.clearExtension(extension);
        }

        public final void clearEnforceNamingStyle() {
            this._builder.clearEnforceNamingStyle();
        }

        public final void clearEnumType() {
            this._builder.clearEnumType();
        }

        public final void clearFieldPresence() {
            this._builder.clearFieldPresence();
        }

        public final void clearJsonFormat() {
            this._builder.clearJsonFormat();
        }

        public final void clearMessageEncoding() {
            this._builder.clearMessageEncoding();
        }

        public final void clearRepeatedFieldEncoding() {
            this._builder.clearRepeatedFieldEncoding();
        }

        public final void clearUtf8Validation() {
            this._builder.clearUtf8Validation();
        }

        public final /* synthetic */ boolean contains(ExtensionLite extension) {
            h.g(extension, "extension");
            return this._builder.hasExtension(extension);
        }

        public final /* synthetic */ Object get(ExtensionLite extension) {
            h.g(extension, "extension");
            if (extension.isRepeated()) {
                Object obj = get(extension);
                h.e(obj, "null cannot be cast to non-null type T of com.google.protobuf.FeatureSetKt.Dsl.get");
                return obj;
            }
            Object extension2 = this._builder.getExtension(extension);
            h.d(extension2);
            return extension2;
        }

        public final DescriptorProtos.FeatureSet.EnforceNamingStyle getEnforceNamingStyle() {
            DescriptorProtos.FeatureSet.EnforceNamingStyle enforceNamingStyle = this._builder.getEnforceNamingStyle();
            h.f(enforceNamingStyle, "getEnforceNamingStyle(...)");
            return enforceNamingStyle;
        }

        public final DescriptorProtos.FeatureSet.EnumType getEnumType() {
            DescriptorProtos.FeatureSet.EnumType enumType = this._builder.getEnumType();
            h.f(enumType, "getEnumType(...)");
            return enumType;
        }

        public final DescriptorProtos.FeatureSet.FieldPresence getFieldPresence() {
            DescriptorProtos.FeatureSet.FieldPresence fieldPresence = this._builder.getFieldPresence();
            h.f(fieldPresence, "getFieldPresence(...)");
            return fieldPresence;
        }

        public final DescriptorProtos.FeatureSet.JsonFormat getJsonFormat() {
            DescriptorProtos.FeatureSet.JsonFormat jsonFormat = this._builder.getJsonFormat();
            h.f(jsonFormat, "getJsonFormat(...)");
            return jsonFormat;
        }

        public final DescriptorProtos.FeatureSet.MessageEncoding getMessageEncoding() {
            DescriptorProtos.FeatureSet.MessageEncoding messageEncoding = this._builder.getMessageEncoding();
            h.f(messageEncoding, "getMessageEncoding(...)");
            return messageEncoding;
        }

        public final DescriptorProtos.FeatureSet.RepeatedFieldEncoding getRepeatedFieldEncoding() {
            DescriptorProtos.FeatureSet.RepeatedFieldEncoding repeatedFieldEncoding = this._builder.getRepeatedFieldEncoding();
            h.f(repeatedFieldEncoding, "getRepeatedFieldEncoding(...)");
            return repeatedFieldEncoding;
        }

        public final DescriptorProtos.FeatureSet.Utf8Validation getUtf8Validation() {
            DescriptorProtos.FeatureSet.Utf8Validation utf8Validation = this._builder.getUtf8Validation();
            h.f(utf8Validation, "getUtf8Validation(...)");
            return utf8Validation;
        }

        public final boolean hasEnforceNamingStyle() {
            return this._builder.hasEnforceNamingStyle();
        }

        public final boolean hasEnumType() {
            return this._builder.hasEnumType();
        }

        public final boolean hasFieldPresence() {
            return this._builder.hasFieldPresence();
        }

        public final boolean hasJsonFormat() {
            return this._builder.hasJsonFormat();
        }

        public final boolean hasMessageEncoding() {
            return this._builder.hasMessageEncoding();
        }

        public final boolean hasRepeatedFieldEncoding() {
            return this._builder.hasRepeatedFieldEncoding();
        }

        public final boolean hasUtf8Validation() {
            return this._builder.hasUtf8Validation();
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.FeatureSet> extensionList, E value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            add(extensionList, value);
        }

        public final /* synthetic */ <T extends Comparable<? super T>> void set(ExtensionLite<DescriptorProtos.FeatureSet, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final void setEnforceNamingStyle(DescriptorProtos.FeatureSet.EnforceNamingStyle value) {
            h.g(value, "value");
            this._builder.setEnforceNamingStyle(value);
        }

        public final void setEnumType(DescriptorProtos.FeatureSet.EnumType value) {
            h.g(value, "value");
            this._builder.setEnumType(value);
        }

        public final /* synthetic */ void setExtension(ExtensionLite extension, Object value) {
            h.g(extension, "extension");
            h.g(value, "value");
            this._builder.setExtension(extension, value);
        }

        public final void setFieldPresence(DescriptorProtos.FeatureSet.FieldPresence value) {
            h.g(value, "value");
            this._builder.setFieldPresence(value);
        }

        public final void setJsonFormat(DescriptorProtos.FeatureSet.JsonFormat value) {
            h.g(value, "value");
            this._builder.setJsonFormat(value);
        }

        public final void setMessageEncoding(DescriptorProtos.FeatureSet.MessageEncoding value) {
            h.g(value, "value");
            this._builder.setMessageEncoding(value);
        }

        public final void setRepeatedFieldEncoding(DescriptorProtos.FeatureSet.RepeatedFieldEncoding value) {
            h.g(value, "value");
            this._builder.setRepeatedFieldEncoding(value);
        }

        public final void setUtf8Validation(DescriptorProtos.FeatureSet.Utf8Validation value) {
            h.g(value, "value");
            this._builder.setUtf8Validation(value);
        }

        private Dsl(DescriptorProtos.FeatureSet.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ void clear(ExtensionList<?, DescriptorProtos.FeatureSet> extensionList) {
            h.g(extensionList, "<this>");
            clear(extensionList.getExtension());
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.FeatureSet> extensionList, Iterable<? extends E> values) {
            h.g(extensionList, "<this>");
            h.g(values, "values");
            addAll(extensionList, values);
        }

        public final /* synthetic */ void set(ExtensionLite<DescriptorProtos.FeatureSet, ByteString> extension, ByteString value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ <T extends MessageLite> void set(ExtensionLite<DescriptorProtos.FeatureSet, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ void set(ExtensionList extensionList, int i3, Object value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            this._builder.setExtension(extensionList.getExtension(), i3, value);
        }
    }

    private FeatureSetKt() {
    }
}
