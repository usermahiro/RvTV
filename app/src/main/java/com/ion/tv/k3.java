package com.ion.tv;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k3 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (view != null) {
            try {
                Drawable drawableC = i2.f.C(view.getBackground());
                if (drawableC != null) {
                    Object tag = view.getTag(R.id.pulse_stroke);
                    ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    drawableC.setAlpha(255);
                }
            } catch (Exception unused) {
            }
        }
        if (view2 != null) {
            view2.postDelayed(new androidx.core.view.c0(view2, 2), 50L);
        }
    }
}
