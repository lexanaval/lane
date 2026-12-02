package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sa2 {

    /* JADX INFO: renamed from: i */
    public static final sa2 f31986i;

    /* JADX INFO: renamed from: j */
    public static final sa2 f31987j;

    /* JADX INFO: renamed from: k */
    public static final sa2 f31988k;

    /* JADX INFO: renamed from: l */
    public static final sa2 f31989l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ sa2[] f31990m;

    static {
        sa2 sa2Var = new sa2("Up", 0);
        f31986i = sa2Var;
        sa2 sa2Var2 = new sa2("Drag", 1);
        f31987j = sa2Var2;
        sa2 sa2Var3 = new sa2("Timeout", 2);
        f31988k = sa2Var3;
        sa2 sa2Var4 = new sa2("Cancel", 3);
        f31989l = sa2Var4;
        f31990m = new sa2[]{sa2Var, sa2Var2, sa2Var3, sa2Var4};
    }

    public static sa2 valueOf(String str) {
        return (sa2) Enum.valueOf(sa2.class, str);
    }

    public static sa2[] values() {
        return (sa2[]) f31990m.clone();
    }
}
