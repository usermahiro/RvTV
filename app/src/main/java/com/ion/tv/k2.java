package com.ion.tv;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class k2 extends d4.i implements k4.p {
    final /* synthetic */ LinkedHashSet<String> $epgUrlsToFetch;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(MainActivity mainActivity, LinkedHashSet<String> linkedHashSet, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = mainActivity;
        this.$epgUrlsToFetch = linkedHashSet;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new k2(this.this$0, this.$epgUrlsToFetch, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        Iterator<String> it;
        Set set;
        Object obj2;
        Object objU;
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i5 = this.label;
        if (i5 == 0) {
            i2.f.m0(obj);
            j.f4374a.clear();
            List<o> list = this.this$0.allChannels;
            ArrayList arrayList = new ArrayList();
            for (o oVar : list) {
                kotlin.collections.m.L0(i2.f.Q(oVar.f4420e, oVar.f4416a), arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (((String) obj3).length() > 0) {
                    arrayList2.add(obj3);
                }
            }
            Set setZ0 = kotlin.collections.n.Z0(arrayList2);
            setZ0.size();
            Objects.toString(kotlin.collections.n.U0(setZ0, 10));
            it = this.$epgUrlsToFetch.iterator();
            set = setZ0;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$1;
            set = (Set) this.L$0;
            i2.f.m0(obj);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj2 = b4.m.f2622a;
            if (!zHasNext) {
                this.this$0.updateBadgeLabels();
                return obj2;
            }
            String next = it.next();
            LinkedHashMap linkedHashMap = j.f4374a;
            i4.b.m(next);
            this.L$0 = set;
            this.L$1 = it;
            this.label = 1;
            if (next.length() != 0 && !set.isEmpty() && (objU = kotlinx.coroutines.f0.u(this, kotlinx.coroutines.n0.f6144b, new i(next, set, null))) == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED) {
                obj2 = objU;
            }
        } while (obj2 != aVar);
        return aVar;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((k2) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
