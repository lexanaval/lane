package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class a66 {
    public static final z56 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f255i;

    /* JADX INFO: renamed from: j */
    public static final a66 f256j;

    /* JADX INFO: renamed from: k */
    public static final a66 f257k;

    /* JADX INFO: renamed from: l */
    public static final a66 f258l;

    /* JADX INFO: renamed from: m */
    public static final a66 f259m;

    /* JADX INFO: renamed from: n */
    public static final a66 f260n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ a66[] f261o;

    static {
        a66 a66Var = new a66("Start", 0);
        f256j = a66Var;
        a66 a66Var2 = new a66("Progress", 1);
        f257k = a66Var2;
        a66 a66Var3 = new a66("Pause", 2);
        f258l = a66Var3;
        a66 a66Var4 = new a66("Resume", 3);
        f259m = a66Var4;
        a66 a66Var5 = new a66("Seek", 4);
        f260n = a66Var5;
        f261o = new a66[]{a66Var, a66Var2, a66Var3, a66Var4, a66Var5};
        Companion = new z56();
        f255i = o99.m7840K(hj4.f12910j, new ci5((byte) 23));
    }

    public static a66 valueOf(String str) {
        return (a66) Enum.valueOf(a66.class, str);
    }

    public static a66[] values() {
        return (a66[]) f261o.clone();
    }
}
