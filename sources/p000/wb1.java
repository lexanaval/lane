package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wb1 extends jj5 {
    /* JADX INFO: renamed from: g */
    public Object mo5896g() {
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: h */
    public List mo5897h(Object obj) {
        List list = (List) obj;
        if (list == null) {
            return wn2.f38991i;
        }
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).toString());
        }
        return arrayList;
    }
}
