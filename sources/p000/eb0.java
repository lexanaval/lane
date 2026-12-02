package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eb0 implements InterfaceC0518ny {

    /* JADX INFO: renamed from: i */
    public static final eb0 f7406i;

    /* JADX INFO: renamed from: j */
    public static final eb0 f7407j;

    /* JADX INFO: renamed from: k */
    public static final eb0 f7408k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ eb0[] f7409l;

    static {
        eb0 eb0Var = new eb0("ReadFailed", 0);
        f7406i = eb0Var;
        eb0 eb0Var2 = new eb0("ClearFailed", 1);
        f7407j = eb0Var2;
        eb0 eb0Var3 = new eb0("LimitFailed", 2);
        f7408k = eb0Var3;
        f7409l = new eb0[]{eb0Var, eb0Var2, eb0Var3};
    }

    public static eb0 valueOf(String str) {
        return (eb0) Enum.valueOf(eb0.class, str);
    }

    public static eb0[] values() {
        return (eb0[]) f7409l.clone();
    }
}
