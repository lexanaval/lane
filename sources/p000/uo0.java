package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class uo0 {
    public static final to0 Companion = new to0();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f35938c = {o99.m7840K(hj4.f12910j, new u50((byte) 29)), null};

    /* JADX INFO: renamed from: a */
    public final List f35939a;

    /* JADX INFO: renamed from: b */
    public final String f35940b;

    public /* synthetic */ uo0(int i, String str, List list) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, so0.f32626a.mo24e());
            throw null;
        }
        this.f35939a = list;
        if ((i & 2) == 0) {
            this.f35940b = null;
        } else {
            this.f35940b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uo0)) {
            return false;
        }
        uo0 uo0Var = (uo0) obj;
        return z14.m12812k(this.f35939a, uo0Var.f35939a) && z14.m12812k(this.f35940b, uo0Var.f35940b);
    }

    public final int hashCode() {
        int iHashCode = this.f35939a.hashCode() * 31;
        String str = this.f35940b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "BadgeDropPage(items=" + this.f35939a + ", nextCursor=" + this.f35940b + ")";
    }
}
