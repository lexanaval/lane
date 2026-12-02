package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cc4 {

    /* JADX INFO: renamed from: a */
    public final tx9 f4066a;

    /* JADX INFO: renamed from: b */
    public final l54 f4067b = yb4.m12578h(new q24((byte) 17));

    public cc4(tx9 tx9Var) {
        this.f4066a = tx9Var;
    }

    /* JADX INFO: renamed from: b */
    public static nq7 m1665b() {
        return new nq7(new kt3(lt3.f20365i, 14));
    }

    /* JADX INFO: renamed from: c */
    public static Long m1666c(String str) {
        String string;
        if (str == null || (string = nl8.m7639L0(str).toString()) == null) {
            return null;
        }
        Long lM10763a0 = ul8.m10763a0(10, string);
        if (lM10763a0 != null) {
            return Long.valueOf(nv4.m7754m(lM10763a0.longValue(), 0L, 9223372036854775L) * 1000);
        }
        try {
            long jM12c = az1.m708a(string).f5706q - c04.f3512a.mo6876m().m12c();
            if (jM12c < 0) {
                jM12c = 0;
            }
            return Long.valueOf(jM12c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        if (r0 != r8) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008f, code lost:
    
        if (r0 == r8) goto L41;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1667a(p000.y73 r12, p000.y73 r13, p000.pn1 r14) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.cc4.m1667a(y73, y73, pn1):java.lang.Object");
    }
}
