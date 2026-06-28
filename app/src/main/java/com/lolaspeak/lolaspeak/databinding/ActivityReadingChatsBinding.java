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
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.NestedScrollableConstraintLayout;

/* loaded from: classes3.dex */
public final class ActivityReadingChatsBinding implements ViewBinding {
    public final ConstraintLayout chatDetailsPanel;
    public final ImageView chatDifficultyButtonBase;
    public final FrameLayout chatDifficultyButtonContainer;
    public final ImageView chatDifficultyButtonOverlay;
    public final ViewPager2 chatPreviewPager;
    public final NestedScrollableConstraintLayout chatPreviewPagerContainer;
    public final EdgeToEdgeConstraintLayout chatsHeaderContainer;
    public final ImageButton closeButton;
    public final ImageView iconImage;
    public final LinearLayout loader;
    public final RecyclerView partnersRecyclerView;
    public final NestedScrollableConstraintLayout partnersRecyclerViewContainer;
    private final ConstraintLayout rootView;
    public final LinearLayout startChatButton;
    public final ImageView startChatButtonLockIcon;
    public final TextView startChatButtonText;
    public final LinearLayout titleContainer;
    public final TextView titleLabel;
    public final View viewPagerSwipeViewLeft;
    public final View viewPagerSwipeViewRight;

    private ActivityReadingChatsBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, FrameLayout frameLayout, ImageView imageView2, ViewPager2 viewPager2, NestedScrollableConstraintLayout nestedScrollableConstraintLayout, EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, ImageButton imageButton, ImageView imageView3, LinearLayout linearLayout, RecyclerView recyclerView, NestedScrollableConstraintLayout nestedScrollableConstraintLayout2, LinearLayout linearLayout2, ImageView imageView4, TextView textView, LinearLayout linearLayout3, TextView textView2, View view, View view2) {
        this.rootView = constraintLayout;
        this.chatDetailsPanel = constraintLayout2;
        this.chatDifficultyButtonBase = imageView;
        this.chatDifficultyButtonContainer = frameLayout;
        this.chatDifficultyButtonOverlay = imageView2;
        this.chatPreviewPager = viewPager2;
        this.chatPreviewPagerContainer = nestedScrollableConstraintLayout;
        this.chatsHeaderContainer = edgeToEdgeConstraintLayout;
        this.closeButton = imageButton;
        this.iconImage = imageView3;
        this.loader = linearLayout;
        this.partnersRecyclerView = recyclerView;
        this.partnersRecyclerViewContainer = nestedScrollableConstraintLayout2;
        this.startChatButton = linearLayout2;
        this.startChatButtonLockIcon = imageView4;
        this.startChatButtonText = textView;
        this.titleContainer = linearLayout3;
        this.titleLabel = textView2;
        this.viewPagerSwipeViewLeft = view;
        this.viewPagerSwipeViewRight = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityReadingChatsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityReadingChatsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_reading_chats, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityReadingChatsBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.chatDetailsPanel;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.chatDifficultyButtonBase;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.chatDifficultyButtonContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.chatDifficultyButtonOverlay;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.chatPreviewPager;
                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                        if (viewPager2 != null) {
                            i = R.id.chatPreviewPagerContainer;
                            NestedScrollableConstraintLayout nestedScrollableConstraintLayout = (NestedScrollableConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (nestedScrollableConstraintLayout != null) {
                                i = R.id.chatsHeaderContainer;
                                EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = (EdgeToEdgeConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (edgeToEdgeConstraintLayout != null) {
                                    i = R.id.closeButton;
                                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton != null) {
                                        i = R.id.iconImage;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView3 != null) {
                                            i = R.id.loader;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.partnersRecyclerView;
                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                if (recyclerView != null) {
                                                    i = R.id.partnersRecyclerViewContainer;
                                                    NestedScrollableConstraintLayout nestedScrollableConstraintLayout2 = (NestedScrollableConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                    if (nestedScrollableConstraintLayout2 != null) {
                                                        i = R.id.startChatButton;
                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout2 != null) {
                                                            i = R.id.startChatButtonLockIcon;
                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView4 != null) {
                                                                i = R.id.startChatButtonText;
                                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView != null) {
                                                                    i = R.id.titleContainer;
                                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout3 != null) {
                                                                        i = R.id.titleLabel;
                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.viewPagerSwipeViewLeft))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.viewPagerSwipeViewRight))) != null) {
                                                                            return new ActivityReadingChatsBinding((ConstraintLayout) view, constraintLayout, imageView, frameLayout, imageView2, viewPager2, nestedScrollableConstraintLayout, edgeToEdgeConstraintLayout, imageButton, imageView3, linearLayout, recyclerView, nestedScrollableConstraintLayout2, linearLayout2, imageView4, textView, linearLayout3, textView2, findChildViewById, findChildViewById2);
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
