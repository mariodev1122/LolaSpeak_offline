package com.lolaspeak.lolaspeak.modules.speak.interactor;

import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner;
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview;
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SpeakInteractor.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor$requestPreviewImages$1", f = "SpeakInteractor.kt", i = {0}, l = {258}, m = "invokeSuspend", n = {"imagesToPreload"}, s = {"L$0"}, v = 1)
/* loaded from: classes5.dex */
final class SpeakInteractor$requestPreviewImages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SpeakInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeakInteractor$requestPreviewImages$1(SpeakInteractor speakInteractor, Continuation<? super SpeakInteractor$requestPreviewImages$1> continuation) {
        super(2, continuation);
        this.this$0 = speakInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeakInteractor$requestPreviewImages$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeakInteractor$requestPreviewImages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ReadingChatsNetworkingInput readingChatsNetworkingInput;
        List<String> list;
        SpeakPresenterInput speakPresenterInput;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            readingChatsNetworkingInput = this.this$0.readingChatsNetworking;
            this.L$0 = arrayList;
            this.label = 1;
            Object readingChats = readingChatsNetworkingInput.getReadingChats(this);
            if (readingChats == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = readingChats;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ReadingChatsResponse readingChatsResponse = (ReadingChatsResponse) obj;
        if (readingChatsResponse != null && !readingChatsResponse.getData().isEmpty()) {
            List<ReadingChatPartner> data = readingChatsResponse.getData();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                String cover = ((ReadingChatPartner) it.next()).getCover();
                if (cover != null) {
                    arrayList2.add(cover);
                }
            }
            ArrayList arrayList3 = arrayList2;
            List<ReadingChatPartner> data2 = readingChatsResponse.getData();
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it2 = data2.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList4, ((ReadingChatPartner) it2.next()).getChats());
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                String previewFirstFrame = ((ReadingChatPreview) it3.next()).getPreviewFirstFrame();
                if (previewFirstFrame != null) {
                    arrayList5.add(previewFirstFrame);
                }
            }
            list.addAll(CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList5));
        }
        if (!list.isEmpty()) {
            speakPresenterInput = this.this$0.presenter;
            speakPresenterInput.preloadPreviewImages(list);
        }
        return Unit.INSTANCE;
    }
}
