package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s74 {

    /* JADX INFO: renamed from: d */
    public static final s74 f31729d = new s74(null, null, null, 63);

    /* JADX INFO: renamed from: a */
    public final y73 f31730a;

    /* JADX INFO: renamed from: b */
    public final y73 f31731b;

    /* JADX INFO: renamed from: c */
    public final y73 f31732c;

    public s74(y73 y73Var, y73 y73Var2, y73 y73Var3, int i) {
        y73Var = (i & 1) != 0 ? null : y73Var;
        y73Var2 = (i & 4) != 0 ? null : y73Var2;
        y73Var3 = (i & 16) != 0 ? null : y73Var3;
        this.f31730a = y73Var;
        this.f31731b = y73Var2;
        this.f31732c = y73Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s74)) {
            return false;
        }
        s74 s74Var = (s74) obj;
        return this.f31730a == s74Var.f31730a && this.f31731b == s74Var.f31731b && this.f31732c == s74Var.f31732c;
    }

    public final int hashCode() {
        y73 y73Var = this.f31730a;
        int iHashCode = (y73Var != null ? y73Var.hashCode() : 0) * 961;
        y73 y73Var2 = this.f31731b;
        int iHashCode2 = (iHashCode + (y73Var2 != null ? y73Var2.hashCode() : 0)) * 961;
        y73 y73Var3 = this.f31732c;
        return (iHashCode2 + (y73Var3 != null ? y73Var3.hashCode() : 0)) * 31;
    }
}
