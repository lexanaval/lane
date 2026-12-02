package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ak1 implements bv6 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f957a;

    public ak1(ArrayList arrayList) {
        this.f957a = arrayList;
    }

    @Override // p000.bv6
    public final boolean test(Object obj) {
        ArrayList arrayList = this.f957a;
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!((bv6) obj2).test(obj)) {
                return false;
            }
        }
        return true;
    }
}
