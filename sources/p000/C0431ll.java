package p000;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ll */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0431ll implements h03, zm3, InterfaceC0927yz, b00, h41, po1, um1, za1, l55, hm5, w46 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19996i;

    public /* synthetic */ C0431ll(byte b) {
        this.f19996i = b;
    }

    /* JADX INFO: renamed from: q */
    public static hz5 m6871q(String str) {
        str.getClass();
        k41 k41Var = AbstractC0151e.f6958a;
        s01 s01Var = new s01();
        s01Var.m9471e0(str);
        return AbstractC0151e.m2715d(s01Var, false);
    }

    /* JADX INFO: renamed from: r */
    public static hz5 m6872r(File file) {
        String str = hz5.f13543j;
        String string = file.toString();
        string.getClass();
        return m6871q(string);
    }

    /* JADX INFO: renamed from: s */
    public static FirebaseMessaging m6873s() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = FirebaseMessaging.getInstance(iv2.m5315b());
        }
        firebaseMessaging.getClass();
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: x */
    public static void m6874x() {
        if (m6873s().f4848f.m12698e()) {
            C0917yp c0917yp = m6873s().f4848f;
            synchronized (c0917yp) {
                c0917yp.m12697d();
                bf2 bf2Var = (bf2) c0917yp.f42172c;
                if (bf2Var != null) {
                    ((er2) ((cn8) c0917yp.f42171b)).m3148b(bf2Var);
                    c0917yp.f42172c = null;
                }
                iv2 iv2Var = ((FirebaseMessaging) c0917yp.f42174e).f4843a;
                iv2Var.m5318a();
                SharedPreferences.Editor editorEdit = iv2Var.f15253a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", false);
                editorEdit.apply();
                c0917yp.f42173d = Boolean.FALSE;
            }
        }
    }

    @Override // p000.InterfaceC0927yz, p000.b00
    /* JADX INFO: renamed from: a */
    public final float mo734a() {
        return 0.0f;
    }

    @Override // p000.l55
    /* JADX INFO: renamed from: b */
    public final m55 mo6538b(q55 q55Var, o55 o55Var) {
        x58 x58Var;
        xb6 xb6Var;
        q55Var.getClass();
        boolean z = o55Var.f24852d;
        if (!z) {
            x58 x58Var2 = x58.f39774b;
            xb6 xb6Var2 = xb6.f40067b;
            js3 js3Var = ms3.f22705j;
            fl7 fl7Var = fl7.f9570m;
            return new m55(false, x58Var2, xb6Var2, fl7Var, fl7Var, Bundle.EMPTY);
        }
        if (z) {
            x58Var = m55.f20909g;
            xb6Var = m55.f20911i;
        } else {
            x58Var = m55.f20910h;
            xb6Var = m55.f20912j;
        }
        return new m55(true, x58Var, xb6Var, null, null, null);
    }

    @Override // p000.h41
    /* JADX INFO: renamed from: c */
    public final byte[] mo4379c(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // p000.um1
    /* JADX INFO: renamed from: d */
    public final long mo5888d(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: e */
    public final boolean mo4150e(nb5 nb5Var) {
        return false;
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: f */
    public final int mo4151f() {
        return 8;
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: g */
    public final boolean mo4619g(nb5 nb5Var) {
        return C0860x5.m11835D(du4.m2545e(C0823w5.m11355R(nb5Var), false));
    }

    @Override // p000.zm3
    public final i90 getKey() {
        switch (this.f19996i) {
            case 1:
                return C0147dw.f6760e;
            default:
                return sh0.f32265e;
        }
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: h */
    public final void mo6320h(Object obj, km3 km3Var) {
        switch (this.f19996i) {
            case 1:
                C0147dw c0147dw = (C0147dw) obj;
                c0147dw.getClass();
                hn2 hn2Var = new hn2("ChooseLaneApiOrigin", (byte) 1);
                bo3 bo3Var = km3Var.f18267l;
                bo3Var.m98f(bo3.f3009j, hn2Var);
                bo3Var.m99g(hn2Var, new C0960zv(c0147dw, null, (byte) 0));
                bo3 bo3Var2 = km3Var.f18269n;
                bo3Var2.m99g(bo3.f3019t, new C0036aw(c0147dw, null));
                hn2 hn2Var2 = new hn2("ObserveLaneApiTransport", (byte) 1);
                bo3Var2.m98f(bo3.f3021v, hn2Var2);
                bo3Var2.m99g(hn2Var2, new C0073bw(c0147dw, null, (byte) 0));
                km3Var.f18268m.m99g(bo3.f3013n, new C0073bw(c0147dw, null, (byte) 1));
                break;
            default:
                sh0 sh0Var = (sh0) obj;
                sh0Var.getClass();
                km3Var.f18267l.m99g(bo3.f3011l, new C0389kg(sh0Var, null, (byte) 2));
                km3Var.f18268m.m99g(bo3.f3014o, new rh0(sh0Var, null));
                break;
        }
    }

    @Override // p000.InterfaceC0927yz
    /* JADX INFO: renamed from: i */
    public final void mo6875i(e42 e42Var, int i, int[] iArr, ce4 ce4Var, int[] iArr2) {
        if (ce4Var == ce4.f4130i) {
            r00.m9078b0(i, iArr, iArr2, false);
        } else {
            r00.m9078b0(i, iArr, iArr2, true);
        }
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: j */
    public final void mo4152j(te4 te4Var, long j, cg3 cg3Var, int i, boolean z) {
        C0288hp c0288hp = te4Var.f33828N;
        im5 im5Var = (im5) c0288hp.f13142e;
        wl5 wl5Var = im5.f14780d0;
        ((im5) c0288hp.f13142e).m5181p1(im5.f14786j0, im5Var.m5172g1(j), cg3Var, 1, z);
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: k */
    public final boolean mo4153k(cg3 cg3Var, te4 te4Var) {
        return false;
    }

    @Override // p000.hm5
    /* JADX INFO: renamed from: l */
    public final boolean mo4154l(te4 te4Var) {
        c38 c38VarM10254w = te4Var.m10254w();
        boolean z = false;
        if (c38VarM10254w != null && c38VarM10254w.f3630l) {
            z = true;
        }
        return !z;
    }

    @Override // p000.za1
    /* JADX INFO: renamed from: m */
    public final a04 mo6876m() {
        Instant instantNow = Instant.now();
        instantNow.getClass();
        a04 a04Var = a04.f11k;
        return C0958zt.m13113s(instantNow.getEpochSecond(), instantNow.getNano());
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: n */
    public final Object mo6321n(y73 y73Var) {
        switch (this.f19996i) {
            case 1:
                C0923yv c0923yv = new C0923yv();
                c0923yv.f42412c = new C0061bk((byte) 10);
                y73Var.mo37c(c0923yv);
                return new C0147dw(c0923yv);
            default:
                th0 th0Var = new th0();
                th0Var.f33939a = "";
                th0Var.f33940b = wn2.f38991i;
                y73Var.mo37c(th0Var);
                return new sh0(th0Var);
        }
    }

    @Override // p000.b00
    /* JADX INFO: renamed from: o */
    public final void mo735o(e42 e42Var, int i, int[] iArr, int[] iArr2) {
        r00.m9078b0(i, iArr, iArr2, false);
    }

    /* JADX INFO: renamed from: t */
    public void mo6877t(View view, Rect rect) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        rect.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public final String toString() {
        switch (this.f19996i) {
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:146:0x0256  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:247:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:250:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cd  */
    /* JADX INFO: renamed from: u */
    public final j74 m6878u(KeyEvent keyEvent) {
        j74 j74Var;
        j74 j74Var2;
        j74 j74Var3;
        int iM7835F = o99.m7835F(keyEvent);
        j74 j74Var4 = null;
        if (iM7835F == 9) {
            long jM7295c = mr9.m7295c(keyEvent.getKeyCode());
            if (i74.m4898a(jM7295c, i74.f13974f)) {
                j74Var = j74.f15832Y;
            } else if (i74.m4898a(jM7295c, i74.f13975g)) {
                j74Var = j74.f15833Z;
            } else if (i74.m4898a(jM7295c, i74.f13972d)) {
                j74Var = j74.f15824Q;
            } else if (i74.m4898a(jM7295c, i74.f13973e)) {
                j74Var = j74.f15825R;
            } else {
                j74Var = null;
            }
        } else if (iM7835F == 1) {
            long jM7295c2 = mr9.m7295c(keyEvent.getKeyCode());
            if (i74.m4898a(jM7295c2, i74.f13974f)) {
                j74Var = j74.f15848r;
            } else if (i74.m4898a(jM7295c2, i74.f13975g)) {
                j74Var = j74.f15849s;
            } else if (i74.m4898a(jM7295c2, i74.f13972d)) {
                j74Var = j74.f15855y;
            } else if (i74.m4898a(jM7295c2, i74.f13973e)) {
                j74Var = j74.f15856z;
            } else if (i74.m4898a(jM7295c2, i74.f13987s)) {
                j74Var = j74.f15815H;
            } else {
                j74Var = null;
            }
        } else {
            j74Var = null;
        }
        if (j74Var != null) {
            return j74Var;
        }
        b0a b0aVar = hz0.f13531x;
        int iM7835F2 = o99.m7835F(keyEvent);
        long jM7295c3 = mr9.m7295c(keyEvent.getKeyCode());
        boolean zM4898a = i74.m4898a(jM7295c3, i74.f13987s);
        j74 j74Var5 = j74.f15835b0;
        j74 j74Var6 = j74.f15811D;
        if (zM4898a) {
            if (iM7835F2 == 0 || iM7835F2 == 8 || iM7835F2 == 12) {
                j74Var2 = j74Var6;
            } else if (iM7835F2 == 2 || iM7835F2 == 10) {
                j74Var2 = j74.f15813F;
            } else {
                j74Var2 = null;
            }
        } else if ((i74.m4898a(jM7295c3, i74.f13986r) || i74.m4898a(jM7295c3, i74.f13958E)) && (iM7835F2 == 0 || iM7835F2 == 8 || iM7835F2 == 2 || iM7835F2 == 10)) {
            j74Var2 = j74Var5;
        } else {
            j74Var2 = null;
        }
        if (j74Var2 != null) {
            return j74Var2;
        }
        int iM7835F3 = o99.m7835F(keyEvent);
        j74 j74Var7 = j74.f15830W;
        j74 j74Var8 = j74.f15831X;
        if (iM7835F3 == 10) {
            long jM7295c4 = mr9.m7295c(keyEvent.getKeyCode());
            if (i74.m4898a(jM7295c4, i74.f13974f) || i74.m4898a(jM7295c4, i74.f13961H)) {
                j74Var3 = j74.f15826S;
            } else if (i74.m4898a(jM7295c4, i74.f13975g) || i74.m4898a(jM7295c4, i74.f13962I)) {
                j74Var3 = j74.f15827T;
            } else if (i74.m4898a(jM7295c4, i74.f13972d) || i74.m4898a(jM7295c4, i74.f13959F)) {
                j74Var3 = j74.f15829V;
            } else if (i74.m4898a(jM7295c4, i74.f13973e) || i74.m4898a(jM7295c4, i74.f13960G)) {
                j74Var3 = j74.f15828U;
            } else {
                j74Var3 = null;
            }
        } else if (iM7835F3 == 2) {
            long jM7295c5 = mr9.m7295c(keyEvent.getKeyCode());
            if (i74.m4898a(jM7295c5, i74.f13974f) || i74.m4898a(jM7295c5, i74.f13961H)) {
                j74Var3 = j74.f15843m;
            } else if (i74.m4898a(jM7295c5, i74.f13975g) || i74.m4898a(jM7295c5, i74.f13962I)) {
                j74Var3 = j74.f15842l;
            } else if (i74.m4898a(jM7295c5, i74.f13972d) || i74.m4898a(jM7295c5, i74.f13959F)) {
                j74Var3 = j74.f15845o;
            } else if (i74.m4898a(jM7295c5, i74.f13973e) || i74.m4898a(jM7295c5, i74.f13960G)) {
                j74Var3 = j74.f15844n;
            } else if (i74.m4898a(jM7295c5, i74.f13979k)) {
                j74Var3 = j74Var6;
            } else if (i74.m4898a(jM7295c5, i74.f13988t)) {
                j74Var3 = j74.f15814G;
            } else if (i74.m4898a(jM7295c5, i74.f13955B)) {
                j74Var3 = j74.f15834a0;
            } else {
                j74Var3 = null;
            }
        } else if (iM7835F3 == 8) {
            long jM7295c6 = mr9.m7295c(keyEvent.getKeyCode());
            if (i74.m4898a(jM7295c6, i74.f13990v) || i74.m4898a(jM7295c6, i74.f13963J)) {
                j74Var3 = j74Var7;
            } else if (i74.m4898a(jM7295c6, i74.f13991w) || i74.m4898a(jM7295c6, i74.f13964K)) {
                j74Var3 = j74Var8;
            } else {
                j74Var3 = null;
            }
        } else if (iM7835F3 == 1 && i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13988t)) {
            j74Var3 = j74.f15816I;
        } else {
            j74Var3 = null;
        }
        if (j74Var3 != null) {
            return j74Var3;
        }
        Object obj = b0aVar.f1944i;
        int iM7835F4 = o99.m7835F(keyEvent);
        j74 j74Var9 = j74.f15838e0;
        if (iM7835F4 != 10) {
            j74 j74Var10 = j74.f15808A;
            j74 j74Var11 = j74.f15810C;
            j74 j74Var12 = j74.f15809B;
            if (iM7835F4 == 2) {
                long jM7295c7 = mr9.m7295c(keyEvent.getKeyCode());
                if (i74.m4898a(jM7295c7, i74.f13978j) || i74.m4898a(jM7295c7, i74.f13992x) || i74.m4898a(jM7295c7, i74.f13967N)) {
                    j74Var4 = j74Var10;
                } else if (i74.m4898a(jM7295c7, i74.f13980l)) {
                    j74Var4 = j74Var12;
                } else if (i74.m4898a(jM7295c7, i74.f13981m)) {
                    j74Var4 = j74Var11;
                } else if (i74.m4898a(jM7295c7, i74.f13977i)) {
                    j74Var4 = j74.f15817J;
                } else if (i74.m4898a(jM7295c7, i74.f13982n)) {
                    j74Var4 = j74Var9;
                } else if (i74.m4898a(jM7295c7, i74.f13983o)) {
                    j74Var4 = j74.f15837d0;
                }
            } else if (iM7835F4 == 8) {
                long jM7295c8 = mr9.m7295c(keyEvent.getKeyCode());
                if (i74.m4898a(jM7295c8, i74.f13974f) || i74.m4898a(jM7295c8, i74.f13961H)) {
                    j74Var4 = j74.f15818K;
                } else if (i74.m4898a(jM7295c8, i74.f13975g) || i74.m4898a(jM7295c8, i74.f13962I)) {
                    j74Var4 = j74.f15819L;
                } else if (i74.m4898a(jM7295c8, i74.f13972d) || i74.m4898a(jM7295c8, i74.f13959F)) {
                    j74Var4 = j74.f15820M;
                } else if (i74.m4898a(jM7295c8, i74.f13973e) || i74.m4898a(jM7295c8, i74.f13960G)) {
                    j74Var4 = j74.f15821N;
                } else if (i74.m4898a(jM7295c8, i74.f13956C) || i74.m4898a(jM7295c8, i74.f13965L)) {
                    j74Var4 = j74.f15822O;
                } else if (i74.m4898a(jM7295c8, i74.f13957D) || i74.m4898a(jM7295c8, i74.f13966M)) {
                    j74Var4 = j74.f15823P;
                } else if (i74.m4898a(jM7295c8, i74.f13990v) || i74.m4898a(jM7295c8, i74.f13963J)) {
                    j74Var4 = j74Var7;
                } else if (i74.m4898a(jM7295c8, i74.f13991w) || i74.m4898a(jM7295c8, i74.f13964K)) {
                    j74Var4 = j74Var8;
                } else if (i74.m4898a(jM7295c8, i74.f13992x) || i74.m4898a(jM7295c8, i74.f13967N)) {
                    j74Var4 = j74Var12;
                }
            } else if (iM7835F4 == 0) {
                long jM7295c9 = mr9.m7295c(keyEvent.getKeyCode());
                if (i74.m4898a(jM7295c9, i74.f13974f) || i74.m4898a(jM7295c9, i74.f13961H)) {
                    j74Var4 = j74.f15840j;
                } else if (i74.m4898a(jM7295c9, i74.f13975g) || i74.m4898a(jM7295c9, i74.f13962I)) {
                    j74Var4 = j74.f15841k;
                } else if (i74.m4898a(jM7295c9, i74.f13972d) || i74.m4898a(jM7295c9, i74.f13959F)) {
                    j74Var4 = j74.f15850t;
                } else if (i74.m4898a(jM7295c9, i74.f13973e) || i74.m4898a(jM7295c9, i74.f13960G)) {
                    j74Var4 = j74.f15851u;
                } else if (i74.m4898a(jM7295c9, i74.f13976h)) {
                    j74Var4 = j74.f15852v;
                } else if (i74.m4898a(jM7295c9, i74.f13956C) || i74.m4898a(jM7295c9, i74.f13965L)) {
                    j74Var4 = j74.f15853w;
                } else if (i74.m4898a(jM7295c9, i74.f13957D) || i74.m4898a(jM7295c9, i74.f13966M)) {
                    j74Var4 = j74.f15854x;
                } else if (i74.m4898a(jM7295c9, i74.f13990v) || i74.m4898a(jM7295c9, i74.f13963J)) {
                    j74Var4 = j74.f15846p;
                } else if (i74.m4898a(jM7295c9, i74.f13991w) || i74.m4898a(jM7295c9, i74.f13964K)) {
                    j74Var4 = j74.f15847q;
                } else if (i74.m4898a(jM7295c9, i74.f13986r) || i74.m4898a(jM7295c9, i74.f13958E)) {
                    j74Var4 = j74Var5;
                } else if (i74.m4898a(jM7295c9, i74.f13987s)) {
                    j74Var4 = j74Var6;
                } else if (i74.m4898a(jM7295c9, i74.f13988t)) {
                    j74Var4 = j74.f15812E;
                } else if (i74.m4898a(jM7295c9, i74.f13954A)) {
                    j74Var4 = j74Var12;
                } else if (i74.m4898a(jM7295c9, i74.f13993y)) {
                    j74Var4 = j74Var11;
                } else if (i74.m4898a(jM7295c9, i74.f13994z)) {
                    j74Var4 = j74Var10;
                } else if (i74.m4898a(jM7295c9, i74.f13984p)) {
                    j74Var4 = j74.f15836c0;
                }
            }
        } else if (i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13983o)) {
            j74Var4 = j74Var9;
        }
        return j74Var4;
    }

    /* JADX INFO: renamed from: v */
    public final List m6879v(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (zf1 zf1Var : componentRegistrar.getComponents()) {
            String str = zf1Var.f43276a;
            if (str != null) {
                rg1 rg1Var = new rg1(str, zf1Var, (byte) 0);
                Set set = zf1Var.f43277b;
                Set set2 = zf1Var.f43278c;
                boolean z = zf1Var.f43279d;
                boolean z2 = zf1Var.f43280e;
                zf1Var = new zf1(str, set, set2, z ? 1 : 0, z2 ? 1 : 0, rg1Var, zf1Var.f43282g);
            }
            arrayList.add(zf1Var);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:0: B:22:0x0062->B:43:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0080 -> B:22:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:22:0x0062). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: w */
    public final Object m6880w(List list, ew1 ew1Var, pn1 pn1Var) throws Throwable {
        yu1 yu1Var;
        List list2;
        Iterator it;
        ck7 ck7Var;
        Throwable th;
        y73 y73Var;
        if (pn1Var instanceof yu1) {
            yu1Var = (yu1) pn1Var;
            int i = yu1Var.f42358p;
            if ((i & Integer.MIN_VALUE) != 0) {
                yu1Var.f42358p = i - Integer.MIN_VALUE;
            } else {
                yu1Var = new yu1(this, pn1Var);
            }
        } else {
            yu1Var = new yu1(this, pn1Var);
        }
        Object obj = yu1Var.f42356n;
        int i2 = yu1Var.f42358p;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            ArrayList arrayList = new ArrayList();
            C0349je c0349je = new C0349je(list, arrayList, (nn1) null, (byte) 3);
            yu1Var.f42354l = arrayList;
            yu1Var.f42358p = 1;
            if (ew1Var.m3198a(c0349je, yu1Var) != obj2) {
                list2 = arrayList;
            }
            return obj2;
        }
        if (i2 == 1) {
            list2 = (List) yu1Var.f42354l;
            yy4.m12769w(obj);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = yu1Var.f42355m;
            ck7Var = (ck7) yu1Var.f42354l;
            try {
                yy4.m12769w(obj);
            } catch (Throwable th2) {
                Object obj3 = ck7Var.f4584i;
                if (obj3 == null) {
                    ck7Var.f4584i = th2;
                } else {
                    kf2.m6228h((Throwable) obj3, th2);
                }
            }
        }
        while (it.hasNext()) {
            y73Var = (y73) it.next();
            yu1Var.f42354l = ck7Var;
            yu1Var.f42355m = it;
            yu1Var.f42358p = 2;
            if (y73Var.mo37c(yu1Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) ck7Var.f4584i;
        if (th == null) {
            return dc9.f5870a;
        }
        throw th;
        ck7 ck7Var2 = new ck7();
        it = list2.iterator();
        ck7Var = ck7Var2;
        while (it.hasNext()) {
            y73Var = (y73) it.next();
            yu1Var.f42354l = ck7Var;
            yu1Var.f42355m = it;
            yu1Var.f42358p = 2;
            if (y73Var.mo37c(yu1Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) ck7Var.f4584i;
        if (th == null) {
            return dc9.f5870a;
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    public final Object m6882z(pn1 pn1Var) {
        cw2 cw2Var;
        z3a z3aVarM2561u;
        if (pn1Var instanceof cw2) {
            cw2Var = (cw2) pn1Var;
            int i = cw2Var.f5182n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cw2Var.f5182n = i - Integer.MIN_VALUE;
            } else {
                cw2Var = new cw2(this, pn1Var);
            }
        } else {
            cw2Var = new cw2(this, pn1Var);
        }
        Object objM11109b = cw2Var.f5180l;
        int i2 = cw2Var.f5182n;
        if (i2 == 0) {
            yy4.m12769w(objM11109b);
            FirebaseMessaging firebaseMessagingM6873s = m6873s();
            if (firebaseMessagingM6873s.f4846d.m2326x()) {
                z3aVarM2561u = du4.m2561u(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
            } else {
                vq8 vq8Var = new vq8();
                firebaseMessagingM6873s.f4849g.execute(new aw2(firebaseMessagingM6873s, vq8Var, (byte) 0));
                z3aVarM2561u = vq8Var.f37466a;
            }
            iq2 iq2Var = new iq2((byte) 8);
            cw2Var.f5182n = 1;
            vu7 vu7Var = new vu7(iz1.m5335C(cw2Var), ap1.f1424j);
            z3aVarM2561u.f42806b.m4351l(new s2a(wq8.f39155a, new dz3(vu7Var, iq2Var, (byte) 2)));
            z3aVarM2561u.m12886n();
            objM11109b = vu7Var.m11109b();
            ap1 ap1Var = ap1.f1423i;
            if (objM11109b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM11109b);
        }
        objM11109b.getClass();
        return objM11109b;
    }

    /* JADX INFO: renamed from: y */
    public void mo6881y(nu6 nu6Var, int i, int i2) {
    }
}
