package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class yv7 {
    public static final xv7 Companion = new xv7();

    /* JADX INFO: renamed from: a */
    public final String f42435a;

    /* JADX INFO: renamed from: b */
    public final e08 f42436b;

    public /* synthetic */ yv7(int i, String str, e08 e08Var) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, wv7.f39349a.mo24e());
            throw null;
        }
        this.f42435a = str;
        this.f42436b = e08Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yv7)) {
            return false;
        }
        yv7 yv7Var = (yv7) obj;
        return z14.m12812k(this.f42435a, yv7Var.f42435a) && z14.m12812k(this.f42436b, yv7Var.f42436b);
    }

    public final int hashCode() {
        return this.f42436b.hashCode() + (this.f42435a.hashCode() * 31);
    }

    public final String toString() {
        return "SavedHistory(owner=" + this.f42435a + ", snapshot=" + this.f42436b + ")";
    }

    public yv7(String str, e08 e08Var) {
        this.f42435a = str;
        this.f42436b = e08Var;
    }
}
