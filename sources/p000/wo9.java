package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wo9 {
    public static final vo9 Companion = new vo9();

    /* JADX INFO: renamed from: f */
    public static final byte f39083f = ng0.f23771f;

    /* JADX INFO: renamed from: a */
    public final String f39084a;

    /* JADX INFO: renamed from: b */
    public final String f39085b;

    /* JADX INFO: renamed from: c */
    public final boolean f39086c;

    /* JADX INFO: renamed from: d */
    public final long f39087d;

    /* JADX INFO: renamed from: e */
    public final zo9 f39088e;

    public /* synthetic */ wo9(int i, String str, String str2, boolean z, long j, zo9 zo9Var) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, uo9.f35970a.mo24e());
            throw null;
        }
        this.f39084a = str;
        this.f39085b = str2;
        this.f39086c = z;
        this.f39087d = j;
        if ((i & 16) == 0) {
            this.f39088e = null;
        } else {
            this.f39088e = zo9Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo9)) {
            return false;
        }
        wo9 wo9Var = (wo9) obj;
        return z14.m12812k(this.f39084a, wo9Var.f39084a) && z14.m12812k(this.f39085b, wo9Var.f39085b) && this.f39086c == wo9Var.f39086c && this.f39087d == wo9Var.f39087d && z14.m12812k(this.f39088e, wo9Var.f39088e);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11683b(wv8.m11684c(this.f39084a.hashCode() * 31, this.f39085b, 31), 31, this.f39086c), 31, this.f39087d);
        zo9 zo9Var = this.f39088e;
        return iM10161d + (zo9Var == null ? 0 : zo9Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("WinterWish(id=", this.f39084a, ", text=", this.f39085b, ", anonymous=");
        sbM7228p.append(this.f39086c);
        sbM7228p.append(", createdAt=");
        sbM7228p.append(this.f39087d);
        sbM7228p.append(", author=");
        sbM7228p.append(this.f39088e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
