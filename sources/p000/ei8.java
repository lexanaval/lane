package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ei8 {
    public static final di8 Companion = new di8();

    /* JADX INFO: renamed from: a */
    public final s62 f7785a;

    /* JADX INFO: renamed from: b */
    public final boolean f7786b;

    /* JADX INFO: renamed from: c */
    public final String f7787c;

    /* JADX INFO: renamed from: d */
    public final String f7788d;

    public /* synthetic */ ei8(int i, s62 s62Var, boolean z, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, ci8.f4373a.mo24e());
            throw null;
        }
        this.f7785a = s62Var;
        this.f7786b = z;
        if ((i & 4) == 0) {
            this.f7787c = null;
        } else {
            this.f7787c = str;
        }
        if ((i & 8) == 0) {
            this.f7788d = null;
        } else {
            this.f7788d = str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ei8 m2940a(ei8 ei8Var, s62 s62Var, String str, String str2, int i) {
        if ((i & 1) != 0) {
            s62Var = ei8Var.f7785a;
        }
        boolean z = (i & 2) != 0 ? ei8Var.f7786b : true;
        if ((i & 4) != 0) {
            str = ei8Var.f7787c;
        }
        if ((i & 8) != 0) {
            str2 = ei8Var.f7788d;
        }
        s62Var.getClass();
        return new ei8(s62Var, z, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei8)) {
            return false;
        }
        ei8 ei8Var = (ei8) obj;
        return z14.m12812k(this.f7785a, ei8Var.f7785a) && this.f7786b == ei8Var.f7786b && z14.m12812k(this.f7787c, ei8Var.f7787c) && z14.m12812k(this.f7788d, ei8Var.f7788d);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(this.f7785a.hashCode() * 31, 31, this.f7786b);
        String str = this.f7787c;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f7788d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoredDiagnostic(event=");
        sb.append(this.f7785a);
        sb.append(", selected=");
        sb.append(this.f7786b);
        sb.append(", batchId=");
        return ml1.m7225m(sb, this.f7787c, ", appVersion=", this.f7788d, ")");
    }

    public ei8(s62 s62Var, boolean z, String str, String str2) {
        this.f7785a = s62Var;
        this.f7786b = z;
        this.f7787c = str;
        this.f7788d = str2;
    }
}
