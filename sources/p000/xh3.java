package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xh3 implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40297a;

    public xh3(int i) {
        this.f40297a = i;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        list.getClass();
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long j2 = j;
            arrayList.add(((o15) it.next()).mo30s(nl1.m7596a(j2, 0, 0, 0, 0, 10)));
            j = j2;
        }
        long j3 = j;
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            bf2.m1136e();
            return null;
        }
        int i = ((l36) it2.next()).f19043i;
        while (it2.hasNext()) {
            int i2 = ((l36) it2.next()).f19043i;
            if (i < i2) {
                i = i2;
            }
        }
        int iM8077g = ol1.m8077g(i, j3);
        int size = arrayList.size() - 1;
        int i3 = this.f40297a;
        return u15Var.mo7507T(iM8077g, ol1.m8076f((size * i3) + ((l36) xb1.m12067r0(arrayList)).f19044j, j3), xn2.f40641i, new wh3(arrayList, iM8077g, i3, (byte) 0));
    }
}
