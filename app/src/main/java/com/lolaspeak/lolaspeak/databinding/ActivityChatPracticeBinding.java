package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ImageViewProgressComponent;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView;

/* loaded from: classes3.dex */
public final class ActivityChatPracticeBinding implements ViewBinding {
    public final ConstraintLayout bottomPanelView;
    public final Space bottomPanelViewSpacer;
    public final RecyclerView chatRecyclerView;
    public final ImageButton closeButton;
    public final Button continueButton;
    public final ConstraintLayout continueView;
    public final ImageView fire;
    public final ConstraintLayout headerView;
    public final ImageButton issueButton;
    public final LinearLayout loader;
    public final LottieAnimationView partnerIsMessagingAnimation;
    public final TextView partnerIsMessagingTextView;
    public final LinearLayout partnerIsMessagingView;
    private final ConstraintLayout rootView;
    public final SegmentedProgressBar segmentedProgressBar;
    public final ImageButton showAudioOnlyButton;
    public final Button startOverButton;
    public final TaskCompletedNotificationView taskCompletedNotificationView;
    public final ImageViewProgressComponent tasksProgressComponent;
    public final TextView titleLabel;
    public final FrameLayout userAnswerInProgressOverlay;
    public final ChatUserInputControlsViewBinding userInputControlsView;

    private ActivityChatPracticeBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Space space, RecyclerView recyclerView, ImageButton imageButton, Button button, ConstraintLayout constraintLayout3, ImageView imageView, ConstraintLayout constraintLayout4, ImageButton imageButton2, LinearLayout linearLayout, LottieAnimationView lottieAnimationView, TextView textView, LinearLayout linearLayout2, SegmentedProgressBar segmentedProgressBar, ImageButton imageButton3, Button button2, TaskCompletedNotificationView taskCompletedNotificationView, ImageViewProgressComponent imageViewProgressComponent, TextView textView2, FrameLayout frameLayout, ChatUserInputControlsViewBinding chatUserInputControlsViewBinding) {
        this.rootView = constraintLayout;
        this.bottomPanelView = constraintLayout2;
        this.bottomPanelViewSpacer = space;
        this.chatRecyclerView = recyclerView;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.continueView = constraintLayout3;
        this.fire = imageView;
        this.headerView = constraintLayout4;
        this.issueButton = imageButton2;
        this.loader = linearLayout;
        this.partnerIsMessagingAnimation = lottieAnimationView;
        this.partnerIsMessagingTextView = textView;
        this.partnerIsMessagingView = linearLayout2;
        this.segmentedProgressBar = segmentedProgressBar;
        this.showAudioOnlyButton = imageButton3;
        this.startOverButton = button2;
        this.taskCompletedNotificationView = taskCompletedNotificationView;
        this.tasksProgressComponent = imageViewProgressComponent;
        this.titleLabel = textView2;
        this.userAnswerInProgressOverlay = frameLayout;
        this.userInputControlsView = chatUserInputControlsViewBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityChatPracticeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityChatPracticeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_chat_practice, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityChatPracticeBinding bind(View view) {
        View findChildViewById;
        int i = R.id.bottomPanelView;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.bottomPanelViewSpacer;
            Space space = (Space) ViewBindings.findChildViewById(view, i);
            if (space != null) {
                i = R.id.chatRecyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.closeButton;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton != null) {
                        i = R.id.continueButton;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.continueView;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout2 != null) {
                                i = R.id.fire;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.headerView;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (constraintLayout3 != null) {
                                        i = R.id.issueButton;
                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton2 != null) {
                                            i = R.id.loader;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.partnerIsMessagingAnimation;
                                                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                if (lottieAnimationView != null) {
                                                    i = R.id.partnerIsMessagingTextView;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView != null) {
                                                        i = R.id.partnerIsMessagingView;
                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout2 != null) {
                                                            i = R.id.segmentedProgressBar;
                                                            SegmentedProgressBar segmentedProgressBar = (SegmentedProgressBar) ViewBindings.findChildViewById(view, i);
                                                            if (segmentedProgressBar != null) {
                                                                i = R.id.showAudioOnlyButton;
                                                                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton3 != null) {
                                                                    i = R.id.startOverButton;
                                                                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                                                    if (button2 != null) {
                                                                        i = R.id.taskCompletedNotificationView;
                                                                        TaskCompletedNotificationView taskCompletedNotificationView = (TaskCompletedNotificationView) ViewBindings.findChildViewById(view, i);
                                                                        if (taskCompletedNotificationView != null) {
                                                                            i = R.id.tasksProgressComponent;
                                                                            ImageViewProgressComponent imageViewProgressComponent = (ImageViewProgressComponent) ViewBindings.findChildViewById(view, i);
                                                                            if (imageViewProgressComponent != null) {
                                                                                i = R.id.titleLabel;
                                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView2 != null) {
                                                                                    i = R.id.userAnswerInProgressOverlay;
                                                                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.userInputControlsView))) != null) {
                                                                                        return new ActivityChatPracticeBinding((ConstraintLayout) view, constraintLayout, space, recyclerView, imageButton, button, constraintLayout2, imageView, constraintLayout3, imageButton2, linearLayout, lottieAnimationView, textView, linearLayout2, segmentedProgressBar, imageButton3, button2, taskCompletedNotificationView, imageViewProgressComponent, textView2, frameLayout, ChatUserInputControlsViewBinding.bind(findChildViewById));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
