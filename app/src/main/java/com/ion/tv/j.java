package com.ion.tv;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f4374a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SimpleDateFormat f4375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SimpleDateFormat f4376c;

    static {
        Locale locale = Locale.US;
        f4375b = new SimpleDateFormat("yyyyMMddHHmmss Z", locale);
        f4376c = new SimpleDateFormat("yyyyMMddHHmmss", locale);
    }

    public static final void a(InputStream inputStream, Set set) {
        String str;
        long j5;
        String string;
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
            XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            int eventType = xmlPullParserNewPullParser.getEventType();
            String str2 = "";
            String str3 = str2;
            boolean z5 = false;
            boolean z6 = false;
            long jD = 0;
            long jD2 = 0;
            for (int i5 = 1; eventType != i5; i5 = 1) {
                str2 = str2;
                if (eventType == 2) {
                    str = str2;
                    String name = xmlPullParserNewPullParser.getName();
                    if (i4.b.b(name, "programme")) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "channel");
                        if (attributeValue == null) {
                            attributeValue = "";
                        }
                        String lowerCase = attributeValue.toLowerCase(Locale.ROOT);
                        i4.b.o(lowerCase, "toLowerCase(...)");
                        String string2 = kotlin.text.x.f1(kotlin.text.x.Q0(kotlin.text.x.Q0(lowerCase, ".id", "", false), ".my", "", false)).toString();
                        set = set;
                        z6 = set.contains(lowerCase) || set.contains(string2) || set.contains(kotlin.text.x.Q0(string2, " ", "", false));
                        if (z6) {
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, TtmlNode.START);
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "stop");
                            jD = d(attributeValue2);
                            jD2 = d(attributeValue3);
                        } else {
                            if (xmlPullParserNewPullParser.getEventType() != 2) {
                                throw new IllegalStateException();
                            }
                            int i6 = 1;
                            while (i6 != 0) {
                                int next = xmlPullParserNewPullParser.next();
                                if (next == 2) {
                                    i6++;
                                } else if (next == 3) {
                                    i6--;
                                }
                            }
                        }
                        str2 = lowerCase;
                    } else {
                        set = set;
                        if (i4.b.b(name, "title") && z6) {
                            str2 = str;
                            z5 = true;
                        } else {
                            str2 = str;
                        }
                    }
                } else if (eventType == 3) {
                    String name2 = xmlPullParserNewPullParser.getName();
                    if (i4.b.b(name2, "title")) {
                        z5 = false;
                    } else if (i4.b.b(name2, "programme")) {
                        if (!z6 || str3.length() <= 0) {
                            j5 = 0;
                        } else {
                            j5 = 0;
                            if (jD > 0) {
                                k kVar = new k(str3, jD, jD2);
                                String string3 = kotlin.text.x.f1(kotlin.text.x.Q0(kotlin.text.x.Q0(str2, ".id", "", false), ".my", "", false)).toString();
                                String strQ0 = kotlin.text.x.Q0(string3, " ", "", false);
                                LinkedHashMap linkedHashMap = f4374a;
                                Object arrayList = linkedHashMap.get(str2);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(str2, arrayList);
                                }
                                ((List) arrayList).add(kVar);
                                Object arrayList2 = linkedHashMap.get(string3);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    linkedHashMap.put(string3, arrayList2);
                                }
                                ((List) arrayList2).add(kVar);
                                Object arrayList3 = linkedHashMap.get(strQ0);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    linkedHashMap.put(strQ0, arrayList3);
                                }
                                ((List) arrayList3).add(kVar);
                            }
                        }
                        set = set;
                        str2 = "";
                        str3 = str2;
                        jD = j5;
                        jD2 = jD;
                        z6 = false;
                    } else {
                        str = str2;
                        set = set;
                        str2 = str;
                    }
                } else if (eventType == 4 && z5) {
                    String text = xmlPullParserNewPullParser.getText();
                    str3 = (text == null || (string = kotlin.text.x.f1(text).toString()) == null) ? "" : string;
                } else {
                    set = set;
                    str = str2;
                    str2 = str;
                }
                eventType = xmlPullParserNewPullParser.next();
            }
        } catch (Exception unused) {
        }
    }

    public static k b(String str) {
        List listW0;
        i4.b.p(str, "tvgId");
        Object obj = null;
        try {
            LinkedHashMap linkedHashMap = f4374a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            i4.b.o(lowerCase, "toLowerCase(...)");
            List list = (List) linkedHashMap.get(lowerCase);
            listW0 = list != null ? kotlin.collections.n.W0(list) : null;
        } catch (Exception unused) {
        }
        if (listW0 == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Object obj2 : listW0) {
            k kVar = (k) obj2;
            long j5 = kVar.f4387b;
            if (jCurrentTimeMillis <= kVar.f4388c && j5 <= jCurrentTimeMillis) {
                obj = obj2;
                break;
            }
        }
        return (k) obj;
    }

    public static k c(String str) {
        List listW0;
        Object next;
        int i5;
        i4.b.p(str, "tvgId");
        Object obj = null;
        try {
            LinkedHashMap linkedHashMap = f4374a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            i4.b.o(lowerCase, "toLowerCase(...)");
            List list = (List) linkedHashMap.get(lowerCase);
            listW0 = list != null ? kotlin.collections.n.W0(list) : null;
        } catch (Exception unused) {
        }
        if (listW0 == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list2 = listW0;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            k kVar = (k) next;
            long j5 = kVar.f4387b;
            if (jCurrentTimeMillis <= kVar.f4388c && j5 <= jCurrentTimeMillis) {
                break;
            }
        }
        k kVar2 = (k) next;
        if (kVar2 != null) {
            int iIndexOf = listW0.indexOf(kVar2);
            if (iIndexOf == -1 || (i5 = iIndexOf + 1) >= listW0.size()) {
                return null;
            }
            return (k) listW0.get(i5);
        }
        for (Object obj2 : list2) {
            if (((k) obj2).f4387b > jCurrentTimeMillis) {
                obj = obj2;
                break;
            }
        }
        return (k) obj;
    }

    public static long d(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        try {
            try {
                Date date = f4375b.parse(str);
                if (date != null) {
                    return date.getTime();
                }
                return 0L;
            } catch (Exception unused) {
                Date date2 = f4376c.parse(str);
                if (date2 != null) {
                    return date2.getTime();
                }
                return 0L;
            }
        } catch (Exception unused2) {
            return 0L;
        }
        return 0L;
    }
}
