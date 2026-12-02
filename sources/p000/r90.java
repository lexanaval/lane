package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r90 {

    /* JADX INFO: renamed from: i */
    public static final r90 f30159i;

    /* JADX INFO: renamed from: j */
    public static final r90 f30160j;

    /* JADX INFO: renamed from: k */
    public static final r90 f30161k;

    /* JADX INFO: renamed from: l */
    public static final r90 f30162l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ r90[] f30163m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ cq2 f30164n;

    static {
        r90 r90Var = new r90("BASIC", 0);
        f30159i = r90Var;
        r90 r90Var2 = new r90("STANDARD", 1);
        f30160j = r90Var2;
        r90 r90Var3 = new r90("HIGH", 2);
        f30161k = r90Var3;
        r90 r90Var4 = new r90("LOSSLESS", 3);
        f30162l = r90Var4;
        r90[] r90VarArr = {r90Var, r90Var2, r90Var3, r90Var4};
        f30163m = r90VarArr;
        f30164n = new cq2(r90VarArr);
    }

    public static r90 valueOf(String str) {
        return (r90) Enum.valueOf(r90.class, str);
    }

    public static r90[] values() {
        return (r90[]) f30163m.clone();
    }
}
