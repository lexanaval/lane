package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class b96 implements g96 {
    public static final a96 Companion = new a96();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f2337e = {o99.m7840K(hj4.f12910j, new ci5((byte) 26)), null, null, null};

    /* JADX INFO: renamed from: a */
    public final List f2338a;

    /* JADX INFO: renamed from: b */
    public final int f2339b;

    /* JADX INFO: renamed from: c */
    public final int f2340c;

    /* JADX INFO: renamed from: d */
    public final int f2341d;

    public /* synthetic */ b96(int i, List list, int i2, int i3, int i4) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, z86.f43015a.mo24e());
            throw null;
        }
        this.f2338a = list;
        if ((i & 2) == 0) {
            this.f2339b = 0;
        } else {
            this.f2339b = i2;
        }
        if ((i & 4) == 0) {
            this.f2340c = 1;
        } else {
            this.f2340c = i3;
        }
        if ((i & 8) == 0) {
            this.f2341d = 50;
        } else {
            this.f2341d = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b96 m994a(b96 b96Var, int i, int i2, int i3) {
        List list = b96Var.f2338a;
        if ((i3 & 2) != 0) {
            i = b96Var.f2339b;
        }
        int i4 = b96Var.f2341d;
        list.getClass();
        return new b96(list, i, i2, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b96)) {
            return false;
        }
        b96 b96Var = (b96) obj;
        return z14.m12812k(this.f2338a, b96Var.f2338a) && this.f2339b == b96Var.f2339b && this.f2340c == b96Var.f2340c && this.f2341d == b96Var.f2341d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2341d) + tc5.m10160c(this.f2340c, tc5.m10160c(this.f2339b, this.f2338a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Artist(releaseIds=" + this.f2338a + ", releaseIndex=" + this.f2339b + ", nextPage=" + this.f2340c + ", pageSize=" + this.f2341d + ")";
    }

    public b96(List list, int i, int i2, int i3) {
        this.f2338a = list;
        this.f2339b = i;
        this.f2340c = i2;
        this.f2341d = i3;
    }
}
