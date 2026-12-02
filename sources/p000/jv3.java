package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jv3 extends Enum {

    /* JADX INFO: renamed from: k */
    public static final jv3 SPOTIFY;

    /* JADX INFO: renamed from: l */
    public static final jv3 SOUNDCLOUD;

    /* JADX INFO: renamed from: m */
    public static final jv3 YANDEX_MUSIC;

    /* JADX INFO: renamed from: n */
    public static final jv3 TELEGRAM;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ jv3[] f16817o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ cq2 f16818p;

    /* JADX INFO: renamed from: i */
    public final dl8 f16819i;

    /* JADX INFO: renamed from: j */
    public final long f16820j;

    static {
        jv3 jv3Var = new jv3((dl8) tk8.f34244L.getValue(), jo7.m5801h(4280138068L));
        SPOTIFY = jv3Var;
        jv3 jv3Var2 = new jv3((dl8) tk8.f34236H.getValue(), jo7.m5801h(4294923520L));
        SOUNDCLOUD = jv3Var2;
        jv3 jv3Var3 = new jv3((dl8) gj8.f11295v0.getValue(), jo7.m5801h(4294951237L));
        YANDEX_MUSIC = jv3Var3;
        jv3 jv3Var4 = new jv3((dl8) tk8.f34268a0.getValue(), jo7.m5801h(4280986606L));
        TELEGRAM = jv3Var4;
        jv3[] jv3VarArr = {jv3Var, jv3Var2, jv3Var3, jv3Var4};
        f16817o = jv3VarArr;
        f16818p = new cq2(jv3VarArr);
    }

    public jv3(dl8 dl8Var, long j) {
        super(str, i);
        this.f16819i = dl8Var;
        this.f16820j = j;
    }

    public static jv3 valueOf(String str) {
        return (jv3) Enum.valueOf(jv3.class, str);
    }

    public static jv3[] values() {
        return (jv3[]) f16817o.clone();
    }
}
