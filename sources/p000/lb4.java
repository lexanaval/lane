package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lb4 {
    public static final kb4 Companion = new kb4();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f19500c = {o99.m7840K(hj4.f12910j, new v44((byte) 28)), null};

    /* JADX INFO: renamed from: a */
    public final List f19501a;

    /* JADX INFO: renamed from: b */
    public final String f19502b;

    public /* synthetic */ lb4(int i, String str, List list) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, jb4.f15986a.mo24e());
            throw null;
        }
        this.f19501a = list;
        if ((i & 2) == 0) {
            this.f19502b = null;
        } else {
            this.f19502b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb4)) {
            return false;
        }
        lb4 lb4Var = (lb4) obj;
        return z14.m12812k(this.f19501a, lb4Var.f19501a) && z14.m12812k(this.f19502b, lb4Var.f19502b);
    }

    public final int hashCode() {
        int iHashCode = this.f19501a.hashCode() * 31;
        String str = this.f19502b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "LaneCombinedSearchResponse(results=" + this.f19501a + ", searchToken=" + this.f19502b + ")";
    }
}
