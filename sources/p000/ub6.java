package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ub6 implements vb6 {
    public static final tb6 Companion = new tb6();

    /* JADX INFO: renamed from: a */
    public final String f35387a;

    /* JADX INFO: renamed from: b */
    public final String f35388b;

    public /* synthetic */ ub6(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, sb6.f32053a.mo24e());
            throw null;
        }
        this.f35387a = str;
        this.f35388b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub6)) {
            return false;
        }
        ub6 ub6Var = (ub6) obj;
        return z14.m12812k(this.f35387a, ub6Var.f35387a) && z14.m12812k(this.f35388b, ub6Var.f35388b);
    }

    public final int hashCode() {
        return this.f35388b.hashCode() + (this.f35387a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("Track(id=", this.f35387a, ", platform=", this.f35388b, ")");
    }

    public ub6(String str, String str2) {
        str.getClass();
        this.f35387a = str;
        this.f35388b = str2;
    }
}
