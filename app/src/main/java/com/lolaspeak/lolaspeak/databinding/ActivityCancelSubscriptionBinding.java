package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class ActivityCancelSubscriptionBinding implements ViewBinding {
    public final ImageButton backButton;
    public final ImageButton closeButton;
    public final Button continueButton;
    public final EditText reasonTextInput;
    public final NestedScrollView reasonsContainer;
    public final RecyclerView reasonsRecyclerView;
    private final ConstraintLayout rootView;
    public final LinearLayout storeInstructionsContainer;
    public final TextView subTitleLabel;
    public final TextView titleLabel;
    public final ConstraintLayout webInstructionsContainer;
    public final TextView webSubscriptionGuideOptionNumber1;
    public final TextView webSubscriptionGuideOptionNumber2;
    public final TextView webSubscriptionGuideOptionNumber3;
    public final TextView webSubscriptionGuideOptionText1;
    public final TextView webSubscriptionGuideOptionText2;
    public final TextView webSubscriptionGuideOptionText3;

    private ActivityCancelSubscriptionBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, Button button, EditText editText, NestedScrollView nestedScrollView, RecyclerView recyclerView, LinearLayout linearLayout, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.rootView = constraintLayout;
        this.backButton = imageButton;
        this.closeButton = imageButton2;
        this.continueButton = button;
        this.reasonTextInput = editText;
        this.reasonsContainer = nestedScrollView;
        this.reasonsRecyclerView = recyclerView;
        this.storeInstructionsContainer = linearLayout;
        this.subTitleLabel = textView;
        this.titleLabel = textView2;
        this.webInstructionsContainer = constraintLayout2;
        this.webSubscriptionGuideOptionNumber1 = textView3;
        this.webSubscriptionGuideOptionNumber2 = textView4;
        this.webSubscriptionGuideOptionNumber3 = textView5;
        this.webSubscriptionGuideOptionText1 = textView6;
        this.webSubscriptionGuideOptionText2 = textView7;
        this.webSubscriptionGuideOptionText3 = textView8;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityCancelSubscriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCancelSubscriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_cancel_subscription, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityCancelSubscriptionBinding bind(View view) {
        int i = R.id.backButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.closeButton;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.continueButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.reasonTextInput;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText != null) {
                        i = R.id.reasonsContainer;
                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollView != null) {
                            i = R.id.reasonsRecyclerView;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R.id.storeInstructionsContainer;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.subTitleLabel;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.titleLabel;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            i = R.id.webInstructionsContainer;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (constraintLayout != null) {
                                                i = R.id.webSubscriptionGuideOptionNumber1;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.webSubscriptionGuideOptionNumber2;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        i = R.id.webSubscriptionGuideOptionNumber3;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            i = R.id.webSubscriptionGuideOptionText1;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView6 != null) {
                                                                i = R.id.webSubscriptionGuideOptionText2;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView7 != null) {
                                                                    i = R.id.webSubscriptionGuideOptionText3;
                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView8 != null) {
                                                                        return new ActivityCancelSubscriptionBinding((ConstraintLayout) view, imageButton, imageButton2, button, editText, nestedScrollView, recyclerView, linearLayout, textView, textView2, constraintLayout, textView3, textView4, textView5, textView6, textView7, textView8);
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
