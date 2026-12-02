package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lj7 {

    /* JADX INFO: renamed from: i */
    public static final lj7 f19949i;

    /* JADX INFO: renamed from: j */
    public static final lj7 f19950j;

    /* JADX INFO: renamed from: k */
    public static final lj7 f19951k;

    /* JADX INFO: renamed from: l */
    public static final lj7 f19952l;

    /* JADX INFO: renamed from: m */
    public static final lj7 f19953m;

    /* JADX INFO: renamed from: n */
    public static final lj7 f19954n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ lj7[] f19955o;

    static {
        lj7 lj7Var = new lj7("ShutDown", 0);
        f19949i = lj7Var;
        lj7 lj7Var2 = new lj7("ShuttingDown", 1);
        f19950j = lj7Var2;
        lj7 lj7Var3 = new lj7("Inactive", 2);
        f19951k = lj7Var3;
        lj7 lj7Var4 = new lj7("InactivePendingWork", 3);
        f19952l = lj7Var4;
        lj7 lj7Var5 = new lj7("Idle", 4);
        f19953m = lj7Var5;
        lj7 lj7Var6 = new lj7("PendingWork", 5);
        f19954n = lj7Var6;
        f19955o = new lj7[]{lj7Var, lj7Var2, lj7Var3, lj7Var4, lj7Var5, lj7Var6};
    }

    public static lj7 valueOf(String str) {
        return (lj7) Enum.valueOf(lj7.class, str);
    }

    public static lj7[] values() {
        return (lj7[]) f19955o.clone();
    }
}
