package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class nd9 {
    public static final md9 Companion = new md9();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f23701f;

    /* JADX INFO: renamed from: a */
    public final Boolean f23702a;

    /* JADX INFO: renamed from: b */
    public final List f23703b;

    /* JADX INFO: renamed from: c */
    public final List f23704c;

    /* JADX INFO: renamed from: d */
    public final List f23705d;

    /* JADX INFO: renamed from: e */
    public final xf7 f23706e;

    static {
        w39 w39Var = new w39((byte) 13);
        hj4 hj4Var = hj4.f12910j;
        f23701f = new kf4[]{null, o99.m7840K(hj4Var, w39Var), o99.m7840K(hj4Var, new w39((byte) 14)), o99.m7840K(hj4Var, new w39((byte) 15)), o99.m7840K(hj4Var, new w39((byte) 16))};
    }

    public /* synthetic */ nd9(int i, Boolean bool, List list, List list2, List list3, xf7 xf7Var) {
        if ((i & 1) == 0) {
            this.f23702a = null;
        } else {
            this.f23702a = bool;
        }
        if ((i & 2) == 0) {
            this.f23703b = null;
        } else {
            this.f23703b = list;
        }
        if ((i & 4) == 0) {
            this.f23704c = null;
        } else {
            this.f23704c = list2;
        }
        if ((i & 8) == 0) {
            this.f23705d = null;
        } else {
            this.f23705d = list3;
        }
        if ((i & 16) == 0) {
            this.f23706e = null;
        } else {
            this.f23706e = xf7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd9)) {
            return false;
        }
        nd9 nd9Var = (nd9) obj;
        return z14.m12812k(this.f23702a, nd9Var.f23702a) && z14.m12812k(this.f23703b, nd9Var.f23703b) && z14.m12812k(this.f23704c, nd9Var.f23704c) && z14.m12812k(this.f23705d, nd9Var.f23705d) && this.f23706e == nd9Var.f23706e;
    }

    public final int hashCode() {
        Boolean bool = this.f23702a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List list = this.f23703b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f23704c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.f23705d;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        xf7 xf7Var = this.f23706e;
        return iHashCode4 + (xf7Var != null ? xf7Var.hashCode() : 0);
    }

    public final String toString() {
        return "UpdateRecommendationSettingsRequest(useListeningHistory=" + this.f23702a + ", ignoredPlaylistIds=" + this.f23703b + ", preferredLanguages=" + this.f23704c + ", preferredGenres=" + this.f23705d + ", discoveryLevel=" + this.f23706e + ")";
    }

    public nd9(Boolean bool, List list, List list2, List list3, xf7 xf7Var) {
        this.f23702a = bool;
        this.f23703b = list;
        this.f23704c = list2;
        this.f23705d = list3;
        this.f23706e = xf7Var;
    }

    public /* synthetic */ nd9(xf7 xf7Var, int i) {
        this(null, null, null, null, (i & 16) != 0 ? null : xf7Var);
    }
}
