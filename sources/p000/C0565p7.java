package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: p7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0565p7 {
    public static final C0528o7 Companion = new C0528o7();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f26889e;

    /* JADX INFO: renamed from: a */
    public final List f26890a;

    /* JADX INFO: renamed from: b */
    public final q56 f26891b;

    /* JADX INFO: renamed from: c */
    public final List f26892c;

    /* JADX INFO: renamed from: d */
    public final List f26893d;

    static {
        p56 p56Var = q56.Companion;
        C0450m3 c0450m3 = new C0450m3((byte) 10);
        hj4 hj4Var = hj4.f12910j;
        f26889e = new kf4[]{o99.m7840K(hj4Var, c0450m3), null, o99.m7840K(hj4Var, new C0450m3((byte) 11)), o99.m7840K(hj4Var, new C0450m3((byte) 12))};
    }

    public /* synthetic */ C0565p7(int i, List list, q56 q56Var, List list2, List list3) {
        int i2 = i & 1;
        wn2 wn2Var = wn2.f38991i;
        if (i2 == 0) {
            this.f26890a = wn2Var;
        } else {
            this.f26890a = list;
        }
        if ((i & 2) == 0) {
            this.f26891b = null;
        } else {
            this.f26891b = q56Var;
        }
        if ((i & 4) == 0) {
            this.f26892c = wn2Var;
        } else {
            this.f26892c = list2;
        }
        if ((i & 8) == 0) {
            this.f26893d = wn2Var;
        } else {
            this.f26893d = list3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0565p7 m8317a(C0565p7 c0565p7, ArrayList arrayList, q56 q56Var, ArrayList arrayList2, ArrayList arrayList3, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = c0565p7.f26890a;
        }
        if ((i & 2) != 0) {
            q56Var = c0565p7.f26891b;
        }
        List list2 = arrayList2;
        if ((i & 4) != 0) {
            list2 = c0565p7.f26892c;
        }
        List list3 = arrayList3;
        if ((i & 8) != 0) {
            list3 = c0565p7.f26893d;
        }
        c0565p7.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        return new C0565p7(list, q56Var, list2, list3);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m8318b() {
        return xb1.m12073x0(zl5.m13007G(this.f26891b), this.f26893d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0565p7)) {
            return false;
        }
        C0565p7 c0565p7 = (C0565p7) obj;
        return z14.m12812k(this.f26890a, c0565p7.f26890a) && z14.m12812k(this.f26891b, c0565p7.f26891b) && z14.m12812k(this.f26892c, c0565p7.f26892c) && z14.m12812k(this.f26893d, c0565p7.f26893d);
    }

    public final int hashCode() {
        int iHashCode = this.f26890a.hashCode() * 31;
        q56 q56Var = this.f26891b;
        return this.f26893d.hashCode() + wv8.m11682a((iHashCode + (q56Var == null ? 0 : q56Var.hashCode())) * 31, 31, this.f26892c);
    }

    public final String toString() {
        return "ActivityOutboxSnapshot(pending=" + this.f26890a + ", checkpoint=" + this.f26891b + ", terminals=" + this.f26892c + ", additionalCheckpoints=" + this.f26893d + ")";
    }

    public C0565p7(List list, q56 q56Var, List list2, List list3) {
        list2.getClass();
        this.f26890a = list;
        this.f26891b = q56Var;
        this.f26892c = list2;
        this.f26893d = list3;
    }
}
