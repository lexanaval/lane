package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w80 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f38346a;

    /* JADX INFO: renamed from: b */
    public final za5 f38347b;

    public w80(ArrayList arrayList, za5 za5Var) {
        arrayList.getClass();
        this.f38346a = arrayList;
        this.f38347b = za5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w80) {
            w80 w80Var = (w80) obj;
            return this.f38346a.equals(w80Var.f38346a) && this.f38347b == w80Var.f38347b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38347b.hashCode() + (this.f38346a.hashCode() * 31);
    }

    public final String toString() {
        return "CachedMix(ids=" + this.f38346a + ", palette=" + this.f38347b + ")";
    }
}
