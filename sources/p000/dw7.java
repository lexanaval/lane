package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dw7 {
    public static final cw7 Companion = new cw7();

    /* JADX INFO: renamed from: a */
    public final String f6806a;

    /* JADX INFO: renamed from: b */
    public final String f6807b;

    /* JADX INFO: renamed from: c */
    public final p51 f6808c;

    public /* synthetic */ dw7(int i, String str, String str2, p51 p51Var) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, bw7.f3360a.mo24e());
            throw null;
        }
        this.f6806a = str;
        this.f6807b = str2;
        this.f6808c = p51Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw7)) {
            return false;
        }
        dw7 dw7Var = (dw7) obj;
        return z14.m12812k(this.f6806a, dw7Var.f6806a) && z14.m12812k(this.f6807b, dw7Var.f6807b) && z14.m12812k(this.f6808c, dw7Var.f6808c);
    }

    public final int hashCode() {
        return this.f6808c.hashCode() + wv8.m11684c(this.f6806a.hashCode() * 31, this.f6807b, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("SavedResourcePreloadManifest(ownerKey=", this.f6806a, ", variantKey=", this.f6807b, ", snapshot=");
        sbM7228p.append(this.f6808c);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public dw7(String str, String str2, p51 p51Var) {
        str.getClass();
        str2.getClass();
        p51Var.getClass();
        this.f6806a = str;
        this.f6807b = str2;
        this.f6808c = p51Var;
    }
}
