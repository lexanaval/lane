package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sf3 {

    /* JADX INFO: renamed from: a */
    public static final sf3 f32199a;

    static {
        sf3 sf3Var = new sf3();
        if (!AbstractC0021ak.m352u("")) {
            AbstractC0021ak.m352u("");
        }
        f32199a = sf3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9779a(StringBuilder sb, String str) {
        ml1.m7235w(sb, str, "prefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("suffix = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("removeLeadingZeros = ");
        sb.append(false);
        sb.append(',');
        sb.append('\n');
        sb.append(str);
        sb.append("minLength = ");
        sb.append(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NumberHexFormat(\n");
        m9779a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
