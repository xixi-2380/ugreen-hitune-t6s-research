package io.mimi.proto.v1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/proto/v1/PersonalizationMetadataKt$Dsl;", "Lkotlin/m;", "block", "Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata;", "-initializepersonalizationMetadata", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata;", "personalizationMetadata", "copy", "(Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata;Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata;", "libprocessingschema_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PersonalizationMetadataKtKt {
    /* JADX INFO: renamed from: -initializepersonalizationMetadata, reason: not valid java name */
    public static final MimiProto.PersonalizationMetadata m524initializepersonalizationMetadata(Function1 block) {
        h.g(block, "block");
        PersonalizationMetadataKt.Dsl.Companion companion = PersonalizationMetadataKt.Dsl.INSTANCE;
        MimiProto.PersonalizationMetadata.Builder builderNewBuilder = MimiProto.PersonalizationMetadata.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        PersonalizationMetadataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.PersonalizationMetadata copy(MimiProto.PersonalizationMetadata personalizationMetadata, Function1 block) {
        h.g(personalizationMetadata, "<this>");
        h.g(block, "block");
        PersonalizationMetadataKt.Dsl.Companion companion = PersonalizationMetadataKt.Dsl.INSTANCE;
        MimiProto.PersonalizationMetadata.Builder builder = personalizationMetadata.toBuilder();
        h.f(builder, "this.toBuilder()");
        PersonalizationMetadataKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
