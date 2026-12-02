package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s30 {

    /* JADX INFO: renamed from: a */
    public final List f31506a;

    /* JADX INFO: renamed from: b */
    public final Integer f31507b;

    /* JADX INFO: renamed from: c */
    public final boolean f31508c;

    /* JADX INFO: renamed from: d */
    public final boolean f31509d;

    public /* synthetic */ s30(ArrayList arrayList, Integer num, int i) {
        this((i & 1) != 0 ? wn2.f38991i : arrayList, (i & 2) != 0 ? null : num, false, false);
    }

    /* JADX INFO: renamed from: b */
    public static s30 m9569b(s30 s30Var, boolean z, boolean z2, int i) {
        List list = s30Var.f31506a;
        Integer num = s30Var.f31507b;
        if ((i & 8) != 0) {
            z2 = s30Var.f31509d;
        }
        s30Var.getClass();
        list.getClass();
        return new s30(list, num, z, z2);
    }

    /* JADX INFO: renamed from: a */
    public final s30 m9570a(kx5 kx5Var) {
        kx5Var.getClass();
        int i = kx5Var.f18784e;
        Iterable iterable = i > 0 ? kx5Var.f18780a : wn2.f38991i;
        HashSet hashSet = new HashSet();
        List list = this.f31506a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((j39) it.next()).f15651a);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            j39 j39Var = (j39) obj;
            if (!nl8.m7654p0(j39Var.f15651a) && hashSet.add(j39Var.f15651a)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListM12073x0 = xb1.m12073x0(list, arrayList);
        int i2 = kx5Var.f18782c;
        return new s30(arrayListM12073x0, i2 < i ? Integer.valueOf(i2 + 1) : null, 12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s30)) {
            return false;
        }
        s30 s30Var = (s30) obj;
        return z14.m12812k(this.f31506a, s30Var.f31506a) && z14.m12812k(this.f31507b, s30Var.f31507b) && this.f31508c == s30Var.f31508c && this.f31509d == s30Var.f31509d;
    }

    public final int hashCode() {
        int iHashCode = this.f31506a.hashCode() * 31;
        Integer num = this.f31507b;
        return Boolean.hashCode(this.f31509d) + wv8.m11683b((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.f31508c);
    }

    public final String toString() {
        return "ArtistRecentTracksState(tracks=" + this.f31506a + ", nextPage=" + this.f31507b + ", isLoading=" + this.f31508c + ", hasError=" + this.f31509d + ")";
    }

    public s30(List list, Integer num, boolean z, boolean z2) {
        this.f31506a = list;
        this.f31507b = num;
        this.f31508c = z;
        this.f31509d = z2;
    }
}
