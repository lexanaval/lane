package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vg3 {

    /* JADX INFO: renamed from: a */
    public final Map f37017a;

    /* JADX INFO: renamed from: b */
    public final e68 f37018b;

    public vg3(Map map, e68 e68Var) {
        e68Var.getClass();
        this.f37017a = map;
        this.f37018b = e68Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg3)) {
            return false;
        }
        vg3 vg3Var = (vg3) obj;
        return this.f37017a.equals(vg3Var.f37017a) && this.f37018b.equals(vg3Var.f37018b);
    }

    public final int hashCode() {
        return this.f37018b.hashCode() + (this.f37017a.hashCode() * 31);
    }

    public final String toString() {
        return "HomeFeedPaginationLayout(sectionIndices=" + this.f37017a + ", itemKeys=" + this.f37018b + ")";
    }
}
