package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ad4 implements i17 {

    /* JADX INFO: renamed from: a */
    public final tx9 f564a;

    /* JADX INFO: renamed from: b */
    public final p46 f565b;

    /* JADX INFO: renamed from: c */
    public final w73 f566c;

    /* JADX INFO: renamed from: d */
    public final l54 f567d;

    public ad4(tx9 tx9Var, p46 p46Var) {
        dc4 dc4Var = new dc4((byte) 6);
        this.f564a = tx9Var;
        this.f565b = p46Var;
        this.f566c = dc4Var;
        this.f567d = yb4.m12578h(new q24((byte) 19));
    }

    /* JADX INFO: renamed from: a */
    public final y27 m245a(String str) {
        Long l;
        y27 y27Var = (y27) this.f567d.m2762b(y27.Companion.serializer(), str);
        if (!r00.m9108q0(new String[]{"updated", "duplicate", "stale"}).contains(y27Var.f41218a)) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        if (y27Var.f41221d >= 0 && y27Var.f41222e >= 0 && ((l = y27Var.f41220c) == null || l.longValue() >= 0)) {
            return y27Var;
        }
        fr2.m3618q("Failed requirement.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c6 A[Catch: Exception -> 0x0113, IllegalArgumentException -> 0x0124, m48 -> 0x0137, IOException -> 0x014a, no3 -> 0x0155, CancellationException -> 0x0160, TryCatch #7 {m48 -> 0x0137, blocks: (B:46:0x00b6, B:59:0x00e5, B:61:0x00ef, B:66:0x010e, B:62:0x00f2, B:65:0x00fc, B:50:0x00c6, B:52:0x00ca, B:54:0x00d2, B:58:0x00dd, B:45:0x00b1, B:19:0x0042, B:36:0x007b, B:22:0x0048, B:27:0x0059, B:31:0x0060, B:33:0x006a, B:30:0x005e, B:25:0x004f), top: B:88:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca A[Catch: Exception -> 0x0113, IllegalArgumentException -> 0x0124, m48 -> 0x0137, IOException -> 0x014a, no3 -> 0x0155, CancellationException -> 0x0160, TryCatch #7 {m48 -> 0x0137, blocks: (B:46:0x00b6, B:59:0x00e5, B:61:0x00ef, B:66:0x010e, B:62:0x00f2, B:65:0x00fc, B:50:0x00c6, B:52:0x00ca, B:54:0x00d2, B:58:0x00dd, B:45:0x00b1, B:19:0x0042, B:36:0x007b, B:22:0x0048, B:27:0x0059, B:31:0x0060, B:33:0x006a, B:30:0x005e, B:25:0x004f), top: B:88:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd A[Catch: Exception -> 0x0113, IllegalArgumentException -> 0x0124, m48 -> 0x0137, IOException -> 0x014a, no3 -> 0x0155, CancellationException -> 0x0160, TryCatch #7 {m48 -> 0x0137, blocks: (B:46:0x00b6, B:59:0x00e5, B:61:0x00ef, B:66:0x010e, B:62:0x00f2, B:65:0x00fc, B:50:0x00c6, B:52:0x00ca, B:54:0x00d2, B:58:0x00dd, B:45:0x00b1, B:19:0x0042, B:36:0x007b, B:22:0x0048, B:27:0x0059, B:31:0x0060, B:33:0x006a, B:30:0x005e, B:25:0x004f), top: B:88:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5 A[Catch: Exception -> 0x0113, IllegalArgumentException -> 0x0124, m48 -> 0x0137, IOException -> 0x014a, no3 -> 0x0155, CancellationException -> 0x0160, TryCatch #7 {m48 -> 0x0137, blocks: (B:46:0x00b6, B:59:0x00e5, B:61:0x00ef, B:66:0x010e, B:62:0x00f2, B:65:0x00fc, B:50:0x00c6, B:52:0x00ca, B:54:0x00d2, B:58:0x00dd, B:45:0x00b1, B:19:0x0042, B:36:0x007b, B:22:0x0048, B:27:0x0059, B:31:0x0060, B:33:0x006a, B:30:0x005e, B:25:0x004f), top: B:88:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef A[Catch: Exception -> 0x0113, IllegalArgumentException -> 0x0124, m48 -> 0x0137, IOException -> 0x014a, no3 -> 0x0155, CancellationException -> 0x0160, TryCatch #7 {m48 -> 0x0137, blocks: (B:46:0x00b6, B:59:0x00e5, B:61:0x00ef, B:66:0x010e, B:62:0x00f2, B:65:0x00fc, B:50:0x00c6, B:52:0x00ca, B:54:0x00d2, B:58:0x00dd, B:45:0x00b1, B:19:0x0042, B:36:0x007b, B:22:0x0048, B:27:0x0059, B:31:0x0060, B:33:0x006a, B:30:0x005e, B:25:0x004f), top: B:88:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2 A[Catch: Exception -> 0x0113, IllegalArgumentException -> 0x0124, m48 -> 0x0137, IOException -> 0x014a, no3 -> 0x0155, CancellationException -> 0x0160, TryCatch #7 {m48 -> 0x0137, blocks: (B:46:0x00b6, B:59:0x00e5, B:61:0x00ef, B:66:0x010e, B:62:0x00f2, B:65:0x00fc, B:50:0x00c6, B:52:0x00ca, B:54:0x00d2, B:58:0x00dd, B:45:0x00b1, B:19:0x0042, B:36:0x007b, B:22:0x0048, B:27:0x0059, B:31:0x0060, B:33:0x006a, B:30:0x005e, B:25:0x004f), top: B:88:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r13 != r8) goto L27;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m246b(p000.y73 r11, p000.y73 r12, p000.nn1 r13) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ad4.m246b(y73, y73, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final Long m247c(String str) {
        String string;
        if (str == null || (string = nl8.m7639L0(str).toString()) == null) {
            return null;
        }
        Long lM10763a0 = ul8.m10763a0(10, string);
        if (lM10763a0 != null) {
            return Long.valueOf(nv4.m7754m(lM10763a0.longValue(), 0L, 9223372036854775L) * 1000);
        }
        try {
            long jLongValue = az1.m708a(string).f5706q - ((Number) this.f566c.mo240b()).longValue();
            if (jLongValue < 0) {
                jLongValue = 0;
            }
            return Long.valueOf(jLongValue);
        } catch (IllegalArgumentException | IllegalStateException unused) {
            return null;
        }
    }
}
