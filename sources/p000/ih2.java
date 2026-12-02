package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ih2 {
    public static final hh2 Companion = new hh2();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f14576f;

    /* JADX INFO: renamed from: a */
    public final List f14577a;

    /* JADX INFO: renamed from: b */
    public final List f14578b;

    /* JADX INFO: renamed from: c */
    public final List f14579c;

    /* JADX INFO: renamed from: d */
    public final Map f14580d;

    /* JADX INFO: renamed from: e */
    public final Map f14581e;

    static {
        td2 td2Var = new td2((byte) 10);
        hj4 hj4Var = hj4.f12910j;
        f14576f = new kf4[]{o99.m7840K(hj4Var, td2Var), o99.m7840K(hj4Var, new td2((byte) 11)), o99.m7840K(hj4Var, new td2((byte) 12)), o99.m7840K(hj4Var, new td2((byte) 13)), o99.m7840K(hj4Var, new td2((byte) 14))};
    }

    public /* synthetic */ ih2(int i, List list, List list2, List list3, Map map, Map map2) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, gh2.f11102a.mo24e());
            throw null;
        }
        this.f14577a = list;
        this.f14578b = list2;
        this.f14579c = list3;
        this.f14580d = map;
        this.f14581e = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih2)) {
            return false;
        }
        ih2 ih2Var = (ih2) obj;
        return z14.m12812k(this.f14577a, ih2Var.f14577a) && z14.m12812k(this.f14578b, ih2Var.f14578b) && z14.m12812k(this.f14579c, ih2Var.f14579c) && z14.m12812k(this.f14580d, ih2Var.f14580d) && z14.m12812k(this.f14581e, ih2Var.f14581e);
    }

    public final int hashCode() {
        return this.f14581e.hashCode() + tc5.m10162e(this.f14580d, wv8.m11682a(wv8.m11682a(this.f14577a.hashCode() * 31, 31, this.f14578b), 31, this.f14579c), 31);
    }

    public final String toString() {
        return "EchoReportSoundtrackCandidates(topTracks=" + this.f14577a + ", albumTracks=" + this.f14578b + ", artistTracks=" + this.f14579c + ", monthlyTracks=" + this.f14580d + ", durationsMs=" + this.f14581e + ")";
    }

    public ih2(List list, List list2, List list3) {
        this.f14577a = list;
        this.f14578b = list2;
        this.f14579c = list3;
        xn2 xn2Var = xn2.f40641i;
        this.f14580d = xn2Var;
        this.f14581e = xn2Var;
    }
}
