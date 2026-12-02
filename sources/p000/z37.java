package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class z37 {
    public static final y37 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f42796i;

    /* JADX INFO: renamed from: j */
    public static final z37 f42797j;

    /* JADX INFO: renamed from: k */
    public static final z37 f42798k;

    /* JADX INFO: renamed from: l */
    public static final z37 f42799l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ z37[] f42800m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ cq2 f42801n;

    static {
        z37 z37Var = new z37("Everyone", 0);
        f42797j = z37Var;
        z37 z37Var2 = new z37("Friends", 1);
        f42798k = z37Var2;
        z37 z37Var3 = new z37("Nobody", 2);
        f42799l = z37Var3;
        z37[] z37VarArr = {z37Var, z37Var2, z37Var3};
        f42800m = z37VarArr;
        f42801n = new cq2(z37VarArr);
        Companion = new y37();
        f42796i = o99.m7840K(hj4.f12910j, new ct6((byte) 15));
    }

    public static z37 valueOf(String str) {
        return (z37) Enum.valueOf(z37.class, str);
    }

    public static z37[] values() {
        return (z37[]) f42800m.clone();
    }
}
