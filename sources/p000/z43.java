package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z43 {

    /* JADX INFO: renamed from: a */
    public final Map f42838a;

    /* JADX INFO: renamed from: b */
    public final long f42839b;

    /* JADX INFO: renamed from: c */
    public final int f42840c;

    /* JADX INFO: renamed from: d */
    public final Set f42841d;

    /* JADX INFO: renamed from: e */
    public final b17 f42842e;

    public z43(Map map, long j, int i, Set set, b17 b17Var) {
        map.getClass();
        set.getClass();
        this.f42838a = map;
        this.f42839b = j;
        this.f42840c = i;
        this.f42841d = set;
        this.f42842e = b17Var;
    }

    /* JADX INFO: renamed from: a */
    public static z43 m12887a(z43 z43Var, LinkedHashSet linkedHashSet, b17 b17Var, int i) {
        Map map = z43Var.f42838a;
        long j = z43Var.f42839b;
        int i2 = z43Var.f42840c;
        Set set = linkedHashSet;
        if ((i & 8) != 0) {
            set = z43Var.f42841d;
        }
        Set set2 = set;
        if ((i & 16) != 0) {
            b17Var = z43Var.f42842e;
        }
        z43Var.getClass();
        map.getClass();
        set2.getClass();
        return new z43(map, j, i2, set2, b17Var);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m12888b() {
        List listM12032L0 = xb1.m12032L0(this.f42838a.entrySet(), new c03((byte) 23));
        ArrayList arrayList = new ArrayList();
        Iterator it = listM12032L0.iterator();
        while (it.hasNext()) {
            xb1.m12045Y(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((c43) obj).f3686a)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z43)) {
            return false;
        }
        z43 z43Var = (z43) obj;
        return z14.m12812k(this.f42838a, z43Var.f42838a) && this.f42839b == z43Var.f42839b && this.f42840c == z43Var.f42840c && z14.m12812k(this.f42841d, z43Var.f42841d) && z14.m12812k(this.f42842e, z43Var.f42842e);
    }

    public final int hashCode() {
        int iM8175c = ov6.m8175c(this.f42841d, tc5.m10160c(this.f42840c, tc5.m10161d(this.f42838a.hashCode() * 31, 31, this.f42839b), 31), 31);
        b17 b17Var = this.f42842e;
        return iM8175c + (b17Var == null ? 0 : b17Var.hashCode());
    }

    public final String toString() {
        return "FriendsPresenceState(pages=" + this.f42838a + ", totalItems=" + this.f42839b + ", totalPages=" + this.f42840c + ", loadingPages=" + this.f42841d + ", error=" + this.f42842e + ")";
    }

    public /* synthetic */ z43() {
        this(xn2.f40641i, 0L, 0, co2.f4694i, null);
    }
}
