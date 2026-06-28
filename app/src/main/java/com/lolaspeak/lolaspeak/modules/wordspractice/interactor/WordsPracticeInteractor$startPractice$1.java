package com.lolaspeak.lolaspeak.modules.wordspractice.interactor;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WordsPracticeInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor$startPractice$1", f = "WordsPracticeInteractor.kt", i = {0, 0, 0}, l = {245}, m = "invokeSuspend", n = {"typeForAnalytics", "topicId", "wordsStartSource"}, s = {"L$0", "L$1", "L$2"}, v = 1)
/* loaded from: classes5.dex */
final class WordsPracticeInteractor$startPractice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WordsPracticeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsPracticeInteractor$startPractice$1(WordsPracticeInteractor wordsPracticeInteractor, Continuation<? super WordsPracticeInteractor$startPractice$1> continuation) {
        super(2, continuation);
        this.this$0 = wordsPracticeInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WordsPracticeInteractor$startPractice$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WordsPracticeInteractor$startPractice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String journeyWordsTypeForAnalytics;
        int i;
        MixpanelAnalyticsInput mixpanelAnalyticsInput;
        String str;
        int i2;
        Source source;
        int i3;
        Integer num;
        Source source2;
        int i4;
        WordsCollectionKind wordsCollectionKind;
        WordsCollectionKind wordsCollectionKind2;
        WordsCollectionKind wordsCollectionKind3;
        WordsStartSource wordsStartSource;
        InternalAnalyticsV2Input internalAnalyticsV2Input;
        String str2;
        int i5;
        MixpanelAnalyticsInput mixpanelAnalyticsInput2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            journeyWordsTypeForAnalytics = this.this$0.getJourneyWordsTypeForAnalytics();
            i = this.this$0.grammarTopicId;
            if (i != 0) {
                mixpanelAnalyticsInput2 = this.this$0.mixpanelAnalytics;
                mixpanelAnalyticsInput2.GRAMMAR_START_EXERCISES();
            } else {
                mixpanelAnalyticsInput = this.this$0.mixpanelAnalytics;
                str = this.this$0.difficulty;
                i2 = this.this$0.wordsCount;
                source = this.this$0.source;
                mixpanelAnalyticsInput.WORDS_START_DAILY_PRACTICE(str, i2, source, journeyWordsTypeForAnalytics);
            }
            i3 = this.this$0.packId;
            if (i3 != 0) {
                i5 = this.this$0.packId;
                num = Boxing.boxInt(i5);
            } else {
                num = null;
            }
            source2 = this.this$0.source;
            if (source2 != Source.JOURNEY) {
                i4 = this.this$0.grammarTopicId;
                if (i4 == 0) {
                    wordsCollectionKind = this.this$0.wordsCollectionKind;
                    if (wordsCollectionKind != WordsCollectionKind.PACKS) {
                        wordsCollectionKind2 = this.this$0.wordsCollectionKind;
                        if (wordsCollectionKind2 != WordsCollectionKind.IN_PROGRESS) {
                            wordsCollectionKind3 = this.this$0.wordsCollectionKind;
                            if (wordsCollectionKind3 == WordsCollectionKind.COMPLETED) {
                                wordsStartSource = WordsStartSource.LEARNED;
                            } else {
                                wordsStartSource = WordsStartSource.NEW;
                            }
                        } else {
                            wordsStartSource = WordsStartSource.IN_PROGRESS;
                        }
                    } else {
                        wordsStartSource = WordsStartSource.TOPIC;
                    }
                } else {
                    wordsStartSource = WordsStartSource.GRAMMAR;
                }
            } else {
                wordsStartSource = WordsStartSource.JOURNEY;
            }
            internalAnalyticsV2Input = this.this$0.internalAnalyticsV2;
            str2 = this.this$0.practiceSessionId;
            this.L$0 = SpillingKt.nullOutSpilledVariable(journeyWordsTypeForAnalytics);
            this.L$1 = SpillingKt.nullOutSpilledVariable(num);
            this.L$2 = SpillingKt.nullOutSpilledVariable(wordsStartSource);
            this.label = 1;
            if (internalAnalyticsV2Input.wordsStart(wordsStartSource, str2, num, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
