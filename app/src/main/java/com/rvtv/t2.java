package com.rvtv;

import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class t2 extends androidx.recyclerview.widget.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4473a;

    public t2(MainActivity mainActivity) {
        this.f4473a = mainActivity;
    }

    @Override // androidx.recyclerview.widget.g0
    public final int getItemCount() {
        return this.f4473a.settingsItems.size();
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:86:0x01db  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e0  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x021a, code lost:
    
        if (r2 != null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x021c, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0246, code lost:
    
        if (r2 != null) goto L102;
     */
    @Override // androidx.recyclerview.widget.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.h1 h1Var, int i5) {
        int iIntValue;
        String str;
        int color;
        ObjectAnimator objectAnimator;
        i4.b.p(h1Var, "holder");
        TextView textView = (TextView) h1Var.itemView.findViewById(R.id.settingOptionText);
        MainActivity mainActivity = this.f4473a;
        int i6 = 1;
        boolean z5 = i5 == mainActivity.settingsFocusedIndex;
        switch (mainActivity.settingsFocus) {
            case "subtitle":
                iIntValue = mainActivity.activeSubtitleIndex;
                break;
            case "source":
                int size = mainActivity.allChannels.size();
                int i7 = mainActivity.selChanIdx;
                iIntValue = (i7 >= 0 && i7 < size) ? ((o) mainActivity.allChannels.get(mainActivity.selChanIdx)).f4433r : -1;
                break;
            case "audio":
                iIntValue = mainActivity.activeAudioIndex;
                break;
            case "quality":
                Integer num = (Integer) kotlin.collections.n.P0(mainActivity.selectedQualities);
                iIntValue = num == null ? 0 : num.intValue();
                break;
            default:
                iIntValue = -1;
                break;
        }
        int i8 = i5 == iIntValue ? 1 : 0;
        if (i8 != 0 || (i4.b.b(mainActivity.settingsFocus, "quality") && mainActivity.selectedQualities.contains(Integer.valueOf(i5)))) {
            textView.setTextColor(mainActivity.getColor(R.color.rvtv_on_primary_container));
        } else {
            textView.setTextColor(mainActivity.getColor(R.color.rvtv_on_surface_variant));
        }
        StringBuilder sb = (i8 != 0 || (i4.b.b(mainActivity.settingsFocus, "quality") && mainActivity.selectedQualities.contains(Integer.valueOf(i5)))) ? new StringBuilder("  ") : new StringBuilder("    ");
        sb.append((String) mainActivity.settingsItems.get(i5));
        textView.setText(sb.toString());
        View viewFindViewById = h1Var.itemView.findViewById(R.id.settingOptionContainer);
        if (viewFindViewById == null) {
            viewFindViewById = h1Var.itemView;
            i4.b.o(viewFindViewById, "itemView");
        }
        View viewFindViewById2 = h1Var.itemView.findViewById(R.id.settingHighlightStroke);
        viewFindViewById.setBackgroundResource(z5 ? R.drawable.setting_option_focused_bg : R.drawable.setting_option_unfocused_bg);
        if (z5) {
            String string = mainActivity.getString(R.string.quality_unsupported);
            i4.b.o(string, "getString(...)");
            textView.setTextColor(kotlin.text.x.w0((CharSequence) mainActivity.settingsItems.get(i5), kotlin.text.x.f1(string).toString(), false) ? mainActivity.getColor(R.color.rvtv_outline) : mainActivity.getColor(R.color.rvtv_on_surface));
            textView.setTypeface(null, 1);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
                if (viewFindViewById2.getTag() == null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById2, "alpha", 1.0f, 0.3f, 1.0f);
                    objectAnimatorOfFloat.setDuration(1500L);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.start();
                    viewFindViewById2.setTag(objectAnimatorOfFloat);
                } else {
                    Object tag = viewFindViewById2.getTag();
                    objectAnimator = tag instanceof ObjectAnimator ? (ObjectAnimator) tag : null;
                    if (objectAnimator != null) {
                        objectAnimator.start();
                    }
                }
            }
        } else {
            String string2 = mainActivity.getString(R.string.quality_unsupported);
            i4.b.o(string2, "getString(...)");
            if (kotlin.text.x.w0((CharSequence) mainActivity.settingsItems.get(i5), kotlin.text.x.f1(string2).toString(), false)) {
                str = "#8C93A3";
            } else {
                if (i8 != 0) {
                    color = mainActivity.getColor(R.color.rvtv_on_surface);
                } else {
                    str = "#C2C7D6";
                }
                textView.setTextColor(color);
                textView.setTypeface(null, i8);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(4);
                    Object tag2 = viewFindViewById2.getTag();
                    objectAnimator = tag2 instanceof ObjectAnimator ? (ObjectAnimator) tag2 : null;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                }
            }
            color = "#8C93A3".equals(str) ? mainActivity.getColor(R.color.rvtv_outline) : mainActivity.getColor(R.color.rvtv_on_surface_variant);
            textView.setTextColor(color);
            textView.setTypeface(null, i8);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(4);
                Object tag3 = viewFindViewById2.getTag();
                if (tag3 instanceof ObjectAnimator) {
                }
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
            }
        }
        ImageView imageView = (ImageView) h1Var.itemView.findViewById(R.id.settingOptionCheck);
        if (i4.b.b(mainActivity.settingsFocus, "quality")) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (!mainActivity.selectedQualities.contains(Integer.valueOf(i5))) {
                if (imageView != null) {
                    imageView.setImageResource(i5 == 0 ? R.drawable.ic_radio_unchecked : R.drawable.ic_check_box_outline);
                }
                if (imageView != null) {
                    int color2 = mainActivity.getColor(R.color.rvtv_on_surface_variant);
                    imageView.setColorFilter(color2);
                }
            } else if (imageView != null) {
                imageView.setImageResource(i5 != 0 ? R.drawable.ic_check_box : R.drawable.ic_radio_checked);
            }
        } else {
            if (imageView != null) {
                imageView.setVisibility(i8 == 0 ? 8 : 0);
            }
            if (imageView != null) {
                imageView.setImageResource(R.drawable.ic_radio_checked);
            }
        }
        h1Var.itemView.setOnClickListener(new o0(mainActivity, i5, i6));
    }

    @Override // androidx.recyclerview.widget.g0
    public final androidx.recyclerview.widget.h1 onCreateViewHolder(ViewGroup viewGroup, int i5) {
        i4.b.p(viewGroup, "parent");
        return new s2(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_setting_option, viewGroup, false));
    }
}
