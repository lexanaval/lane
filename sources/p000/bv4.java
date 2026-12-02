package p000;

import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.os.Bundle;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bv4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f3292a;

    /* JADX INFO: renamed from: b */
    public static pr3 f3293b;

    /* JADX INFO: renamed from: A */
    public static final AbstractC0179er m1327A(C0326ir c0326ir, int i) {
        Object next;
        Iterator<T> it = c0326ir.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((te4) ((Map.Entry) next).getKey()).f33841j != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AbstractC0179er) entry.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static void m1328B(TextView textView, int i) {
        if (i < 0) {
            px7.m8572i();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            gn1.m4194r(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m1329C(TextView textView, int i) {
        if (i < 0) {
            px7.m8572i();
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m1330D(TextView textView, int i) {
        if (i < 0) {
            px7.m8572i();
            return;
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: E */
    public static final String m1331E(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        if (i == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m1332F(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = p1a.f26653j;
            }
        } else {
            if (!(collection instanceof m1a)) {
                return false;
            }
            objComparator = ((m1a) collection).f20688n;
        }
        return comparator.equals(objComparator);
    }

    /* JADX INFO: renamed from: a */
    public static final void m1333a(w73 w73Var, y73 y73Var, y73 y73Var2, jo5 jo5Var, k93 k93Var, int i) {
        jo5 jo5Var2;
        final jo5 jo5Var3;
        int i2;
        jo5 jo5Var4;
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        k93Var.m6067d0(1832250784);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(y73Var2) ? 256 : 128) | 11264;
        final byte b = 0;
        final byte b2 = 1;
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    jo5Var3 = (jo5) x11.m11772I(fk7.m3566a(jo5.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i2 = i3 & (-57345);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-57345);
                jo5Var3 = jo5Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(jo5Var3.f16519g, k93Var, 0);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            final ef5 ef5Var = (ef5) objM6051Q;
            ef5 ef5VarM4851u = i15.m4851u(y73Var2, k93Var);
            boolean zM6074h = k93Var.m6074h(jo5Var3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new y73() { // from class: tn5
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        ik6 ik6Var;
                        byte b3 = b;
                        dc9 dc9Var = dc9.f5870a;
                        ef5 ef5Var2 = ef5Var;
                        jo5 jo5Var5 = jo5Var3;
                        switch (b3) {
                            case 0:
                                sn4 sn4Var = (sn4) obj2;
                                sn4Var.getClass();
                                ef5Var2.setValue(Boolean.TRUE);
                                jo5Var5.m5777v(true);
                                return new om0(sn4Var, jo5Var5, ef5Var2, (byte) 2);
                            case 1:
                                String str = (String) obj2;
                                str.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    eo5 eo5Var = jo5Var5.f16518f;
                                    eo5Var.getClass();
                                    AbstractC0704sy abstractC0704syM3050h = eo5Var.m3050h(str);
                                    ik6Var = abstractC0704syM3050h instanceof ik6 ? (ik6) abstractC0704syM3050h : null;
                                    if (ik6Var != null) {
                                        eo5Var.m3058p(new nk6(ik6Var.f14710i, ik6Var.f14707f, ik6Var.f14708g, ik6Var.f14709h, ik6Var.f14706e, false), true);
                                    }
                                }
                                return dc9Var;
                            default:
                                String str2 = (String) obj2;
                                str2.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    eo5 eo5Var2 = jo5Var5.f16518f;
                                    eo5Var2.getClass();
                                    AbstractC0704sy abstractC0704syM3050h2 = eo5Var2.m3050h(str2);
                                    ik6Var = abstractC0704syM3050h2 instanceof ik6 ? (ik6) abstractC0704syM3050h2 : null;
                                    if (ik6Var != null) {
                                        eo5Var2.m3058p(new nk6(ik6Var.f14710i, ik6Var.f14707f, ik6Var.f14708g, ik6Var.f14709h, ik6Var.f14706e, false), false);
                                    }
                                }
                                return dc9Var;
                        }
                    }
                };
                k93Var.m6083l0(objM6051Q2);
            }
            fy5.m3817f(jo5Var3, null, (y73) objM6051Q2, k93Var, 8);
            boolean zM6074h2 = k93Var.m6074h(jo5Var3) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == obj) {
                objM6051Q3 = new x42((Object) jo5Var3, ef5Var, ef5VarM4851u, (nn1) null, (byte) 19);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7556k((m83) objM6051Q3, k93Var, jo5Var3);
            fo5 fo5Var = (fo5) ef5VarM3832u.getValue();
            boolean zM6074h3 = k93Var.m6074h(jo5Var3);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q4 == obj) {
                Object v84Var = new v84(1, jo5Var3, jo5.class, "selectFilter", "selectFilter(Lcom/skiy/lane/ui/screens/notifications/NotificationsFilter;)V", 0, (byte) 24);
                k93Var.m6083l0(v84Var);
                objM6051Q4 = v84Var;
            }
            y73 y73Var3 = (y73) ((x83) objM6051Q4);
            boolean zM6074h4 = k93Var.m6074h(jo5Var3) | ((i2 & 112) == 32);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q5 == obj) {
                objM6051Q5 = new kf3(jo5Var3, ef5Var, y73Var, (byte) 19);
                k93Var.m6083l0(objM6051Q5);
            }
            y73 y73Var4 = (y73) objM6051Q5;
            boolean zM6074h5 = k93Var.m6074h(jo5Var3);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q6 == obj) {
                objM6051Q6 = new qh5(jo5Var3, ef5Var, (byte) 4);
                k93Var.m6083l0(objM6051Q6);
            }
            w73 w73Var2 = (w73) objM6051Q6;
            boolean zM6074h6 = k93Var.m6074h(jo5Var3);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h6 || objM6051Q7 == obj) {
                objM6051Q7 = new y73() { // from class: tn5
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        ik6 ik6Var;
                        byte b3 = b2;
                        dc9 dc9Var = dc9.f5870a;
                        ef5 ef5Var2 = ef5Var;
                        jo5 jo5Var5 = jo5Var3;
                        switch (b3) {
                            case 0:
                                sn4 sn4Var = (sn4) obj2;
                                sn4Var.getClass();
                                ef5Var2.setValue(Boolean.TRUE);
                                jo5Var5.m5777v(true);
                                return new om0(sn4Var, jo5Var5, ef5Var2, (byte) 2);
                            case 1:
                                String str = (String) obj2;
                                str.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    eo5 eo5Var = jo5Var5.f16518f;
                                    eo5Var.getClass();
                                    AbstractC0704sy abstractC0704syM3050h = eo5Var.m3050h(str);
                                    ik6Var = abstractC0704syM3050h instanceof ik6 ? (ik6) abstractC0704syM3050h : null;
                                    if (ik6Var != null) {
                                        eo5Var.m3058p(new nk6(ik6Var.f14710i, ik6Var.f14707f, ik6Var.f14708g, ik6Var.f14709h, ik6Var.f14706e, false), true);
                                    }
                                }
                                return dc9Var;
                            default:
                                String str2 = (String) obj2;
                                str2.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    eo5 eo5Var2 = jo5Var5.f16518f;
                                    eo5Var2.getClass();
                                    AbstractC0704sy abstractC0704syM3050h2 = eo5Var2.m3050h(str2);
                                    ik6Var = abstractC0704syM3050h2 instanceof ik6 ? (ik6) abstractC0704syM3050h2 : null;
                                    if (ik6Var != null) {
                                        eo5Var2.m3058p(new nk6(ik6Var.f14710i, ik6Var.f14707f, ik6Var.f14708g, ik6Var.f14709h, ik6Var.f14706e, false), false);
                                    }
                                }
                                return dc9Var;
                        }
                    }
                };
                k93Var.m6083l0(objM6051Q7);
            }
            y73 y73Var5 = (y73) objM6051Q7;
            boolean zM6074h7 = k93Var.m6074h(jo5Var3);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6074h7 || objM6051Q8 == obj) {
                final byte b3 = 2;
                objM6051Q8 = new y73() { // from class: tn5
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        ik6 ik6Var;
                        byte b4 = b3;
                        dc9 dc9Var = dc9.f5870a;
                        ef5 ef5Var2 = ef5Var;
                        jo5 jo5Var5 = jo5Var3;
                        switch (b4) {
                            case 0:
                                sn4 sn4Var = (sn4) obj2;
                                sn4Var.getClass();
                                ef5Var2.setValue(Boolean.TRUE);
                                jo5Var5.m5777v(true);
                                return new om0(sn4Var, jo5Var5, ef5Var2, (byte) 2);
                            case 1:
                                String str = (String) obj2;
                                str.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    eo5 eo5Var = jo5Var5.f16518f;
                                    eo5Var.getClass();
                                    AbstractC0704sy abstractC0704syM3050h = eo5Var.m3050h(str);
                                    ik6Var = abstractC0704syM3050h instanceof ik6 ? (ik6) abstractC0704syM3050h : null;
                                    if (ik6Var != null) {
                                        eo5Var.m3058p(new nk6(ik6Var.f14710i, ik6Var.f14707f, ik6Var.f14708g, ik6Var.f14709h, ik6Var.f14706e, false), true);
                                    }
                                }
                                return dc9Var;
                            default:
                                String str2 = (String) obj2;
                                str2.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    eo5 eo5Var2 = jo5Var5.f16518f;
                                    eo5Var2.getClass();
                                    AbstractC0704sy abstractC0704syM3050h2 = eo5Var2.m3050h(str2);
                                    ik6Var = abstractC0704syM3050h2 instanceof ik6 ? (ik6) abstractC0704syM3050h2 : null;
                                    if (ik6Var != null) {
                                        eo5Var2.m3058p(new nk6(ik6Var.f14710i, ik6Var.f14707f, ik6Var.f14708g, ik6Var.f14709h, ik6Var.f14706e, false), false);
                                    }
                                }
                                return dc9Var;
                        }
                    }
                };
                k93Var.m6083l0(objM6051Q8);
            }
            y73 y73Var6 = (y73) objM6051Q8;
            boolean zM6074h8 = k93Var.m6074h(jo5Var3);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6074h8 || objM6051Q9 == obj) {
                Object dy4Var = new dy4(0, jo5Var3, jo5.class, "loadMore", "loadMore()V", 0, (byte) 13);
                k93Var.m6083l0(dy4Var);
                objM6051Q9 = dy4Var;
            }
            w73 w73Var3 = (w73) ((x83) objM6051Q9);
            boolean zM6074h9 = k93Var.m6074h(jo5Var3);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6074h9 || objM6051Q10 == obj) {
                jo5Var4 = jo5Var3;
                objM6051Q10 = new dy4(0, jo5Var4, jo5.class, "retry", "retry()V", 0, (byte) 14);
                k93Var.m6083l0(objM6051Q10);
            } else {
                jo5Var4 = jo5Var3;
            }
            zn5.m13072g(fo5Var, w73Var, y73Var3, y73Var4, w73Var2, y73Var5, y73Var6, w73Var3, (w73) ((x83) objM6051Q10), null, k93Var, ((i2 << 3) & 112) | 805306368, 1024);
            jo5Var2 = jo5Var4;
        } else {
            k93Var.m6056W();
            jo5Var2 = jo5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20(w73Var, (i83) y73Var, (i83) y73Var2, (Object) jo5Var2, i, (byte) 21);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m1334b(zc6 zc6Var, boolean z, w73 w73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(1302921721);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(zc6Var) : k93Var.m6074h(zc6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            j39 j39Var = zc6Var.f43152b;
            String str = zc6Var.f43153c;
            String strConcat = "player_download_banner_".concat(zc6Var.f43151a);
            ob5 ob5VarM2743a = lb5.f19503i;
            ob5 ob5VarM2477S = ds7.m2477S(ob5VarM2743a, strConcat);
            if (z) {
                k93Var.m6065c0(-2022667967);
            } else {
                k93Var.m6065c0(-2022667216);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new ec6((byte) 5);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5VarM2743a = e38.m2743a(ob5VarM2743a, (y73) objM6051Q);
            }
            k93Var.m6090p(false);
            y95.m12540r(j39Var, str, ob5VarM2477S.mo6714D(ob5VarM2743a), false, z ? w73Var : null, k93Var, j39.f15649n, 8);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fk2(zc6Var, z, w73Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1335c(zc6 zc6Var, y73 y73Var, ob5 ob5Var, k93 k93Var, int i) {
        y73Var.getClass();
        k93Var.m6067d0(1014359022);
        int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(zc6Var) : k93Var.m6074h(zc6Var) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ef5 ef5VarM4851u = i15.m4851u(zc6Var != null ? zc6Var.f43151a : null, k93Var);
            int i3 = i2 >> 3;
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var, k93Var);
            mx0 mx0Var = fv7.f10106k;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new ec6((byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            y73 y73Var2 = (y73) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new ec6((byte) 2);
                k93Var.m6083l0(objM6051Q2);
            }
            iz1.m5355b(zc6Var, ob5Var, y73Var2, mx0Var, "player-download-banner", (y73) objM6051Q2, e72.m2831y(368755904, new sj0(ef5VarM4851u, ef5VarM4851u2, (byte) 3), k93Var), k93Var, j39.f15649n | 1797504 | (i2 & 14) | (i3 & 112), 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0605qa((byte) 3, i, (Object) zc6Var, (Object) y73Var, (Object) ob5Var, false);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m1336d(int i, w73 w73Var, k93 k93Var, pr3 pr3Var, String str) {
        k93 k93Var2;
        String str2;
        k93Var.m6067d0(-1930879484);
        int i2 = i | (k93Var.m6070f(pr3Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(ob8.m7962f(lb5Var, 1.0f), 0.0f, false, null, null, w73Var, 15), 0.0f, 20.0f, 1);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 23.0f);
            long j = bc1.f2451e;
            lq3.m6935a(pr3Var, null, ob5VarM7970n, j, k93Var, (i2 & 14) | 3504, 0);
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 18.0f));
            str2 = str;
            pw8.m8565b(str2, null, j, qu4.m8959o(15), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, ((i2 >> 3) & 14) | 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            str2 = str;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new b57(pr3Var, str2, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m1337e(w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(101376563);
        int i2 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | 3456;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), jo7.m5801h(4279308561L), bc1.f2451e, 0L, null, new ff6((byte) 16), null, e72.m2831y(-2007228001, new e47(bz0VarM5341K, w73Var, w73Var2, (byte) 1), k93Var), k93Var, (i2 & 14) | 905969664, 196992, 19576);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new a57(w73Var, w73Var2, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m1338f(w73 w73Var, float f, ai8 ai8Var, k93 k93Var, int i) {
        ai8 ai8Var2;
        int i2;
        ai8 ai8Var3;
        w73Var.getClass();
        k93Var.m6067d0(1514932407);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-897);
                    ai8Var3 = (ai8) x11.m11772I(fk7.m3566a(ai8.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                ai8Var3 = ai8Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(ai8Var3.f874e, k93Var, 0);
            boolean zM6074h = k93Var.m6074h(ai8Var3);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up) {
                objM6051Q = new mh8(ai8Var3, (byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            fy5.m3817f(ai8Var3, null, (y73) objM6051Q, k93Var, 8);
            yh8 yh8Var = (yh8) ef5VarM3832u.getValue();
            boolean zM6074h2 = k93Var.m6074h(ai8Var3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                tz6 tz6Var = new tz6(1, ai8Var3, ai8.class, "setLimit", "setLimit(Lcom/skiy/lane/ui/screens/settings/StorageLimit;)V", 0, (byte) 21);
                k93Var.m6083l0(tz6Var);
                objM6051Q2 = tz6Var;
            }
            qu4.m8948d(yh8Var, w73Var, (y73) ((x83) objM6051Q2), f, null, null, k93Var, ((i2 << 3) & 112) | ((i2 << 6) & 7168));
            ai8Var2 = ai8Var3;
        } else {
            k93Var.m6056W();
            ai8Var2 = ai8Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf(w73Var, f, ai8Var2, i, (byte) 9);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m1339g(w73 w73Var, w73 w73Var2, float f, ai8 ai8Var, m83 m83Var, bj6 bj6Var, wo6 wo6Var, y73 y73Var, C0866xb c0866xb, k93 k93Var, int i) {
        ai8 ai8Var2;
        bj6 bj6Var2;
        wo6 wo6Var2;
        C0866xb c0866xb2;
        ai8 ai8Var3;
        C0866xb c0866xb3;
        int i2;
        ai8 ai8Var4;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(1947147221);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | (k93Var.m6064c(f) ? 256 : 128) | 1024 | (k93Var.m6074h(m83Var) ? 16384 : 8192) | 589824 | (k93Var.m6074h(y73Var) ? 8388608 : 4194304) | 33554432;
        if (k93Var.m6053T(i3 & 1, (38347923 & i3) != 38347922)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            Object obj = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                ai8Var3 = (ai8) x11.m11772I(fk7.m3566a(ai8.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj) {
                    objM6051Q = ov6.m8183k(bj6.class, qx7VarM1626a, null, null, k93Var);
                }
                bj6Var2 = (bj6) objM6051Q;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == obj) {
                    objM6051Q2 = ov6.m8183k(wo6.class, qx7VarM1626a2, null, null, k93Var);
                }
                wo6Var2 = (wo6) objM6051Q2;
                qx7 qx7VarM1626a3 = c84.m1626a(k93Var);
                boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a3);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q3 == obj) {
                    objM6051Q3 = ov6.m8183k(C0866xb.class, qx7VarM1626a3, null, null, k93Var);
                }
                c0866xb3 = (C0866xb) objM6051Q3;
                i2 = i3 & (-239016961);
            } else {
                k93Var.m6056W();
                i2 = i3 & (-239016961);
                ai8Var3 = ai8Var;
                bj6Var2 = bj6Var;
                wo6Var2 = wo6Var;
                c0866xb3 = c0866xb;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(ai8Var3.f874e, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(bj6Var2.f2755s, k93Var, 0);
            boolean zM6074h = k93Var.m6074h(bj6Var2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                objM6051Q4 = new j17(bj6Var2, (byte) 26);
                k93Var.m6083l0(objM6051Q4);
            }
            int i5 = i2;
            fy5.m3817f(bj6Var2, null, (y73) objM6051Q4, k93Var, 8);
            boolean zM6074h2 = k93Var.m6074h(ai8Var3);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q5 == obj) {
                objM6051Q5 = new mh8(ai8Var3, (byte) 0);
                k93Var.m6083l0(objM6051Q5);
            }
            fy5.m3817f(ai8Var3, null, (y73) objM6051Q5, k93Var, 8);
            yh8 yh8Var = (yh8) ef5VarM3832u.getValue();
            boolean zM6074h3 = k93Var.m6074h(ai8Var3);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q6 == obj) {
                objM6051Q6 = new bs7(0, ai8Var3, ai8.class, "load", "load()V", 0, (byte) 9);
                k93Var.m6083l0(objM6051Q6);
            }
            w83 w83Var = (x83) objM6051Q6;
            boolean zM6074h4 = k93Var.m6074h(ai8Var3);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q7 == obj) {
                objM6051Q7 = new bs7(0, ai8Var3, ai8.class, "clear", "clear()V", 0, (byte) 10);
                k93Var.m6083l0(objM6051Q7);
            }
            w83 w83Var2 = (x83) objM6051Q7;
            List list = (List) ef5VarM3832u2.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                ai8Var4 = ai8Var3;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ef5 ef5Var = ef5VarM3832u2;
                if (((eb2) next).f7414d == null) {
                    arrayList.add(next);
                }
                ai8Var3 = ai8Var4;
                ef5VarM3832u2 = ef5Var;
            }
            List list2 = (List) ef5VarM3832u2.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ArrayList arrayList3 = arrayList;
                Object next2 = it2.next();
                Iterator it3 = it2;
                if (((eb2) next2).f7414d != null) {
                    arrayList2.add(next2);
                }
                it2 = it3;
                arrayList = arrayList3;
            }
            ArrayList arrayList4 = arrayList;
            w73 w73Var3 = (w73) w83Var;
            w73 w73Var4 = (w73) w83Var2;
            boolean z = (i5 & 57344) == 16384;
            Object objM6051Q8 = k93Var.m6051Q();
            if (z || objM6051Q8 == obj) {
                objM6051Q8 = new yk0(m83Var, (byte) 5);
                k93Var.m6083l0(objM6051Q8);
            }
            y73 y73Var2 = (y73) objM6051Q8;
            boolean zM6074h5 = k93Var.m6074h(bj6Var2) | k93Var.m6074h(wo6Var2);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q9 == obj) {
                objM6051Q9 = new xw7(bj6Var2, wo6Var2, (byte) 6);
                k93Var.m6083l0(objM6051Q9);
            }
            y73 y73Var3 = (y73) objM6051Q9;
            boolean z2 = (i5 & 29360128) == 8388608;
            Object objM6051Q10 = k93Var.m6051Q();
            if (z2 || objM6051Q10 == obj) {
                objM6051Q10 = new C0534od(y73Var, (byte) 18);
                k93Var.m6083l0(objM6051Q10);
            }
            y73 y73Var4 = (y73) objM6051Q10;
            boolean zM6074h6 = k93Var.m6074h(bj6Var2) | k93Var.m6074h(c0866xb3);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6074h6 || objM6051Q11 == obj) {
                objM6051Q11 = new xw7(bj6Var2, c0866xb3, (byte) 7);
                k93Var.m6083l0(objM6051Q11);
            }
            th8.m10310d(yh8Var, w73Var, w73Var3, w73Var2, w73Var4, f, null, null, arrayList4, y73Var2, y73Var3, arrayList2, y73Var4, (y73) objM6051Q11, k93Var, ((i5 << 3) & 112) | ((i5 << 6) & 7168) | ((i5 << 9) & 458752));
            c0866xb2 = c0866xb3;
            ai8Var2 = ai8Var4;
        } else {
            k93Var.m6056W();
            ai8Var2 = ai8Var;
            bj6Var2 = bj6Var;
            wo6Var2 = wo6Var;
            c0866xb2 = c0866xb;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d40(w73Var, w73Var2, f, ai8Var2, m83Var, bj6Var2, wo6Var2, y73Var, c0866xb2, i);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m1340h(final j39 j39Var, d69 d69Var, final w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2;
        d69Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-766296327);
        int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | (k93Var.m6070f(d69Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean z = d69Var.f5608a || d69Var.f5609b != null;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new jf5(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            final jf5 jf5Var = (jf5) objM6051Q;
            jf5Var.m5687H1(Boolean.valueOf(z));
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(d69Var);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var = (ef5) objM6051Q2;
            boolean zM6072g = k93Var.m6072g(z) | ((i2 & 112) == 32);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6072g || objM6051Q3 == c0769up) {
                objM6051Q3 = new an0(z, d69Var, ef5Var, (byte) 5);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7568q((w73) objM6051Q3, k93Var);
            d69 d69Var2 = z ? d69Var : (d69) ef5Var.getValue();
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            long jM5718a = ((jj4) ((dm9) k93Var.m6078j(oj1.f25538u))).m5718a();
            int iMo849H0 = e42Var.mo849H0(24.0f);
            WeakHashMap weakHashMap = nn9.f24117w;
            int i3 = s05.m9513l(k93Var).f24123f.m5833e().f24593b + iMo849H0;
            int i4 = ((int) (jM5718a >> 32)) - (iMo849H0 << 1);
            final float fMo854b0 = e42Var.mo854b0(i4 >= 1 ? i4 : 1);
            boolean zM6066d = k93Var.m6066d(i3);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6066d || objM6051Q4 == c0769up) {
                objM6051Q4 = new zd7(i3);
                k93Var.m6083l0(objM6051Q4);
            }
            zd7 zd7Var = (zd7) objM6051Q4;
            if (((Boolean) jf5Var.f16159j.getValue()).booleanValue() || ((Boolean) jf5Var.f16160k.getValue()).booleanValue() || !jf5Var.m5686G1()) {
                k93Var.m6065c0(-981815822);
                ru6 ru6Var = new ru6(24, false, false);
                final boolean z2 = z;
                final d69 d69Var3 = d69Var2;
                bh1 bh1VarM2831y = e72.m2831y(-943273632, new m83() { // from class: x59
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        k93 k93Var3 = (k93) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                            tf8 tf8VarM11775L = x11.m11775L(1.0f, 400.0f, null, 4);
                            Object objM6051Q5 = k93Var3.m6051Q();
                            C0769up c0769up2 = ti1.f33974a;
                            if (objM6051Q5 == c0769up2) {
                                objM6051Q5 = new nw8((byte) 28);
                                k93Var3.m6083l0(objM6051Q5);
                            }
                            tp2 tp2VarM10355a = op2.m8103h(tf8VarM11775L, (y73) objM6051Q5).m10355a(op2.m8099d(x11.m11780Q(200, 0, null, 6), 2));
                            k99 k99VarM11780Q = x11.m11780Q(200, 0, null, 6);
                            Object objM6051Q6 = k93Var3.m6051Q();
                            if (objM6051Q6 == c0769up2) {
                                objM6051Q6 = new nw8((byte) 29);
                                k93Var3.m6083l0(objM6051Q6);
                            }
                            ks2 ks2VarM6384a = op2.m8105j(k99VarM11780Q, (y73) objM6051Q6).m6384a(op2.m8100e(x11.m11780Q(150, 0, null, 6), 2));
                            final j39 j39Var2 = j39Var;
                            final d69 d69Var4 = d69Var3;
                            final float f = fMo854b0;
                            final w73 w73Var2 = w73Var;
                            final boolean z3 = z2;
                            hz0.m4749I(jf5Var, null, tp2VarM10355a, ks2VarM6384a, "track-radio-banner", e72.m2831y(-1066125768, new n83() { // from class: y59
                                @Override // p000.n83
                                /* JADX INFO: renamed from: g */
                                public final Object mo25g(Object obj3, Object obj4, Object obj5) {
                                    String strM2880a;
                                    k93 k93Var4 = (k93) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    ((InterfaceC0883xs) obj3).getClass();
                                    if (k93Var4.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        d69 d69Var5 = d69Var4;
                                        if (d69Var5.f5608a) {
                                            k93Var4.m6065c0(1950325125);
                                            strM2880a = ec4.m2880a((dl8) tj8.f34083E.getValue(), new Object[0], k93Var4);
                                            k93Var4.m6090p(false);
                                        } else {
                                            k93Var4.m6065c0(1950327233);
                                            k93Var4.m6090p(false);
                                            strM2880a = d69Var5.f5609b;
                                            if (strM2880a == null) {
                                                strM2880a = "";
                                            }
                                        }
                                        String str = strM2880a;
                                        ob5 ob5VarM7974r = ob8.m7974r(lb5.f19503i, f);
                                        boolean z4 = d69Var5.f5608a;
                                        y95.m12540r(j39Var2, str, ob5VarM7974r, z4, (!z3 || z4) ? null : w73Var2, k93Var4, j39.f15649n, 0);
                                    } else {
                                        k93Var4.m6056W();
                                    }
                                    return dc9.f5870a;
                                }
                            }, k93Var3), k93Var3, 224640, 2);
                        } else {
                            k93Var3.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var);
                k93Var2 = k93Var;
                AbstractC0841wn.m11589a(zd7Var, null, ru6Var, bh1VarM2831y, k93Var2, 3456, 2);
                k93Var2.m6090p(false);
            } else {
                k93Var.m6065c0(-980840407);
                k93Var.m6090p(false);
                k93Var2 = k93Var;
            }
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0605qa((byte) 8, i, (Object) j39Var, (Object) d69Var, (Object) w73Var, false);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m1341i(w73 w73Var, bh1 bh1Var, k93 k93Var, int i) {
        w73Var.getClass();
        k93Var.m6067d0(1159375598);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            b04.m765c(w73Var, new o82(true, false, false, false, 228), e72.m2831y(913322181, new C0388kf(bh1Var, (byte) 11), k93Var), k93Var, (i2 & 14) | 384);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new s43(w73Var, bh1Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final String m1342j(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    /* JADX INFO: renamed from: k */
    public static void m1343k(Object obj, String str) {
        if (obj != null) {
            return;
        }
        fr2.m3614m(str);
    }

    /* JADX INFO: renamed from: l */
    public static void m1344l(String str, boolean z) {
        if (z) {
            return;
        }
        fr2.m3619r(str);
    }

    /* JADX INFO: renamed from: m */
    public static final ur8 m1345m(j32 j32Var) {
        hs8 hs8Var;
        sr8 sr8Var = new sr8();
        vz4.m11177P(j32Var, wr8.f39174a, new es8(new j17(sr8Var, (byte) 29), new tz6(1, sr8Var, sr8.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, (byte) 25), (byte) 0));
        pe5 pe5Var = new pe5();
        pe5 pe5Var2 = sr8Var.f32770a;
        Object[] objArr = pe5Var2.f27193a;
        int i = pe5Var2.f27194b;
        boolean z = true;
        int i2 = 0;
        tr8 tr8Var = null;
        while (true) {
            hs8Var = hs8.f13285b;
            if (i2 >= i) {
                break;
            }
            tr8 tr8Var2 = (tr8) objArr[i2];
            if (!z || tr8Var2 != hs8Var) {
                if (tr8Var2 == hs8Var && tr8Var == hs8Var) {
                    z = false;
                } else {
                    if (tr8Var2 != hs8Var) {
                        pe5 pe5Var3 = sr8Var.f32771b;
                        Object[] objArr2 = pe5Var3.f27193a;
                        int i3 = pe5Var3.f27194b;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (((Boolean) ((y73) objArr2[i4]).mo37c(tr8Var2)).booleanValue()) {
                                    i4++;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    pe5Var.m8393a(tr8Var2);
                    z = false;
                    tr8Var = tr8Var2;
                }
            }
            i2++;
        }
        if (((tr8) (pe5Var.m8401i() ? null : pe5Var.f27193a[pe5Var.f27194b - 1])) == hs8Var) {
            pe5Var.m8404l(pe5Var.f27194b - 1);
        }
        ne5 ne5Var = pe5Var.f27195c;
        if (ne5Var == null) {
            ne5Var = new ne5(pe5Var, (byte) 0);
            pe5Var.f27195c = ne5Var;
        }
        return new ur8(ne5Var);
    }

    /* JADX INFO: renamed from: n */
    public static final long m1346n(dx5 dx5Var) {
        return j15.m5436D(dx5Var.m2600l() * dx5Var.m2604p()) + (((long) dx5Var.m2599k()) * ((long) dx5Var.m2604p()));
    }

    /* JADX INFO: renamed from: o */
    public static final void m1347o(ff7 ff7Var, String str) {
        LinkedHashSet linkedHashSetM4848r;
        ff7Var.getClass();
        str.getClass();
        jf7 jf7VarM3495c = ff7Var.m3495c();
        if (jf7VarM3495c != null) {
            synchronized (jf7VarM3495c.f16166c) {
                linkedHashSetM4848r = i15.m4848r(xb1.m12046Y0(((LinkedHashMap) ((h66) jf7VarM3495c.f16164a.f13377c).f12248k).keySet()), xb1.m12046Y0(((LinkedHashMap) jf7VarM3495c.f16165b.f33881k).keySet()));
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedHashSetM4848r) {
                if (z14.m12812k(((x85) obj).f39954a, str)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                jf7VarM3495c.m5688a((x85) obj2);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static final int m1348p(String str, Bundle bundle) {
        str.getClass();
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        nv4.m7766y(str);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public static final zu4 m1349q(zu4 zu4Var) {
        te4 te4Var = zu4Var.f43945C.f14787C;
        while (true) {
            te4 te4VarM10252u = te4Var.m10252u();
            te4 te4Var2 = null;
            if ((te4VarM10252u != null ? te4VarM10252u.f33847p : null) == null) {
                zu4 zu4VarMo5173h1 = ((im5) te4Var.f33828N.f13142e).mo5173h1();
                zu4VarMo5173h1.getClass();
                return zu4VarMo5173h1;
            }
            te4 te4VarM10252u2 = te4Var.m10252u();
            if (te4VarM10252u2 != null) {
                te4Var2 = te4VarM10252u2.f33847p;
            }
            te4Var2.getClass();
            te4 te4VarM10252u3 = te4Var.m10252u();
            te4VarM10252u3.getClass();
            te4Var = te4VarM10252u3.f33847p;
            te4Var.getClass();
        }
    }

    /* JADX INFO: renamed from: r */
    public static final Bundle m1350r(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        nv4.m7766y(str);
        throw null;
    }

    /* JADX INFO: renamed from: s */
    public static final ArrayList m1351s(String str, Bundle bundle) {
        Class clsMo2152b = fk7.m3566a(Bundle.class).mo2152b();
        clsMo2152b.getClass();
        ArrayList arrayListM11245e = Build.VERSION.SDK_INT >= 34 ? AbstractC0820w2.m11245e(bundle, str, clsMo2152b) : bundle.getParcelableArrayList(str);
        if (arrayListM11245e != null) {
            return arrayListM11245e;
        }
        nv4.m7766y(str);
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public static final String m1352t(String str, Bundle bundle) {
        str.getClass();
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        nv4.m7766y(str);
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static final String[] m1353u(String str, Bundle bundle) {
        str.getClass();
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray != null) {
            return stringArray;
        }
        nv4.m7766y(str);
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public static final sw8 m1354v(c38 c38Var) {
        y73 y73Var;
        ArrayList arrayList = new ArrayList();
        Object objM12116g = c38Var.f3627i.m12116g(b38.f2015a);
        if (objM12116g == null) {
            objM12116g = null;
        }
        C0191f2 c0191f2 = (C0191f2) objM12116g;
        if (c0191f2 == null || (y73Var = (y73) c0191f2.f8732b) == null || !((Boolean) y73Var.mo37c(arrayList)).booleanValue()) {
            return null;
        }
        return (sw8) arrayList.get(0);
    }

    /* JADX INFO: renamed from: w */
    public static wu6 m1355w(C0297hy c0297hy) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new wu6(gn1.m4191o(c0297hy));
        }
        TextPaint textPaint = new TextPaint(c0297hy.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = c0297hy.getBreakStrategy();
        int hyphenationFrequency = c0297hy.getHyphenationFrequency();
        if (c0297hy.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (c0297hy.getInputType() & 15) != 3) {
            boolean z = c0297hy.getLayoutDirection() == 1;
            switch (c0297hy.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(gn1.m4182f(DecimalFormatSymbols.getInstance(c0297hy.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new wu6(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r0.equals("PLAYLIST_ALREADY_COLLABORATOR") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (r0.equals("Invitation already answered or cancelled") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r0.equals("PLAYLIST_INVITATION_CLOSED") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r0.equals("Invitation is no longer valid or its sender can no longer invite users") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        if (r0.equals("PLAYLIST_INVITATION_SENDER_UNAVAILABLE") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r0.equals("PLAYLIST_INVITATION_RECIPIENT_MISMATCH") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r0.equals("Invitation sender no longer exists") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r0.equals("Invitation already responded") != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        return p000.mc4.f21710hc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0099, code lost:
    
        if (r0.equals("PLAYLIST_INVITATION_SENDER_FORBIDDEN") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        if (r0.equals("This invitation is not for you") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
    
        return p000.mc4.f21680fc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ad, code lost:
    
        if (r0.equals("Invitation link is invalid or expired") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b6, code lost:
    
        if (r0.equals("PLAYLIST_INVITE_LINK_NOT_FOUND") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        return p000.mc4.f21665ec;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c1, code lost:
    
        if (r0.equals("User is already a collaborator") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d4, code lost:
    
        return p000.mc4.f21695gc;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p000.mc4 m1356x(p000.uk5 r8) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.bv4.m1356x(uk5):mc4");
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m1357y(float f) {
        return Float.isNaN(f) || Math.abs(f) < 0.5f;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m1358z(String str, Bundle bundle) {
        str.getClass();
        return bundle.containsKey(str) && bundle.get(str) == null;
    }
}
