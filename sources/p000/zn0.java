package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zn0 {

    /* JADX INFO: renamed from: a */
    public final long f43612a;

    /* JADX INFO: renamed from: b */
    public final List f43613b;

    public zn0(long j, List list) {
        this.f43612a = j;
        this.f43613b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn0)) {
            return false;
        }
        zn0 zn0Var = (zn0) obj;
        long j = zn0Var.f43612a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f43612a, j) && this.f43613b.equals(zn0Var.f43613b);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return this.f43613b.hashCode() + (Long.hashCode(this.f43612a) * 31);
    }

    public final String toString() {
        return "BadgeDetailsColors(title=" + bc1.m1011i(this.f43612a) + ", glow=" + this.f43613b + ")";
    }
}
