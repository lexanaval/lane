package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class y43 {
    public static final x43 Companion = new x43();

    /* JADX INFO: renamed from: g */
    public static final kf4[] f41282g = {o99.m7840K(hj4.f12910j, new xj2((byte) 19)), null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final List f41283a;

    /* JADX INFO: renamed from: b */
    public final long f41284b;

    /* JADX INFO: renamed from: c */
    public final int f41285c;

    /* JADX INFO: renamed from: d */
    public final int f41286d;

    /* JADX INFO: renamed from: e */
    public final int f41287e;

    /* JADX INFO: renamed from: f */
    public final long f41288f;

    public /* synthetic */ y43(int i, List list, long j, int i2, int i3, int i4, long j2) {
        this.f41283a = (i & 1) == 0 ? wn2.f38991i : list;
        if ((i & 2) == 0) {
            this.f41284b = 0L;
        } else {
            this.f41284b = j;
        }
        if ((i & 4) == 0) {
            this.f41285c = 1;
        } else {
            this.f41285c = i2;
        }
        if ((i & 8) == 0) {
            this.f41286d = 50;
        } else {
            this.f41286d = i3;
        }
        if ((i & 16) == 0) {
            this.f41287e = 0;
        } else {
            this.f41287e = i4;
        }
        if ((i & 32) == 0) {
            this.f41288f = 0L;
        } else {
            this.f41288f = j2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y43)) {
            return false;
        }
        y43 y43Var = (y43) obj;
        return z14.m12812k(this.f41283a, y43Var.f41283a) && this.f41284b == y43Var.f41284b && this.f41285c == y43Var.f41285c && this.f41286d == y43Var.f41286d && this.f41287e == y43Var.f41287e && this.f41288f == y43Var.f41288f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f41288f) + tc5.m10160c(this.f41287e, tc5.m10160c(this.f41286d, tc5.m10160c(this.f41285c, tc5.m10161d(this.f41283a.hashCode() * 31, 31, this.f41284b), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FriendsPresencePage(items=");
        sb.append(this.f41283a);
        sb.append(", totalItems=");
        sb.append(this.f41284b);
        sb.append(", page=");
        sb.append(this.f41285c);
        sb.append(", pageSize=");
        sb.append(this.f41286d);
        sb.append(", totalPages=");
        sb.append(this.f41287e);
        sb.append(", serverTime=");
        return ml1.m7223k(this.f41288f, ")", sb);
    }
}
