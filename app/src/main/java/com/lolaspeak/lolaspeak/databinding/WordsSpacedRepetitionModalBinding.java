package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class WordsSpacedRepetitionModalBinding implements ViewBinding {
    public final ImageView brainImage;
    public final TextView clarificationView;
    public final TextView day15Text;
    public final TextView day1Text;
    public final TextView day3Text;
    public final TextView day7Text;
    public final ConstraintLayout graphContainer;
    public final ImageView graphImage;
    public final TextView newWordText;
    public final TextView rememberedText;
    private final EdgeToEdgeConstraintLayout rootView;
    public final Button startButton;
    public final TextView subtitleView;
    public final BitmapShaderTextView titleView;

    private WordsSpacedRepetitionModalBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView6, TextView textView7, Button button, TextView textView8, BitmapShaderTextView bitmapShaderTextView) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.brainImage = imageView;
        this.clarificationView = textView;
        this.day15Text = textView2;
        this.day1Text = textView3;
        this.day3Text = textView4;
        this.day7Text = textView5;
        this.graphContainer = constraintLayout;
        this.graphImage = imageView2;
        this.newWordText = textView6;
        this.rememberedText = textView7;
        this.startButton = button;
        this.subtitleView = textView8;
        this.titleView = bitmapShaderTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WordsSpacedRepetitionModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WordsSpacedRepetitionModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.words_spaced_repetition_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WordsSpacedRepetitionModalBinding bind(View view) {
        int i = R.id.brainImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.clarificationView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.day15Text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.day1Text;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.day3Text;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.day7Text;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                i = R.id.graphContainer;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout != null) {
                                    i = R.id.graphImage;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.newWordText;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView6 != null) {
                                            i = R.id.rememberedText;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView7 != null) {
                                                i = R.id.startButton;
                                                Button button = (Button) ViewBindings.findChildViewById(view, i);
                                                if (button != null) {
                                                    i = R.id.subtitleView;
                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView8 != null) {
                                                        i = R.id.titleView;
                                                        BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                                                        if (bitmapShaderTextView != null) {
                                                            return new WordsSpacedRepetitionModalBinding((EdgeToEdgeConstraintLayout) view, imageView, textView, textView2, textView3, textView4, textView5, constraintLayout, imageView2, textView6, textView7, button, textView8, bitmapShaderTextView);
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
