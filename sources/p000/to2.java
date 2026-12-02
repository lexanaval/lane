package p000;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class to2 implements g14 {

    /* JADX INFO: renamed from: a */
    public final ff7 f34437a;

    /* JADX INFO: renamed from: b */
    public final C0917yp f34438b;

    /* JADX INFO: renamed from: c */
    public final d65 f34439c;

    /* JADX INFO: renamed from: d */
    public final jl9 f34440d;

    public to2(ff7 ff7Var, C0917yp c0917yp, d65 d65Var) {
        this.f34437a = ff7Var;
        this.f34438b = c0917yp;
        this.f34439c = d65Var;
        this.f34440d = new jl9(ff7Var, d65Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // p000.g14
    /* JADX INFO: renamed from: a */
    public final Object mo3899a(if7 if7Var, nn1 nn1Var) throws Throwable {
        so2 so2Var;
        if7 if7Var2 = if7Var;
        jl9 jl9Var = this.f34440d;
        if (nn1Var instanceof so2) {
            so2Var = (so2) nn1Var;
            int i = so2Var.f32631o;
            if ((i & Integer.MIN_VALUE) != 0) {
                so2Var.f32631o = i - Integer.MIN_VALUE;
            } else {
                so2Var = new so2(this, (pn1) nn1Var);
            }
        } else {
            so2Var = new so2(this, (pn1) nn1Var);
        }
        so2 so2Var2 = so2Var;
        Object obj = so2Var2.f32629m;
        int i2 = so2Var2.f32631o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            try {
                br3 br3Var = (br3) if7Var2.f14499e;
                Object obj2 = br3Var.f3158b;
                hb8 hb8Var = (hb8) if7Var2.f14500f;
                hf3 hf3Var = (hf3) if7Var2.f14501g;
                yu5 yu5VarM2265u = this.f34439c.m2265u(br3Var, hb8Var);
                dx7 dx7Var = yu5VarM2265u.f42369c;
                List list = this.f34437a.f9314c.f35630b;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ox5 ox5Var = (ox5) list.get(i3);
                    C0807vq c0807vq = (C0807vq) ox5Var.f26456i;
                    if (((p91) ox5Var.f26457j).m8339e(obj2)) {
                        c0807vq.getClass();
                        rd9 rd9VarM11092a = c0807vq.m11092a(obj2, yu5VarM2265u);
                        if (rd9VarM11092a != null) {
                            obj2 = rd9VarM11092a;
                        }
                    }
                }
                x85 x85VarM5738d = jl9Var.m5738d(br3Var, obj2, yu5VarM2265u, hf3Var);
                y85 y85VarM5736b = x85VarM5738d != null ? jl9Var.m5736b(br3Var, x85VarM5738d, hb8Var, dx7Var) : null;
                if (y85VarM5736b == null) {
                    qo1 qo1Var = br3Var.f3165i;
                    C0183ev c0183ev = new C0183ev(this, br3Var, obj2, yu5VarM2265u, hf3Var, x85VarM5738d, if7Var2, (nn1) null);
                    so2Var2.f32628l = if7Var2;
                    so2Var2.f32631o = 1;
                    Object objM2782O = e65.m2782O(qo1Var, c0183ev, so2Var2);
                    ap1 ap1Var = ap1.f1423i;
                    return objM2782O == ap1Var ? ap1Var : objM2782O;
                }
                Map map = y85VarM5736b.f41517b;
                oq3 oq3Var = y85VarM5736b.f41516a;
                cv1 cv1Var = cv1.f5135i;
                Object obj3 = map.get("coil#disk_cache_key");
                String str = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map.get("coil#is_sampled");
                Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                return new wn8(oq3Var, br3Var, cv1Var, x85VarM5738d, str, bool != null ? bool.booleanValue() : false, if7Var2.f14495a);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            if7 if7Var3 = so2Var2.f32628l;
            try {
                yy4.m12769w(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if7Var2 = if7Var3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return s05.m9502a((br3) if7Var2.f14499e, th);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0070 A[LOOP:0: B:16:0x0050->B:20:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009f -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m10348b(p000.cf8 r6, p000.ug1 r7, p000.br3 r8, java.lang.Object r9, p000.yu5 r10, p000.hf3 r11, p000.pn1 r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.to2.m10348b(cf8, ug1, br3, java.lang.Object, yu5, hf3, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x016f A[Catch: all -> 0x0203, TRY_LEAVE, TryCatch #2 {all -> 0x0203, blocks: (B:51:0x0164, B:53:0x016f), top: B:112:0x0164 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0193  */
    /* JADX WARN: Code duplicated, block: B:60:0x019b A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:58:0x0195, B:55:0x0178, B:60:0x019b, B:62:0x01a0), top: B:109:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01a0 A[Catch: all -> 0x0200, TRY_LEAVE, TryCatch #0 {all -> 0x0200, blocks: (B:58:0x0195, B:55:0x0178, B:60:0x019b, B:62:0x01a0), top: B:109:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01be  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0214  */
    /* JADX WARN: Code duplicated, block: B:98:0x0218  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01e2, code lost:
    
        if (r1 == r12) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [cf8] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r23v0, types: [to2] */
    /* JADX WARN: Type inference failed for: r2v0, types: [br3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ck7] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [ck7] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v17, types: [ck7] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m10349c(p000.br3 r24, java.lang.Object r25, p000.yu5 r26, p000.hf3 r27, p000.pn1 r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.to2.m10349c(br3, java.lang.Object, yu5, hf3, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00af -> B:28:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public final java.lang.Object m10350d(p000.ug1 r8, p000.br3 r9, java.lang.Object r10, p000.yu5 r11, p000.hf3 r12, p000.pn1 r13) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.to2.m10350d(ug1, br3, java.lang.Object, yu5, hf3, pn1):java.lang.Object");
    }
}
