package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f08 {

    /* JADX INFO: renamed from: i */
    public static final f08 f8670i;

    /* JADX INFO: renamed from: j */
    public static final f08 f8671j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ f08[] f8672k;

    static {
        f08 f08Var = new f08("Hints", 0);
        f8670i = f08Var;
        f08 f08Var2 = new f08("Results", 1);
        f8671j = f08Var2;
        f8672k = new f08[]{f08Var, f08Var2};
    }

    public static f08 valueOf(String str) {
        return (f08) Enum.valueOf(f08.class, str);
    }

    public static f08[] values() {
        return (f08[]) f8672k.clone();
    }
}
