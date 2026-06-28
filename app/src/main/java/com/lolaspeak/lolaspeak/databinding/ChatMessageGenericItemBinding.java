package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.MaskableFrameLayout;
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer;

/* loaded from: classes3.dex */
public final class ChatMessageGenericItemBinding implements ViewBinding {
    public final ImageView closeButton;
    public final ImageButton favoritesButton;
    public final ImageButton grammarButton;
    public final ImageView maskedCoverImage;
    public final MaskableFrameLayout maskedCoverImageContainer;
    public final RoundMediaPlayer mediaPlayer;
    public final ConstraintLayout mediaPlayerContainer;
    public final TextView messageTextView;
    public final LottieAnimationView messageWaveAnimation;
    public final FrameLayout messageWaveContainer;
    public final ImageView messageWaveImage;
    public final LottieAnimationView playMediaAnimation;
    public final LinearLayout playMediaButton;
    public final ImageView playMediaImage;
    private final ConstraintLayout rootView;
    public final ImageView speedButton;
    public final LinearLayout subtitlesContainer;
    public final TextView subtitlesView1;
    public final TextView subtitlesView2;
    public final ConstraintLayout textMessageButtonsContainer;
    public final ConstraintLayout textMessageContainer;
    public final PronunciationTranscriptionView transcriptionView;
    public final LottieAnimationView translateAnimation;
    public final FrameLayout translateButton;
    public final ImageView translateImage;
    public final TextView translationTextView;

    private ChatMessageGenericItemBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageButton imageButton, ImageButton imageButton2, ImageView imageView2, MaskableFrameLayout maskableFrameLayout, RoundMediaPlayer roundMediaPlayer, ConstraintLayout constraintLayout2, TextView textView, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, ImageView imageView3, LottieAnimationView lottieAnimationView2, LinearLayout linearLayout, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout2, TextView textView2, TextView textView3, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, PronunciationTranscriptionView pronunciationTranscriptionView, LottieAnimationView lottieAnimationView3, FrameLayout frameLayout2, ImageView imageView6, TextView textView4) {
        this.rootView = constraintLayout;
        this.closeButton = imageView;
        this.favoritesButton = imageButton;
        this.grammarButton = imageButton2;
        this.maskedCoverImage = imageView2;
        this.maskedCoverImageContainer = maskableFrameLayout;
        this.mediaPlayer = roundMediaPlayer;
        this.mediaPlayerContainer = constraintLayout2;
        this.messageTextView = textView;
        this.messageWaveAnimation = lottieAnimationView;
        this.messageWaveContainer = frameLayout;
        this.messageWaveImage = imageView3;
        this.playMediaAnimation = lottieAnimationView2;
        this.playMediaButton = linearLayout;
        this.playMediaImage = imageView4;
        this.speedButton = imageView5;
        this.subtitlesContainer = linearLayout2;
        this.subtitlesView1 = textView2;
        this.subtitlesView2 = textView3;
        this.textMessageButtonsContainer = constraintLayout3;
        this.textMessageContainer = constraintLayout4;
        this.transcriptionView = pronunciationTranscriptionView;
        this.translateAnimation = lottieAnimationView3;
        this.translateButton = frameLayout2;
        this.translateImage = imageView6;
        this.translationTextView = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ChatMessageGenericItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ChatMessageGenericItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.chat_message_generic_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ChatMessageGenericItemBinding bind(View view) {
        int i = R.id.closeButton;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.favoritesButton;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.grammarButton;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.maskedCoverImage;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.maskedCoverImageContainer;
                        MaskableFrameLayout maskableFrameLayout = (MaskableFrameLayout) ViewBindings.findChildViewById(view, i);
                        if (maskableFrameLayout != null) {
                            i = R.id.mediaPlayer;
                            RoundMediaPlayer roundMediaPlayer = (RoundMediaPlayer) ViewBindings.findChildViewById(view, i);
                            if (roundMediaPlayer != null) {
                                i = R.id.mediaPlayerContainer;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout != null) {
                                    i = R.id.messageTextView;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.messageWaveAnimation;
                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                        if (lottieAnimationView != null) {
                                            i = R.id.messageWaveContainer;
                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                            if (frameLayout != null) {
                                                i = R.id.messageWaveImage;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView3 != null) {
                                                    i = R.id.playMediaAnimation;
                                                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                    if (lottieAnimationView2 != null) {
                                                        i = R.id.playMediaButton;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout != null) {
                                                            i = R.id.playMediaImage;
                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView4 != null) {
                                                                i = R.id.speedButton;
                                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                if (imageView5 != null) {
                                                                    i = R.id.subtitlesContainer;
                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout2 != null) {
                                                                        i = R.id.subtitlesView1;
                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView2 != null) {
                                                                            i = R.id.subtitlesView2;
                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView3 != null) {
                                                                                i = R.id.textMessageButtonsContainer;
                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                if (constraintLayout2 != null) {
                                                                                    i = R.id.textMessageContainer;
                                                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (constraintLayout3 != null) {
                                                                                        i = R.id.transcriptionView;
                                                                                        PronunciationTranscriptionView pronunciationTranscriptionView = (PronunciationTranscriptionView) ViewBindings.findChildViewById(view, i);
                                                                                        if (pronunciationTranscriptionView != null) {
                                                                                            i = R.id.translateAnimation;
                                                                                            LottieAnimationView lottieAnimationView3 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                                                                                            if (lottieAnimationView3 != null) {
                                                                                                i = R.id.translateButton;
                                                                                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (frameLayout2 != null) {
                                                                                                    i = R.id.translateImage;
                                                                                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (imageView6 != null) {
                                                                                                        i = R.id.translationTextView;
                                                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView4 != null) {
                                                                                                            return new ChatMessageGenericItemBinding((ConstraintLayout) view, imageView, imageButton, imageButton2, imageView2, maskableFrameLayout, roundMediaPlayer, constraintLayout, textView, lottieAnimationView, frameLayout, imageView3, lottieAnimationView2, linearLayout, imageView4, imageView5, linearLayout2, textView2, textView3, constraintLayout2, constraintLayout3, pronunciationTranscriptionView, lottieAnimationView3, frameLayout2, imageView6, textView4);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
