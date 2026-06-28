package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.OscarProgressComponent;

/* loaded from: classes3.dex */
public final class OscarModalComponentBinding implements ViewBinding {
    public final FrameLayout bottomSpacer;
    public final ImageButton closeOscarContainerProgressView;
    public final ImageButton closeOscarContainerView;
    public final ConstraintLayout oscarContainer;
    public final LinearLayout oscarContainerProgressView;
    public final TextView oscarContainerProgressViewDescription;
    public final TextView oscarContainerProgressViewTitle;
    public final RelativeLayout oscarContainerProgressWidget;
    public final LinearLayout oscarContainerProgressWidgetContainer;
    public final TextView oscarContainerProgressWidgetDescription;
    public final TextView oscarContainerProgressWidgetTitle;
    public final LinearLayout oscarContainerView;
    public final TextView oscarContainerViewDescription;
    public final LinearLayout oscarContainerWidget;
    public final LinearLayout oscarContainerWidgetContainer;
    public final TextView oscarContainerWidgetDescription;
    public final OscarProgressComponent oscarProgress;
    public final OscarProgressComponent oscarProgressWidget;
    private final ConstraintLayout rootView;

    private OscarModalComponentBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageButton imageButton, ImageButton imageButton2, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView, TextView textView2, RelativeLayout relativeLayout, LinearLayout linearLayout2, TextView textView3, TextView textView4, LinearLayout linearLayout3, TextView textView5, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView6, OscarProgressComponent oscarProgressComponent, OscarProgressComponent oscarProgressComponent2) {
        this.rootView = constraintLayout;
        this.bottomSpacer = frameLayout;
        this.closeOscarContainerProgressView = imageButton;
        this.closeOscarContainerView = imageButton2;
        this.oscarContainer = constraintLayout2;
        this.oscarContainerProgressView = linearLayout;
        this.oscarContainerProgressViewDescription = textView;
        this.oscarContainerProgressViewTitle = textView2;
        this.oscarContainerProgressWidget = relativeLayout;
        this.oscarContainerProgressWidgetContainer = linearLayout2;
        this.oscarContainerProgressWidgetDescription = textView3;
        this.oscarContainerProgressWidgetTitle = textView4;
        this.oscarContainerView = linearLayout3;
        this.oscarContainerViewDescription = textView5;
        this.oscarContainerWidget = linearLayout4;
        this.oscarContainerWidgetContainer = linearLayout5;
        this.oscarContainerWidgetDescription = textView6;
        this.oscarProgress = oscarProgressComponent;
        this.oscarProgressWidget = oscarProgressComponent2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static OscarModalComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OscarModalComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.oscar_modal_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static OscarModalComponentBinding bind(View view) {
        int i = R.id.bottomSpacer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.closeOscarContainerProgressView;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.closeOscarContainerView;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.oscarContainerProgressView;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.oscarContainerProgressViewDescription;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.oscarContainerProgressViewTitle;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.oscarContainerProgressWidget;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                if (relativeLayout != null) {
                                    i = R.id.oscarContainerProgressWidgetContainer;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.oscarContainerProgressWidgetDescription;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.oscarContainerProgressWidgetTitle;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.oscarContainerView;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.oscarContainerViewDescription;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView5 != null) {
                                                        i = R.id.oscarContainerWidget;
                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout4 != null) {
                                                            i = R.id.oscarContainerWidgetContainer;
                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout5 != null) {
                                                                i = R.id.oscarContainerWidgetDescription;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.oscarProgress;
                                                                    OscarProgressComponent oscarProgressComponent = (OscarProgressComponent) ViewBindings.findChildViewById(view, i);
                                                                    if (oscarProgressComponent != null) {
                                                                        i = R.id.oscarProgressWidget;
                                                                        OscarProgressComponent oscarProgressComponent2 = (OscarProgressComponent) ViewBindings.findChildViewById(view, i);
                                                                        if (oscarProgressComponent2 != null) {
                                                                            return new OscarModalComponentBinding(constraintLayout, frameLayout, imageButton, imageButton2, constraintLayout, linearLayout, textView, textView2, relativeLayout, linearLayout2, textView3, textView4, linearLayout3, textView5, linearLayout4, linearLayout5, textView6, oscarProgressComponent, oscarProgressComponent2);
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
