package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uz2 {

    /* JADX INFO: renamed from: i */
    public static final uz2 f36305i;

    /* JADX INFO: renamed from: j */
    public static final uz2 f36306j;

    /* JADX INFO: renamed from: k */
    public static final uz2 f36307k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ uz2[] f36308l;

    static {
        uz2 uz2Var = new uz2("Active", 0);
        f36305i = uz2Var;
        uz2 uz2Var2 = new uz2("ActiveParent", 1);
        f36306j = uz2Var2;
        uz2 uz2Var3 = new uz2("Captured", 2);
        uz2 uz2Var4 = new uz2("Inactive", 3);
        f36307k = uz2Var4;
        f36308l = new uz2[]{uz2Var, uz2Var2, uz2Var3, uz2Var4};
    }

    public static uz2 valueOf(String str) {
        return (uz2) Enum.valueOf(uz2.class, str);
    }

    public static uz2[] values() {
        return (uz2[]) f36308l.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10835a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        fr2.m3615n();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10836b() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                fr2.m3615n();
                return false;
            }
        }
        return true;
    }
}
