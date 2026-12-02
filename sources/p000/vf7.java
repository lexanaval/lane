package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vf7 {
    public static final uf7 Companion = new uf7();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f37007b = {o99.m7840K(hj4.f12910j, new gf7((byte) 3))};

    /* JADX INFO: renamed from: a */
    public final List f37008a;

    public /* synthetic */ vf7(int i, List list) {
        if (1 == (i & 1)) {
            this.f37008a = list;
        } else {
            s85.m9651F(i, 1, tf7.f33896a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vf7) && z14.m12812k(this.f37008a, ((vf7) obj).f37008a);
    }

    public final int hashCode() {
        return this.f37008a.hashCode();
    }

    public final String toString() {
        return "RecentHomeResponse(items=" + this.f37008a + ")";
    }
}
