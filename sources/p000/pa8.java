package p000;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pa8 {

    /* JADX INFO: renamed from: A */
    public final int f27015A;

    /* JADX INFO: renamed from: B */
    public final int f27016B;

    /* JADX INFO: renamed from: C */
    public final na8 f27017C;

    /* JADX INFO: renamed from: D */
    public final na8 f27018D;

    /* JADX INFO: renamed from: E */
    public final z75 f27019E;

    /* JADX INFO: renamed from: F */
    public final na8 f27020F;

    /* JADX INFO: renamed from: G */
    public final z75 f27021G;

    /* JADX INFO: renamed from: H */
    public final byte f27022H;

    /* JADX INFO: renamed from: I */
    public final boolean f27023I;

    /* JADX INFO: renamed from: a */
    public final xb6 f27024a;

    /* JADX INFO: renamed from: b */
    public final boolean f27025b;

    /* JADX INFO: renamed from: c */
    public final boolean f27026c;

    /* JADX INFO: renamed from: d */
    public final byte f27027d;

    /* JADX INFO: renamed from: e */
    public final boolean f27028e;

    /* JADX INFO: renamed from: f */
    public final t86 f27029f;

    /* JADX INFO: renamed from: g */
    public final boolean f27030g;

    /* JADX INFO: renamed from: h */
    public final short f27031h;

    /* JADX INFO: renamed from: i */
    public final short f27032i;

    /* JADX INFO: renamed from: j */
    public final short f27033j;

    /* JADX INFO: renamed from: k */
    public final x86 f27034k;

    /* JADX INFO: renamed from: l */
    public final i69 f27035l;

    /* JADX INFO: renamed from: m */
    public final k90 f27036m;

    /* JADX INFO: renamed from: n */
    public final float f27037n;

    /* JADX INFO: renamed from: o */
    public final float f27038o;

    /* JADX INFO: renamed from: p */
    public final nj9 f27039p;

    /* JADX INFO: renamed from: q */
    public final rt1 f27040q;

    /* JADX INFO: renamed from: r */
    public final f52 f27041r;

    /* JADX INFO: renamed from: s */
    public final int f27042s;

    /* JADX INFO: renamed from: t */
    public final gb8 f27043t;

    /* JADX INFO: renamed from: u */
    public final ga5 f27044u;

    /* JADX INFO: renamed from: v */
    public final kz8 f27045v;

    /* JADX INFO: renamed from: w */
    public final b79 f27046w;

    /* JADX INFO: renamed from: x */
    public final w45 f27047x;

    /* JADX INFO: renamed from: y */
    public final w45 f27048y;

    /* JADX INFO: renamed from: z */
    public final int f27049z;

    /* JADX WARN: Code duplicated, block: B:176:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:178:0x0200  */
    /* JADX WARN: Code duplicated, block: B:183:0x020c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0218  */
    /* JADX WARN: Code duplicated, block: B:197:0x024b  */
    /* JADX WARN: Type inference failed for: r7v10, types: [int, short] */
    /* JADX WARN: Type inference failed for: r7v13, types: [int, short] */
    /* JADX WARN: Type inference failed for: r7v16, types: [int, short] */
    public pa8(oa8 oa8Var) {
        int i;
        boolean z;
        byte b;
        Long l;
        b79 b79Var = oa8Var.f25121x;
        na8 z75Var = oa8Var.f25092E;
        w45 w45Var = oa8Var.f25122y;
        if (!oa8Var.f25120w.m6432l()) {
            int i2 = oa8Var.f25088A;
            if (i2 == -1) {
                i = 0;
            } else {
                du4.m2554n("currentMediaItemIndex must be less than playlist.size()", i2 < oa8Var.f25120w.mo4336k());
                i = i2;
            }
            if (oa8Var.f25089B != -1) {
                hz8 hz8Var = new hz8();
                jz8 jz8Var = new jz8();
                Long l2 = oa8Var.f25091D;
                oa8Var.f25120w.mo5387e(xh5.m12147I1(oa8Var.f25120w, i, l2 != null ? l2.longValue() : z75Var.get(), jz8Var, hz8Var), hz8Var, false);
                du4.m2554n("PeriodData has less ad groups than adGroupIndex", oa8Var.f25089B < hz8Var.f13558g.f25008a);
                int i3 = oa8Var.f25089B;
                C0530o9 c0530o9 = hz8Var.f13558g;
                int i4 = c0530o9.f25011d;
                int i5 = (i3 < i4 ? C0530o9.f25003g : c0530o9.f25012e[i3 - i4]).f21030b;
                if (i5 != -1) {
                    du4.m2554n("Ad group has less ads than adIndexInGroupIndex", oa8Var.f25090C < i5);
                }
            }
            ms3 ms3Var = oa8Var.f25119v;
            if (ms3Var != null) {
                ia8 ia8Var = (ia8) ms3Var.get(i);
                b79 b79Var2 = ia8Var.f14146b;
                w45Var = ia8Var.f14148d;
                b79Var = b79Var2;
            }
            if (w45Var == null) {
                s45 s45Var = oa8Var.f25120w.mo5389j(i, new jz8()).f17078b;
                b79Var.getClass();
                v45 v45Var = new v45();
                ms3 ms3Var2 = b79Var.f2229a;
                int size = ms3Var2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    a79 a79Var = (a79) ms3Var2.get(i6);
                    for (int i7 = 0; i7 < a79Var.f320a; i7++) {
                        if (a79Var.f324e[i7]) {
                            a79Var.f321b.f36512c[i7].getClass();
                        }
                    }
                }
                w45 w45Var2 = s45Var.f31567d;
                if (w45Var2 != null) {
                    ms3 ms3Var3 = w45Var2.f38162L;
                    byte[] bArr = w45Var2.f38173k;
                    CharSequence charSequence = w45Var2.f38163a;
                    if (charSequence != null) {
                        v45Var.f36539a = charSequence;
                    }
                    CharSequence charSequence2 = w45Var2.f38164b;
                    if (charSequence2 != null) {
                        v45Var.f36540b = charSequence2;
                    }
                    CharSequence charSequence3 = w45Var2.f38165c;
                    if (charSequence3 != null) {
                        v45Var.f36541c = charSequence3;
                    }
                    CharSequence charSequence4 = w45Var2.f38166d;
                    if (charSequence4 != null) {
                        v45Var.f36542d = charSequence4;
                    }
                    CharSequence charSequence5 = w45Var2.f38167e;
                    if (charSequence5 != null) {
                        v45Var.f36543e = charSequence5;
                    }
                    CharSequence charSequence6 = w45Var2.f38168f;
                    if (charSequence6 != null) {
                        v45Var.f36544f = charSequence6;
                    }
                    CharSequence charSequence7 = w45Var2.f38169g;
                    if (charSequence7 != null) {
                        v45Var.f36545g = charSequence7;
                    }
                    Long l3 = w45Var2.f38170h;
                    if (l3 != null) {
                        v45Var.m10951b(l3);
                    }
                    ee7 ee7Var = w45Var2.f38171i;
                    if (ee7Var != null) {
                        v45Var.f36547i = ee7Var;
                    }
                    ee7 ee7Var2 = w45Var2.f38172j;
                    if (ee7Var2 != null) {
                        v45Var.f36548j = ee7Var2;
                    }
                    Uri uri = w45Var2.f38176n;
                    if (uri != null || bArr != null) {
                        v45Var.f36552n = uri;
                        v45Var.m10950a(bArr, w45Var2.f38175m);
                        v45Var.f36550l = w45Var2.f38174l;
                    }
                    Integer num = w45Var2.f38177o;
                    if (num != null) {
                        v45Var.f36553o = num;
                    }
                    Integer num2 = w45Var2.f38178p;
                    if (num2 != null) {
                        v45Var.f36554p = num2;
                    }
                    Integer num3 = w45Var2.f38179q;
                    if (num3 != null) {
                        v45Var.f36555q = num3;
                    }
                    Boolean bool = w45Var2.f38180r;
                    if (bool != null) {
                        v45Var.f36556r = bool;
                    }
                    Boolean bool2 = w45Var2.f38181s;
                    if (bool2 != null) {
                        v45Var.f36557s = bool2;
                    }
                    Integer num4 = w45Var2.f38182t;
                    if (num4 != null) {
                        v45Var.f36558t = num4;
                    }
                    Integer num5 = w45Var2.f38183u;
                    if (num5 != null) {
                        v45Var.f36558t = num5;
                    }
                    Integer num6 = w45Var2.f38184v;
                    if (num6 != null) {
                        v45Var.f36559u = num6;
                    }
                    Integer num7 = w45Var2.f38185w;
                    if (num7 != null) {
                        v45Var.f36560v = num7;
                    }
                    Integer num8 = w45Var2.f38186x;
                    if (num8 != null) {
                        v45Var.f36561w = num8;
                    }
                    Integer num9 = w45Var2.f38187y;
                    if (num9 != null) {
                        v45Var.f36562x = num9;
                    }
                    Integer num10 = w45Var2.f38188z;
                    if (num10 != null) {
                        v45Var.f36563y = num10;
                    }
                    CharSequence charSequence8 = w45Var2.f38151A;
                    if (charSequence8 != null) {
                        v45Var.f36564z = charSequence8;
                    }
                    CharSequence charSequence9 = w45Var2.f38152B;
                    if (charSequence9 != null) {
                        v45Var.f36528A = charSequence9;
                    }
                    CharSequence charSequence10 = w45Var2.f38153C;
                    if (charSequence10 != null) {
                        v45Var.f36529B = charSequence10;
                    }
                    CharSequence charSequence11 = w45Var2.f38154D;
                    if (charSequence11 != null) {
                        v45Var.f36530C = charSequence11;
                    }
                    Integer num11 = w45Var2.f38155E;
                    if (num11 != null) {
                        v45Var.f36531D = num11;
                    }
                    Integer num12 = w45Var2.f38156F;
                    if (num12 != null) {
                        v45Var.f36532E = num12;
                    }
                    CharSequence charSequence12 = w45Var2.f38157G;
                    if (charSequence12 != null) {
                        v45Var.f36533F = charSequence12;
                    }
                    CharSequence charSequence13 = w45Var2.f38158H;
                    if (charSequence13 != null) {
                        v45Var.f36534G = charSequence13;
                    }
                    CharSequence charSequence14 = w45Var2.f38159I;
                    if (charSequence14 != null) {
                        v45Var.f36535H = charSequence14;
                    }
                    Integer num13 = w45Var2.f38160J;
                    if (num13 != null) {
                        v45Var.f36536I = num13;
                    }
                    Bundle bundle = w45Var2.f38161K;
                    if (bundle != null) {
                        v45Var.f36537J = bundle;
                    }
                    if (!ms3Var3.isEmpty()) {
                        v45Var.f36538K = ms3.m7321k(ms3Var3);
                    }
                }
                w45Var = new w45(v45Var);
                z = true;
            }
            if (oa8Var.f25103f != null) {
                du4.m2554n("Player error only allowed in STATE_IDLE", oa8Var.f25101d == 1);
            }
            b = oa8Var.f25101d;
            if (b != 1 || b == 4) {
                du4.m2554n("isLoading only allowed when not in STATE_IDLE or STATE_ENDED", !oa8Var.f25104g);
            }
            l = oa8Var.f25091D;
            if (l != null) {
                if (oa8Var.f25089B == -1 || !oa8Var.f25099b || oa8Var.f25101d != 3 || oa8Var.f25102e || l.longValue() == -9223372036854775807L) {
                    z75Var = new z75(oa8Var.f25091D.longValue());
                } else {
                    final long jLongValue = oa8Var.f25091D.longValue();
                    final float f = oa8Var.f25108k.f39959a;
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    z75Var = new na8() { // from class: ma8
                        @Override // p000.na8
                        public final long get() {
                            return jLongValue + ((long) ((SystemClock.elapsedRealtime() - jElapsedRealtime) * f));
                        }
                    };
                }
            }
            na8 na8Var = oa8Var.f25093F;
            this.f27024a = oa8Var.f25098a;
            this.f27025b = oa8Var.f25099b;
            this.f27026c = oa8Var.f25100c;
            this.f27027d = oa8Var.f25101d;
            this.f27028e = oa8Var.f25102e;
            this.f27029f = oa8Var.f25103f;
            this.f27030g = oa8Var.f25104g;
            this.f27031h = oa8Var.f25105h;
            this.f27032i = oa8Var.f25106i;
            this.f27033j = oa8Var.f25107j;
            this.f27034k = oa8Var.f25108k;
            this.f27035l = oa8Var.f25109l;
            this.f27036m = oa8Var.f25110m;
            this.f27037n = oa8Var.f25111n;
            this.f27038o = oa8Var.f25112o;
            this.f27039p = oa8Var.f25113p;
            this.f27040q = oa8Var.f25114q;
            this.f27041r = oa8Var.f25115r;
            this.f27042s = oa8Var.f25116s;
            this.f27043t = oa8Var.f25117t;
            this.f27044u = oa8Var.f25118u;
            this.f27045v = oa8Var.f25120w;
            b79Var.getClass();
            this.f27046w = b79Var;
            this.f27047x = w45Var;
            this.f27048y = oa8Var.f25123z;
            this.f27049z = oa8Var.f25088A;
            this.f27015A = oa8Var.f25089B;
            this.f27016B = oa8Var.f25090C;
            this.f27017C = z75Var;
            this.f27018D = na8Var;
            this.f27019E = oa8Var.f25094G;
            this.f27020F = oa8Var.f25095H;
            this.f27021G = oa8Var.f25096I;
            this.f27022H = oa8Var.f25097J;
            this.f27023I = z;
        }
        byte b2 = oa8Var.f25101d;
        du4.m2554n("Empty playlist only allowed in STATE_IDLE or STATE_ENDED", b2 == 1 || b2 == 4);
        du4.m2554n("Ads not allowed if playlist is empty", oa8Var.f25089B == -1 && oa8Var.f25090C == -1);
        b79Var = b79Var == null ? b79.f2227b : b79Var;
        if (w45Var == null) {
            w45Var = w45.f38114M;
        }
        z = false;
        if (oa8Var.f25103f != null) {
            du4.m2554n("Player error only allowed in STATE_IDLE", oa8Var.f25101d == 1);
        }
        b = oa8Var.f25101d;
        if (b != 1) {
            du4.m2554n("isLoading only allowed when not in STATE_IDLE or STATE_ENDED", !oa8Var.f25104g);
        } else {
            du4.m2554n("isLoading only allowed when not in STATE_IDLE or STATE_ENDED", !oa8Var.f25104g);
        }
        l = oa8Var.f25091D;
        if (l != null) {
            if (oa8Var.f25089B == -1) {
                z75Var = new z75(oa8Var.f25091D.longValue());
            } else {
                z75Var = new z75(oa8Var.f25091D.longValue());
            }
        }
        na8 na8Var2 = oa8Var.f25093F;
        this.f27024a = oa8Var.f25098a;
        this.f27025b = oa8Var.f25099b;
        this.f27026c = oa8Var.f25100c;
        this.f27027d = oa8Var.f25101d;
        this.f27028e = oa8Var.f25102e;
        this.f27029f = oa8Var.f25103f;
        this.f27030g = oa8Var.f25104g;
        this.f27031h = oa8Var.f25105h;
        this.f27032i = oa8Var.f25106i;
        this.f27033j = oa8Var.f25107j;
        this.f27034k = oa8Var.f25108k;
        this.f27035l = oa8Var.f25109l;
        this.f27036m = oa8Var.f25110m;
        this.f27037n = oa8Var.f25111n;
        this.f27038o = oa8Var.f25112o;
        this.f27039p = oa8Var.f25113p;
        this.f27040q = oa8Var.f25114q;
        this.f27041r = oa8Var.f25115r;
        this.f27042s = oa8Var.f25116s;
        this.f27043t = oa8Var.f25117t;
        this.f27044u = oa8Var.f25118u;
        this.f27045v = oa8Var.f25120w;
        b79Var.getClass();
        this.f27046w = b79Var;
        this.f27047x = w45Var;
        this.f27048y = oa8Var.f25123z;
        this.f27049z = oa8Var.f25088A;
        this.f27015A = oa8Var.f25089B;
        this.f27016B = oa8Var.f25090C;
        this.f27017C = z75Var;
        this.f27018D = na8Var2;
        this.f27019E = oa8Var.f25094G;
        this.f27020F = oa8Var.f25095H;
        this.f27021G = oa8Var.f25096I;
        this.f27022H = oa8Var.f25097J;
        this.f27023I = z;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int, short] */
    /* JADX INFO: renamed from: a */
    public final oa8 m8345a() {
        oa8 oa8Var = new oa8();
        oa8Var.f25098a = this.f27024a;
        oa8Var.f25099b = this.f27025b;
        oa8Var.f25100c = this.f27026c;
        oa8Var.f25101d = this.f27027d;
        oa8Var.f25102e = this.f27028e;
        oa8Var.f25103f = this.f27029f;
        oa8Var.f25104g = this.f27030g;
        oa8Var.f25105h = this.f27031h;
        oa8Var.f25106i = this.f27032i;
        oa8Var.f25107j = this.f27033j;
        oa8Var.f25108k = this.f27034k;
        oa8Var.f25109l = this.f27035l;
        oa8Var.f25110m = this.f27036m;
        oa8Var.f25111n = this.f27037n;
        oa8Var.f25112o = this.f27038o;
        oa8Var.f25113p = this.f27039p;
        oa8Var.f25114q = this.f27040q;
        oa8Var.f25115r = this.f27041r;
        oa8Var.f25116s = this.f27042s;
        oa8Var.f25117t = this.f27043t;
        oa8Var.f25118u = this.f27044u;
        kz8 kz8Var = this.f27045v;
        oa8Var.f25120w = kz8Var;
        if (kz8Var instanceof la8) {
            oa8Var.f25119v = ((la8) kz8Var).f19470e;
        } else {
            oa8Var.f25121x = this.f27046w;
            oa8Var.f25122y = this.f27023I ? null : this.f27047x;
        }
        oa8Var.f25123z = this.f27048y;
        oa8Var.f25088A = this.f27049z;
        oa8Var.f25089B = this.f27015A;
        oa8Var.f25090C = this.f27016B;
        oa8Var.f25091D = null;
        oa8Var.f25092E = this.f27017C;
        oa8Var.f25093F = this.f27018D;
        oa8Var.f25094G = this.f27019E;
        oa8Var.f25095H = this.f27020F;
        oa8Var.f25096I = this.f27021G;
        oa8Var.f25097J = this.f27022H;
        return oa8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa8)) {
            return false;
        }
        pa8 pa8Var = (pa8) obj;
        return this.f27025b == pa8Var.f27025b && this.f27026c == pa8Var.f27026c && this.f27024a.equals(pa8Var.f27024a) && this.f27027d == pa8Var.f27027d && this.f27028e == pa8Var.f27028e && this.f27029f == pa8Var.f27029f && this.f27030g == pa8Var.f27030g && ((long) this.f27031h) == ((long) pa8Var.f27031h) && ((long) this.f27032i) == ((long) pa8Var.f27032i) && ((long) this.f27033j) == ((long) pa8Var.f27033j) && this.f27034k.equals(pa8Var.f27034k) && this.f27035l.equals(pa8Var.f27035l) && this.f27036m.equals(pa8Var.f27036m) && this.f27037n == pa8Var.f27037n && this.f27038o == pa8Var.f27038o && this.f27039p.equals(pa8Var.f27039p) && this.f27040q.equals(pa8Var.f27040q) && this.f27041r.equals(pa8Var.f27041r) && this.f27042s == pa8Var.f27042s && this.f27043t.equals(pa8Var.f27043t) && this.f27044u.equals(pa8Var.f27044u) && this.f27045v.equals(pa8Var.f27045v) && this.f27046w.equals(pa8Var.f27046w) && this.f27047x.equals(pa8Var.f27047x) && this.f27048y.equals(pa8Var.f27048y) && this.f27049z == pa8Var.f27049z && this.f27015A == pa8Var.f27015A && this.f27016B == pa8Var.f27016B && this.f27017C.equals(pa8Var.f27017C) && this.f27018D.equals(pa8Var.f27018D) && this.f27019E.equals(pa8Var.f27019E) && this.f27020F.equals(pa8Var.f27020F) && this.f27021G.equals(pa8Var.f27021G) && this.f27022H == pa8Var.f27022H;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.f27024a.hashCode() + 217) * 31) + (this.f27025b ? 1 : 0)) * 31) + (this.f27026c ? 1 : 0)) * 31) + this.f27027d) * 31) + (this.f27028e ? 1 : 0)) * 31;
        t86 t86Var = this.f27029f;
        int iHashCode2 = (((iHashCode + (t86Var == null ? 0 : t86Var.hashCode())) * 29791) + (this.f27030g ? 1 : 0)) * 31;
        long j = this.f27031h;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f27032i;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f27033j;
        return (((this.f27021G.hashCode() + ((this.f27020F.hashCode() + ((this.f27019E.hashCode() + ((this.f27018D.hashCode() + ((this.f27017C.hashCode() + ((((((((this.f27048y.hashCode() + ((this.f27047x.hashCode() + ((this.f27046w.f2229a.hashCode() + ((this.f27045v.hashCode() + ((this.f27044u.hashCode() + ((this.f27043t.hashCode() + ((((this.f27041r.hashCode() + ((this.f27040q.hashCode() + ((this.f27039p.hashCode() + ((Float.floatToRawIntBits(this.f27038o) + ((Float.floatToRawIntBits(this.f27037n) + ((this.f27036m.hashCode() + ((this.f27035l.hashCode() + ((this.f27034k.hashCode() + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + this.f27042s) * 961)) * 961)) * 31)) * 31)) * 31)) * 31)) * 31) + this.f27049z) * 31) + this.f27015A) * 31) + this.f27016B) * 31)) * 31)) * 31)) * 31)) * 31)) * 961) + this.f27022H) * 31;
    }
}
