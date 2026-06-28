package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityMoreAboutCourseBinding implements ViewBinding {
    public final TextView benefitsLabel;
    public final RecyclerView benefitsRecyclerView;
    public final ImageButton closeButton;
    public final Button continueButton;
    public final TextView courseDescription;
    public final ImageView courseTitleImage;
    public final LinearLayout englishLevelContainer;
    public final ImageView englishLevelImage;
    public final TextView englishLevelLabel;
    private final EdgeToEdgeConstraintLayout rootView;
    public final RecyclerView statsRecyclerView;

    private ActivityMoreAboutCourseBinding(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, TextView textView, RecyclerView recyclerView, ImageButton imageButton, Button button, TextView textView2, ImageView imageView, LinearLayout linearLayout, ImageView imageView2, TextView textView3, RecyclerView recyclerView2) {
        this.rootView = edgeToEdgeConstraintLayout;
        this.benefitsLabel = textView;
        this.benefitsRecyclerView = recyclerView;
        this.closeButton = imageButton;
        this.continueButton = button;
        this.courseDescription = textView2;
        this.courseTitleImage = imageView;
        this.englishLevelContainer = linearLayout;
        this.englishLevelImage = imageView2;
        this.englishLevelLabel = textView3;
        this.statsRecyclerView = recyclerView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EdgeToEdgeConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMoreAboutCourseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMoreAboutCourseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_more_about_course, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityMoreAboutCourseBinding bind(View view) {
        int i = R.id.benefitsLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.benefitsRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.closeButton;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.continueButton;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.courseDescription;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.courseTitleImage;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.englishLevelContainer;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.englishLevelImage;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.englishLevelLabel;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.statsRecyclerView;
                                            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                            if (recyclerView2 != null) {
                                                return new ActivityMoreAboutCourseBinding((EdgeToEdgeConstraintLayout) view, textView, recyclerView, imageButton, button, textView2, imageView, linearLayout, imageView2, textView3, recyclerView2);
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
