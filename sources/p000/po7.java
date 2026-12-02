package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class po7 {

    /* JADX INFO: renamed from: a */
    public final Set f27602a;

    /* JADX INFO: renamed from: b */
    public final String f27603b;

    /* JADX INFO: renamed from: c */
    public final long f27604c;

    /* JADX INFO: renamed from: d */
    public final long f27605d;

    public po7(Set set, String str, long j, long j2) {
        this.f27602a = set;
        this.f27603b = str;
        this.f27604c = j;
        this.f27605d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof po7)) {
            return false;
        }
        po7 po7Var = (po7) obj;
        return this.f27602a.equals(po7Var.f27602a) && this.f27603b.equals(po7Var.f27603b) && this.f27604c == po7Var.f27604c && this.f27605d == po7Var.f27605d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f27605d) + tc5.m10161d(wv8.m11684c(this.f27602a.hashCode() * 31, this.f27603b, 31), 31, this.f27604c);
    }

    public final String toString() {
        return "ResourceItem(qualifiers=" + this.f27602a + ", path=" + this.f27603b + ", offset=" + this.f27604c + ", size=" + this.f27605d + ")";
    }
}
