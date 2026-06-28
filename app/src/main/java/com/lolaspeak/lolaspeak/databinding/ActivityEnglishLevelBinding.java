package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.StaticViewPager;

/* loaded from: classes3.dex */
public final class ActivityEnglishLevelBinding implements ViewBinding {
    public final ImageButton closeButton;
    public final RecyclerView detailsRecyclerView;
    public final TextView detailsSubtitleView;
    public final BitmapShaderTextView detailsTitleView;
    public final RecyclerView englishLevelRecyclerView;
    public final Button finishButton;
    public final StaticViewPager mainPager;
    public final Button nextButton;
    private final EdgeToEdgeConstraintLayout rootView;
    public final TextView titleTextView;

    private ActivityEnglishLevelBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, RecyclerView recyclerView, TextView textView, BitmapShaderTextView bitmapShaderTextView, RecyclerView recyclerView2, Button button, StaticViewPager staticViewPager, Button button2, TextView textView2) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.detailsRecyclerView = recyclerView;
        this.detailsSubtitleView = textView;
        this.detailsTitleView = bitmapShaderTextView;
        this.englishLevelRecyclerView = recyclerView2;
        this.finishButton = button;
        this.mainPager = staticViewPager;
        this.nextButton = button2;
        this.titleTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityEnglishLevelBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityEnglishLevelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_english_level, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityEnglishLevelBinding bind(View view) {
        int i = R.id.closeButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.detailsRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.detailsSubtitleView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.detailsTitleView;
                    BitmapShaderTextView bitmapShaderTextView = (BitmapShaderTextView) ViewBindings.findChildViewById(view, i);
                    if (bitmapShaderTextView != null) {
                        i = R.id.englishLevelRecyclerView;
                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView2 != null) {
                            i = R.id.finishButton;
                            Button button = (Button) ViewBindings.findChildViewById(view, i);
                            if (button != null) {
                                i = R.id.mainPager;
                                StaticViewPager staticViewPager = (StaticViewPager) ViewBindings.findChildViewById(view, i);
                                if (staticViewPager != null) {
                                    i = R.id.nextButton;
                                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                    if (button2 != null) {
                                        i = R.id.titleTextView;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            return new ActivityEnglishLevelBinding((EdgeToEdgeConstraintLayout) view, imageButton, recyclerView, textView, bitmapShaderTextView, recyclerView2, button, staticViewPager, button2, textView2);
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
