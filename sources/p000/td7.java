package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class td7 {

    /* JADX INFO: renamed from: a */
    public final String f33782a;

    /* JADX INFO: renamed from: b */
    public final String f33783b;

    /* JADX INFO: renamed from: c */
    public final float f33784c;

    public td7(float f, String str, String str2) {
        str2.getClass();
        this.f33782a = str;
        this.f33783b = str2;
        this.f33784c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td7)) {
            return false;
        }
        td7 td7Var = (td7) obj;
        return this.f33782a.equals(td7Var.f33782a) && z14.m12812k(this.f33783b, td7Var.f33783b) && Float.compare(this.f33784c, td7Var.f33784c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33784c) + wv8.m11684c(this.f33782a.hashCode() * 31, this.f33783b, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("QualityCard(title=", this.f33782a, ", subtitle=", this.f33783b, ", rotation=");
        sbM7228p.append(this.f33784c);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
