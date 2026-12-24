package com.rvtv;

import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class w2 extends ArrayAdapter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4497c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(MainActivity mainActivity, List list) {
        super(mainActivity, R.layout.item_channel, list);
        this.f4497c = mainActivity;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0128  */
    /* JADX WARN: Code duplicated, block: B:34:0x012a  */
    /* JADX WARN: Code duplicated, block: B:35:0x012e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0132  */
    /* JADX WARN: Code duplicated, block: B:38:0x0137  */
    /* JADX WARN: Code duplicated, block: B:39:0x013b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0145  */
    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i5, View view, ViewGroup viewGroup) {
        String str;
        k kVarB;
        int i6;
        String string;
        int i7;
        int i8;
        i4.b.p(viewGroup, "parent");
        View viewInflate = view == null ? LayoutInflater.from(getContext()).inflate(R.layout.item_channel, viewGroup, false) : view;
        TextView textView = (TextView) viewInflate.findViewById(R.id.channelName);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.channelSubtitle);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.channelBadge);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.channelLogo);
        MainActivity mainActivity = this.f4497c;
        o oVar = (o) mainActivity.filteredChannels.get(i5);
        Glide.with((androidx.fragment.app.h0) mainActivity).load(oVar.f4418c).diskCacheStrategy(DiskCacheStrategy.ALL).transform(new CenterCrop(), new RoundedCorners((int) (8 * getContext().getResources().getDisplayMetrics().density))).placeholder(R.drawable.badge_bg_blue).into(imageView);
        if (mainActivity.pinnedChannels.containsKey(oVar.f4417b) || mainActivity.getChannelEventStatus(oVar) == s0.LIVE) {
            str = " " + oVar.f4416a;
        } else {
            str = oVar.f4416a;
        }
        textView.setText(str);
        s0 channelEventStatus = mainActivity.getChannelEventStatus(oVar);
        if (channelEventStatus != s0.NONE) {
            String str2 = oVar.f4421f;
            if (str2.length() > 0) {
                String str3 = oVar.f4422g;
                if (str3.length() > 0) {
                    textView2.setText(str2);
                    textView2.setVisibility(0);
                    String language = Locale.getDefault().getLanguage();
                    if (!i4.b.b(language, "in")) {
                        i4.b.b(language, TtmlNode.ATTR_ID);
                    }
                    int[] iArr = v2.f4487a;
                    int i9 = iArr[channelEventStatus.ordinal()];
                    if (i9 != 1) {
                        if (i9 != 2) {
                            string = mainActivity.formatEventBadgeTime(str3);
                        } else {
                            i6 = R.string.status_ended;
                        }
                        textView3.setText(string);
                        textView3.setVisibility(0);
                        i7 = iArr[channelEventStatus.ordinal()];
                        if (i7 != 1) {
                            i8 = R.drawable.badge_bg_red;
                        } else if (i7 != 2) {
                            i8 = R.drawable.badge_bg_grey;
                        } else if (i7 != 3) {
                            i8 = 0;
                        } else {
                            i8 = R.drawable.badge_bg_scheduled;
                        }
                        if (i8 != 0) {
                            textView3.setBackgroundResource(i8);
                        }
                    } else {
                        i6 = R.string.status_live_now;
                    }
                    string = mainActivity.getString(i6);
                    textView3.setText(string);
                    textView3.setVisibility(0);
                    i7 = iArr[channelEventStatus.ordinal()];
                    if (i7 != 1) {
                        i8 = R.drawable.badge_bg_red;
                    } else if (i7 != 2) {
                        i8 = R.drawable.badge_bg_grey;
                    } else if (i7 != 3) {
                        i8 = 0;
                    } else {
                        i8 = R.drawable.badge_bg_scheduled;
                    }
                    if (i8 != 0) {
                        textView3.setBackgroundResource(i8);
                    }
                } else {
                    LinkedHashMap linkedHashMap = j.f4374a;
                    kVarB = j.b(oVar.f4420e);
                    if (kVarB == null) {
                        kVarB = j.b(oVar.f4416a);
                    }
                    if (kVarB != null) {
                        textView2.setText(kVarB.f4386a);
                        textView2.setVisibility(0);
                    } else {
                        textView2.setVisibility(8);
                    }
                    textView3.setVisibility(8);
                }
            } else {
                LinkedHashMap linkedHashMap2 = j.f4374a;
                kVarB = j.b(oVar.f4420e);
                if (kVarB == null) {
                    kVarB = j.b(oVar.f4416a);
                }
                if (kVarB != null) {
                    textView2.setText(kVarB.f4386a);
                    textView2.setVisibility(0);
                } else {
                    textView2.setVisibility(8);
                }
                textView3.setVisibility(8);
            }
        } else {
            LinkedHashMap linkedHashMap3 = j.f4374a;
            kVarB = j.b(oVar.f4420e);
            if (kVarB == null) {
                kVarB = j.b(oVar.f4416a);
            }
            if (kVarB != null) {
                textView2.setText(kVarB.f4386a);
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            textView3.setVisibility(8);
        }
        boolean z5 = i5 == mainActivity.hlChanIdx;
        View viewFindViewById = viewInflate.findViewById(R.id.channelCardContainer);
        View viewFindViewById2 = viewInflate.findViewById(R.id.channelHighlightStroke);
        viewFindViewById.setSelected(z5);
        if (z5) {
            viewFindViewById2.setVisibility(0);
            if (viewFindViewById2.getTag() == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById2, "alpha", 1.0f, 0.3f, 1.0f);
                objectAnimatorOfFloat.setDuration(1500L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.start();
                viewFindViewById2.setTag(objectAnimatorOfFloat);
            }
        } else {
            viewFindViewById2.setVisibility(4);
            Object tag = viewFindViewById2.getTag();
            ObjectAnimator objectAnimator = tag instanceof ObjectAnimator ? (ObjectAnimator) tag : null;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            viewFindViewById2.setTag(null);
            viewFindViewById2.setAlpha(1.0f);
        }
        textView.setSelected(z5);
        textView2.setSelected(z5);
        int subtitleColor;
        if (z5) {
            textView.setTextColor(mainActivity.getColor(R.color.rvtv_on_primary_container));
            subtitleColor = mainActivity.getColor(R.color.rvtv_on_primary_container);
        } else {
            textView.setTextColor(mainActivity.getColor(R.color.rvtv_on_surface));
            subtitleColor = mainActivity.getColor(R.color.rvtv_on_surface_variant);
        }
        textView2.setTextColor(subtitleColor);
        return viewInflate;
    }
}
