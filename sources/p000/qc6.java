package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qc6 {

    /* JADX INFO: renamed from: a */
    public final ox5 f28613a;

    /* JADX INFO: renamed from: b */
    public final int f28614b;

    /* JADX INFO: renamed from: c */
    public final List f28615c;

    /* JADX INFO: renamed from: d */
    public final jc6 f28616d;

    /* JADX INFO: renamed from: e */
    public final jc6 f28617e;

    /* JADX INFO: renamed from: f */
    public final List f28618f;

    /* JADX INFO: renamed from: g */
    public final float f28619g;

    /* JADX INFO: renamed from: h */
    public final List f28620h;

    /* JADX INFO: renamed from: i */
    public final List f28621i;

    /* JADX INFO: renamed from: j */
    public final List f28622j;

    /* JADX INFO: renamed from: k */
    public float f28623k;

    public qc6(ox5 ox5Var, int i, List list, jc6 jc6Var, jc6 jc6Var2, List list2, float f, List list3, List list4, List list5) {
        this.f28613a = ox5Var;
        this.f28614b = i;
        this.f28615c = list;
        this.f28616d = jc6Var;
        this.f28617e = jc6Var2;
        this.f28618f = list2;
        this.f28619g = f;
        this.f28620h = list3;
        this.f28621i = list4;
        this.f28622j = list5;
    }

    /* JADX INFO: renamed from: a */
    public static qc6 m8696a(qc6 qc6Var, List list, jc6 jc6Var, jc6 jc6Var2, List list2, float f, List list3, List list4, List list5, int i) {
        ox5 ox5Var = qc6Var.f28613a;
        int i2 = qc6Var.f28614b;
        if ((i & 4) != 0) {
            list = qc6Var.f28615c;
        }
        List list6 = list;
        if ((i & 8) != 0) {
            jc6Var = qc6Var.f28616d;
        }
        jc6 jc6Var3 = jc6Var;
        if ((i & 16) != 0) {
            jc6Var2 = qc6Var.f28617e;
        }
        return new qc6(ox5Var, i2, list6, jc6Var3, jc6Var2, (i & 32) != 0 ? qc6Var.f28618f : list2, (i & 64) != 0 ? qc6Var.f28619g : f, (i & 128) != 0 ? qc6Var.f28620h : list3, (i & 256) != 0 ? qc6Var.f28621i : list4, (i & 512) != 0 ? qc6Var.f28622j : list5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc6)) {
            return false;
        }
        qc6 qc6Var = (qc6) obj;
        return this.f28613a.equals(qc6Var.f28613a) && this.f28614b == qc6Var.f28614b && this.f28615c.equals(qc6Var.f28615c) && z14.m12812k(this.f28616d, qc6Var.f28616d) && z14.m12812k(this.f28617e, qc6Var.f28617e) && this.f28618f.equals(qc6Var.f28618f) && Float.compare(this.f28619g, qc6Var.f28619g) == 0 && z14.m12812k(this.f28620h, qc6Var.f28620h) && z14.m12812k(this.f28621i, qc6Var.f28621i) && this.f28622j.equals(qc6Var.f28622j);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(tc5.m10160c(this.f28614b, this.f28613a.hashCode() * 31, 31), 31, this.f28615c);
        jc6 jc6Var = this.f28616d;
        int iHashCode = (iM11682a + (jc6Var == null ? 0 : jc6Var.hashCode())) * 31;
        jc6 jc6Var2 = this.f28617e;
        int iM7213a = ml1.m7213a(this.f28619g, wv8.m11682a((iHashCode + (jc6Var2 == null ? 0 : jc6Var2.hashCode())) * 31, 31, this.f28618f), 31);
        List list = this.f28620h;
        int iHashCode2 = (iM7213a + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f28621i;
        return this.f28622j.hashCode() + ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PlayerArtworkSwipeDeck(identity=" + this.f28613a + ", queueIndex=" + this.f28614b + ", paints=" + this.f28615c + ", previous=" + this.f28616d + ", next=" + this.f28617e + ", excludedPainters=" + this.f28618f + ", pagePitch=" + this.f28619g + ", previousPaints=" + this.f28620h + ", nextPaints=" + this.f28621i + ", carried=" + this.f28622j + ")";
    }
}
