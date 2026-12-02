package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class e08 {
    public static final d08 Companion = new d08();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f6991c;

    /* JADX INFO: renamed from: a */
    public final List f6992a;

    /* JADX INFO: renamed from: b */
    public final List f6993b;

    static {
        ls7 ls7Var = new ls7((byte) 8);
        hj4 hj4Var = hj4.f12910j;
        f6991c = new kf4[]{o99.m7840K(hj4Var, ls7Var), o99.m7840K(hj4Var, new ls7((byte) 9))};
    }

    public /* synthetic */ e08(int i, List list, List list2) {
        int i2 = i & 1;
        wn2 wn2Var = wn2.f38991i;
        if (i2 == 0) {
            this.f6992a = wn2Var;
        } else {
            this.f6992a = list;
        }
        if ((i & 2) == 0) {
            this.f6993b = wn2Var;
        } else {
            this.f6993b = list2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static e08 m2724a(e08 e08Var, ArrayList arrayList, List list, int i) {
        List list2 = arrayList;
        if ((i & 1) != 0) {
            list2 = e08Var.f6992a;
        }
        if ((i & 2) != 0) {
            list = e08Var.f6993b;
        }
        e08Var.getClass();
        list2.getClass();
        list.getClass();
        return new e08(list2, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e08)) {
            return false;
        }
        e08 e08Var = (e08) obj;
        return z14.m12812k(this.f6992a, e08Var.f6992a) && z14.m12812k(this.f6993b, e08Var.f6993b);
    }

    public final int hashCode() {
        return this.f6993b.hashCode() + (this.f6992a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchHistorySnapshot(items=" + this.f6992a + ", pending=" + this.f6993b + ")";
    }

    public e08(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f6992a = list;
        this.f6993b = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ e08(int i, List list) {
        int i2 = i & 1;
        wn2 wn2Var = wn2.f38991i;
        this(i2 != 0 ? wn2Var : list, wn2Var);
    }
}
