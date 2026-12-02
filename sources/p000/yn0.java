package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class yn0 {
    public static final xn0 Companion = new xn0();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f42087c = {o99.m7840K(hj4.f12910j, new u50((byte) 26)), null};

    /* JADX INFO: renamed from: a */
    public final List f42088a;

    /* JADX INFO: renamed from: b */
    public final String f42089b;

    public /* synthetic */ yn0(int i, String str, List list) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, wn0.f38970a.mo24e());
            throw null;
        }
        this.f42088a = list;
        if ((i & 2) == 0) {
            this.f42089b = null;
        } else {
            this.f42089b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn0)) {
            return false;
        }
        yn0 yn0Var = (yn0) obj;
        return z14.m12812k(this.f42088a, yn0Var.f42088a) && z14.m12812k(this.f42089b, yn0Var.f42089b);
    }

    public final int hashCode() {
        int iHashCode = this.f42088a.hashCode() * 31;
        String str = this.f42089b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "BadgeCollectionPage(items=" + this.f42088a + ", nextCursor=" + this.f42089b + ")";
    }
}
