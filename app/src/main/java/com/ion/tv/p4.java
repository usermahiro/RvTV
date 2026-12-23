package com.ion.tv;

import android.webkit.JavascriptInterface;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p4 {
    @JavascriptInterface
    public final String getPlayerJs() {
        o4 o4Var = o4.f4437a;
        String str = o4.f4439c;
        return str == null ? "" : str;
    }

    @JavascriptInterface
    public final void onError(String str) {
        i4.b.p(str, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        ConcurrentHashMap concurrentHashMap = v4.f4490c;
        ArrayList arrayList = new ArrayList(concurrentHashMap.values());
        concurrentHashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((k4.l) it.next()).invoke(null);
        }
    }

    @JavascriptInterface
    public final void onSolved(String str, String str2) {
        i4.b.p(str, "nChallenge");
        i4.b.p(str2, "solvedN");
        k4.l lVar = (k4.l) v4.f4490c.remove(str);
        if (lVar != null) {
            lVar.invoke(str2);
        }
    }
}
