package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class cb4 {
    public static final bb4 Companion = new bb4();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f4029d;

    /* JADX INFO: renamed from: a */
    public final List f4030a;

    /* JADX INFO: renamed from: b */
    public final List f4031b;

    /* JADX INFO: renamed from: c */
    public final ib4 f4032c;

    static {
        v44 v44Var = new v44((byte) 22);
        hj4 hj4Var = hj4.f12910j;
        f4029d = new kf4[]{o99.m7840K(hj4Var, v44Var), o99.m7840K(hj4Var, new v44((byte) 23)), null};
    }

    public /* synthetic */ cb4(int i, List list, List list2, ib4 ib4Var) {
        int i2 = i & 1;
        wn2 wn2Var = wn2.f38991i;
        if (i2 == 0) {
            this.f4030a = wn2Var;
        } else {
            this.f4030a = list;
        }
        if ((i & 2) == 0) {
            this.f4031b = wn2Var;
        } else {
            this.f4031b = list2;
        }
        if ((i & 4) == 0) {
            this.f4032c = null;
        } else {
            this.f4032c = ib4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb4)) {
            return false;
        }
        cb4 cb4Var = (cb4) obj;
        return z14.m12812k(this.f4030a, cb4Var.f4030a) && z14.m12812k(this.f4031b, cb4Var.f4031b) && z14.m12812k(this.f4032c, cb4Var.f4032c);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(this.f4030a.hashCode() * 31, 31, this.f4031b);
        ib4 ib4Var = this.f4032c;
        return iM11682a + (ib4Var == null ? 0 : ib4Var.hashCode());
    }

    public final String toString() {
        return "LaneArtistCustoms(videoHeaders=" + this.f4030a + ", badges=" + this.f4031b + ", ripInfo=" + this.f4032c + ")";
    }
}
