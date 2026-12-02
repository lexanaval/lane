package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rf3 {

    /* JADX INFO: renamed from: c */
    public static final rf3 f30403c = new rf3();

    /* JADX INFO: renamed from: a */
    public final boolean f30404a = true;

    /* JADX INFO: renamed from: b */
    public final boolean f30405b = true;

    public rf3() {
        if (AbstractC0021ak.m352u("  ") || AbstractC0021ak.m352u("") || AbstractC0021ak.m352u("")) {
            return;
        }
        AbstractC0021ak.m352u("");
    }

    /* JADX INFO: renamed from: a */
    public final void m9266a(StringBuilder sb, String str) {
        sb.append(str);
        sb.append("bytesPerLine = ");
        sb.append(Integer.MAX_VALUE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("bytesPerGroup = ");
        sb.append(Integer.MAX_VALUE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("groupSeparator = \"");
        sb.append("  ");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSeparator = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        ml1.m7235w(sb, str, "bytePrefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSuffix = \"");
        sb.append("");
        sb.append("\"");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BytesHexFormat(\n");
        m9266a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
