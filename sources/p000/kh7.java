package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kh7 {

    /* JADX INFO: renamed from: a */
    public final EnumC0527o6 f17906a;

    /* JADX INFO: renamed from: b */
    public final String f17907b;

    /* JADX INFO: renamed from: c */
    public final String f17908c;

    /* JADX INFO: renamed from: d */
    public final String f17909d;

    public kh7(EnumC0527o6 enumC0527o6, String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f17906a = enumC0527o6;
        this.f17907b = str;
        this.f17908c = str2;
        this.f17909d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kh7)) {
            return false;
        }
        kh7 kh7Var = (kh7) obj;
        return this.f17906a == kh7Var.f17906a && z14.m12812k(this.f17907b, kh7Var.f17907b) && z14.m12812k(this.f17908c, kh7Var.f17908c) && z14.m12812k(this.f17909d, kh7Var.f17909d);
    }

    public final int hashCode() {
        return this.f17909d.hashCode() + wv8.m11684c(wv8.m11684c(this.f17906a.hashCode() * 31, this.f17907b, 31), this.f17908c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationFeedbackTarget(kind=");
        sb.append(this.f17906a);
        sb.append(", id=");
        sb.append(this.f17907b);
        sb.append(", platform=");
        return ml1.m7225m(sb, this.f17908c, ", title=", this.f17909d, ")");
    }
}
