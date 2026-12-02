package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class iq4 {
    public static final hq4 Companion = new hq4();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f15022d = {o99.m7840K(hj4.f12910j, new dc4((byte) 25)), null, null};

    /* JADX INFO: renamed from: a */
    public final List f15023a;

    /* JADX INFO: renamed from: b */
    public final String f15024b;

    /* JADX INFO: renamed from: c */
    public final boolean f15025c;

    public /* synthetic */ iq4(int i, String str, List list, boolean z) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, gq4.f11623a.mo24e());
            throw null;
        }
        this.f15023a = list;
        this.f15024b = str;
        this.f15025c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq4)) {
            return false;
        }
        iq4 iq4Var = (iq4) obj;
        return z14.m12812k(this.f15023a, iq4Var.f15023a) && z14.m12812k(this.f15024b, iq4Var.f15024b) && this.f15025c == iq4Var.f15025c;
    }

    public final int hashCode() {
        int iHashCode = this.f15023a.hashCode() * 31;
        String str = this.f15024b;
        return Boolean.hashCode(this.f15025c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListeningHistoryPage(items=");
        sb.append(this.f15023a);
        sb.append(", nextCursor=");
        sb.append(this.f15024b);
        sb.append(", hasMore=");
        return tc5.m10174q(sb, this.f15025c, ")");
    }
}
