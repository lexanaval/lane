package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rv7 {
    public static final qv7 Companion = new qv7();

    /* JADX INFO: renamed from: a */
    public final int f31218a;

    /* JADX INFO: renamed from: b */
    public final String f31219b;

    /* JADX INFO: renamed from: c */
    public final C0561p3 f31220c;

    public /* synthetic */ rv7(int i, int i2, String str, C0561p3 c0561p3) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, pv7.f27964a.mo24e());
            throw null;
        }
        this.f31218a = i2;
        this.f31219b = str;
        this.f31220c = c0561p3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rv7)) {
            return false;
        }
        rv7 rv7Var = (rv7) obj;
        return this.f31218a == rv7Var.f31218a && z14.m12812k(this.f31219b, rv7Var.f31219b) && z14.m12812k(this.f31220c, rv7Var.f31220c);
    }

    public final int hashCode() {
        return this.f31220c.hashCode() + wv8.m11684c(Integer.hashCode(this.f31218a) * 31, this.f31219b, 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f31218a, "SavedAccount(schemaVersion=", ", ownerKey=", this.f31219b, ", account=");
        sbM7226n.append(this.f31220c);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public rv7(String str, C0561p3 c0561p3) {
        c0561p3.getClass();
        this.f31218a = 2;
        this.f31219b = str;
        this.f31220c = c0561p3;
    }
}
