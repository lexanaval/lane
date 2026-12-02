package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f74 {

    /* JADX INFO: renamed from: i */
    public static final f74 f8932i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ f74[] f8933j;

    static {
        f74 f74Var = new f74("INVARIANT", 0);
        f8932i = f74Var;
        f8933j = new f74[]{f74Var, new f74("IN", 1), new f74("OUT", 2)};
    }

    public static f74 valueOf(String str) {
        return (f74) Enum.valueOf(f74.class, str);
    }

    public static f74[] values() {
        return (f74[]) f8933j.clone();
    }
}
