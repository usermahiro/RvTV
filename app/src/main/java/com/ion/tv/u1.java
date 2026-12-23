package com.ion.tv;

import android.net.Uri;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class u1 implements DataSource.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4478a;

    public u1(MainActivity mainActivity) {
        this.f4478a = mainActivity;
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public final DataSource createDataSource() {
        String str = "";
        DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MainActivity.Companion.getClass();
        linkedHashMap.putAll(MainActivity.drmLicenseHeaders);
        MainActivity mainActivity = this.f4478a;
        Map map = mainActivity.currentHeaders;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (kotlin.text.x.A0(str2, "Referer") || kotlin.text.x.A0(str2, "Origin") || kotlin.text.x.A0(str2, "User-Agent")) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            linkedHashMap.put((String) entry2.getKey(), (String) entry2.getValue());
        }
        try {
            MainActivity.Companion.getClass();
            String queryParameter = Uri.parse(MainActivity.activeDrmLicenseUrl).getQueryParameter(TtmlNode.ATTR_ID);
            if (queryParameter != null) {
                str = queryParameter;
            }
        } catch (Exception unused) {
        }
        s3 s3Var = mainActivity.sessionManager;
        if (s3Var == null) {
            i4.b.l0("sessionManager");
            throw null;
        }
        for (Map.Entry entry3 : s3Var.m(str).entrySet()) {
            linkedHashMap.put((String) entry3.getKey(), (String) entry3.getValue());
        }
        factory.setDefaultRequestProperties((Map<String, String>) linkedHashMap);
        MainActivity.Companion.getClass();
        factory.setUserAgent(MainActivity.activeUserAgent);
        DefaultHttpDataSource defaultHttpDataSourceCreateDataSource = factory.createDataSource();
        i4.b.o(defaultHttpDataSourceCreateDataSource, "createDataSource(...)");
        return defaultHttpDataSourceCreateDataSource;
    }
}
