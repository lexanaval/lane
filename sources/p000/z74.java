package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z74 {

    /* JADX INFO: renamed from: i */
    public static final z74 f42983i;

    /* JADX INFO: renamed from: j */
    public static final z74 f42984j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ z74[] f42985k;

    static {
        z74 z74Var = new z74("Singleton", 0);
        f42983i = z74Var;
        z74 z74Var2 = new z74("Factory", 1);
        f42984j = z74Var2;
        f42985k = new z74[]{z74Var, z74Var2, new z74("Scoped", 2)};
    }

    public static z74 valueOf(String str) {
        return (z74) Enum.valueOf(z74.class, str);
    }

    public static z74[] values() {
        return (z74[]) f42985k.clone();
    }
}
