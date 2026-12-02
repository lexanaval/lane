package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ip7 {
    public static final hp7 Companion = new hp7();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f15002d = {null, null, o99.m7840K(hj4.f12910j, new gf7((byte) 27))};

    /* JADX INFO: renamed from: a */
    public final int f15003a;

    /* JADX INFO: renamed from: b */
    public final String f15004b;

    /* JADX INFO: renamed from: c */
    public final List f15005c;

    public /* synthetic */ ip7(int i, int i2, String str, List list) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, gp7.f11607a.mo24e());
            throw null;
        }
        this.f15003a = i2;
        this.f15004b = str;
        this.f15005c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ip7)) {
            return false;
        }
        ip7 ip7Var = (ip7) obj;
        return this.f15003a == ip7Var.f15003a && z14.m12812k(this.f15004b, ip7Var.f15004b) && z14.m12812k(this.f15005c, ip7Var.f15005c);
    }

    public final int hashCode() {
        return this.f15005c.hashCode() + wv8.m11684c(Integer.hashCode(this.f15003a) * 31, this.f15004b, 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f15003a, "ResourcePreloadManifestWire(schemaVersion=", ", version=", this.f15004b, ", resources=");
        sbM7226n.append(this.f15005c);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }
}
