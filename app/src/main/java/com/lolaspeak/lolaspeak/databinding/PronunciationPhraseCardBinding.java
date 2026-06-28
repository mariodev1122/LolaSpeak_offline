package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer;
import com.lolaspeak.lolaspeak.components.PronunciationProgress;
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView;
import com.lolaspeak.lolaspeak.components.WordClickableTextView;

/* loaded from: classes3.dex */
public final class PronunciationPhraseCardBinding implements ViewBinding {
    public final ImageButton favoritesButton;
    public final ImageView imageView;
    public final WordClickableTextView phraseText;
    public final PronunciationTranscriptionView phraseTranscription;
    public final FrameLayout phraseTranscriptionContainer;
    public final NativeSpeakerPlayer pronunciationPlayer;
    public final PronunciationProgress pronunciationProgress;
    private final ConstraintLayout rootView;
    public final ImageButton translateButton;
    public final TextureView videoTexture;
    public final CardView videoViewContainer;

    private PronunciationPhraseCardBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ImageView imageView, WordClickableTextView wordClickableTextView, PronunciationTranscriptionView pronunciationTranscriptionView, FrameLayout frameLayout, NativeSpeakerPlayer nativeSpeakerPlayer, PronunciationProgress pronunciationProgress, ImageButton imageButton2, TextureView textureView, CardView cardView) {
        this.rootView = constraintLayout;
        this.favoritesButton = imageButton;
        this.imageView = imageView;
        this.phraseText = wordClickableTextView;
        this.phraseTranscription = pronunciationTranscriptionView;
        this.phraseTranscriptionContainer = frameLayout;
        this.pronunciationPlayer = nativeSpeakerPlayer;
        this.pronunciationProgress = pronunciationProgress;
        this.translateButton = imageButton2;
        this.videoTexture = textureView;
        this.videoViewContainer = cardView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PronunciationPhraseCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PronunciationPhraseCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.pronunciation_phrase_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static PronunciationPhraseCardBinding bind(View view) {
        int i = R.id.favoritesButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.imageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.phraseText;
                WordClickableTextView wordClickableTextView = (WordClickableTextView) ViewBindings.findChildViewById(view, i);
                if (wordClickableTextView != null) {
                    i = R.id.phraseTranscription;
                    PronunciationTranscriptionView pronunciationTranscriptionView = (PronunciationTranscriptionView) ViewBindings.findChildViewById(view, i);
                    if (pronunciationTranscriptionView != null) {
                        i = R.id.phraseTranscriptionContainer;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.pronunciationPlayer;
                            NativeSpeakerPlayer nativeSpeakerPlayer = (NativeSpeakerPlayer) ViewBindings.findChildViewById(view, i);
                            if (nativeSpeakerPlayer != null) {
                                i = R.id.pronunciationProgress;
                                PronunciationProgress pronunciationProgress = (PronunciationProgress) ViewBindings.findChildViewById(view, i);
                                if (pronunciationProgress != null) {
                                    i = R.id.translateButton;
                                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton2 != null) {
                                        i = R.id.videoTexture;
                                        TextureView textureView = (TextureView) ViewBindings.findChildViewById(view, i);
                                        if (textureView != null) {
                                            i = R.id.videoViewContainer;
                                            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                            if (cardView != null) {
                                                return new PronunciationPhraseCardBinding((ConstraintLayout) view, imageButton, imageView, wordClickableTextView, pronunciationTranscriptionView, frameLayout, nativeSpeakerPlayer, pronunciationProgress, imageButton2, textureView, cardView);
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
