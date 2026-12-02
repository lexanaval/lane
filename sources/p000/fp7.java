package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class fp7 {
    public static final ep7 Companion = new ep7();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f9773d = {null, null, o99.m7840K(hj4.f12910j, new gf7((byte) 26))};

    /* JADX INFO: renamed from: a */
    public final int f9774a;

    /* JADX INFO: renamed from: b */
    public final String f9775b;

    /* JADX INFO: renamed from: c */
    public final List f9776c;

    public /* synthetic */ fp7(int i, int i2, String str, List list) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, dp7.f6495a.mo24e());
            throw null;
        }
        this.f9774a = i2;
        this.f9775b = str;
        this.f9776c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp7)) {
            return false;
        }
        fp7 fp7Var = (fp7) obj;
        return this.f9774a == fp7Var.f9774a && z14.m12812k(this.f9775b, fp7Var.f9775b) && z14.m12812k(this.f9776c, fp7Var.f9776c);
    }

    public final int hashCode() {
        return this.f9776c.hashCode() + wv8.m11684c(Integer.hashCode(this.f9774a) * 31, this.f9775b, 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f9774a, "ResourcePreloadManifest(schemaVersion=", ", version=", this.f9775b, ", resources=");
        sbM7226n.append(this.f9776c);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public fp7(int i, String str, ArrayList arrayList) {
        str.getClass();
        this.f9774a = i;
        this.f9775b = str;
        this.f9776c = arrayList;
    }
}
