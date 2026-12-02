package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bi8 {

    /* JADX INFO: renamed from: a */
    public final List f2704a;

    /* JADX INFO: renamed from: b */
    public final C0452m5 f2705b;

    public bi8(List list, C0452m5 c0452m5) {
        list.getClass();
        this.f2704a = list;
        this.f2705b = c0452m5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bi8)) {
            return false;
        }
        bi8 bi8Var = (bi8) obj;
        return z14.m12812k(this.f2704a, bi8Var.f2704a) && z14.m12812k(this.f2705b, bi8Var.f2705b);
    }

    public final int hashCode() {
        int iHashCode = this.f2704a.hashCode() * 31;
        C0452m5 c0452m5 = this.f2705b;
        return iHashCode + (c0452m5 == null ? 0 : c0452m5.hashCode());
    }

    public final String toString() {
        return "StoredActivitySnapshot(events=" + this.f2704a + ", checkpoint=" + this.f2705b + ")";
    }
}
