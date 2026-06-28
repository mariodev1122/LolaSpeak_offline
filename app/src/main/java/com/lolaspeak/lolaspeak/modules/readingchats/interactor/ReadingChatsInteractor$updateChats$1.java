package com.lolaspeak.lolaspeak.modules.readingchats.interactor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem;
import com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ReadingChatsInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor$updateChats$1", f = "ReadingChatsInteractor.kt", i = {1, 1, 1}, l = {42, ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE}, m = "invokeSuspend", n = {"chatsResponse", "newCompletedNormalChatsCount", "newCompletedGuidedChatsCount"}, s = {"L$0", "I$0", "I$1"}, v = 1)
/* loaded from: classes5.dex */
final class ReadingChatsInteractor$updateChats$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ ReadingChatsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingChatsInteractor$updateChats$1(ReadingChatsInteractor readingChatsInteractor, Continuation<? super ReadingChatsInteractor$updateChats$1> continuation) {
        super(2, continuation);
        this.this$0 = readingChatsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReadingChatsInteractor$updateChats$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReadingChatsInteractor$updateChats$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0094, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor$updateChats$1.AnonymousClass1(r8.this$0, r1, r3, null), r8) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0035, code lost:
    
        if (r9 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r8 = r8.L$0
            com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse r8 = (com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9c
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L38
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r9 = r8.this$0
            com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput r9 = com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor.access$getNetworking$p(r9)
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r8.label = r3
            java.lang.Object r9 = r9.getReadingChats(r1)
            if (r9 != r0) goto L38
            goto L96
        L38:
            com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse r9 = (com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse) r9
            if (r9 == 0) goto L97
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r1 = r8.this$0
            java.util.List r4 = r9.getData()
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor.access$setReadingChatPartners$p(r1, r4)
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r1 = r8.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor.access$getSelectedPartnerId$p(r1)
            r4 = 0
            if (r1 != 0) goto L65
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r1 = r8.this$0
            java.util.List r5 = com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor.access$getReadingChatPartners$p(r1)
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner r5 = (com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner) r5
            if (r5 == 0) goto L61
            int r5 = r5.getId()
            goto L62
        L61:
            r5 = r4
        L62:
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor.access$setSelectedPartnerId$p(r1, r5)
        L65:
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r1 = r8.this$0
            int r1 = com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor.access$getCompletedChatsCount(r1, r4)
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r4 = r8.this$0
            int r3 = com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor.access$getCompletedChatsCount(r4, r3)
            kotlinx.coroutines.MainCoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor$updateChats$1$1 r5 = new com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor$updateChats$1$1
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r6 = r8.this$0
            r7 = 0
            r5.<init>(r6, r1, r3, r7)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r8.I$0 = r1
            r8.I$1 = r3
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r6)
            if (r8 != r0) goto L9c
        L96:
            return r0
        L97:
            com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor r8 = r8.this$0
            r8.close()
        L9c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor$updateChats$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: ReadingChatsInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor$updateChats$1$1", f = "ReadingChatsInteractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    /* renamed from: com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractor$updateChats$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $newCompletedGuidedChatsCount;
        final /* synthetic */ int $newCompletedNormalChatsCount;
        int label;
        final /* synthetic */ ReadingChatsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ReadingChatsInteractor readingChatsInteractor, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = readingChatsInteractor;
            this.$newCompletedNormalChatsCount = i;
            this.$newCompletedGuidedChatsCount = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$newCompletedNormalChatsCount, this.$newCompletedGuidedChatsCount, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ReadingChatsPresenterInput readingChatsPresenterInput;
            List<ChatPartnerItem> chatPartners;
            LocalStorageInput localStorageInput;
            int i;
            int i2;
            int i3;
            ReadingChatsPresenterInput readingChatsPresenterInput2;
            ReadingChatsPresenterInput readingChatsPresenterInput3;
            int i4;
            LocalStorageInput localStorageInput2;
            ReadingChatsPresenterInput readingChatsPresenterInput4;
            int i5;
            LocalStorageInput localStorageInput3;
            LocalStorageInput localStorageInput4;
            UserInput userInput;
            LocalStorageInput localStorageInput5;
            UserInput userInput2;
            ReadingChatsPresenterInput readingChatsPresenterInput5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                readingChatsPresenterInput = this.this$0.presenter;
                chatPartners = this.this$0.getChatPartners();
                readingChatsPresenterInput.presentChatPartners(chatPartners);
                this.this$0.showSelectedPartnerData(false);
                ReadingChatsInteractor readingChatsInteractor = this.this$0;
                localStorageInput = readingChatsInteractor.localStorage;
                ChatDifficulty selectedChatDifficulty = localStorageInput.getSelectedChatDifficulty();
                Intrinsics.checkNotNullExpressionValue(selectedChatDifficulty, "getSelectedChatDifficulty(...)");
                readingChatsInteractor.setSelectedChatDifficulty(selectedChatDifficulty, false);
                i = this.this$0.completedNormalChatsCount;
                if (i >= 0 && i < this.$newCompletedNormalChatsCount) {
                    localStorageInput4 = this.this$0.localStorage;
                    userInput = this.this$0.user;
                    if (!localStorageInput4.getChatDifficultyTooltipShown(userInput.getId())) {
                        localStorageInput5 = this.this$0.localStorage;
                        userInput2 = this.this$0.user;
                        localStorageInput5.setChatDifficultyTooltipShown(userInput2.getId(), true);
                        readingChatsPresenterInput5 = this.this$0.presenter;
                        readingChatsPresenterInput5.presentChatDifficultyTooltip();
                    }
                }
                i2 = this.this$0.completedGuidedChatsCount;
                if (i2 == 0 && this.$newCompletedGuidedChatsCount == 1) {
                    readingChatsPresenterInput4 = this.this$0.presenter;
                    FeedbackDialogKind feedbackDialogKind = FeedbackDialogKind.FEEDBACK_CHAT;
                    i5 = this.this$0.selectedChatId;
                    localStorageInput3 = this.this$0.localStorage;
                    readingChatsPresenterInput4.presentFeedbackModal(feedbackDialogKind, i5, localStorageInput3.getSelectedChatDifficulty().toString());
                }
                i3 = this.this$0.completedNormalChatsCount;
                if (i3 == 0 && this.$newCompletedNormalChatsCount == 1) {
                    readingChatsPresenterInput3 = this.this$0.presenter;
                    FeedbackDialogKind feedbackDialogKind2 = FeedbackDialogKind.FEEDBACK_CHAT;
                    i4 = this.this$0.selectedChatId;
                    localStorageInput2 = this.this$0.localStorage;
                    readingChatsPresenterInput3.presentFeedbackModal(feedbackDialogKind2, i4, localStorageInput2.getSelectedChatDifficulty().toString());
                }
                this.this$0.completedGuidedChatsCount = this.$newCompletedGuidedChatsCount;
                this.this$0.completedNormalChatsCount = this.$newCompletedNormalChatsCount;
                readingChatsPresenterInput2 = this.this$0.presenter;
                readingChatsPresenterInput2.presentLoaderState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
