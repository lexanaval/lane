package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cd0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f4084m;

    /* JADX INFO: renamed from: n */
    public byte f4085n;

    /* JADX INFO: renamed from: o */
    public Object f4086o;

    /* JADX INFO: renamed from: p */
    public Object f4087p;

    /* JADX INFO: renamed from: q */
    public Object f4088q;

    /* JADX INFO: renamed from: r */
    public Object f4089r;

    /* JADX INFO: renamed from: s */
    public Object f4090s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f4091t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f4092u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd0(C0798vh c0798vh, lj0 lj0Var, ls0 ls0Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4084m = (byte) 1;
        this.f4087p = c0798vh;
        this.f4088q = lj0Var;
        this.f4089r = ls0Var;
        this.f4090s = ef5Var;
        this.f4091t = ef5Var2;
        this.f4092u = ef5Var3;
    }

    /* JADX INFO: renamed from: A */
    private final Object m1669A(Object obj) throws Throwable {
        os7 os7Var;
        xf5 xf5Var;
        String str;
        String str2;
        Throwable th;
        xf5 xf5Var2;
        byte b = this.f4085n;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                os7Var = (os7) this.f4090s;
                xf5Var = os7Var.f26184e;
                String str3 = (String) this.f4091t;
                String str4 = (String) this.f4092u;
                this.f4086o = xf5Var;
                this.f4087p = os7Var;
                this.f4088q = str3;
                this.f4089r = str4;
                this.f4085n = (byte) 1;
                if (xf5Var.mo11012f(this) != ap1Var) {
                    str = str3;
                    str2 = str4;
                }
                return ap1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = (xf5) this.f4086o;
                try {
                    yy4.m12769w(obj);
                    xf5Var2.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            String str5 = (String) this.f4089r;
            String str6 = (String) this.f4088q;
            os7Var = (os7) this.f4087p;
            xf5 xf5Var3 = (xf5) this.f4086o;
            yy4.m12769w(obj);
            str2 = str5;
            str = str6;
            xf5Var = xf5Var3;
            C0649rg c0649rg = new C0649rg(os7Var, str, str2, null, (byte) 15);
            this.f4086o = xf5Var;
            this.f4087p = null;
            this.f4088q = null;
            this.f4089r = null;
            this.f4085n = (byte) 2;
            if (i15.m4824B(c0649rg, this) != ap1Var) {
                xf5Var2 = xf5Var;
                xf5Var2.mo11013g(null);
                return dc9.f5870a;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: B */
    private final Object m1670B(Object obj) throws Throwable {
        xf5 xf5Var;
        os7 os7Var;
        String str;
        Throwable th;
        xf5 xf5Var2;
        String str2 = (String) this.f4090s;
        r26 r26Var = (r26) this.f4091t;
        byte b = this.f4085n;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                if (nl8.m7654p0(str2) || nl8.m7654p0(r26Var.f29805a) || nl8.m7654p0(r26Var.f29808d)) {
                    fr2.m3618q("Failed requirement.");
                    return null;
                }
                os7 os7Var2 = (os7) this.f4092u;
                xf5Var = os7Var2.f26184e;
                this.f4086o = xf5Var;
                this.f4087p = str2;
                this.f4088q = r26Var;
                this.f4089r = os7Var2;
                this.f4085n = (byte) 1;
                if (xf5Var.mo11012f(this) != ap1Var) {
                    os7Var = os7Var2;
                    str = str2;
                }
                return ap1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = (xf5) this.f4086o;
                try {
                    yy4.m12769w(obj);
                    xf5Var2.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            os7 os7Var3 = (os7) this.f4089r;
            r26Var = (r26) this.f4088q;
            String str3 = (String) this.f4087p;
            xf5 xf5Var3 = (xf5) this.f4086o;
            yy4.m12769w(obj);
            os7Var = os7Var3;
            str = str3;
            xf5Var = xf5Var3;
            C0649rg c0649rg = new C0649rg(str, r26Var, os7Var, null, (byte) 16);
            this.f4086o = xf5Var;
            this.f4087p = null;
            this.f4088q = null;
            this.f4089r = null;
            this.f4085n = (byte) 2;
            if (i15.m4824B(c0649rg, this) != ap1Var) {
                xf5Var2 = xf5Var;
                xf5Var2.mo11013g(null);
                return dc9.f5870a;
            }
            return ap1Var;
        } catch (Throwable th3) {
            th = th3;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: C */
    private final Object m1671C(Object obj) throws Throwable {
        qs7 qs7Var;
        xf5 xf5Var;
        String str;
        String str2;
        Throwable th;
        xf5 xf5Var2;
        byte b = this.f4085n;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                qs7Var = (qs7) this.f4090s;
                xf5Var = qs7Var.f29303d;
                String str3 = (String) this.f4091t;
                String str4 = (String) this.f4092u;
                this.f4086o = xf5Var;
                this.f4087p = qs7Var;
                this.f4088q = str3;
                this.f4089r = str4;
                this.f4085n = (byte) 1;
                if (xf5Var.mo11012f(this) != ap1Var) {
                    str = str3;
                    str2 = str4;
                }
                return ap1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = (xf5) this.f4086o;
                try {
                    yy4.m12769w(obj);
                    xf5Var2.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            String str5 = (String) this.f4089r;
            String str6 = (String) this.f4088q;
            qs7Var = (qs7) this.f4087p;
            xf5 xf5Var3 = (xf5) this.f4086o;
            yy4.m12769w(obj);
            str2 = str5;
            str = str6;
            xf5Var = xf5Var3;
            C0649rg c0649rg = new C0649rg(qs7Var, str, str2, null, (byte) 17);
            this.f4086o = xf5Var;
            this.f4087p = null;
            this.f4088q = null;
            this.f4089r = null;
            this.f4085n = (byte) 2;
            if (k15.m5966w(c0649rg, this) != ap1Var) {
                xf5Var2 = xf5Var;
                xf5Var2.mo11013g(null);
                return dc9.f5870a;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: D */
    private final Object m1672D(Object obj) throws Throwable {
        qs7 qs7Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        y96 y96Var = (y96) this.f4091t;
        String str = (String) this.f4090s;
        byte b = this.f4085n;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                if (nl8.m7654p0(str) || !y96Var.m12549b()) {
                    fr2.m3618q("A valid owned playback session is required");
                    return null;
                }
                qs7Var = (qs7) this.f4092u;
                xf5Var = qs7Var.f29303d;
                this.f4086o = xf5Var;
                this.f4087p = qs7Var;
                this.f4088q = str;
                this.f4089r = y96Var;
                this.f4085n = (byte) 1;
                if (xf5Var.mo11012f(this) != ap1Var) {
                }
                return ap1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = (xf5) this.f4086o;
                try {
                    yy4.m12769w(obj);
                    xf5Var2.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            y96Var = (y96) this.f4089r;
            str = (String) this.f4088q;
            qs7Var = (qs7) this.f4087p;
            xf5 xf5Var3 = (xf5) this.f4086o;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            C0649rg c0649rg = new C0649rg(qs7Var, str, y96Var, null, (byte) 18);
            this.f4086o = xf5Var;
            this.f4087p = null;
            this.f4088q = null;
            this.f4089r = null;
            this.f4085n = (byte) 2;
            if (k15.m5966w(c0649rg, this) != ap1Var) {
                xf5Var2 = xf5Var;
                xf5Var2.mo11013g(null);
                return dc9.f5870a;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ae A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:8:0x0023, B:25:0x00aa, B:27:0x00ae, B:31:0x00ca, B:34:0x00d4, B:21:0x0087, B:23:0x0098), top: B:42:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:8:0x0023, B:25:0x00aa, B:27:0x00ae, B:31:0x00ca, B:34:0x00d4, B:21:0x0087, B:23:0x0098), top: B:42:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d1  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00fb, code lost:
    
        if (r3.m5891b(r8, r14, r9, r21) == r6) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m1673y(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.cd0.m1673y(java.lang.Object):java.lang.Object");
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4084m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((cd0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((cd0) mo6u((nn1) obj2, (fx2) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f4084m;
        Object obj2 = this.f4092u;
        Object obj3 = this.f4091t;
        switch (b) {
            case 0:
                return new cd0((y73) obj3, (ck7) this.f4087p, (ck7) this.f4088q, (y73) obj2, nn1Var);
            case 1:
                return new cd0((C0798vh) this.f4087p, (lj0) this.f4088q, (ls0) this.f4089r, (ef5) this.f4090s, (ef5) obj3, (ef5) obj2, nn1Var);
            case 2:
                return new cd0((dg2) this.f4090s, (m83) obj3, (Boolean) obj2, nn1Var, (byte) 2);
            case 3:
                cd0 cd0Var = new cd0((nf5) obj3, (tf5) obj2, (y73) this.f4090s, nn1Var);
                cd0Var.f4088q = obj;
                return cd0Var;
            case 4:
                return new cd0((dw6) this.f4090s, (t07) obj3, (uw6) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new cd0((vr7) this.f4090s, (C0565p7) obj3, (String) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new cd0((os7) this.f4090s, (String) obj3, (String) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new cd0((String) this.f4090s, (r26) obj3, (os7) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new cd0((qs7) this.f4090s, (String) obj3, (String) obj2, nn1Var, (byte) 8);
            case 9:
                return new cd0((String) this.f4090s, (y96) obj3, (qs7) obj2, nn1Var, (byte) 9);
            default:
                cd0 cd0Var2 = new cd0((ContentResolver) this.f4087p, (Uri) this.f4088q, (C0213fo) this.f4090s, (f11) obj3, (Context) obj2, nn1Var);
                cd0Var2.f4089r = obj;
                return cd0Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:176:0x030a  */
    /* JADX WARN: Code duplicated, block: B:189:0x032e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e A[Catch: all -> 0x009c, TRY_LEAVE, TryCatch #30 {all -> 0x009c, blocks: (B:9:0x002a, B:17:0x0056, B:20:0x0066, B:22:0x006e, B:13:0x003c, B:16:0x004f), top: B:278:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:256:0x048b  */
    /* JADX WARN: Code duplicated, block: B:257:0x048d  */
    /* JADX WARN: Code duplicated, block: B:259:0x0491  */
    /* JADX WARN: Code duplicated, block: B:260:0x0499  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        if (r4.mo104j(r8, r12) == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [cd0, java.lang.Object, nn1, pn1] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v27, types: [gs0] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v43, types: [vf5] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r1v0, types: [dc9, java.lang.Object, vf5] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0091 -> B:25:0x0095). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.cd0.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd0(y73 y73Var, ck7 ck7Var, ck7 ck7Var2, y73 y73Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4084m = (byte) 0;
        this.f4091t = y73Var;
        this.f4087p = ck7Var;
        this.f4088q = ck7Var2;
        this.f4092u = y73Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd0(nf5 nf5Var, tf5 tf5Var, y73 y73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4084m = (byte) 3;
        this.f4091t = nf5Var;
        this.f4092u = tf5Var;
        this.f4090s = y73Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd0(ContentResolver contentResolver, Uri uri, C0213fo c0213fo, f11 f11Var, Context context, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4084m = (byte) 10;
        this.f4087p = contentResolver;
        this.f4088q = uri;
        this.f4090s = c0213fo;
        this.f4091t = f11Var;
        this.f4092u = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cd0(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f4084m = b;
        this.f4090s = obj;
        this.f4091t = obj2;
        this.f4092u = obj3;
    }
}
