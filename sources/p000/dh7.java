package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dh7 {
    public static final ch7 Companion = new ch7();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f6172c = {o99.m7840K(hj4.f12910j, new gf7((byte) 9)), null};

    /* JADX INFO: renamed from: a */
    public final List f6173a;

    /* JADX INFO: renamed from: b */
    public final String f6174b;

    public /* synthetic */ dh7(int i, String str, List list) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, bh7.f2671a.mo24e());
            throw null;
        }
        this.f6173a = list;
        this.f6174b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh7)) {
            return false;
        }
        dh7 dh7Var = (dh7) obj;
        return z14.m12812k(this.f6173a, dh7Var.f6173a) && z14.m12812k(this.f6174b, dh7Var.f6174b);
    }

    public final int hashCode() {
        int iHashCode = this.f6173a.hashCode() * 31;
        String str = this.f6174b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "RecommendationFeedbackPage(items=" + this.f6173a + ", nextCursor=" + this.f6174b + ")";
    }
}
