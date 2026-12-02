package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class fm4 {
    public static final em4 Companion;

    /* JADX INFO: renamed from: i */
    public static final kf4 f9593i;

    /* JADX INFO: renamed from: j */
    public static final fm4 f9594j;

    /* JADX INFO: renamed from: k */
    public static final fm4 f9595k;

    /* JADX INFO: renamed from: l */
    public static final fm4 f9596l;

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ fm4[] f9597m;

    static {
        fm4 fm4Var = new fm4("ALBUM", 0);
        f9594j = fm4Var;
        fm4 fm4Var2 = new fm4("ARTIST", 1);
        f9595k = fm4Var2;
        fm4 fm4Var3 = new fm4("PLAYLIST", 2);
        f9596l = fm4Var3;
        f9597m = new fm4[]{fm4Var, fm4Var2, fm4Var3};
        Companion = new em4();
        f9593i = o99.m7840K(hj4.f12910j, new dc4((byte) 20));
    }

    public static fm4 valueOf(String str) {
        return (fm4) Enum.valueOf(fm4.class, str);
    }

    public static fm4[] values() {
        return (fm4[]) f9597m.clone();
    }
}
