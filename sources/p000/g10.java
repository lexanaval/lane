package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g10 implements i10 {

    /* JADX INFO: renamed from: a */
    public final List f10336a;

    /* JADX INFO: renamed from: b */
    public final int f10337b;

    /* JADX INFO: renamed from: c */
    public final String f10338c;

    /* JADX INFO: renamed from: d */
    public final List f10339d;

    public g10(int i, String str, List list, List list2) {
        list.getClass();
        str.getClass();
        list2.getClass();
        this.f10336a = list;
        this.f10337b = i;
        this.f10338c = str;
        this.f10339d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g10)) {
            return false;
        }
        g10 g10Var = (g10) obj;
        return z14.m12812k(this.f10336a, g10Var.f10336a) && this.f10337b == g10Var.f10337b && z14.m12812k(this.f10338c, g10Var.f10338c) && z14.m12812k(this.f10339d, g10Var.f10339d);
    }

    public final int hashCode() {
        return this.f10339d.hashCode() + wv8.m11684c(tc5.m10160c(this.f10337b, this.f10336a.hashCode() * 31, 31), this.f10338c, 31);
    }

    public final String toString() {
        return "PlayQueue(tracks=" + this.f10336a + ", startIndex=" + this.f10337b + ", artistId=" + this.f10338c + ", releases=" + this.f10339d + ")";
    }
}
