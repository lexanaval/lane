package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ob6 implements vb6 {
    public static final nb6 Companion = new nb6();

    /* JADX INFO: renamed from: a */
    public final String f25142a;

    /* JADX INFO: renamed from: b */
    public final String f25143b;

    public /* synthetic */ ob6(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, mb6.f21152a.mo24e());
            throw null;
        }
        this.f25142a = str;
        this.f25143b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob6)) {
            return false;
        }
        ob6 ob6Var = (ob6) obj;
        return z14.m12812k(this.f25142a, ob6Var.f25142a) && z14.m12812k(this.f25143b, ob6Var.f25143b);
    }

    public final int hashCode() {
        return this.f25143b.hashCode() + (this.f25142a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("Personal(id=", this.f25142a, ", timezone=", this.f25143b, ")");
    }

    public ob6(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f25142a = str;
        this.f25143b = str2;
    }
}
