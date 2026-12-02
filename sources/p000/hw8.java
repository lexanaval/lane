package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hw8 {

    /* JADX INFO: renamed from: c */
    public static final hw8 f13418c = new hw8(qu4.m8959o(0), qu4.m8959o(0));

    /* JADX INFO: renamed from: a */
    public final long f13419a;

    /* JADX INFO: renamed from: b */
    public final long f13420b;

    public hw8(long j, long j2) {
        this.f13419a = j;
        this.f13420b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw8)) {
            return false;
        }
        hw8 hw8Var = (hw8) obj;
        return rx8.m9444a(this.f13419a, hw8Var.f13419a) && rx8.m9444a(this.f13420b, hw8Var.f13420b);
    }

    public final int hashCode() {
        sx8[] sx8VarArr = rx8.f31289b;
        return Long.hashCode(this.f13420b) + (Long.hashCode(this.f13419a) * 31);
    }

    public final String toString() {
        return tc5.m10170m("TextIndent(firstLine=", rx8.m9448e(this.f13419a), ", restLine=", rx8.m9448e(this.f13420b), ")");
    }
}
