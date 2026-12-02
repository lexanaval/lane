package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class z39 {
    public static final y39 Companion = new y39();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f42803b = {o99.m7840K(hj4.f12910j, new w39((byte) 0))};

    /* JADX INFO: renamed from: a */
    public final List f42804a;

    public /* synthetic */ z39(int i, List list) {
        if (1 == (i & 1)) {
            this.f42804a = list;
        } else {
            s85.m9651F(i, 1, x39.f39687a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z39) && z14.m12812k(this.f42804a, ((z39) obj).f42804a);
    }

    public final int hashCode() {
        return this.f42804a.hashCode();
    }

    public final String toString() {
        return "TrackIds(trackIds=" + this.f42804a + ")";
    }

    public z39(List list) {
        this.f42804a = list;
    }
}
