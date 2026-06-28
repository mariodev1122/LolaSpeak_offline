package com.lolaspeak.lolaspeak.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.lolaspeak.lolaspeak.R;

/* loaded from: classes3.dex */
public final class SettingCellNotificationBinding implements ViewBinding {
    public final SwitchCompat notificationSwitch;
    public final LinearLayout pushTimeSetting;
    private final LinearLayout rootView;
    public final TextView timeLabel;
    public final TimePicker timePicker;

    private SettingCellNotificationBinding(LinearLayout linearLayout, SwitchCompat switchCompat, LinearLayout linearLayout2, TextView textView, TimePicker timePicker) {
        this.rootView = linearLayout;
        this.notificationSwitch = switchCompat;
        this.pushTimeSetting = linearLayout2;
        this.timeLabel = textView;
        this.timePicker = timePicker;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SettingCellNotificationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SettingCellNotificationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.setting_cell_notification, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SettingCellNotificationBinding bind(View view) {
        int i = R.id.notificationSwitch;
        SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(view, i);
        if (switchCompat != null) {
            i = R.id.pushTimeSetting;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.timeLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.timePicker;
                    TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                    if (timePicker != null) {
                        return new SettingCellNotificationBinding((LinearLayout) view, switchCompat, linearLayout, textView, timePicker);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
