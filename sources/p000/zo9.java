package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zo9 {
    public static final yo9 Companion = new yo9();

    /* JADX INFO: renamed from: a */
    public final String f43694a;

    /* JADX INFO: renamed from: b */
    public final String f43695b;

    /* JADX INFO: renamed from: c */
    public final String f43696c;

    /* JADX INFO: renamed from: d */
    public final String f43697d;

    /* JADX INFO: renamed from: e */
    public final boolean f43698e;

    /* JADX INFO: renamed from: f */
    public final ng0 f43699f;

    static {
        mg0 mg0Var = ng0.Companion;
    }

    public /* synthetic */ zo9(int i, String str, String str2, String str3, String str4, boolean z, ng0 ng0Var) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, xo9.f40714a.mo24e());
            throw null;
        }
        this.f43694a = str;
        this.f43695b = str2;
        this.f43696c = str3;
        this.f43697d = str4;
        this.f43698e = z;
        if ((i & 32) == 0) {
            this.f43699f = null;
        } else {
            this.f43699f = ng0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo9)) {
            return false;
        }
        zo9 zo9Var = (zo9) obj;
        return z14.m12812k(this.f43694a, zo9Var.f43694a) && z14.m12812k(this.f43695b, zo9Var.f43695b) && z14.m12812k(this.f43696c, zo9Var.f43696c) && z14.m12812k(this.f43697d, zo9Var.f43697d) && this.f43698e == zo9Var.f43698e && z14.m12812k(this.f43699f, zo9Var.f43699f);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f43694a.hashCode() * 31, this.f43695b, 31), this.f43696c, 31), this.f43697d, 31), 31, this.f43698e);
        ng0 ng0Var = this.f43699f;
        return iM11683b + (ng0Var == null ? 0 : ng0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("WinterWishAuthor(laneId=", this.f43694a, ", displayedName=", this.f43695b, ", userName=");
        ml1.m7235w(sbM7228p, this.f43696c, ", avatarUrl=", this.f43697d, ", verified=");
        sbM7228p.append(this.f43698e);
        sbM7228p.append(", userAppearance=");
        sbM7228p.append(this.f43699f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
