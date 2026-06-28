package com.lolaspeak.lolaspeak.components;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NativeSpeakerPlayer.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$setTtsData$1", f = "NativeSpeakerPlayer.kt", i = {0, 1, 1}, l = {147, 152}, m = "invokeSuspend", n = {"ttsService", "ttsService", "ttsFile"}, s = {"L$0", "L$0", "L$1"}, v = 1)
/* loaded from: classes3.dex */
final class NativeSpeakerPlayer$setTtsData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $text;
    final /* synthetic */ String $voice;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NativeSpeakerPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NativeSpeakerPlayer$setTtsData$1(NativeSpeakerPlayer nativeSpeakerPlayer, String str, String str2, Continuation<? super NativeSpeakerPlayer$setTtsData$1> continuation) {
        super(2, continuation);
        this.this$0 = nativeSpeakerPlayer;
        this.$text = str;
        this.$voice = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeSpeakerPlayer$setTtsData$1(this.this$0, this.$text, this.$voice, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NativeSpeakerPlayer$setTtsData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x009f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$setTtsData$1.AnonymousClass1(r7.this$0, null), r7) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r7.L$1
            java.io.File r0 = (java.io.File) r0
            java.lang.Object r7 = r7.L$0
            com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService r7 = (com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> La2
            goto La2
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            java.lang.Object r1 = r7.L$0
            com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService r1 = (com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService) r1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> La2
            goto L5c
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer r8 = r7.this$0     // Catch: java.lang.Exception -> La2
            android.content.Context r8 = r8.getContext()     // Catch: java.lang.Exception -> La2
            if (r8 == 0) goto La2
            com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService r1 = new com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService     // Catch: java.lang.Exception -> La2
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference     // Catch: java.lang.Exception -> La2
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer r4 = r7.this$0     // Catch: java.lang.Exception -> La2
            android.content.Context r4 = r4.getContext()     // Catch: java.lang.Exception -> La2
            r8.<init>(r4)     // Catch: java.lang.Exception -> La2
            r1.<init>(r8)     // Catch: java.lang.Exception -> La2
            java.lang.String r8 = r7.$text     // Catch: java.lang.Exception -> La2
            java.lang.String r4 = r7.$voice     // Catch: java.lang.Exception -> La2
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> La2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> La2
            r7.L$0 = r6     // Catch: java.lang.Exception -> La2
            r7.label = r3     // Catch: java.lang.Exception -> La2
            java.lang.Object r8 = r1.getAudioFile(r8, r4, r5)     // Catch: java.lang.Exception -> La2
            if (r8 != r0) goto L5c
            goto La1
        L5c:
            java.io.File r8 = (java.io.File) r8     // Catch: java.lang.Exception -> La2
            if (r8 != 0) goto L63
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> La2
            return r7
        L63:
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer r3 = r7.this$0     // Catch: java.lang.Exception -> La2
            byte[] r4 = kotlin.io.FilesKt.readBytes(r8)     // Catch: java.lang.Exception -> La2
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer.access$setAudioBytes$p(r3, r4)     // Catch: java.lang.Exception -> La2
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer r3 = r7.this$0     // Catch: java.lang.Exception -> La2
            java.lang.String r4 = r8.getAbsolutePath()     // Catch: java.lang.Exception -> La2
            java.lang.String r5 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> La2
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer.access$setLocalAudioPath$p(r3, r4)     // Catch: java.lang.Exception -> La2
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> La2
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3     // Catch: java.lang.Exception -> La2
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$setTtsData$1$1 r4 = new com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$setTtsData$1$1     // Catch: java.lang.Exception -> La2
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer r5 = r7.this$0     // Catch: java.lang.Exception -> La2
            r6 = 0
            r4.<init>(r5, r6)     // Catch: java.lang.Exception -> La2
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Exception -> La2
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> La2
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> La2
            r7.L$0 = r1     // Catch: java.lang.Exception -> La2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> La2
            r7.L$1 = r8     // Catch: java.lang.Exception -> La2
            r7.label = r2     // Catch: java.lang.Exception -> La2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r5)     // Catch: java.lang.Exception -> La2
            if (r7 != r0) goto La2
        La1:
            return r0
        La2:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$setTtsData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: NativeSpeakerPlayer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$setTtsData$1$1", f = "NativeSpeakerPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$setTtsData$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NativeSpeakerPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NativeSpeakerPlayer nativeSpeakerPlayer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = nativeSpeakerPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.onAudioReady();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
