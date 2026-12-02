package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class un3 {

    /* JADX INFO: renamed from: a */
    public static final Set f35916a = r00.m9108q0(new Character[]{'/', '?', '#', '@'});

    static {
        List list = go4.f11565b;
        hz0.m4772d0(zl5.m13005E("HTTP/1.0", "HTTP/1.1"), new x50((byte) 1), new C0938z9((byte) 25));
    }

    /* JADX INFO: renamed from: a */
    public static final void m10771a(CharSequence charSequence, char c) {
        throw new ia1("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) charSequence), (byte) 5);
    }

    /* JADX INFO: renamed from: b */
    public static final int m10772b(l81 l81Var, xs2 xs2Var) {
        int i = xs2Var.f40831k;
        for (int i2 = xs2Var.f40830j; i2 < i; i2++) {
            char cCharAt = l81Var.charAt(i2);
            if (cCharAt == ':' && i2 != xs2Var.f40830j) {
                xs2Var.f40830j = i2 + 1;
                return i2;
            }
            if (z14.m12820t(cCharAt, 32) <= 0 || nl8.m7642d0("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i3 = xs2Var.f40830j;
                if (cCharAt == ':') {
                    throw new ia1("Empty header names are not allowed as per RFC7230.", (byte) 5);
                }
                if (i2 == i3) {
                    throw new ia1("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.", (byte) 5);
                }
                m10771a(l81Var, cCharAt);
                throw null;
            }
        }
        throw new ia1("No colon in HTTP header in " + l81Var.subSequence(xs2Var.f40830j, xs2Var.f40831k).toString() + " in builder: \n" + ((Object) l81Var), (byte) 5);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0058 -> B:21:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public static final java.lang.Object m10773c(p000.n31 r12, p000.l81 r13, p000.xs2 r14, p000.pn1 r15) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.un3.m10773c(n31, l81, xs2, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public static final void m10774d(j81 j81Var) {
        if (nl8.m7645g0(j81Var, ":")) {
            throw new ia1("Host header with ':' should contains port: " + ((Object) j81Var), (byte) 5);
        }
        for (int i = 0; i < j81Var.length(); i++) {
            Character chValueOf = Character.valueOf(j81Var.charAt(i));
            Set set = f35916a;
            if (set.contains(chValueOf)) {
                throw new ia1("Host cannot contain any of the following symbols: " + set, (byte) 5);
            }
        }
    }
}
