package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class he1 {
    public static final ge1 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f12603i;

    /* JADX INFO: renamed from: j */
    public static final he1 f12604j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ he1[] f12605k;

    static {
        he1 he1Var = new he1("Relevance", 0);
        f12604j = he1Var;
        f12605k = new he1[]{he1Var, new he1("Newest", 1), new he1("Oldest", 2)};
        Companion = new ge1();
        f12603i = o99.m7840K(hj4.f12910j, new gp0((byte) 23));
    }

    public static he1 valueOf(String str) {
        return (he1) Enum.valueOf(he1.class, str);
    }

    public static he1[] values() {
        return (he1[]) f12605k.clone();
    }
}
