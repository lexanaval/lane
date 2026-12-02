package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rv4 {

    /* JADX INFO: renamed from: i */
    public static final rv4 f31191i;

    /* JADX INFO: renamed from: j */
    public static final rv4 f31192j;

    /* JADX INFO: renamed from: k */
    public static final rv4 f31193k;

    /* JADX INFO: renamed from: l */
    public static final rv4 f31194l;

    /* JADX INFO: renamed from: m */
    public static final rv4 f31195m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ rv4[] f31196n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ cq2 f31197o;

    static {
        rv4 rv4Var = new rv4("Home", 0);
        f31191i = rv4Var;
        rv4 rv4Var2 = new rv4("Dark", 1);
        f31192j = rv4Var2;
        rv4 rv4Var3 = new rv4("SearchWelcome", 2);
        f31193k = rv4Var3;
        rv4 rv4Var4 = new rv4("FriendsEmpty", 3);
        f31194l = rv4Var4;
        rv4 rv4Var5 = new rv4("FriendsList", 4);
        f31195m = rv4Var5;
        rv4[] rv4VarArr = {rv4Var, rv4Var2, rv4Var3, rv4Var4, rv4Var5};
        f31196n = rv4VarArr;
        f31197o = new cq2(rv4VarArr);
    }

    public static rv4 valueOf(String str) {
        return (rv4) Enum.valueOf(rv4.class, str);
    }

    public static rv4[] values() {
        return (rv4[]) f31196n.clone();
    }
}
