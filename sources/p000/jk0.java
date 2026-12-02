package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class jk0 {
    public static final ik0 Companion = new ik0();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f16341c = {o99.m7840K(hj4.f12910j, new u50((byte) 21)), null};

    /* JADX INFO: renamed from: a */
    public final List f16342a;

    /* JADX INFO: renamed from: b */
    public final String f16343b;

    public /* synthetic */ jk0(int i, String str, List list) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, hk0.f12938a.mo24e());
            throw null;
        }
        this.f16342a = list;
        if ((i & 2) == 0) {
            this.f16343b = null;
        } else {
            this.f16343b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk0)) {
            return false;
        }
        jk0 jk0Var = (jk0) obj;
        return z14.m12812k(this.f16342a, jk0Var.f16342a) && z14.m12812k(this.f16343b, jk0Var.f16343b);
    }

    public final int hashCode() {
        int iHashCode = this.f16342a.hashCode() * 31;
        String str = this.f16343b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "BadgeAwardPage(items=" + this.f16342a + ", nextCursor=" + this.f16343b + ")";
    }
}
