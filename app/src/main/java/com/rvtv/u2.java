package com.rvtv;

import android.app.Dialog;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class u2 extends ArrayAdapter {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f4479o = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4480c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4481m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Dialog f4482n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(MainActivity mainActivity, Dialog dialog, List list) {
        super(mainActivity, R.layout.item_category_dialog, list);
        i4.b.p(mainActivity, "this$0");
        i4.b.p(list, "list");
        this.f4481m = mainActivity;
        this.f4482n = dialog;
        this.f4480c = list;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i5, View view, ViewGroup viewGroup) {
        i4.b.p(viewGroup, "parent");
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_category_dialog, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(R.id.dialogCategoryName);
        TextView textView2 = (TextView) view.findViewById(R.id.dialogCategoryBadge);
        String str = (String) this.f4480c.get(i5);
        textView.setText(str);
        boolean zA0 = kotlin.text.x.A0(str, "Events");
        MainActivity mainActivity = this.f4481m;
        if (zA0) {
            textView2.setText(mainActivity.getString(R.string.status_live));
            textView2.setTextColor(mainActivity.getColor(R.color.rvtv_on_error_container));
            textView2.setBackgroundResource(R.drawable.badge_bg_red);
            float f3 = getContext().getResources().getDisplayMetrics().density;
            int i6 = (int) (8 * f3);
            int i7 = (int) (2 * f3);
            textView2.setPadding(i6, i7, i6, i7);
        } else {
            String upperCase = str.length() >= 2 ? kotlin.text.y.i1(2, str).toUpperCase(Locale.ROOT) : str.toUpperCase(Locale.ROOT);
            i4.b.o(upperCase, "toUpperCase(...)");
            textView2.setText(upperCase);
            textView2.setTextColor(mainActivity.getColor(R.color.rvtv_on_surface_variant));
            textView2.setBackground(null);
            textView2.setPadding(0, 0, 0, 0);
        }
        view.setBackgroundColor(i5 == mainActivity.selCatIdx ? mainActivity.getColor(R.color.rvtv_row_selected) : 0);
        view.setOnClickListener(new l0(mainActivity, i5, this.f4482n));
        return view;
    }
}
