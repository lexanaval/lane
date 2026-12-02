package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a87 {

    /* JADX INFO: renamed from: i */
    public static final a87 f362i;

    /* JADX INFO: renamed from: j */
    public static final a87 f363j;

    /* JADX INFO: renamed from: k */
    public static final a87 f364k;

    /* JADX INFO: renamed from: l */
    public static final a87 f365l;

    /* JADX INFO: renamed from: m */
    public static final a87 f366m;

    /* JADX INFO: renamed from: n */
    public static final a87 f367n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ a87[] f368o;

    static {
        a87 a87Var = new a87("Unchanged", 0);
        f362i = a87Var;
        a87 a87Var2 = new a87("Waiting", 1);
        f363j = a87Var2;
        a87 a87Var3 = new a87("Checking", 2);
        f364k = a87Var3;
        a87 a87Var4 = new a87("Available", 3);
        f365l = a87Var4;
        a87 a87Var5 = new a87("Taken", 4);
        f366m = a87Var5;
        a87 a87Var6 = new a87("Failed", 5);
        f367n = a87Var6;
        f368o = new a87[]{a87Var, a87Var2, a87Var3, a87Var4, a87Var5, a87Var6};
    }

    public static a87 valueOf(String str) {
        return (a87) Enum.valueOf(a87.class, str);
    }

    public static a87[] values() {
        return (a87[]) f368o.clone();
    }
}
