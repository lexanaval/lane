package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class st6 {

    /* JADX INFO: renamed from: i */
    public static final st6 f32851i;

    /* JADX INFO: renamed from: j */
    public static final st6 f32852j;

    /* JADX INFO: renamed from: k */
    public static final st6 f32853k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ st6[] f32854l;

    static {
        st6 st6Var = new st6("Unknown", 0);
        f32851i = st6Var;
        st6 st6Var2 = new st6("Dispatching", 1);
        f32852j = st6Var2;
        st6 st6Var3 = new st6("NotDispatching", 2);
        f32853k = st6Var3;
        f32854l = new st6[]{st6Var, st6Var2, st6Var3};
    }

    public static st6 valueOf(String str) {
        return (st6) Enum.valueOf(st6.class, str);
    }

    public static st6[] values() {
        return (st6[]) f32854l.clone();
    }
}
