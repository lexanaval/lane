package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r49 {

    /* JADX INFO: renamed from: a */
    public final h19 f29993a;

    /* JADX INFO: renamed from: b */
    public final ky5 f29994b = i15.m4847q(null);

    public r49(h19 h19Var) {
        this.f29993a = h19Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9202a(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!nl8.m7654p0(((C0568pa) obj).f26978a)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            C0568pa c0568pa = (C0568pa) obj2;
            if (hashSet.add(new ox5(c0568pa.f26981d, c0568pa.f26978a))) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        if (size2 == 0) {
            m9203b(null);
        } else if (size2 != 1) {
            m9203b(arrayList2);
        } else {
            m9203b(null);
            this.f29993a.mo37c(xb1.m12058i0(arrayList2));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9203b(ArrayList arrayList) {
        this.f29994b.setValue(arrayList);
    }
}
