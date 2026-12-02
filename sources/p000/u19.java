package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u19 {

    /* JADX INFO: renamed from: a */
    public final boolean f34975a;

    /* JADX INFO: renamed from: b */
    public final String f34976b;

    /* JADX INFO: renamed from: c */
    public final int f34977c;

    /* JADX INFO: renamed from: d */
    public final String f34978d;

    public u19(int i, String str, String str2, boolean z) {
        str.getClass();
        this.f34975a = z;
        this.f34976b = str;
        this.f34977c = i;
        this.f34978d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u19)) {
            return false;
        }
        u19 u19Var = (u19) obj;
        return this.f34975a == u19Var.f34975a && z14.m12812k(this.f34976b, u19Var.f34976b) && this.f34977c == u19Var.f34977c && z14.m12812k(this.f34978d, u19Var.f34978d);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f34977c, wv8.m11684c(Boolean.hashCode(this.f34975a) * 31, this.f34976b, 31), 31);
        String str = this.f34978d;
        return iM10160c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PageKey(isReply=" + this.f34975a + ", id=" + this.f34976b + ", page=" + this.f34977c + ", highlightCommentId=" + this.f34978d + ")";
    }
}
