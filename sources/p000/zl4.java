package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zl4 {
    public static final yl4 Companion = new yl4();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f43536c = {o99.m7840K(hj4.f12910j, new dc4((byte) 18)), null};

    /* JADX INFO: renamed from: a */
    public final List f43537a;

    /* JADX INFO: renamed from: b */
    public final long f43538b;

    public /* synthetic */ zl4(int i, long j, List list) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, xl4.f40554a.mo24e());
            throw null;
        }
        this.f43537a = list;
        this.f43538b = j;
    }

    /* JADX INFO: renamed from: a */
    public static zl4 m13000a(zl4 zl4Var, List list) {
        long j = zl4Var.f43538b;
        zl4Var.getClass();
        return new zl4(j, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zl4)) {
            return false;
        }
        zl4 zl4Var = (zl4) obj;
        return z14.m12812k(this.f43537a, zl4Var.f43537a) && this.f43538b == zl4Var.f43538b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43538b) + (this.f43537a.hashCode() * 31);
    }

    public final String toString() {
        return "LibraryOverviewResponse(items=" + this.f43537a + ", likedTracksCount=" + this.f43538b + ")";
    }

    public zl4(long j, List list) {
        this.f43537a = list;
        this.f43538b = j;
    }
}
