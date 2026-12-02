package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iq5 {

    /* JADX INFO: renamed from: a */
    public final List f15026a;

    /* JADX INFO: renamed from: b */
    public final List f15027b;

    /* JADX INFO: renamed from: c */
    public final boolean f15028c;

    /* JADX INFO: renamed from: d */
    public final uk5 f15029d;

    /* JADX INFO: renamed from: e */
    public final String f15030e;

    /* JADX INFO: renamed from: f */
    public final lp5 f15031f;

    /* JADX INFO: renamed from: g */
    public final Map f15032g;

    public iq5(List list, List list2, boolean z, uk5 uk5Var, String str, lp5 lp5Var, Map map) {
        lp5Var.getClass();
        this.f15026a = list;
        this.f15027b = list2;
        this.f15028c = z;
        this.f15029d = uk5Var;
        this.f15030e = str;
        this.f15031f = lp5Var;
        this.f15032g = map;
    }

    /* JADX INFO: renamed from: a */
    public static iq5 m5237a(iq5 iq5Var, ArrayList arrayList, ArrayList arrayList2, boolean z, uk5 uk5Var, String str, lp5 lp5Var, Map map, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = iq5Var.f15026a;
        }
        List list2 = list;
        List list3 = arrayList2;
        if ((i & 2) != 0) {
            list3 = iq5Var.f15027b;
        }
        List list4 = list3;
        if ((i & 4) != 0) {
            z = iq5Var.f15028c;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            uk5Var = iq5Var.f15029d;
        }
        uk5 uk5Var2 = uk5Var;
        if ((i & 16) != 0) {
            str = iq5Var.f15030e;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            lp5Var = iq5Var.f15031f;
        }
        lp5 lp5Var2 = lp5Var;
        if ((i & 64) != 0) {
            map = iq5Var.f15032g;
        }
        Map map2 = map;
        iq5Var.getClass();
        list2.getClass();
        list4.getClass();
        str2.getClass();
        lp5Var2.getClass();
        map2.getClass();
        return new iq5(list2, list4, z2, uk5Var2, str2, lp5Var2, map2);
    }

    /* JADX INFO: renamed from: b */
    public final es6 m5238b() {
        es6 es6Var = (es6) this.f15032g.get(this.f15031f);
        return es6Var == null ? es6.f8336k : es6Var;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m5239c() {
        String string = nl8.m7639L0(this.f15030e).toString();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f15026a) {
            j39 j39Var = (j39) obj;
            if (nl8.m7641c0(j39Var.f15653c, string, true) || nl8.m7641c0(j39Var.f15654d, string, true)) {
                arrayList.add(obj);
            }
        }
        es6 es6Var = (es6) this.f15032g.get(lp5.Tracks);
        if (es6Var == null) {
            es6Var = es6.f8336k;
        }
        if (es6Var == es6.f8336k) {
            return arrayList;
        }
        List listM12032L0 = xb1.m12032L0(xb1.m12048Z0(arrayList), new b30(new eq5(es6Var, (byte) 0), (byte) 2));
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12032L0, 10));
        Iterator it = listM12032L0.iterator();
        while (it.hasNext()) {
            arrayList2.add((j39) ((ix3) it.next()).f15338b);
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq5)) {
            return false;
        }
        iq5 iq5Var = (iq5) obj;
        return z14.m12812k(this.f15026a, iq5Var.f15026a) && z14.m12812k(this.f15027b, iq5Var.f15027b) && this.f15028c == iq5Var.f15028c && z14.m12812k(this.f15029d, iq5Var.f15029d) && z14.m12812k(this.f15030e, iq5Var.f15030e) && this.f15031f == iq5Var.f15031f && z14.m12812k(this.f15032g, iq5Var.f15032g);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11682a(this.f15026a.hashCode() * 31, 31, this.f15027b), 31, this.f15028c);
        uk5 uk5Var = this.f15029d;
        return this.f15032g.hashCode() + ((this.f15031f.hashCode() + wv8.m11684c((iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31, this.f15030e, 31)) * 31);
    }

    public final String toString() {
        return "OfflineMusicUiState(tracks=" + this.f15026a + ", collections=" + this.f15027b + ", isLoading=" + this.f15028c + ", error=" + this.f15029d + ", query=" + this.f15030e + ", filter=" + this.f15031f + ", sorts=" + this.f15032g + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ iq5(int i, uk5 uk5Var) {
        uk5Var = (i & 8) != 0 ? null : uk5Var;
        lp5 lp5Var = lp5.Tracks;
        xn2 xn2Var = xn2.f40641i;
        wn2 wn2Var = wn2.f38991i;
        this(wn2Var, wn2Var, false, uk5Var, "", lp5Var, xn2Var);
    }
}
