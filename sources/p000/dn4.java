package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dn4 extends Enum {
    private static final /* synthetic */ bq2 $ENTRIES;
    private static final /* synthetic */ dn4[] $VALUES;
    public static final bn4 Companion;
    public static final dn4 ON_ANY;
    public static final dn4 ON_CREATE;
    public static final dn4 ON_DESTROY;
    public static final dn4 ON_PAUSE;
    public static final dn4 ON_RESUME;
    public static final dn4 ON_START;
    public static final dn4 ON_STOP;

    static {
        dn4 dn4Var = new dn4("ON_CREATE", 0);
        ON_CREATE = dn4Var;
        dn4 dn4Var2 = new dn4("ON_START", 1);
        ON_START = dn4Var2;
        dn4 dn4Var3 = new dn4("ON_RESUME", 2);
        ON_RESUME = dn4Var3;
        dn4 dn4Var4 = new dn4("ON_PAUSE", 3);
        ON_PAUSE = dn4Var4;
        dn4 dn4Var5 = new dn4("ON_STOP", 4);
        ON_STOP = dn4Var5;
        dn4 dn4Var6 = new dn4("ON_DESTROY", 5);
        ON_DESTROY = dn4Var6;
        dn4 dn4Var7 = new dn4("ON_ANY", 6);
        ON_ANY = dn4Var7;
        dn4[] dn4VarArr = {dn4Var, dn4Var2, dn4Var3, dn4Var4, dn4Var5, dn4Var6, dn4Var7};
        $VALUES = dn4VarArr;
        $ENTRIES = new cq2(dn4VarArr);
        Companion = new bn4();
    }

    public static dn4 valueOf(String str) {
        return (dn4) Enum.valueOf(dn4.class, str);
    }

    public static dn4[] values() {
        return (dn4[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final en4 m2430a() {
        switch (cn4.f4671a[ordinal()]) {
            case 1:
            case 2:
                return en4.f8025k;
            case 3:
            case 4:
                return en4.f8026l;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return en4.f8027m;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return en4.f8023i;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                fr2.m3615n();
                return null;
        }
    }
}
