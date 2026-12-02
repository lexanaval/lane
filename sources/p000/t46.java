package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t46 {

    /* JADX INFO: renamed from: c */
    public static final t46 f33350c = new t46(0, false);

    /* JADX INFO: renamed from: a */
    public final boolean f33351a;

    /* JADX INFO: renamed from: b */
    public final int f33352b;

    public t46() {
        this.f33351a = false;
        this.f33352b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t46)) {
            return false;
        }
        t46 t46Var = (t46) obj;
        return this.f33351a == t46Var.f33351a && this.f33352b == t46Var.f33352b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33352b) + (Boolean.hashCode(this.f33351a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f33351a + ", emojiSupportMatch=" + jn2.m5770a(this.f33352b) + ")";
    }

    public t46(int i, boolean z) {
        this.f33351a = z;
        this.f33352b = i;
    }
}
