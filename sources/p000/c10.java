package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c10 {
    public static final b10 Companion = new b10();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f3521d;

    /* JADX INFO: renamed from: a */
    public final List f3522a;

    /* JADX INFO: renamed from: b */
    public final List f3523b;

    /* JADX INFO: renamed from: c */
    public final List f3524c;

    static {
        C0061bk c0061bk = new C0061bk((byte) 18);
        hj4 hj4Var = hj4.f12910j;
        f3521d = new kf4[]{o99.m7840K(hj4Var, c0061bk), o99.m7840K(hj4Var, new C0061bk((byte) 19)), o99.m7840K(hj4Var, new C0061bk((byte) 20))};
    }

    public /* synthetic */ c10(int i, List list, List list2, List list3) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, a10.f28a.mo24e());
            throw null;
        }
        this.f3522a = list;
        this.f3523b = list2;
        if ((i & 4) == 0) {
            this.f3524c = wn2.f38991i;
        } else {
            this.f3524c = list3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c10)) {
            return false;
        }
        c10 c10Var = (c10) obj;
        return z14.m12812k(this.f3522a, c10Var.f3522a) && z14.m12812k(this.f3523b, c10Var.f3523b) && z14.m12812k(this.f3524c, c10Var.f3524c);
    }

    public final int hashCode() {
        return this.f3524c.hashCode() + wv8.m11682a(this.f3522a.hashCode() * 31, 31, this.f3523b);
    }

    public final String toString() {
        return "ArtistCatalogSearchResponse(tracks=" + this.f3522a + ", albums=" + this.f3523b + ", playlists=" + this.f3524c + ")";
    }
}
