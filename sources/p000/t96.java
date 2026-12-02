package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t96 {

    /* JADX INFO: renamed from: i */
    public static final t96 f33582i;

    /* JADX INFO: renamed from: j */
    public static final t96 f33583j;

    /* JADX INFO: renamed from: k */
    public static final t96 f33584k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ t96[] f33585l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ cq2 f33586m;

    static {
        t96 t96Var = new t96("Off", 0);
        f33582i = t96Var;
        t96 t96Var2 = new t96("All", 1);
        f33583j = t96Var2;
        t96 t96Var3 = new t96("One", 2);
        f33584k = t96Var3;
        t96[] t96VarArr = {t96Var, t96Var2, t96Var3};
        f33585l = t96VarArr;
        f33586m = new cq2(t96VarArr);
    }

    public static t96 valueOf(String str) {
        return (t96) Enum.valueOf(t96.class, str);
    }

    public static t96[] values() {
        return (t96[]) f33585l.clone();
    }
}
