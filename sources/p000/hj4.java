package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hj4 {

    /* JADX INFO: renamed from: i */
    public static final hj4 f12909i;

    /* JADX INFO: renamed from: j */
    public static final hj4 f12910j;

    /* JADX INFO: renamed from: k */
    public static final hj4 f12911k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ hj4[] f12912l;

    static {
        hj4 hj4Var = new hj4("SYNCHRONIZED", 0);
        f12909i = hj4Var;
        hj4 hj4Var2 = new hj4("PUBLICATION", 1);
        f12910j = hj4Var2;
        hj4 hj4Var3 = new hj4("NONE", 2);
        f12911k = hj4Var3;
        f12912l = new hj4[]{hj4Var, hj4Var2, hj4Var3};
    }

    public static hj4 valueOf(String str) {
        return (hj4) Enum.valueOf(hj4.class, str);
    }

    public static hj4[] values() {
        return (hj4[]) f12912l.clone();
    }
}
