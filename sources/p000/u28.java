package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u28 {

    /* JADX INFO: renamed from: i */
    public static final u28 f35024i;

    /* JADX INFO: renamed from: j */
    public static final u28 f35025j;

    /* JADX INFO: renamed from: k */
    public static final u28 f35026k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ u28[] f35027l;

    static {
        u28 u28Var = new u28("Left", 0);
        f35024i = u28Var;
        u28 u28Var2 = new u28("Middle", 1);
        f35025j = u28Var2;
        u28 u28Var3 = new u28("Right", 2);
        f35026k = u28Var3;
        f35027l = new u28[]{u28Var, u28Var2, u28Var3};
    }

    public static u28 valueOf(String str) {
        return (u28) Enum.valueOf(u28.class, str);
    }

    public static u28[] values() {
        return (u28[]) f35027l.clone();
    }
}
