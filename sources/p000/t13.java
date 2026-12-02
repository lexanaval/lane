package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t13 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final int f33222i;

    /* JADX INFO: renamed from: j */
    public final int f33223j;

    /* JADX INFO: renamed from: k */
    public final String f33224k;

    /* JADX INFO: renamed from: l */
    public final String f33225l;

    public t13(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f33222i = i;
        this.f33223j = i2;
        this.f33224k = str;
        this.f33225l = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        t13 t13Var = (t13) obj;
        t13Var.getClass();
        int i = this.f33222i - t13Var.f33222i;
        return i == 0 ? this.f33223j - t13Var.f33223j : i;
    }
}
