package p000;

import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ld5 extends fv5 {

    /* JADX INFO: renamed from: a */
    public final an1 f19597a;

    /* JADX INFO: renamed from: b */
    public final byte[] f19598b;

    /* JADX INFO: renamed from: c */
    public final byte[] f19599c;

    /* JADX INFO: renamed from: d */
    public final int f19600d;

    /* JADX INFO: renamed from: e */
    public final int f19601e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f19602f;

    /* JADX INFO: renamed from: g */
    public final Long f19603g;

    public ld5(ArrayList arrayList) throws CharacterCodingException {
        l07 l07Var;
        byte[] bArr = v13.f36400a;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            int iMo1687c = ce7.f4136j.mo1687c();
            vv6.m11125k(16);
            String string = Integer.toString(iMo1687c, 16);
            string.getClass();
            sb.append(string);
        }
        String strM7637J0 = nl8.m7637J0(70, sb.toString());
        this.f19597a = ym1.f42057a.m421b1("boundary", strM7637J0);
        String strM7224l = ml1.m7224l("--", strM7637J0, "\r\n");
        Charset charset = z81.f43002a;
        byte[] bArrM10880L = v15.m10880L(strM7224l, charset);
        this.f19598b = bArrM10880L;
        byte[] bArrM10880L2 = v15.m10880L("--" + strM7637J0 + "--\r\n", charset);
        this.f19599c = bArrM10880L2;
        this.f19600d = bArrM10880L2.length;
        this.f19601e = (v13.f36400a.length << 1) + bArrM10880L.length;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            Long l = null;
            if (i3 >= size) {
                this.f19602f = arrayList2;
                Long lValueOf = 0L;
                int size2 = arrayList2.size();
                while (true) {
                    if (i >= size2) {
                        l = lValueOf;
                        break;
                    }
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l2 = ((l07) obj).f18889b;
                    if (l2 == null) {
                        break;
                    } else {
                        lValueOf = lValueOf != null ? Long.valueOf(l2.longValue() + lValueOf.longValue()) : null;
                    }
                }
                this.f19603g = l != null ? Long.valueOf(l.longValue() + ((long) this.f19600d)) : l;
                return;
            }
            Object obj2 = arrayList.get(i3);
            i3++;
            zy5 zy5Var = (zy5) obj2;
            t01 t01Var = new t01();
            for (Map.Entry entry : zy5Var.f44098a.mo5729a()) {
                v15.m10887S(t01Var, ((String) entry.getKey()) + ": " + xb1.m12066q0((List) entry.getValue(), "; ", null, null, null, 62));
                AbstractC0021ak.m331I(t01Var, v13.f36400a);
            }
            String strMo5733e = zy5Var.f44098a.mo5733e("Content-Length");
            Long lValueOf2 = strMo5733e != null ? Long.valueOf(Long.parseLong(strMo5733e)) : null;
            if (zy5Var instanceof xy5) {
                byte[] bArrM6127P = ka5.m6127P(t01Var, -1);
                l07Var = new l07(bArrM6127P, ((xy5) zy5Var).f41063b, lValueOf2 != null ? Long.valueOf(lValueOf2.longValue() + ((long) this.f19601e) + ((long) bArrM6127P.length)) : null);
            } else {
                if (!(zy5Var instanceof yy5)) {
                    fr2.m3615n();
                    throw null;
                }
                t01 t01Var2 = new t01();
                v15.m10887S(t01Var2, ((yy5) zy5Var).f42530b);
                byte[] bArrM6127P2 = ka5.m6127P(t01Var2, -1);
                xh2 xh2Var = new xh2(bArrM6127P2, (byte) 27);
                if (lValueOf2 == null) {
                    v15.m10887S(t01Var, "Content-Length: " + bArrM6127P2.length);
                    AbstractC0021ak.m331I(t01Var, v13.f36400a);
                }
                byte[] bArrM6127P3 = ka5.m6127P(t01Var, -1);
                l07Var = new l07(bArrM6127P3, xh2Var, Long.valueOf(bArrM6127P2.length + this.f19601e + bArrM6127P3.length));
            }
            arrayList2.add(l07Var);
        }
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: a */
    public final Long mo4302a() {
        return this.f19603g;
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: b */
    public final an1 mo4303b() {
        return this.f19597a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00aa A[Catch: all -> 0x0152, TryCatch #1 {all -> 0x0152, blocks: (B:17:0x0040, B:41:0x00a4, B:43:0x00aa, B:45:0x00c1, B:47:0x00d2, B:59:0x010f, B:71:0x0134, B:40:0x009e), top: B:86:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1 A[Catch: all -> 0x0152, PHI: r1 r9 r10
  0x00c1: PHI (r1v18 l07) = (r1v3 l07), (r1v21 l07) binds: [B:38:0x0097, B:44:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x00c1: PHI (r9v24 ??) = (r9v6 ??), (r9v35 ??) binds: [B:38:0x0097, B:44:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x00c1: PHI (r10v19 java.util.Iterator) = (r10v6 java.util.Iterator), (r10v20 java.util.Iterator) binds: [B:38:0x0097, B:44:0x00bf] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0152, blocks: (B:17:0x0040, B:41:0x00a4, B:43:0x00aa, B:45:0x00c1, B:47:0x00d2, B:59:0x010f, B:71:0x0134, B:40:0x009e), top: B:86:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2 A[Catch: all -> 0x0152, PHI: r1 r9 r10
  0x00d2: PHI (r1v16 l07) = (r1v6 l07), (r1v18 l07) binds: [B:35:0x0088, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r9v22 ??) = (r9v8 ??), (r9v36 ??) binds: [B:35:0x0088, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r10v18 java.util.Iterator) = (r10v7 java.util.Iterator), (r10v19 java.util.Iterator) binds: [B:35:0x0088, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0152, blocks: (B:17:0x0040, B:41:0x00a4, B:43:0x00aa, B:45:0x00c1, B:47:0x00d2, B:59:0x010f, B:71:0x0134, B:40:0x009e), top: B:86:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #0 {all -> 0x0131, blocks: (B:50:0x00e6, B:52:0x00ea, B:57:0x010b, B:67:0x012b, B:68:0x0130, B:65:0x0127, B:66:0x012a, B:31:0x0078, B:34:0x0085, B:37:0x0094, B:53:0x00f2, B:28:0x006b, B:63:0x0125), top: B:86:0x0023, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:67:0x012b A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:50:0x00e6, B:52:0x00ea, B:57:0x010b, B:67:0x012b, B:68:0x0130, B:65:0x0127, B:66:0x012a, B:31:0x0078, B:34:0x0085, B:37:0x0094, B:53:0x00f2, B:28:0x006b, B:63:0x0125), top: B:86:0x0023, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0134 A[Catch: all -> 0x0152, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0152, blocks: (B:17:0x0040, B:41:0x00a4, B:43:0x00aa, B:45:0x00c1, B:47:0x00d2, B:59:0x010f, B:71:0x0134, B:40:0x009e), top: B:86:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0145 A[PHI: r9
  0x0145: PHI (r9v29 ??) = (r9v31 ??), (r9v32 ??) binds: [B:72:0x0143, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0168 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x017c A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0109, code lost:
    
        if (r10 != r2) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v4, types: [l41] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v0, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v22, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v24, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v25, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29, types: [l41] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0122 -> B:41:0x00a4). Please report as a decompilation issue!!! */
    @Override // p000.fv5
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo3685d(p000.l41 r9, p000.nn1 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ld5.mo3685d(l41, nn1):java.lang.Object");
    }
}
