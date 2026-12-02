package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class fu0 {
    public static final eu0 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f9997i;

    /* JADX INFO: renamed from: j */
    public static final fu0 f9998j;

    /* JADX INFO: renamed from: k */
    public static final fu0 f9999k;

    /* JADX INFO: renamed from: l */
    public static final fu0 f10000l;

    /* JADX INFO: renamed from: m */
    public static final fu0 f10001m;

    /* JADX INFO: renamed from: n */
    public static final fu0 f10002n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ fu0[] f10003o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ cq2 f10004p;

    static {
        fu0 fu0Var = new fu0("STATIC", 0);
        f9998j = fu0Var;
        fu0 fu0Var2 = new fu0("PULSE", 1);
        f9999k = fu0Var2;
        fu0 fu0Var3 = new fu0("PHASE", 2);
        f10000l = fu0Var3;
        fu0 fu0Var4 = new fu0("ECHO", 3);
        f10001m = fu0Var4;
        fu0 fu0Var5 = new fu0("VOID", 4);
        f10002n = fu0Var5;
        fu0[] fu0VarArr = {fu0Var, fu0Var2, fu0Var3, fu0Var4, fu0Var5};
        f10003o = fu0VarArr;
        f10004p = new cq2(fu0VarArr);
        Companion = new eu0();
        f9997i = o99.m7840K(hj4.f12910j, new gp0((byte) 9));
    }

    public static fu0 valueOf(String str) {
        return (fu0) Enum.valueOf(fu0.class, str);
    }

    public static fu0[] values() {
        return (fu0[]) f10003o.clone();
    }
}
