package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class y44 {
    public static final x44 Companion = new x44();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f41289c = {null, o99.m7840K(hj4.f12910j, new v44((byte) 0))};

    /* JADX INFO: renamed from: a */
    public final int f41290a;

    /* JADX INFO: renamed from: b */
    public final List f41291b;

    public /* synthetic */ y44(int i, int i2, List list) {
        if (2 != (i & 2)) {
            s85.m9651F(i, 2, w44.f38113a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f41290a = 2;
        } else {
            this.f41290a = i2;
        }
        this.f41291b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y44)) {
            return false;
        }
        y44 y44Var = (y44) obj;
        return this.f41290a == y44Var.f41290a && z14.m12812k(this.f41291b, y44Var.f41291b);
    }

    public final int hashCode() {
        return this.f41291b.hashCode() + (Integer.hashCode(this.f41290a) * 31);
    }

    public final String toString() {
        return "Snapshot(schemaVersion=" + this.f41290a + ", events=" + this.f41291b + ")";
    }

    public y44(List list) {
        list.getClass();
        this.f41290a = 2;
        this.f41291b = list;
    }
}
