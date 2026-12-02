package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class h70 {
    public static final g70 Companion = new g70();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f12292c = {null, o99.m7840K(hj4.f12910j, new u50((byte) 2))};

    /* JADX INFO: renamed from: a */
    public final boolean f12293a;

    /* JADX INFO: renamed from: b */
    public final List f12294b;

    public /* synthetic */ h70(int i, List list, boolean z) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, f70.f8924a.mo24e());
            throw null;
        }
        this.f12293a = z;
        this.f12294b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h70)) {
            return false;
        }
        h70 h70Var = (h70) obj;
        return this.f12293a == h70Var.f12293a && z14.m12812k(this.f12294b, h70Var.f12294b);
    }

    public final int hashCode() {
        return this.f12294b.hashCode() + (Boolean.hashCode(this.f12293a) * 31);
    }

    public final String toString() {
        return "ArtworkIndex(winter=" + this.f12293a + ", images=" + this.f12294b + ")";
    }

    public h70(ArrayList arrayList, boolean z) {
        this.f12293a = z;
        this.f12294b = arrayList;
    }
}
