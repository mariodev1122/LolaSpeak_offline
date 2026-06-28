package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DiscreteArcProgress;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityRewardSmoothnessAndIntonationScreenBinding implements ViewBinding {
    public final ImageButton choppyButton;
    public final CardView choppyButtonContainer;
    public final ImageButton expressiveButton;
    public final CardView expressiveButtonContainer;
    public final ImageButton fluentButton;
    public final CardView fluentButtonContainer;
    public final DiscreteArcProgress intonationProgress;
    public final ImageButton monotoneButton;
    public final CardView monotoneButtonContainer;
    private final EdgeToEdgeConstraintLayout rootView;
    public final ImageButton smoothnessIntonationContinueButton;
    public final DiscreteArcProgress smoothnessProgress;

    private ActivityRewardSmoothnessAndIntonationScreenBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, CardView cardView, ImageButton imageButton2, CardView cardView2, ImageButton imageButton3, CardView cardView3, DiscreteArcProgress discreteArcProgress, ImageButton imageButton4, CardView cardView4, ImageButton imageButton5, DiscreteArcProgress discreteArcProgress2) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.choppyButton = imageButton;
        this.choppyButtonContainer = cardView;
        this.expressiveButton = imageButton2;
        this.expressiveButtonContainer = cardView2;
        this.fluentButton = imageButton3;
        this.fluentButtonContainer = cardView3;
        this.intonationProgress = discreteArcProgress;
        this.monotoneButton = imageButton4;
        this.monotoneButtonContainer = cardView4;
        this.smoothnessIntonationContinueButton = imageButton5;
        this.smoothnessProgress = discreteArcProgress2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityRewardSmoothnessAndIntonationScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityRewardSmoothnessAndIntonationScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_reward_smoothness_and_intonation_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityRewardSmoothnessAndIntonationScreenBinding bind(View view) {
        int i = R.id.choppyButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.choppyButtonContainer;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.expressiveButton;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.expressiveButtonContainer;
                    CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
                    if (cardView2 != null) {
                        i = R.id.fluentButton;
                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton3 != null) {
                            i = R.id.fluentButtonContainer;
                            CardView cardView3 = (CardView) ViewBindings.findChildViewById(view, i);
                            if (cardView3 != null) {
                                i = R.id.intonationProgress;
                                DiscreteArcProgress discreteArcProgress = (DiscreteArcProgress) ViewBindings.findChildViewById(view, i);
                                if (discreteArcProgress != null) {
                                    i = R.id.monotoneButton;
                                    ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton4 != null) {
                                        i = R.id.monotoneButtonContainer;
                                        CardView cardView4 = (CardView) ViewBindings.findChildViewById(view, i);
                                        if (cardView4 != null) {
                                            i = R.id.smoothnessIntonationContinueButton;
                                            ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton5 != null) {
                                                i = R.id.smoothnessProgress;
                                                DiscreteArcProgress discreteArcProgress2 = (DiscreteArcProgress) ViewBindings.findChildViewById(view, i);
                                                if (discreteArcProgress2 != null) {
                                                    return new ActivityRewardSmoothnessAndIntonationScreenBinding((EdgeToEdgeConstraintLayout) view, imageButton, cardView, imageButton2, cardView2, imageButton3, cardView3, discreteArcProgress, imageButton4, cardView4, imageButton5, discreteArcProgress2);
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
