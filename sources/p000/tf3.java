package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tf3 {

    /* JADX INFO: renamed from: d */
    public static final tf3 f33885d;

    /* JADX INFO: renamed from: a */
    public final boolean f33886a;

    /* JADX INFO: renamed from: b */
    public final rf3 f33887b;

    /* JADX INFO: renamed from: c */
    public final sf3 f33888c;

    static {
        rf3 rf3Var = rf3.f30403c;
        sf3 sf3Var = sf3.f32199a;
        f33885d = new tf3(false, rf3Var, sf3Var);
        new tf3(true, rf3Var, sf3Var);
    }

    public tf3(boolean z, rf3 rf3Var, sf3 sf3Var) {
        rf3Var.getClass();
        sf3Var.getClass();
        this.f33886a = z;
        this.f33887b = rf3Var;
        this.f33888c = sf3Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.f33886a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.f33887b.m9266a(sb, "        ");
        sb.append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.f33888c.m9779a(sb, "        ");
        sb.append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
