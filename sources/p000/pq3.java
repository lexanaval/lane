package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pq3 {

    /* JADX INFO: renamed from: i */
    public static final pq3 f27673i;

    /* JADX INFO: renamed from: j */
    public static final pq3 f27674j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ pq3[] f27675k;

    static {
        pq3 pq3Var = new pq3("Muted", 0);
        f27673i = pq3Var;
        pq3 pq3Var2 = new pq3("Profile", 1);
        f27674j = pq3Var2;
        f27675k = new pq3[]{pq3Var, pq3Var2};
    }

    public static pq3 valueOf(String str) {
        return (pq3) Enum.valueOf(pq3.class, str);
    }

    public static pq3[] values() {
        return (pq3[]) f27675k.clone();
    }
}
