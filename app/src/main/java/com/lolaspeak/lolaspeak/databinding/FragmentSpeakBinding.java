package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.modules.main.components.GiftBadge;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;
import com.lolaspeak.lolaspeak.modules.speak.components.SpeakSectionComponent;

/* loaded from: classes3.dex */
public final class FragmentSpeakBinding implements ViewBinding {
    public final FrameLayout badgesContainer;
    public final NestedScrollView contentScrollView;
    public final SpeakSectionComponent experiencesSection;
    public final SpeakSectionComponent freeSpeakingSection;
    public final GiftBadge giftBadge;
    public final CardView headerContainer;
    public final SpeakHeaderSearchContainerBinding headerSearchContainer;
    public final ConstraintLayout headerTitleContainer;
    public final EdgeToEdgeConstraintLayout loader;
    public final CircularProgressIndicator loaderProgress;
    public final PaywallBadge paywallBadge;
    public final ImageButton profileButton;
    public final SpeakSectionComponent pronunciationSection;
    public final SpeakSectionComponent readingChatsSection;
    private final ConstraintLayout rootView;
    public final LinearLayout sectionsContainer;
    public final StudyBuddyButtonBinding studyBuddyButton;

    private FragmentSpeakBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, NestedScrollView nestedScrollView, SpeakSectionComponent speakSectionComponent, SpeakSectionComponent speakSectionComponent2, GiftBadge giftBadge, CardView cardView, SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding, ConstraintLayout constraintLayout2, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, CircularProgressIndicator circularProgressIndicator, PaywallBadge paywallBadge, ImageButton imageButton, SpeakSectionComponent speakSectionComponent3, SpeakSectionComponent speakSectionComponent4, LinearLayout linearLayout, StudyBuddyButtonBinding studyBuddyButtonBinding) {
        this.rootView = constraintLayout;
        this.badgesContainer = frameLayout;
        this.contentScrollView = nestedScrollView;
        this.experiencesSection = speakSectionComponent;
        this.freeSpeakingSection = speakSectionComponent2;
        this.giftBadge = giftBadge;
        this.headerContainer = cardView;
        this.headerSearchContainer = speakHeaderSearchContainerBinding;
        this.headerTitleContainer = constraintLayout2;
        this.loader = edgeToEdgeConstraintLayout;
        this.loaderProgress = circularProgressIndicator;
        this.paywallBadge = paywallBadge;
        this.profileButton = imageButton;
        this.pronunciationSection = speakSectionComponent3;
        this.readingChatsSection = speakSectionComponent4;
        this.sectionsContainer = linearLayout;
        this.studyBuddyButton = studyBuddyButtonBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSpeakBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSpeakBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_speak, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentSpeakBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.badgesContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.contentScrollView;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
            if (nestedScrollView != null) {
                i = R.id.experiencesSection;
                SpeakSectionComponent speakSectionComponent = (SpeakSectionComponent) ViewBindings.findChildViewById(view, i);
                if (speakSectionComponent != null) {
                    i = R.id.freeSpeakingSection;
                    SpeakSectionComponent speakSectionComponent2 = (SpeakSectionComponent) ViewBindings.findChildViewById(view, i);
                    if (speakSectionComponent2 != null) {
                        i = R.id.giftBadge;
                        GiftBadge giftBadge = (GiftBadge) ViewBindings.findChildViewById(view, i);
                        if (giftBadge != null) {
                            i = R.id.headerContainer;
                            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                            if (cardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.headerSearchContainer))) != null) {
                                SpeakHeaderSearchContainerBinding bind = SpeakHeaderSearchContainerBinding.bind(findChildViewById);
                                i = R.id.headerTitleContainer;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout != null) {
                                    i = R.id.loader;
                                    EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (edgeToEdgeConstraintLayout != null) {
                                        i = R.id.loaderProgress;
                                        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, i);
                                        if (circularProgressIndicator != null) {
                                            i = R.id.paywallBadge;
                                            PaywallBadge paywallBadge = (PaywallBadge) ViewBindings.findChildViewById(view, i);
                                            if (paywallBadge != null) {
                                                i = R.id.profileButton;
                                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton != null) {
                                                    i = R.id.pronunciationSection;
                                                    SpeakSectionComponent speakSectionComponent3 = (SpeakSectionComponent) ViewBindings.findChildViewById(view, i);
                                                    if (speakSectionComponent3 != null) {
                                                        i = R.id.readingChatsSection;
                                                        SpeakSectionComponent speakSectionComponent4 = (SpeakSectionComponent) ViewBindings.findChildViewById(view, i);
                                                        if (speakSectionComponent4 != null) {
                                                            i = R.id.sectionsContainer;
                                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.studyBuddyButton))) != null) {
                                                                return new FragmentSpeakBinding((ConstraintLayout) view, frameLayout, nestedScrollView, speakSectionComponent, speakSectionComponent2, giftBadge, cardView, bind, constraintLayout, edgeToEdgeConstraintLayout, circularProgressIndicator, paywallBadge, imageButton, speakSectionComponent3, speakSectionComponent4, linearLayout, StudyBuddyButtonBinding.bind(findChildViewById2));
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
