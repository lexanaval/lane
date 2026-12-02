package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class pq2 {
    public static final oq2 Companion = new oq2();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f27670c = {null, o99.m7840K(hj4.f12910j, new xj2((byte) 5))};

    /* JADX INFO: renamed from: a */
    public final String f27671a;

    /* JADX INFO: renamed from: b */
    public final List f27672b;

    public /* synthetic */ pq2(int i, String str, List list) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, nq2.f24220a.mo24e());
            throw null;
        }
        this.f27671a = str;
        this.f27672b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq2)) {
            return false;
        }
        pq2 pq2Var = (pq2) obj;
        return z14.m12812k(this.f27671a, pq2Var.f27671a) && z14.m12812k(this.f27672b, pq2Var.f27672b);
    }

    public final int hashCode() {
        return this.f27672b.hashCode() + (this.f27671a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredPreset(name=" + this.f27671a + ", gainsDb=" + this.f27672b + ")";
    }

    public pq2(String str, ArrayList arrayList) {
        str.getClass();
        arrayList.getClass();
        this.f27671a = str;
        this.f27672b = arrayList;
    }
}
