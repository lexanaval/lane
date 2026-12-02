package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nj5 {

    /* JADX INFO: renamed from: a */
    public final List f23928a;

    /* JADX INFO: renamed from: b */
    public final int f23929b;

    public nj5(int i, List list) {
        this.f23928a = list;
        this.f23929b = i;
        if (list.isEmpty() && i == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i >= 0 && i < size) {
                return;
            }
        }
        b85.m944n(tc5.m10175r(i, "Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", "', bounds = '"), zl5.m13045x(list), "'.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nj5.class != obj.getClass()) {
            return false;
        }
        nj5 nj5Var = (nj5) obj;
        return this.f23929b == nj5Var.f23929b && z14.m12812k(this.f23928a, nj5Var.f23928a);
    }

    public final int hashCode() {
        return this.f23928a.hashCode() + (this.f23929b * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f23929b + ", mergedHistory=" + this.f23928a + ')';
    }

    public nj5() {
        this(-1, wn2.f38991i);
    }
}
