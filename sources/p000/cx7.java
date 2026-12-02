package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cx7 {

    /* JADX INFO: renamed from: i */
    public static final cx7 f5249i;

    /* JADX INFO: renamed from: j */
    public static final cx7 f5250j;

    /* JADX INFO: renamed from: k */
    public static final cx7 f5251k;

    /* JADX INFO: renamed from: l */
    public static final cx7 f5252l;

    /* JADX INFO: renamed from: m */
    public static final cx7 f5253m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ cx7[] f5254n;

    static {
        cx7 cx7Var = new cx7("TopBar", 0);
        f5249i = cx7Var;
        cx7 cx7Var2 = new cx7("MainContent", 1);
        f5250j = cx7Var2;
        cx7 cx7Var3 = new cx7("Snackbar", 2);
        f5251k = cx7Var3;
        cx7 cx7Var4 = new cx7("Fab", 3);
        f5252l = cx7Var4;
        cx7 cx7Var5 = new cx7("BottomBar", 4);
        f5253m = cx7Var5;
        f5254n = new cx7[]{cx7Var, cx7Var2, cx7Var3, cx7Var4, cx7Var5};
    }

    public static cx7 valueOf(String str) {
        return (cx7) Enum.valueOf(cx7.class, str);
    }

    public static cx7[] values() {
        return (cx7[]) f5254n.clone();
    }
}
