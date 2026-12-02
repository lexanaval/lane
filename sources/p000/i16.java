package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i16 {

    /* JADX INFO: renamed from: a */
    public final String f13609a;

    /* JADX INFO: renamed from: b */
    public final h16 f13610b;

    /* JADX INFO: renamed from: c */
    public final List f13611c;

    /* JADX INFO: renamed from: d */
    public final uk5 f13612d;

    public /* synthetic */ i16(String str, h16 h16Var, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? h16.f12044i : h16Var, wn2.f38991i, null);
    }

    /* JADX INFO: renamed from: a */
    public static i16 m4857a(i16 i16Var, String str, h16 h16Var, List list, uk5 uk5Var, int i) {
        if ((i & 1) != 0) {
            str = i16Var.f13609a;
        }
        if ((i & 2) != 0) {
            h16Var = i16Var.f13610b;
        }
        if ((i & 4) != 0) {
            list = i16Var.f13611c;
        }
        if ((i & 8) != 0) {
            uk5Var = i16Var.f13612d;
        }
        i16Var.getClass();
        str.getClass();
        h16Var.getClass();
        list.getClass();
        return new i16(str, h16Var, list, uk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i16)) {
            return false;
        }
        i16 i16Var = (i16) obj;
        return z14.m12812k(this.f13609a, i16Var.f13609a) && this.f13610b == i16Var.f13610b && z14.m12812k(this.f13611c, i16Var.f13611c) && z14.m12812k(this.f13612d, i16Var.f13612d);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a((this.f13610b.hashCode() + (this.f13609a.hashCode() * 31)) * 31, 31, this.f13611c);
        uk5 uk5Var = this.f13612d;
        return iM11682a + (uk5Var == null ? 0 : uk5Var.hashCode());
    }

    public final String toString() {
        return "PeopleSearchUiState(query=" + this.f13609a + ", status=" + this.f13610b + ", users=" + this.f13611c + ", error=" + this.f13612d + ")";
    }

    public i16(String str, h16 h16Var, List list, uk5 uk5Var) {
        str.getClass();
        this.f13609a = str;
        this.f13610b = h16Var;
        this.f13611c = list;
        this.f13612d = uk5Var;
    }
}
