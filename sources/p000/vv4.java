package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vv4 {

    /* JADX INFO: renamed from: i */
    public static final vv4 f37614i;

    /* JADX INFO: renamed from: j */
    public static final vv4 f37615j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ vv4[] f37616k;

    static {
        vv4 vv4Var = new vv4("Home", 0);
        f37614i = vv4Var;
        vv4 vv4Var2 = new vv4("Community", 1);
        f37615j = vv4Var2;
        f37616k = new vv4[]{vv4Var, vv4Var2};
    }

    public static vv4 valueOf(String str) {
        return (vv4) Enum.valueOf(vv4.class, str);
    }

    public static vv4[] values() {
        return (vv4[]) f37616k.clone();
    }
}
