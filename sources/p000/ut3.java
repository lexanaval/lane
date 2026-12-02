package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ut3 implements wt3 {

    /* JADX INFO: renamed from: a */
    public final t07 f36114a;

    /* JADX INFO: renamed from: b */
    public final String f36115b;

    /* JADX INFO: renamed from: c */
    public final Integer f36116c;

    public ut3(t07 t07Var, String str, Integer num) {
        str.getClass();
        this.f36114a = t07Var;
        this.f36115b = str;
        this.f36116c = num;
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: a */
    public final t07 mo10802a() {
        return this.f36114a;
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: b */
    public final String mo10803b() {
        return this.f36115b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut3)) {
            return false;
        }
        ut3 ut3Var = (ut3) obj;
        return this.f36114a.equals(ut3Var.f36114a) && z14.m12812k(this.f36115b, ut3Var.f36115b) && z14.m12812k(this.f36116c, ut3Var.f36116c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f36114a.hashCode() * 31, this.f36115b, 31);
        Integer num = this.f36116c;
        return iM11684c + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ContinueImport(owner=" + this.f36114a + ", importId=" + this.f36115b + ", maxTracks=" + this.f36116c + ")";
    }
}
