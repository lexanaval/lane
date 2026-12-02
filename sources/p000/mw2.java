package p000;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mw2 {

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f22858a;

    public mw2(SparseBooleanArray sparseBooleanArray) {
        this.f22858a = sparseBooleanArray;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7340a(int... iArr) {
        for (int i : iArr) {
            if (this.f22858a.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final int m7341b(int i) {
        SparseBooleanArray sparseBooleanArray = this.f22858a;
        du4.m2556p(i, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mw2) {
            return this.f22858a.equals(((mw2) obj).f22858a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22858a.hashCode();
    }
}
