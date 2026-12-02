package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s42 {

    /* JADX INFO: renamed from: a */
    public final String f31552a;

    /* JADX INFO: renamed from: b */
    public final String f31553b;

    public s42(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f31552a = str;
        this.f31553b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s42)) {
            return false;
        }
        s42 s42Var = (s42) obj;
        return z14.m12812k(this.f31552a, s42Var.f31552a) && z14.m12812k(this.f31553b, s42Var.f31553b);
    }

    public final int hashCode() {
        return this.f31553b.hashCode() + (this.f31552a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("DeveloperApiRegionOption(origin=", this.f31552a, ", title=", this.f31553b, ")");
    }
}
