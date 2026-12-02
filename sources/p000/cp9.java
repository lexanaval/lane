package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class cp9 {
    public static final bp9 Companion = new bp9();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f4922e;

    /* JADX INFO: renamed from: a */
    public final long f4923a;

    /* JADX INFO: renamed from: b */
    public final List f4924b;

    /* JADX INFO: renamed from: c */
    public final String f4925c;

    /* JADX INFO: renamed from: d */
    public final wo9 f4926d;

    static {
        mg0 mg0Var = ng0.Companion;
        f4922e = new kf4[]{null, o99.m7840K(hj4.f12910j, new ug9((byte) 8)), null, null};
    }

    public /* synthetic */ cp9(int i, long j, List list, String str, wo9 wo9Var) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, ap9.f1451a.mo24e());
            throw null;
        }
        this.f4923a = j;
        this.f4924b = list;
        if ((i & 4) == 0) {
            this.f4925c = null;
        } else {
            this.f4925c = str;
        }
        if ((i & 8) == 0) {
            this.f4926d = null;
        } else {
            this.f4926d = wo9Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp9)) {
            return false;
        }
        cp9 cp9Var = (cp9) obj;
        return this.f4923a == cp9Var.f4923a && z14.m12812k(this.f4924b, cp9Var.f4924b) && z14.m12812k(this.f4925c, cp9Var.f4925c) && z14.m12812k(this.f4926d, cp9Var.f4926d);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(Long.hashCode(this.f4923a) * 31, 31, this.f4924b);
        String str = this.f4925c;
        int iHashCode = (iM11682a + (str == null ? 0 : str.hashCode())) * 31;
        wo9 wo9Var = this.f4926d;
        return iHashCode + (wo9Var != null ? wo9Var.hashCode() : 0);
    }

    public final String toString() {
        return "WinterWishFeed(totalWishes=" + this.f4923a + ", wishes=" + this.f4924b + ", nextCursor=" + this.f4925c + ", myWish=" + this.f4926d + ")";
    }
}
