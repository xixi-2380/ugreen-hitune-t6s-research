package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/OneofDescriptorProtoKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$OneofDescriptorProto;", "-initializeoneofDescriptorProto", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$OneofDescriptorProto;", "oneofDescriptorProto", "copy", "(Lcom/google/protobuf/DescriptorProtos$OneofDescriptorProto;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$OneofDescriptorProto;", "Lcom/google/protobuf/DescriptorProtos$OneofDescriptorProtoOrBuilder;", "Lcom/google/protobuf/DescriptorProtos$OneofOptions;", "getOptionsOrNull", "(Lcom/google/protobuf/DescriptorProtos$OneofDescriptorProtoOrBuilder;)Lcom/google/protobuf/DescriptorProtos$OneofOptions;", "optionsOrNull", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class OneofDescriptorProtoKtKt {
    /* JADX INFO: renamed from: -initializeoneofDescriptorProto, reason: not valid java name */
    public static final DescriptorProtos.OneofDescriptorProto m464initializeoneofDescriptorProto(Function1 block) {
        h.g(block, "block");
        OneofDescriptorProtoKt.Dsl.Companion companion = OneofDescriptorProtoKt.Dsl.INSTANCE;
        DescriptorProtos.OneofDescriptorProto.Builder builderNewBuilder = DescriptorProtos.OneofDescriptorProto.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        OneofDescriptorProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.OneofDescriptorProto copy(DescriptorProtos.OneofDescriptorProto oneofDescriptorProto, Function1 block) {
        h.g(oneofDescriptorProto, "<this>");
        h.g(block, "block");
        OneofDescriptorProtoKt.Dsl.Companion companion = OneofDescriptorProtoKt.Dsl.INSTANCE;
        DescriptorProtos.OneofDescriptorProto.Builder builder = oneofDescriptorProto.toBuilder();
        h.f(builder, "toBuilder(...)");
        OneofDescriptorProtoKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.OneofOptions getOptionsOrNull(DescriptorProtos.OneofDescriptorProtoOrBuilder oneofDescriptorProtoOrBuilder) {
        h.g(oneofDescriptorProtoOrBuilder, "<this>");
        if (oneofDescriptorProtoOrBuilder.hasOptions()) {
            return oneofDescriptorProtoOrBuilder.getOptions();
        }
        return null;
    }
}
