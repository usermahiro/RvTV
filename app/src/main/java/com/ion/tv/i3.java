package com.ion.tv;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.C;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class i3 extends d4.i implements k4.p {
    final /* synthetic */ Context $context;
    final /* synthetic */ k4.p $onProgress;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(k4.p pVar, Context context, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$onProgress = pVar;
        this.$context = context;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new i3(this.$onProgress, this.$context, hVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:143|241|144|145|262|146|147|256|148|149|258|150|151|254|152|(1:154)|155|(1:160)|163|(2:265|165)(8:166|247|167|(1:169)(1:173)|252|174|(1:268)(5:177|178|(1:180)(1:181)|182|(1:266)(1:269))|187)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:166|247|167|(1:169)(1:173)|252|174|(1:268)(5:177|178|(1:180)(1:181)|182|(1:266)(1:269))|187) */
    /* JADX WARN: Code duplicated, block: B:114:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d2 A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02e1 A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f0 A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:125:0x0301  */
    /* JADX WARN: Code duplicated, block: B:128:0x030a A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0312  */
    /* JADX WARN: Code duplicated, block: B:134:0x031b A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x031e A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0350 A[Catch: Exception -> 0x0513, TRY_LEAVE, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0358  */
    /* JADX WARN: Code duplicated, block: B:143:0x036a  */
    /* JADX WARN: Code duplicated, block: B:154:0x0391  */
    /* JADX WARN: Code duplicated, block: B:157:0x03b3 A[Catch: Exception -> 0x03c0, TryCatch #11 {Exception -> 0x03c0, blocks: (B:152:0x0386, B:155:0x0393, B:157:0x03b3, B:160:0x03ba, B:163:0x03c7, B:166:0x03e6), top: B:254:0x0386 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x03e6 A[Catch: Exception -> 0x03c0, TRY_LEAVE, TryCatch #11 {Exception -> 0x03c0, blocks: (B:152:0x0386, B:155:0x0393, B:157:0x03b3, B:160:0x03ba, B:163:0x03c7, B:166:0x03e6), top: B:254:0x0386 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03f0 A[Catch: Exception -> 0x03f5, TRY_LEAVE, TryCatch #7 {Exception -> 0x03f5, blocks: (B:167:0x03ec, B:169:0x03f0), top: B:247:0x03ec }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:176:0x0400 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x043a  */
    /* JADX WARN: Code duplicated, block: B:199:0x043b A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0459 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:202:0x045a  */
    /* JADX WARN: Code duplicated, block: B:207:0x048c A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0492 A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x04be A[Catch: Exception -> 0x0513, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:214:0x04c3 A[Catch: Exception -> 0x0513, TRY_LEAVE, TryCatch #9 {Exception -> 0x0513, blocks: (B:7:0x003d, B:205:0x0468, B:207:0x048c, B:209:0x0492, B:211:0x04be, B:214:0x04c3, B:225:0x050d, B:227:0x0510, B:196:0x0435, B:199:0x043b, B:12:0x005e, B:18:0x009b, B:21:0x00ad, B:23:0x00bf, B:26:0x00cf, B:29:0x00d9, B:40:0x012e, B:44:0x013a, B:47:0x0143, B:69:0x0197, B:73:0x01a4, B:115:0x02cc, B:117:0x02d2, B:119:0x02e1, B:120:0x02ea, B:122:0x02f0, B:126:0x0302, B:128:0x030a, B:131:0x0313, B:132:0x0315, B:134:0x031b, B:136:0x031e, B:138:0x0350, B:113:0x02c7, B:67:0x0192, B:15:0x0067, B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:251:0x0019, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:217:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:222:0x04d6 A[Catch: Exception -> 0x050d, TryCatch #3 {Exception -> 0x050d, blocks: (B:220:0x04d1, B:222:0x04d6, B:223:0x04e1), top: B:239:0x04d1, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x04d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x03df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0413 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x03c0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03c1, code lost:
    
        r9 = r18;
        r11 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03f5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03f6, code lost:
    
        r9 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0411, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x041c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x041d, code lost:
    
        r21 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0420, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0421, code lost:
    
        r20 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0424, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0425, code lost:
    
        r19 = r10;
        r21 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x042c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x042d, code lost:
    
        r19 = r10;
        r21 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0435, code lost:
    
        r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0438, code lost:
    
        if (r1 >= r3) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x043b, code lost:
    
        r8.L$0 = r6;
        r8.L$1 = r7;
        r8.L$2 = r14;
        r8.L$3 = r15;
        r8.L$4 = r9;
        r8.L$5 = r11;
        r8.I$0 = r1;
        r8.I$1 = r3;
        r8.I$2 = r2;
        r8.label = 2;
        r0 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0457, code lost:
    
        if (kotlinx.coroutines.f0.d(1000, r8) == r5) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0459, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x045a, code lost:
    
        r11 = r0;
        r0 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r2v26, types: [android.content.SharedPreferences$Editor] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x045a -> B:203:0x045c). Please report as a decompilation issue!!! */
    @Override // d4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        FirebaseRemoteConfig firebaseRemoteConfig;
        Object objV;
        kotlin.coroutines.intrinsics.a aVar;
        String str;
        String str2;
        String string;
        SharedPreferences sharedPreferences;
        File file;
        String str3;
        byte[] bArr;
        String string2;
        SharedPreferences sharedPreferences2;
        File file2;
        String str4;
        String str5;
        byte[] bArrB;
        Object I;
        int i5;
        int i6;
        int i7;
        i3 i3Var;
        SharedPreferences sharedPreferences3;
        String string3;
        String string4;
        okhttp3.i0 i0Var;
        String strI;
        boolean z5;
        int i8;
        String str6;
        String str7;
        Object r11;
        byte[] bArr2;
        Object r20;
        String string5;
        okhttp3.e0 e0Var;
        okhttp3.i0 i0VarExecute;
        okhttp3.k0 k0Var;
        kotlin.coroutines.intrinsics.a aVar2 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i9 = this.label;
        String str8 = "playlist_cache";
        String str9 = "";
        try {
            if (i9 != 0) {
                if (i9 == 1) {
                    firebaseRemoteConfig = (FirebaseRemoteConfig) this.L$0;
                    i2.f.m0(obj);
                    objV = obj;
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i10 = this.I$2;
                    int i11 = this.I$1;
                    int i12 = this.I$0;
                    String str10 = (String) this.L$5;
                    byte[] bArr3 = (byte[]) this.L$4;
                    str5 = (String) this.L$3;
                    File file3 = (File) this.L$2;
                    sharedPreferences2 = (SharedPreferences) this.L$1;
                    String str11 = (String) this.L$0;
                    i2.f.m0(obj);
                    str6 = "playlist_cache";
                    file2 = file3;
                    str7 = "";
                    r11 = str10;
                    str3 = "etag";
                    bArrB = bArr3;
                    str4 = str11;
                    i3Var = this;
                    i6 = i10;
                    i5 = i12;
                    i7 = i11;
                }
                str8 = str6;
                str9 = str7;
                I = r11;
                while (i5 < i7) {
                    i8 = i5 + 1;
                    bArr2 = bArrB;
                    SharedPreferences sharedPreferences4 = i3Var.$context.getSharedPreferences(str8, 0);
                    str6 = str8;
                    byte[] bArr4 = {115, 51, 99, 117, 114, 51, 95, 100, 48, 119, 110, 108, 48, 52, 100, 95, 116, 48, 107, 51, 110};
                    r20 = I;
                    str7 = str9;
                    Charset charset = kotlin.text.a.f5945a;
                    string5 = sharedPreferences4.getString("cached_playlist_token", new String(bArr4, charset));
                    if (string5 == null) {
                        string5 = str7;
                    }
                    e0Var = new okhttp3.e0();
                    e0Var.e(str4);
                    e0Var.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36");
                    e0Var.c(new String("X-Ion-Token".getBytes(), charset), string5);
                    if (str5 != null && str5.length() != 0) {
                        e0Var.c("If-None-Match", str5);
                    }
                    i0VarExecute = FirebasePerfOkHttpClient.execute(j3.a(i3Var.$context).a(e0Var.b()));
                    if (i0VarExecute.f6779o == 304) {
                        bArrB = bArr2;
                        I = r20;
                        i6 = 1;
                        break;
                    }
                    I = okhttp3.i0.i(i0VarExecute, "ETag");
                    k0Var = i0VarExecute.f6782r;
                    if (k0Var != null) {
                        bArrB = k0Var.b();
                    } else {
                        bArrB = null;
                    }
                    if (!i0VarExecute.k() && bArrB != null) {
                        if (!(bArrB.length == 0)) {
                            break;
                        }
                    }
                    i5 = i8;
                    str8 = str6;
                    str9 = str7;
                }
                k4.p pVar = i3Var.$onProgress;
                Integer num = new Integer(70);
                String string6 = i3Var.$context.getString(R.string.splash_downloading);
                i4.b.o(string6, "getString(...)");
                pVar.invoke(num, string6);
                if (i6 != 0) {
                    if (!file2.exists()) {
                        return Boolean.FALSE;
                    }
                    j3.f4379a = true;
                    k4.p pVar2 = i3Var.$onProgress;
                    Integer num2 = new Integer(90);
                    String string7 = i3Var.$context.getString(R.string.splash_securing);
                    i4.b.o(string7, "getString(...)");
                    pVar2.invoke(num2, string7);
                    k4.p pVar3 = i3Var.$onProgress;
                    Integer num3 = new Integer(100);
                    String string8 = i3Var.$context.getString(R.string.splash_ready);
                    i4.b.o(string8, "getString(...)");
                    pVar3.invoke(num3, string8);
                    return Boolean.TRUE;
                }
                if (bArrB != null) {
                    if (bArrB.length == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5) {
                        try {
                            i4.b.u0(file2, bArrB);
                            if (I != 0) {
                                sharedPreferences2.edit().putString(str3, I).apply();
                            }
                            j3.f4379a = true;
                            k4.p pVar4 = i3Var.$onProgress;
                            Integer num4 = new Integer(90);
                            String string9 = i3Var.$context.getString(R.string.splash_securing);
                            i4.b.o(string9, "getString(...)");
                            pVar4.invoke(num4, string9);
                            k4.p pVar5 = i3Var.$onProgress;
                            Integer num5 = new Integer(100);
                            String string10 = i3Var.$context.getString(R.string.splash_ready);
                            i4.b.o(string10, "getString(...)");
                            pVar5.invoke(num5, string10);
                            return Boolean.TRUE;
                        } catch (Exception unused) {
                            return Boolean.FALSE;
                        }
                    }
                }
                return Boolean.FALSE;
            }
            i2.f.m0(obj);
            k4.p pVar6 = this.$onProgress;
            Integer num6 = new Integer(10);
            String string11 = this.$context.getString(R.string.splash_connecting);
            i4.b.o(string11, "getString(...)");
            pVar6.invoke(num6, string11);
            firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
            i4.b.o(firebaseRemoteConfig, "getInstance(...)");
            h3 h3Var = new h3(firebaseRemoteConfig, null);
            this.L$0 = firebaseRemoteConfig;
            this.label = 1;
            objV = kotlinx.coroutines.f0.v(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, h3Var, this);
            if (objV == aVar2) {
                return aVar2;
            }
            SharedPreferences sharedPreferences5 = this.$context.getSharedPreferences("ui_prefs", 0);
            String string12 = sharedPreferences5.getString("lu", "");
            if (string12 == null) {
                string12 = "";
            }
            String string13 = sharedPreferences5.getString("vid", null);
            long j5 = sharedPreferences5.getLong("vx", 0L);
            if (string12.length() == 0) {
                String string14 = this.$context.getSharedPreferences("playlist_cache", 0).getString("cached_drm_base", "");
                if (string14 == null) {
                    string14 = "";
                }
                aVar = aVar2;
                if (string14.length() > 0) {
                    string12 = kotlin.text.x.e1(string14).concat("/view.php");
                    sharedPreferences5.edit().putString("lu", string12).apply();
                } else {
                    try {
                        String string15 = firebaseRemoteConfig.getString("session_url");
                        i4.b.o(string15, "getString(...)");
                        if (string15.length() > 0) {
                            try {
                                sharedPreferences5.edit().putString("lu", string15).apply();
                            } catch (Exception unused2) {
                            }
                            string12 = string15;
                        } else {
                            String string16 = firebaseRemoteConfig.getString("drm_base_url");
                            i4.b.o(string16, "getString(...)");
                            if (string16.length() > 0) {
                                string12 = kotlin.text.x.e1(string16).concat("/view.php");
                                sharedPreferences5.edit().putString("lu", string12).apply();
                            }
                        }
                    } catch (Exception unused3) {
                    }
                }
            } else {
                aVar = aVar2;
            }
            boolean z6 = sharedPreferences5.getString("sk", null) != null;
            FirebaseRemoteConfig firebaseRemoteConfig2 = firebaseRemoteConfig;
            if (string12.length() > 0 && (string13 == null || System.currentTimeMillis() >= j5 || !z6)) {
                try {
                    s3 s3Var = new s3(this.$context);
                    s3Var.l(string12);
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    kotlin.jvm.internal.q qVar = new kotlin.jvm.internal.q();
                    s3Var.j(new f3(qVar, countDownLatch));
                    str = string13;
                    str2 = "etag";
                    try {
                        countDownLatch.await(10L, TimeUnit.SECONDS);
                        if (qVar.element) {
                            string13 = sharedPreferences5.getString("vid", null);
                            try {
                                j5 = sharedPreferences5.getLong("vx", 0L);
                            } catch (Exception e6) {
                                e = e6;
                                e.getMessage();
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        string13 = str;
                    }
                } catch (Exception e8) {
                    e = e8;
                    str2 = "etag";
                }
                int i13 = 3;
                if (string12.length() > 0 || string13 == null || System.currentTimeMillis() >= j5) {
                    string = "";
                } else {
                    try {
                        String strQ0 = kotlin.text.x.Q0(string12, "view.php", "style.php", false);
                        s3 s3Var2 = new s3(this.$context);
                        okhttp3.a0 a0Var = new okhttp3.a0();
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        a0Var.a(10L, timeUnit);
                        a0Var.c(10L, timeUnit);
                        a0Var.f6675h = false;
                        okhttp3.b0 b0Var = new okhttp3.b0(a0Var);
                        int i14 = 1;
                        while (true) {
                            if (i14 >= i13) {
                                i0Var = null;
                                break;
                            }
                            LinkedHashMap linkedHashMapM = s3Var2.m("config");
                            okhttp3.e0 e0Var2 = new okhttp3.e0();
                            e0Var2.e(strQ0);
                            for (Map.Entry entry : linkedHashMapM.entrySet()) {
                                e0Var2.c((String) entry.getKey(), (String) entry.getValue());
                                strQ0 = strQ0;
                            }
                            String str12 = strQ0;
                            okhttp3.i0 i0VarExecute2 = FirebasePerfOkHttpClient.execute(b0Var.a(e0Var2.b()));
                            if (i0VarExecute2.f6779o == 200) {
                                i0Var = i0VarExecute2;
                                break;
                            }
                            i0VarExecute2.close();
                            if (i14 == 1) {
                                s3Var2.l(string12);
                                s3Var2.b();
                            }
                            i14++;
                            strQ0 = str12;
                            i13 = 3;
                        }
                        if (i0Var == null || i0Var.f6779o != 200) {
                            string = "";
                        } else {
                            okhttp3.k0 k0Var2 = i0Var.f6782r;
                            if (k0Var2 == null || (strI = k0Var2.i()) == null) {
                                strI = "";
                            }
                            i0Var.close();
                            JSONObject jSONObject = new JSONObject(strI);
                            string = jSONObject.optString("playlist_url", "");
                            i4.b.o(string, "optString(...)");
                            try {
                                String strOptString = jSONObject.optString("key_part_b", "");
                                i4.b.o(strOptString, "optString(...)");
                                j3.f4380b = strOptString;
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clearkey_auto");
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    int length = jSONArrayOptJSONArray.length();
                                    int i15 = 0;
                                    while (i15 < length) {
                                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i15);
                                        String strOptString2 = jSONObject2.optString("match", "");
                                        i4.b.o(strOptString2, "optString(...)");
                                        JSONArray jSONArray = jSONArrayOptJSONArray;
                                        String strOptString3 = jSONObject2.optString("replace_play", "");
                                        i4.b.o(strOptString3, "optString(...)");
                                        int i16 = length;
                                        String strOptString4 = jSONObject2.optString("replace_key", "");
                                        i4.b.o(strOptString4, "optString(...)");
                                        arrayList.add(new e(strOptString2, strOptString3, strOptString4));
                                        i15++;
                                        jSONArrayOptJSONArray = jSONArray;
                                        length = i16;
                                    }
                                    MainActivity.Companion.getClass();
                                    MainActivity.clearKeyPatterns = arrayList;
                                    arrayList.size();
                                }
                                kotlin.text.y.i1(40, string);
                            } catch (Exception e9) {
                                e = e9;
                                e.getMessage();
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        string = "";
                    }
                }
                if (string.length() == 0) {
                    string = firebaseRemoteConfig2.getString("playlist_url");
                    i4.b.o(string, "getString(...)");
                    if (j3.f4380b.length() == 0) {
                        String string17 = firebaseRemoteConfig2.getString("key_part_b");
                        i4.b.o(string17, "getString(...)");
                        j3.f4380b = string17;
                    }
                }
                if (string.length() == 0) {
                    sharedPreferences3 = this.$context.getSharedPreferences("playlist_cache", 0);
                    string3 = sharedPreferences3.getString("cached_url", "");
                    if (string3 == null) {
                        string = "";
                    } else {
                        string = string3;
                    }
                    if (j3.f4380b.length() == 0) {
                        string4 = sharedPreferences3.getString("cached_key_b", "");
                        if (string4 == null) {
                            string4 = "";
                        }
                        j3.f4380b = string4;
                    }
                }
                if (string.length() == 0) {
                    return Boolean.FALSE;
                }
                k4.p pVar7 = this.$onProgress;
                Integer num7 = new Integer(40);
                String string18 = this.$context.getString(R.string.splash_checking_update);
                i4.b.o(string18, "getString(...)");
                pVar7.invoke(num7, string18);
                sharedPreferences = this.$context.getSharedPreferences("playlist_cache", 0);
                file = new File(this.$context.getCacheDir(), "playlist_cache.enc");
                if (file.exists()) {
                    str3 = str2;
                    bArr = null;
                    string2 = sharedPreferences.getString(str3, null);
                } else {
                    str3 = str2;
                    bArr = null;
                    string2 = null;
                }
                sharedPreferences2 = sharedPreferences;
                file2 = file;
                str4 = string;
                str5 = string2;
                bArrB = bArr;
                I = bArrB;
                aVar2 = aVar;
                i5 = 0;
                i6 = 0;
                i7 = 3;
                i3Var = this;
                while (i5 < i7) {
                    i8 = i5 + 1;
                    bArr2 = bArrB;
                    SharedPreferences sharedPreferences6 = i3Var.$context.getSharedPreferences(str8, 0);
                    str6 = str8;
                    byte[] bArr5 = {115, 51, 99, 117, 114, 51, 95, 100, 48, 119, 110, 108, 48, 52, 100, 95, 116, 48, 107, 51, 110};
                    r20 = I;
                    str7 = str9;
                    Charset charset2 = kotlin.text.a.f5945a;
                    string5 = sharedPreferences6.getString("cached_playlist_token", new String(bArr5, charset2));
                    if (string5 == null) {
                        string5 = str7;
                    }
                    e0Var = new okhttp3.e0();
                    e0Var.e(str4);
                    e0Var.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36");
                    e0Var.c(new String("X-Ion-Token".getBytes(), charset2), string5);
                    if (str5 != null) {
                        e0Var.c("If-None-Match", str5);
                    }
                    i0VarExecute = FirebasePerfOkHttpClient.execute(j3.a(i3Var.$context).a(e0Var.b()));
                    if (i0VarExecute.f6779o == 304) {
                        bArrB = bArr2;
                        I = r20;
                        i6 = 1;
                        break;
                    }
                    I = okhttp3.i0.i(i0VarExecute, "ETag");
                    k0Var = i0VarExecute.f6782r;
                    if (k0Var != null) {
                        bArrB = k0Var.b();
                    } else {
                        bArrB = null;
                    }
                    if (!i0VarExecute.k()) {
                    }
                    i5 = i8;
                    str8 = str6;
                    str9 = str7;
                }
                k4.p pVar8 = i3Var.$onProgress;
                Integer num8 = new Integer(70);
                String string19 = i3Var.$context.getString(R.string.splash_downloading);
                i4.b.o(string19, "getString(...)");
                pVar8.invoke(num8, string19);
                if (i6 != 0) {
                    if (!file2.exists()) {
                        return Boolean.FALSE;
                    }
                    j3.f4379a = true;
                    k4.p pVar9 = i3Var.$onProgress;
                    Integer num9 = new Integer(90);
                    String string20 = i3Var.$context.getString(R.string.splash_securing);
                    i4.b.o(string20, "getString(...)");
                    pVar9.invoke(num9, string20);
                    k4.p pVar10 = i3Var.$onProgress;
                    Integer num10 = new Integer(100);
                    String string21 = i3Var.$context.getString(R.string.splash_ready);
                    i4.b.o(string21, "getString(...)");
                    pVar10.invoke(num10, string21);
                    return Boolean.TRUE;
                }
                if (bArrB != null) {
                    if (bArrB.length == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5) {
                        i4.b.u0(file2, bArrB);
                        if (I != 0) {
                            sharedPreferences2.edit().putString(str3, I).apply();
                        }
                        j3.f4379a = true;
                        k4.p pVar11 = i3Var.$onProgress;
                        Integer num11 = new Integer(90);
                        String string22 = i3Var.$context.getString(R.string.splash_securing);
                        i4.b.o(string22, "getString(...)");
                        pVar11.invoke(num11, string22);
                        k4.p pVar12 = i3Var.$onProgress;
                        Integer num12 = new Integer(100);
                        String string110 = i3Var.$context.getString(R.string.splash_ready);
                        i4.b.o(string110, "getString(...)");
                        pVar12.invoke(num12, string110);
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            }
            str = string13;
            str2 = "etag";
            string13 = str;
            int i17 = 3;
            if (string12.length() > 0) {
                string = "";
            } else {
                string = "";
            }
            if (string.length() == 0) {
                string = firebaseRemoteConfig2.getString("playlist_url");
                i4.b.o(string, "getString(...)");
                if (j3.f4380b.length() == 0) {
                    String string111 = firebaseRemoteConfig2.getString("key_part_b");
                    i4.b.o(string111, "getString(...)");
                    j3.f4380b = string111;
                }
            }
            if (string.length() == 0) {
                sharedPreferences3 = this.$context.getSharedPreferences("playlist_cache", 0);
                string3 = sharedPreferences3.getString("cached_url", "");
                if (string3 == null) {
                    string = "";
                } else {
                    string = string3;
                }
                if (j3.f4380b.length() == 0) {
                    string4 = sharedPreferences3.getString("cached_key_b", "");
                    if (string4 == null) {
                        string4 = "";
                    }
                    j3.f4380b = string4;
                }
            }
            if (string.length() == 0) {
                return Boolean.FALSE;
            }
            k4.p pVar13 = this.$onProgress;
            Integer num13 = new Integer(40);
            String string112 = this.$context.getString(R.string.splash_checking_update);
            i4.b.o(string112, "getString(...)");
            pVar13.invoke(num13, string112);
            sharedPreferences = this.$context.getSharedPreferences("playlist_cache", 0);
            file = new File(this.$context.getCacheDir(), "playlist_cache.enc");
            if (file.exists()) {
                str3 = str2;
                bArr = null;
                string2 = sharedPreferences.getString(str3, null);
            } else {
                str3 = str2;
                bArr = null;
                string2 = null;
            }
            sharedPreferences2 = sharedPreferences;
            file2 = file;
            str4 = string;
            str5 = string2;
            bArrB = bArr;
            I = bArrB;
            aVar2 = aVar;
            i5 = 0;
            i6 = 0;
            i7 = 3;
            i3Var = this;
            while (i5 < i7) {
                i8 = i5 + 1;
                bArr2 = bArrB;
                SharedPreferences sharedPreferences7 = i3Var.$context.getSharedPreferences(str8, 0);
                str6 = str8;
                byte[] bArr6 = {115, 51, 99, 117, 114, 51, 95, 100, 48, 119, 110, 108, 48, 52, 100, 95, 116, 48, 107, 51, 110};
                r20 = I;
                str7 = str9;
                Charset charset3 = kotlin.text.a.f5945a;
                string5 = sharedPreferences7.getString("cached_playlist_token", new String(bArr6, charset3));
                if (string5 == null) {
                    string5 = str7;
                }
                e0Var = new okhttp3.e0();
                e0Var.e(str4);
                e0Var.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36");
                e0Var.c(new String("X-Ion-Token".getBytes(), charset3), string5);
                if (str5 != null) {
                    e0Var.c("If-None-Match", str5);
                }
                i0VarExecute = FirebasePerfOkHttpClient.execute(j3.a(i3Var.$context).a(e0Var.b()));
                if (i0VarExecute.f6779o == 304) {
                    bArrB = bArr2;
                    I = r20;
                    i6 = 1;
                    break;
                }
                I = okhttp3.i0.i(i0VarExecute, "ETag");
                k0Var = i0VarExecute.f6782r;
                if (k0Var != null) {
                    bArrB = k0Var.b();
                } else {
                    bArrB = null;
                }
                if (!i0VarExecute.k()) {
                }
                i5 = i8;
                str8 = str6;
                str9 = str7;
            }
            k4.p pVar14 = i3Var.$onProgress;
            Integer num14 = new Integer(70);
            String string113 = i3Var.$context.getString(R.string.splash_downloading);
            i4.b.o(string113, "getString(...)");
            pVar14.invoke(num14, string113);
            if (i6 != 0) {
                if (!file2.exists()) {
                    return Boolean.FALSE;
                }
                j3.f4379a = true;
                k4.p pVar15 = i3Var.$onProgress;
                Integer num15 = new Integer(90);
                String string23 = i3Var.$context.getString(R.string.splash_securing);
                i4.b.o(string23, "getString(...)");
                pVar15.invoke(num15, string23);
                k4.p pVar16 = i3Var.$onProgress;
                Integer num16 = new Integer(100);
                String string24 = i3Var.$context.getString(R.string.splash_ready);
                i4.b.o(string24, "getString(...)");
                pVar16.invoke(num16, string24);
                return Boolean.TRUE;
            }
            if (bArrB != null) {
                if (bArrB.length == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    i4.b.u0(file2, bArrB);
                    if (I != 0) {
                        sharedPreferences2.edit().putString(str3, I).apply();
                    }
                    j3.f4379a = true;
                    k4.p pVar17 = i3Var.$onProgress;
                    Integer num17 = new Integer(90);
                    String string25 = i3Var.$context.getString(R.string.splash_securing);
                    i4.b.o(string25, "getString(...)");
                    pVar17.invoke(num17, string25);
                    k4.p pVar18 = i3Var.$onProgress;
                    Integer num18 = new Integer(100);
                    String string114 = i3Var.$context.getString(R.string.splash_ready);
                    i4.b.o(string114, "getString(...)");
                    pVar18.invoke(num18, string114);
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (Exception unused4) {
            return Boolean.FALSE;
        }
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((i3) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
