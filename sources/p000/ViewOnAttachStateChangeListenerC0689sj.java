package p000;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0689sj extends C0302i2 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: V */
    public static final be5 f32385V;

    /* JADX INFO: renamed from: A */
    public final jf8 f32386A;

    /* JADX INFO: renamed from: B */
    public int f32387B;

    /* JADX INFO: renamed from: C */
    public Integer f32388C;

    /* JADX INFO: renamed from: D */
    public final p00 f32389D;

    /* JADX INFO: renamed from: E */
    public final f11 f32390E;

    /* JADX INFO: renamed from: F */
    public boolean f32391F;

    /* JADX INFO: renamed from: G */
    public C0577pj f32392G;

    /* JADX INFO: renamed from: H */
    public ce5 f32393H;

    /* JADX INFO: renamed from: I */
    public final de5 f32394I;

    /* JADX INFO: renamed from: J */
    public final ae5 f32395J;

    /* JADX INFO: renamed from: K */
    public final ae5 f32396K;

    /* JADX INFO: renamed from: L */
    public final String f32397L;

    /* JADX INFO: renamed from: M */
    public final String f32398M;

    /* JADX INFO: renamed from: N */
    public final j05 f32399N;

    /* JADX INFO: renamed from: O */
    public final ce5 f32400O;

    /* JADX INFO: renamed from: P */
    public i38 f32401P;

    /* JADX INFO: renamed from: Q */
    public boolean f32402Q;

    /* JADX INFO: renamed from: R */
    public final ae5 f32403R;

    /* JADX INFO: renamed from: S */
    public final RunnableC0001a0 f32404S;

    /* JADX INFO: renamed from: T */
    public final ArrayList f32405T;

    /* JADX INFO: renamed from: U */
    public final C0466mj f32406U;

    /* JADX INFO: renamed from: l */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f32407l;

    /* JADX INFO: renamed from: m */
    public int f32408m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n */
    public final C0466mj f32409n = new C0466mj(this, (byte) 0);

    /* JADX INFO: renamed from: o */
    public final AccessibilityManager f32410o;

    /* JADX INFO: renamed from: p */
    public long f32411p;

    /* JADX INFO: renamed from: q */
    public List f32412q;

    /* JADX INFO: renamed from: r */
    public final C0540oj f32413r;

    /* JADX INFO: renamed from: s */
    public int f32414s;

    /* JADX INFO: renamed from: t */
    public int f32415t;

    /* JADX INFO: renamed from: u */
    public C0931z2 f32416u;

    /* JADX INFO: renamed from: v */
    public C0931z2 f32417v;

    /* JADX INFO: renamed from: w */
    public boolean f32418w;

    /* JADX INFO: renamed from: x */
    public final ce5 f32419x;

    /* JADX INFO: renamed from: y */
    public final ce5 f32420y;

    /* JADX INFO: renamed from: z */
    public final jf8 f32421z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        be5 be5Var = m04.f20637a;
        be5 be5Var2 = new be5(32);
        int i = be5Var2.f2555b;
        if (i < 0) {
            fr2.m3616o("");
            return;
        }
        int i2 = i + 32;
        be5Var2.m1123b(i2);
        int[] iArr2 = be5Var2.f2554a;
        int i3 = be5Var2.f2555b;
        if (i != i3) {
            r00.m9107q(i2, i, i3, iArr2, iArr2);
        }
        r00.m9117v(i, 0, 12, iArr, iArr2);
        be5Var2.f2555b += 32;
        f32385V = be5Var2;
    }

    public ViewOnAttachStateChangeListenerC0689sj(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f32407l = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        Object systemService = viewTreeObserverOnGlobalLayoutListenerC0429lj.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.f32410o = (AccessibilityManager) systemService;
        this.f32411p = 100L;
        new Handler(Looper.getMainLooper());
        this.f32413r = new C0540oj(this);
        this.f32414s = Integer.MIN_VALUE;
        this.f32415t = Integer.MIN_VALUE;
        this.f32419x = new ce5();
        this.f32420y = new ce5();
        this.f32421z = new jf8(0);
        this.f32386A = new jf8(0);
        this.f32387B = -1;
        this.f32389D = new p00(0);
        this.f32390E = fy5.m3814c(1, 6, null);
        this.f32391F = true;
        ce5 ce5Var = o04.f24623a;
        ce5Var.getClass();
        this.f32393H = ce5Var;
        this.f32394I = new de5();
        this.f32395J = new ae5();
        this.f32396K = new ae5();
        this.f32397L = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f32398M = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f32399N = new j05((byte) 24);
        this.f32400O = new ce5();
        this.f32401P = new i38(viewTreeObserverOnGlobalLayoutListenerC0429lj.getSemanticsOwner().m6008a(), ce5Var);
        int i = i04.f13578a;
        this.f32403R = new ae5();
        viewTreeObserverOnGlobalLayoutListenerC0429lj.addOnAttachStateChangeListener(this);
        this.f32404S = new RunnableC0001a0(this, (byte) 2);
        this.f32405T = new ArrayList();
        this.f32406U = new C0466mj(this, (byte) 1);
    }

    /* JADX INFO: renamed from: G */
    public static Rect m9834G(cr4 cr4Var, float f, float f2) {
        if (!(cr4Var instanceof iv5) && !(cr4Var instanceof jv5)) {
            return null;
        }
        uj7 uj7VarMo2090n = cr4Var.mo2090n();
        return new Rect((int) (uj7VarMo2090n.f35799a + f), (int) (uj7VarMo2090n.f35800b + f2), (int) (uj7VarMo2090n.f35801c + f), (int) (uj7VarMo2090n.f35802d + f2));
    }

    /* JADX INFO: renamed from: I */
    public static float[] m9835I(cr4 cr4Var) {
        if (!(cr4Var instanceof jv5)) {
            return null;
        }
        jt7 jt7Var = ((jv5) cr4Var).f16824b;
        long j = jt7Var.f16777h;
        long j2 = jt7Var.f16776g;
        long j3 = jt7Var.f16775f;
        long j4 = jt7Var.f16774e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    /* JADX INFO: renamed from: J */
    public static Region m9836J(cr4 cr4Var, float f, float f2) {
        if (cr4Var instanceof hv5) {
            C0951zm c0951zm = ((hv5) cr4Var).f13378b;
            uj7 uj7VarM10738l = c0951zm.m13054f().m10738l(f, f2);
            Region region = new Region(new Rect((int) (uj7VarM10738l.f35799a + 0.0f), (int) (uj7VarM10738l.f35800b + 0.0f), (int) (uj7VarM10738l.f35801c + 0.0f), (int) (uj7VarM10738l.f35802d + 0.0f)));
            Region region2 = new Region();
            if (c0951zm != null) {
                Path path = c0951zm.f43576a;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            px7.m8575l("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public static CharSequence m9837K(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: o */
    public static String m9838o(h38 h38Var) {
        C0699st c0699st;
        if (h38Var != null) {
            c38 c38Var = h38Var.f12124d;
            xe5 xe5Var = c38Var.f3627i;
            n38 n38Var = l38.f19071a;
            if (xe5Var.m12112c(n38Var)) {
                return rp4.m9372a((List) c38Var.m1517f(n38Var), ",", null, 62);
            }
            n38 n38Var2 = l38.f19058G;
            if (xe5Var.m12112c(n38Var2)) {
                Object objM12116g = xe5Var.m12116g(n38Var2);
                if (objM12116g == null) {
                    objM12116g = null;
                }
                C0699st c0699st2 = (C0699st) objM12116g;
                if (c0699st2 != null) {
                    return c0699st2.f32825j;
                }
            } else {
                Object objM12116g2 = xe5Var.m12116g(l38.f19054C);
                if (objM12116g2 == null) {
                    objM12116g2 = null;
                }
                List list = (List) objM12116g2;
                if (list != null && (c0699st = (C0699st) xb1.m12060k0(list)) != null) {
                    return c0699st.f32825j;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m9839s(ux7 ux7Var, float f) {
        w73 w73Var = ux7Var.f36261a;
        if (f >= 0.0f || ((Number) w73Var.mo240b()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) w73Var.mo240b()).floatValue() < ((Number) ux7Var.f36262b.mo240b()).floatValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m9840t(ux7 ux7Var) {
        w73 w73Var = ux7Var.f36261a;
        if (((Number) w73Var.mo240b()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) w73Var.mo240b()).floatValue();
        ((Number) ux7Var.f36262b.mo240b()).floatValue();
        return false;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m9841u(ux7 ux7Var) {
        w73 w73Var = ux7Var.f36261a;
        if (((Number) w73Var.mo240b()).floatValue() < ((Number) ux7Var.f36262b.mo240b()).floatValue()) {
            return true;
        }
        ((Number) w73Var.mo240b()).floatValue();
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m9842z(ViewOnAttachStateChangeListenerC0689sj viewOnAttachStateChangeListenerC0689sj, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        viewOnAttachStateChangeListenerC0689sj.m9867y(i, i2, num, null);
    }

    /* JADX INFO: renamed from: A */
    public final void m9843A(int i, String str, int i2) {
        AccessibilityEvent accessibilityEventM9856j = m9856j(m9864v(i), 32);
        accessibilityEventM9856j.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventM9856j.getText().add(str);
        }
        m9866x(accessibilityEventM9856j);
    }

    /* JADX INFO: renamed from: B */
    public final void m9844B(int i) {
        C0577pj c0577pj = this.f32392G;
        if (c0577pj != null) {
            h38 h38Var = c0577pj.f27360a;
            if (i != h38Var.f12126f) {
                return;
            }
            if (SystemClock.uptimeMillis() - c0577pj.f27365f <= 1000) {
                AccessibilityEvent accessibilityEventM9856j = m9856j(m9864v(h38Var.f12126f), 131072);
                accessibilityEventM9856j.setFromIndex(c0577pj.f27363d);
                accessibilityEventM9856j.setToIndex(c0577pj.f27364e);
                accessibilityEventM9856j.setAction(c0577pj.f27361b);
                accessibilityEventM9856j.setMovementGranularity(c0577pj.f27362c);
                accessibilityEventM9856j.getText().add(m9838o(h38Var));
                m9866x(accessibilityEventM9856j);
            }
        }
        this.f32392G = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0261  */
    /* JADX WARN: Code duplicated, block: B:102:0x0286  */
    /* JADX WARN: Code duplicated, block: B:104:0x029a  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:114:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:130:0x0302 A[LOOP:4: B:126:0x02f2->B:130:0x0302, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x0310  */
    /* JADX WARN: Code duplicated, block: B:137:0x0323 A[LOOP:5: B:133:0x030c->B:137:0x0323, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x0349  */
    /* JADX WARN: Code duplicated, block: B:149:0x0354  */
    /* JADX WARN: Code duplicated, block: B:153:0x037c  */
    /* JADX WARN: Code duplicated, block: B:156:0x039b  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:163:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:166:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:168:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:175:0x042a  */
    /* JADX WARN: Code duplicated, block: B:207:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:208:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:228:0x0506  */
    /* JADX WARN: Code duplicated, block: B:231:0x0512  */
    /* JADX WARN: Code duplicated, block: B:234:0x0523 A[LOOP:8: B:229:0x050e->B:234:0x0523, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x0532  */
    /* JADX WARN: Code duplicated, block: B:241:0x053f  */
    /* JADX WARN: Code duplicated, block: B:244:0x054c  */
    /* JADX WARN: Code duplicated, block: B:270:0x0627  */
    /* JADX WARN: Code duplicated, block: B:290:0x030b A[EDGE_INSN: B:290:0x030b->B:132:0x030b BREAK  A[LOOP:4: B:126:0x02f2->B:130:0x0302], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0328 A[EDGE_INSN: B:293:0x0328->B:139:0x0328 BREAK  A[LOOP:5: B:133:0x030c->B:137:0x0323], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0528 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x051c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x016a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0174  */
    /* JADX WARN: Code duplicated, block: B:61:0x018b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0193  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cf  */
    /* JADX INFO: renamed from: C */
    public final void m9845C(n04 n04Var) {
        Integer num;
        ArrayList arrayList;
        ArrayList arrayList2;
        int[] iArr;
        long[] jArr;
        Integer num2;
        int i;
        int i2;
        Integer num3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        Integer num4;
        int i5;
        c38 c38Var;
        h38 h38Var;
        boolean z;
        int i6;
        boolean z2;
        boolean z3;
        xe5 xe5Var;
        te4 te4Var;
        int i7;
        c38 c38Var2;
        long j;
        int i8;
        hy7 hy7Var;
        boolean z4;
        n38 n38Var;
        int i9;
        n38 n38Var2;
        ArrayList arrayList5;
        n38 n38Var3;
        String str;
        n38 n38Var4;
        int size;
        int i10;
        hy7 hy7Var2;
        Object objM12116g;
        Object objM12116g2;
        boolean z5;
        int i11;
        Object objM12116g3;
        C0699st c0699st;
        String str2;
        Object objM12116g4;
        C0699st c0699st2;
        Object objM12116g5;
        CharSequence charSequence;
        CharSequence charSequenceM9837K;
        int length;
        int length2;
        int i12;
        Integer num5;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean zM12112c;
        boolean z6;
        boolean z7;
        AccessibilityEvent accessibilityEventM9857k;
        Object objM12116g6;
        tr7 tr7Var;
        String str3;
        n04 n04Var2 = n04Var;
        Integer num6 = 64;
        ArrayList arrayList6 = this.f32405T;
        ArrayList arrayList7 = new ArrayList(arrayList6);
        arrayList6.clear();
        int[] iArr3 = n04Var2.f23082b;
        long[] jArr3 = n04Var2.f23081a;
        int i17 = 2;
        int length3 = jArr3.length - 2;
        int i18 = 0;
        Integer num7 = 0;
        if (length3 < 0) {
            return;
        }
        int i19 = 0;
        while (true) {
            long j2 = jArr3[i19];
            int i20 = i17;
            int i21 = length3;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i22 = 8;
                int i23 = 8 - ((~(i19 - i21)) >>> 31);
                long j3 = j2;
                int i24 = i18;
                while (i24 < i23) {
                    if ((j3 & 255) < 128) {
                        int i25 = iArr3[(i19 << 3) + i24];
                        i38 i38Var = (i38) this.f32400O.m7396b(i25);
                        if (i38Var != null) {
                            c38 c38Var3 = i38Var.f13697a;
                            xe5 xe5Var2 = c38Var3.f3627i;
                            j38 j38Var = (j38) n04Var2.m7396b(i25);
                            int i26 = i22;
                            h38 h38Var2 = j38Var != null ? j38Var.f15647a : null;
                            if (h38Var2 == null) {
                                throw ov6.m8177e("no value for specified key");
                            }
                            te4 te4Var2 = h38Var2.f12123c;
                            c38 c38Var4 = h38Var2.f12124d;
                            iArr2 = iArr3;
                            int i27 = h38Var2.f12126f;
                            jArr2 = jArr3;
                            xe5 xe5Var3 = c38Var4.f3627i;
                            i4 = i19;
                            Object[] objArr = xe5Var3.f40201b;
                            Object[] objArr2 = xe5Var3.f40202c;
                            long[] jArr4 = xe5Var3.f40200a;
                            i2 = i24;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                te4 te4Var3 = te4Var2;
                                i3 = i23;
                                int i28 = 0;
                                z2 = false;
                                while (true) {
                                    long j4 = jArr4[i28];
                                    h38 h38Var3 = h38Var2;
                                    int i29 = i28;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i30 = 8 - ((~(i29 - length4)) >>> 31);
                                        int i31 = 0;
                                        while (i31 < i30) {
                                            if ((j4 & 255) < 128) {
                                                int i32 = (i29 << 3) + i31;
                                                Object obj = objArr[i32];
                                                int i33 = length4;
                                                Object obj2 = objArr2[i32];
                                                c38Var2 = c38Var3;
                                                n38 n38Var5 = (n38) obj;
                                                j = j4;
                                                n38 n38Var6 = l38.f19092v;
                                                if (z14.m12812k(n38Var5, n38Var6) || z14.m12812k(n38Var5, l38.f19093w)) {
                                                    int size2 = arrayList7.size();
                                                    int i34 = 0;
                                                    while (true) {
                                                        if (i34 >= size2) {
                                                            hy7Var = null;
                                                            break;
                                                        }
                                                        int i35 = size2;
                                                        if (((hy7) arrayList7.get(i34)).f13493i == i25) {
                                                            hy7Var = (hy7) arrayList7.get(i34);
                                                            break;
                                                        } else {
                                                            i34++;
                                                            size2 = i35;
                                                        }
                                                    }
                                                    if (hy7Var != null) {
                                                        z4 = false;
                                                    } else {
                                                        hy7Var = new hy7(i25, arrayList6);
                                                        z4 = true;
                                                    }
                                                    arrayList6.add(hy7Var);
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    n38Var = l38.f19074d;
                                                    if (z14.m12812k(n38Var5, n38Var)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        if (xe5Var2.m12112c(n38Var)) {
                                                            m9843A(i25, str3, i26);
                                                        }
                                                    } else {
                                                        i9 = i26;
                                                        if (z14.m12812k(n38Var5, l38.f19072b)) {
                                                            m9842z(this, m9864v(i25), 2048, num6, i9);
                                                            m9842z(this, m9864v(i25), 2048, num7, i9);
                                                        } else if (z14.m12812k(n38Var5, l38.f19063L)) {
                                                            m9842z(this, m9864v(i25), 2048, 8192, 8);
                                                            m9842z(this, m9864v(i25), 2048, num7, 8);
                                                        } else if (z14.m12812k(n38Var5, l38.f19066O)) {
                                                            m9842z(this, m9864v(i25), 2048, 3072, 8);
                                                        } else if (z14.m12812k(n38Var5, l38.f19073c)) {
                                                            m9842z(this, m9864v(i25), 2048, num6, 8);
                                                            m9842z(this, m9864v(i25), 2048, num7, 8);
                                                        } else {
                                                            n38Var2 = l38.f19062K;
                                                            arrayList7 = arrayList7;
                                                            if (z14.m12812k(n38Var5, n38Var2)) {
                                                                objM12116g6 = xe5Var3.m12116g(l38.f19096z);
                                                                if (objM12116g6 == null) {
                                                                    objM12116g6 = null;
                                                                }
                                                                tr7Var = (tr7) objM12116g6;
                                                                if (tr7Var == null && tr7Var.f34579a == 4) {
                                                                    Object objM12116g7 = xe5Var3.m12116g(n38Var2);
                                                                    if (objM12116g7 == null) {
                                                                        objM12116g7 = null;
                                                                    }
                                                                    if (z14.m12812k(objM12116g7, Boolean.TRUE)) {
                                                                        AccessibilityEvent accessibilityEventM9856j = m9856j(m9864v(i25), 4);
                                                                        h38Var3 = h38Var3;
                                                                        te4Var3 = te4Var3;
                                                                        h38 h38Var4 = new h38(h38Var3.f12121a, true, te4Var3, c38Var4);
                                                                        Object objM12116g8 = h38Var4.m4372k().f3627i.m12116g(l38.f19071a);
                                                                        if (objM12116g8 == null) {
                                                                            objM12116g8 = null;
                                                                        }
                                                                        List list = (List) objM12116g8;
                                                                        i30 = i30;
                                                                        String strM9372a = list != null ? rp4.m9372a(list, ",", null, 62) : null;
                                                                        Object objM12116g9 = h38Var4.m4372k().f3627i.m12116g(l38.f19054C);
                                                                        if (objM12116g9 == null) {
                                                                            objM12116g9 = null;
                                                                        }
                                                                        List list2 = (List) objM12116g9;
                                                                        arrayList5 = arrayList6;
                                                                        String strM9372a2 = list2 != null ? rp4.m9372a(list2, ",", null, 62) : null;
                                                                        if (strM9372a != null) {
                                                                            accessibilityEventM9856j.setContentDescription(strM9372a);
                                                                        }
                                                                        if (strM9372a2 != null) {
                                                                            accessibilityEventM9856j.getText().add(strM9372a2);
                                                                        }
                                                                        m9866x(accessibilityEventM9856j);
                                                                    } else {
                                                                        arrayList5 = arrayList6;
                                                                        te4Var3 = te4Var3;
                                                                        h38Var3 = h38Var3;
                                                                        i30 = i30;
                                                                        m9842z(this, m9864v(i25), 2048, num7, 8);
                                                                    }
                                                                } else {
                                                                    arrayList5 = arrayList6;
                                                                    te4Var3 = te4Var3;
                                                                    h38Var3 = h38Var3;
                                                                    i30 = i30;
                                                                    m9842z(this, m9864v(i25), 2048, num6, 8);
                                                                    m9842z(this, m9864v(i25), 2048, num7, 8);
                                                                }
                                                            } else {
                                                                arrayList5 = arrayList6;
                                                                te4Var3 = te4Var3;
                                                                h38Var3 = h38Var3;
                                                                i30 = i30;
                                                                if (z14.m12812k(n38Var5, l38.f19071a)) {
                                                                    int iM9864v = m9864v(i25);
                                                                    obj2.getClass();
                                                                    m9867y(iM9864v, 2048, 4, (List) obj2);
                                                                } else {
                                                                    n38Var3 = l38.f19058G;
                                                                    str = "";
                                                                    if (z14.m12812k(n38Var5, n38Var3)) {
                                                                        if (xe5Var3.m12112c(b38.f2025k)) {
                                                                            objM12116g4 = xe5Var2.m12116g(n38Var3);
                                                                            if (objM12116g4 == null) {
                                                                                objM12116g4 = null;
                                                                            }
                                                                            c0699st2 = (C0699st) objM12116g4;
                                                                            if (c0699st2 == null) {
                                                                                c0699st2 = "";
                                                                            }
                                                                            objM12116g5 = xe5Var3.m12116g(n38Var3);
                                                                            if (objM12116g5 == null) {
                                                                                objM12116g5 = null;
                                                                            }
                                                                            charSequence = (C0699st) objM12116g5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceM9837K = m9837K(charSequence);
                                                                            length = c0699st2.length();
                                                                            length2 = charSequence.length();
                                                                            if (length > length2) {
                                                                                i12 = length2;
                                                                            } else {
                                                                                i12 = length;
                                                                            }
                                                                            num5 = num7;
                                                                            i13 = 0;
                                                                            while (true) {
                                                                                num6 = num6;
                                                                                if (i13 < i12) {
                                                                                    i14 = length;
                                                                                    break;
                                                                                }
                                                                                i14 = length;
                                                                                if (c0699st2.charAt(i13) == charSequence.charAt(i13)) {
                                                                                    break;
                                                                                }
                                                                                i13++;
                                                                                length = i14;
                                                                                num6 = num6;
                                                                            }
                                                                            i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < i12 - i13) {
                                                                                    i16 = i15;
                                                                                    break;
                                                                                }
                                                                                i16 = i15;
                                                                                if (c0699st2.charAt((i14 - 1) - i15) == charSequence.charAt((length2 - 1) - i16)) {
                                                                                    break;
                                                                                } else {
                                                                                    i15 = i16 + 1;
                                                                                }
                                                                            }
                                                                            int i36 = (i14 - i16) - i13;
                                                                            int i37 = (length2 - i16) - i13;
                                                                            n38 n38Var7 = l38.f19065N;
                                                                            boolean zM12112c2 = xe5Var2.m12112c(n38Var7);
                                                                            boolean zM12112c3 = xe5Var3.m12112c(n38Var7);
                                                                            zM12112c = xe5Var2.m12112c(l38.f19058G);
                                                                            if (zM12112c || zM12112c2 || !zM12112c3) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = true;
                                                                            }
                                                                            if (zM12112c || !zM12112c2 || zM12112c3) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = true;
                                                                            }
                                                                            if (!z6 || z7) {
                                                                                num7 = num5;
                                                                                accessibilityEventM9857k = m9857k(m9864v(i25), num7, num5, Integer.valueOf(length2), charSequenceM9837K);
                                                                            } else {
                                                                                AccessibilityEvent accessibilityEventM9856j2 = m9856j(m9864v(i25), 16);
                                                                                accessibilityEventM9856j2.setFromIndex(i13);
                                                                                accessibilityEventM9856j2.setRemovedCount(i36);
                                                                                accessibilityEventM9856j2.setAddedCount(i37);
                                                                                accessibilityEventM9856j2.setBeforeText(c0699st2);
                                                                                accessibilityEventM9856j2.getText().add(charSequenceM9837K);
                                                                                accessibilityEventM9857k = accessibilityEventM9856j2;
                                                                                num7 = num5;
                                                                            }
                                                                            accessibilityEventM9857k.setClassName("android.widget.EditText");
                                                                            if (Build.VERSION.SDK_INT >= 37) {
                                                                                AbstractC0503nj.m7585a(h38Var3, accessibilityEventM9857k);
                                                                            }
                                                                            m9866x(accessibilityEventM9857k);
                                                                            if (z6 || z7) {
                                                                                long j5 = ((dx8) c38Var4.m1517f(l38.f19059H)).f6870a;
                                                                                accessibilityEventM9857k.setFromIndex((int) (j5 >> 32));
                                                                                accessibilityEventM9857k.setToIndex((int) (j5 & 4294967295L));
                                                                                m9866x(accessibilityEventM9857k);
                                                                            }
                                                                        } else {
                                                                            xe5Var2 = xe5Var2;
                                                                            num6 = num6;
                                                                            i25 = i25;
                                                                            m9842z(this, m9864v(i25), 2048, Integer.valueOf(i20), 8);
                                                                        }
                                                                        num7 = num7;
                                                                    } else {
                                                                        xe5Var2 = xe5Var2;
                                                                        num6 = num6;
                                                                        i25 = i25;
                                                                        n38Var4 = l38.f19059H;
                                                                        if (z14.m12812k(n38Var5, n38Var4)) {
                                                                            objM12116g3 = xe5Var3.m12116g(n38Var3);
                                                                            if (objM12116g3 == null) {
                                                                                objM12116g3 = null;
                                                                            }
                                                                            c0699st = (C0699st) objM12116g3;
                                                                            if (c0699st != null && (str2 = c0699st.f32825j) != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j6 = ((dx8) c38Var4.m1517f(n38Var4)).f6870a;
                                                                            num7 = num7;
                                                                            m9866x(m9857k(m9864v(i25), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), m9837K(str)));
                                                                            m9844B(i27);
                                                                        } else {
                                                                            num7 = num7;
                                                                            i8 = i33;
                                                                            if (!z14.m12812k(n38Var5, n38Var6) || z14.m12812k(n38Var5, l38.f19093w)) {
                                                                                m9863r(te4Var3);
                                                                                size = arrayList5.size();
                                                                                i10 = 0;
                                                                                while (true) {
                                                                                    arrayList6 = arrayList5;
                                                                                    if (i10 >= size) {
                                                                                        hy7Var2 = null;
                                                                                        break;
                                                                                    } else if (((hy7) arrayList6.get(i10)).f13493i == i25) {
                                                                                        hy7Var2 = (hy7) arrayList6.get(i10);
                                                                                        break;
                                                                                    } else {
                                                                                        i10++;
                                                                                        arrayList5 = arrayList6;
                                                                                    }
                                                                                }
                                                                                hy7Var2.getClass();
                                                                                objM12116g = xe5Var3.m12116g(n38Var6);
                                                                                if (objM12116g == null) {
                                                                                    objM12116g = null;
                                                                                }
                                                                                hy7Var2.f13497m = (ux7) objM12116g;
                                                                                objM12116g2 = xe5Var3.m12116g(l38.f19093w);
                                                                                if (objM12116g2 == null) {
                                                                                    objM12116g2 = null;
                                                                                }
                                                                                hy7Var2.f13498n = (ux7) objM12116g2;
                                                                                if (hy7Var2.f13494j.contains(hy7Var2)) {
                                                                                    this.f32407l.getSnapshotObserver().f3348a.m4495d(new C0058bh(hy7Var2, this, (byte) 4), this.f32406U, hy7Var2);
                                                                                }
                                                                            } else {
                                                                                if (z14.m12812k(n38Var5, l38.f19082l)) {
                                                                                    obj2.getClass();
                                                                                    if (((Boolean) obj2).booleanValue()) {
                                                                                        i11 = 8;
                                                                                        m9866x(m9856j(m9864v(i27), 8));
                                                                                    } else {
                                                                                        i11 = 8;
                                                                                    }
                                                                                    m9842z(this, m9864v(i27), 2048, num7, i11);
                                                                                } else {
                                                                                    n38 n38Var8 = b38.f2038x;
                                                                                    if (z14.m12812k(n38Var5, n38Var8)) {
                                                                                        List list3 = (List) c38Var4.m1517f(n38Var8);
                                                                                        Object objM12116g10 = xe5Var2.m12116g(n38Var8);
                                                                                        if (objM12116g10 == null) {
                                                                                            objM12116g10 = null;
                                                                                        }
                                                                                        List list4 = (List) objM12116g10;
                                                                                        if (list4 != null) {
                                                                                            ye5 ye5Var = hx7.f13446a;
                                                                                            ye5 ye5Var2 = new ye5();
                                                                                            int size3 = list3.size();
                                                                                            for (int i38 = 0; i38 < size3; i38++) {
                                                                                                ye5Var2.m12610a(((iu1) list3.get(i38)).f15216a);
                                                                                            }
                                                                                            ye5 ye5Var3 = new ye5();
                                                                                            int size4 = list4.size();
                                                                                            for (int i39 = 0; i39 < size4; i39++) {
                                                                                                ye5Var3.m12610a(((iu1) list4.get(i39)).f15216a);
                                                                                            }
                                                                                            if (z2 || !ye5Var2.equals(ye5Var3)) {
                                                                                                z5 = true;
                                                                                            } else {
                                                                                                z5 = false;
                                                                                            }
                                                                                        } else if (z2 || !list3.isEmpty()) {
                                                                                            z5 = true;
                                                                                        } else {
                                                                                            z5 = false;
                                                                                        }
                                                                                        z2 = z5;
                                                                                    } else if (z2 || !(obj2 instanceof C0191f2)) {
                                                                                        z2 = true;
                                                                                    } else {
                                                                                        C0191f2 c0191f2 = (C0191f2) obj2;
                                                                                        Object objM12116g11 = xe5Var2.m12116g(n38Var5);
                                                                                        if (objM12116g11 == null) {
                                                                                            objM12116g11 = null;
                                                                                        }
                                                                                        if (c0191f2 != objM12116g11) {
                                                                                            if (objM12116g11 instanceof C0191f2) {
                                                                                                String str4 = c0191f2.f8731a;
                                                                                                C0191f2 c0191f3 = (C0191f2) objM12116g11;
                                                                                                i83 i83Var = c0191f3.f8732b;
                                                                                                if (!z14.m12812k(str4, c0191f3.f8731a) || (c0191f2.f8732b != null ? i83Var == null : i83Var != null)) {
                                                                                                }
                                                                                            }
                                                                                            z2 = true;
                                                                                        }
                                                                                        z2 = false;
                                                                                    }
                                                                                }
                                                                                arrayList6 = arrayList5;
                                                                            }
                                                                        }
                                                                    }
                                                                    arrayList6 = arrayList5;
                                                                    i8 = i33;
                                                                }
                                                            }
                                                            num7 = num7;
                                                            xe5Var2 = xe5Var2;
                                                            num6 = num6;
                                                            arrayList6 = arrayList5;
                                                            i8 = i33;
                                                            i25 = i25;
                                                        }
                                                    }
                                                    i8 = i33;
                                                } else {
                                                    Object objM12116g12 = xe5Var2.m12116g(n38Var5);
                                                    if (objM12116g12 == null) {
                                                        objM12116g12 = null;
                                                    }
                                                    if (!z14.m12812k(obj2, objM12116g12)) {
                                                        n38Var = l38.f19074d;
                                                        if (z14.m12812k(n38Var5, n38Var)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            if (xe5Var2.m12112c(n38Var)) {
                                                                m9843A(i25, str3, i26);
                                                            }
                                                        } else {
                                                            i9 = i26;
                                                            if (z14.m12812k(n38Var5, l38.f19072b)) {
                                                                m9842z(this, m9864v(i25), 2048, num6, i9);
                                                                m9842z(this, m9864v(i25), 2048, num7, i9);
                                                            } else if (z14.m12812k(n38Var5, l38.f19063L)) {
                                                                m9842z(this, m9864v(i25), 2048, 8192, 8);
                                                                m9842z(this, m9864v(i25), 2048, num7, 8);
                                                            } else if (z14.m12812k(n38Var5, l38.f19066O)) {
                                                                m9842z(this, m9864v(i25), 2048, 3072, 8);
                                                            } else if (z14.m12812k(n38Var5, l38.f19073c)) {
                                                                m9842z(this, m9864v(i25), 2048, num6, 8);
                                                                m9842z(this, m9864v(i25), 2048, num7, 8);
                                                            } else {
                                                                n38Var2 = l38.f19062K;
                                                                arrayList7 = arrayList7;
                                                                if (z14.m12812k(n38Var5, n38Var2)) {
                                                                    objM12116g6 = xe5Var3.m12116g(l38.f19096z);
                                                                    if (objM12116g6 == null) {
                                                                        objM12116g6 = null;
                                                                    }
                                                                    tr7Var = (tr7) objM12116g6;
                                                                    if (tr7Var == null) {
                                                                        arrayList5 = arrayList6;
                                                                        te4Var3 = te4Var3;
                                                                        h38Var3 = h38Var3;
                                                                        i30 = i30;
                                                                        m9842z(this, m9864v(i25), 2048, num6, 8);
                                                                        m9842z(this, m9864v(i25), 2048, num7, 8);
                                                                    } else {
                                                                        arrayList5 = arrayList6;
                                                                        te4Var3 = te4Var3;
                                                                        h38Var3 = h38Var3;
                                                                        i30 = i30;
                                                                        m9842z(this, m9864v(i25), 2048, num6, 8);
                                                                        m9842z(this, m9864v(i25), 2048, num7, 8);
                                                                    }
                                                                } else {
                                                                    arrayList5 = arrayList6;
                                                                    te4Var3 = te4Var3;
                                                                    h38Var3 = h38Var3;
                                                                    i30 = i30;
                                                                    if (z14.m12812k(n38Var5, l38.f19071a)) {
                                                                        int iM9864v2 = m9864v(i25);
                                                                        obj2.getClass();
                                                                        m9867y(iM9864v2, 2048, 4, (List) obj2);
                                                                    } else {
                                                                        n38Var3 = l38.f19058G;
                                                                        str = "";
                                                                        if (z14.m12812k(n38Var5, n38Var3)) {
                                                                            if (xe5Var3.m12112c(b38.f2025k)) {
                                                                                objM12116g4 = xe5Var2.m12116g(n38Var3);
                                                                                if (objM12116g4 == null) {
                                                                                    objM12116g4 = null;
                                                                                }
                                                                                c0699st2 = (C0699st) objM12116g4;
                                                                                if (c0699st2 == null) {
                                                                                    c0699st2 = "";
                                                                                }
                                                                                objM12116g5 = xe5Var3.m12116g(n38Var3);
                                                                                if (objM12116g5 == null) {
                                                                                    objM12116g5 = null;
                                                                                }
                                                                                charSequence = (C0699st) objM12116g5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceM9837K = m9837K(charSequence);
                                                                                length = c0699st2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i12 = length2;
                                                                                } else {
                                                                                    i12 = length;
                                                                                }
                                                                                num5 = num7;
                                                                                i13 = 0;
                                                                                while (true) {
                                                                                    num6 = num6;
                                                                                    if (i13 < i12) {
                                                                                        i14 = length;
                                                                                        break;
                                                                                    }
                                                                                    i14 = length;
                                                                                    if (c0699st2.charAt(i13) == charSequence.charAt(i13)) {
                                                                                        break;
                                                                                        break;
                                                                                    } else {
                                                                                        i13++;
                                                                                        length = i14;
                                                                                        num6 = num6;
                                                                                    }
                                                                                }
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 < i12 - i13) {
                                                                                        i16 = i15;
                                                                                        break;
                                                                                    }
                                                                                    i16 = i15;
                                                                                    if (c0699st2.charAt((i14 - 1) - i15) == charSequence.charAt((length2 - 1) - i16)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i15 = i16 + 1;
                                                                                }
                                                                                int i310 = (i14 - i16) - i13;
                                                                                int i311 = (length2 - i16) - i13;
                                                                                n38 n38Var9 = l38.f19065N;
                                                                                boolean zM12112c4 = xe5Var2.m12112c(n38Var9);
                                                                                boolean zM12112c5 = xe5Var3.m12112c(n38Var9);
                                                                                zM12112c = xe5Var2.m12112c(l38.f19058G);
                                                                                if (zM12112c) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                if (zM12112c) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                if (z6) {
                                                                                    num7 = num5;
                                                                                    accessibilityEventM9857k = m9857k(m9864v(i25), num7, num5, Integer.valueOf(length2), charSequenceM9837K);
                                                                                } else {
                                                                                    num7 = num5;
                                                                                    accessibilityEventM9857k = m9857k(m9864v(i25), num7, num5, Integer.valueOf(length2), charSequenceM9837K);
                                                                                }
                                                                                accessibilityEventM9857k.setClassName("android.widget.EditText");
                                                                                if (Build.VERSION.SDK_INT >= 37) {
                                                                                    AbstractC0503nj.m7585a(h38Var3, accessibilityEventM9857k);
                                                                                }
                                                                                m9866x(accessibilityEventM9857k);
                                                                                if (z6) {
                                                                                    long j7 = ((dx8) c38Var4.m1517f(l38.f19059H)).f6870a;
                                                                                    accessibilityEventM9857k.setFromIndex((int) (j7 >> 32));
                                                                                    accessibilityEventM9857k.setToIndex((int) (j7 & 4294967295L));
                                                                                    m9866x(accessibilityEventM9857k);
                                                                                } else {
                                                                                    long j8 = ((dx8) c38Var4.m1517f(l38.f19059H)).f6870a;
                                                                                    accessibilityEventM9857k.setFromIndex((int) (j8 >> 32));
                                                                                    accessibilityEventM9857k.setToIndex((int) (j8 & 4294967295L));
                                                                                    m9866x(accessibilityEventM9857k);
                                                                                }
                                                                            } else {
                                                                                xe5Var2 = xe5Var2;
                                                                                num6 = num6;
                                                                                i25 = i25;
                                                                                m9842z(this, m9864v(i25), 2048, Integer.valueOf(i20), 8);
                                                                            }
                                                                            num7 = num7;
                                                                        } else {
                                                                            xe5Var2 = xe5Var2;
                                                                            num6 = num6;
                                                                            i25 = i25;
                                                                            n38Var4 = l38.f19059H;
                                                                            if (z14.m12812k(n38Var5, n38Var4)) {
                                                                                objM12116g3 = xe5Var3.m12116g(n38Var3);
                                                                                if (objM12116g3 == null) {
                                                                                    objM12116g3 = null;
                                                                                }
                                                                                c0699st = (C0699st) objM12116g3;
                                                                                if (c0699st != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j9 = ((dx8) c38Var4.m1517f(n38Var4)).f6870a;
                                                                                num7 = num7;
                                                                                m9866x(m9857k(m9864v(i25), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), m9837K(str)));
                                                                                m9844B(i27);
                                                                            } else {
                                                                                num7 = num7;
                                                                                i8 = i33;
                                                                                if (z14.m12812k(n38Var5, n38Var6)) {
                                                                                    m9863r(te4Var3);
                                                                                    size = arrayList5.size();
                                                                                    i10 = 0;
                                                                                    while (true) {
                                                                                        arrayList6 = arrayList5;
                                                                                        if (i10 >= size) {
                                                                                            hy7Var2 = null;
                                                                                            break;
                                                                                        } else if (((hy7) arrayList6.get(i10)).f13493i == i25) {
                                                                                            hy7Var2 = (hy7) arrayList6.get(i10);
                                                                                            break;
                                                                                        } else {
                                                                                            i10++;
                                                                                            arrayList5 = arrayList6;
                                                                                        }
                                                                                    }
                                                                                    hy7Var2.getClass();
                                                                                    objM12116g = xe5Var3.m12116g(n38Var6);
                                                                                    if (objM12116g == null) {
                                                                                        objM12116g = null;
                                                                                    }
                                                                                    hy7Var2.f13497m = (ux7) objM12116g;
                                                                                    objM12116g2 = xe5Var3.m12116g(l38.f19093w);
                                                                                    if (objM12116g2 == null) {
                                                                                        objM12116g2 = null;
                                                                                    }
                                                                                    hy7Var2.f13498n = (ux7) objM12116g2;
                                                                                    if (hy7Var2.f13494j.contains(hy7Var2)) {
                                                                                        this.f32407l.getSnapshotObserver().f3348a.m4495d(new C0058bh(hy7Var2, this, (byte) 4), this.f32406U, hy7Var2);
                                                                                    }
                                                                                } else {
                                                                                    m9863r(te4Var3);
                                                                                    size = arrayList5.size();
                                                                                    i10 = 0;
                                                                                    while (true) {
                                                                                        arrayList6 = arrayList5;
                                                                                        if (i10 >= size) {
                                                                                            hy7Var2 = null;
                                                                                            break;
                                                                                        } else if (((hy7) arrayList6.get(i10)).f13493i == i25) {
                                                                                            hy7Var2 = (hy7) arrayList6.get(i10);
                                                                                            break;
                                                                                        } else {
                                                                                            i10++;
                                                                                            arrayList5 = arrayList6;
                                                                                        }
                                                                                    }
                                                                                    hy7Var2.getClass();
                                                                                    objM12116g = xe5Var3.m12116g(n38Var6);
                                                                                    if (objM12116g == null) {
                                                                                        objM12116g = null;
                                                                                    }
                                                                                    hy7Var2.f13497m = (ux7) objM12116g;
                                                                                    objM12116g2 = xe5Var3.m12116g(l38.f19093w);
                                                                                    if (objM12116g2 == null) {
                                                                                        objM12116g2 = null;
                                                                                    }
                                                                                    hy7Var2.f13498n = (ux7) objM12116g2;
                                                                                    if (hy7Var2.f13494j.contains(hy7Var2)) {
                                                                                        this.f32407l.getSnapshotObserver().f3348a.m4495d(new C0058bh(hy7Var2, this, (byte) 4), this.f32406U, hy7Var2);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        arrayList6 = arrayList5;
                                                                        i8 = i33;
                                                                    }
                                                                }
                                                                num7 = num7;
                                                                xe5Var2 = xe5Var2;
                                                                num6 = num6;
                                                                arrayList6 = arrayList5;
                                                                i8 = i33;
                                                                i25 = i25;
                                                            }
                                                        }
                                                    }
                                                    i8 = i33;
                                                }
                                                i26 = 8;
                                                length4 = i8;
                                                num7 = num7;
                                                xe5Var2 = xe5Var2;
                                                te4Var3 = te4Var3;
                                                i30 = i30;
                                                arrayList7 = arrayList7;
                                                i31++;
                                                arrayList6 = arrayList6;
                                                i25 = i25;
                                                h38Var3 = h38Var3;
                                                c38Var3 = c38Var2;
                                                j4 = j >> 8;
                                                num6 = num6;
                                            } else {
                                                c38Var2 = c38Var3;
                                                j = j4;
                                                i31 = i31;
                                                i8 = length4;
                                            }
                                            xe5Var2 = xe5Var2;
                                            i26 = 8;
                                            length4 = i8;
                                            num7 = num7;
                                            xe5Var2 = xe5Var2;
                                            te4Var3 = te4Var3;
                                            i30 = i30;
                                            arrayList7 = arrayList7;
                                            i31++;
                                            arrayList6 = arrayList6;
                                            i25 = i25;
                                            h38Var3 = h38Var3;
                                            c38Var3 = c38Var2;
                                            j4 = j >> 8;
                                            num6 = num6;
                                        }
                                        c38Var = c38Var3;
                                        num3 = num6;
                                        arrayList3 = arrayList7;
                                        arrayList4 = arrayList6;
                                        int i40 = i30;
                                        te4Var = te4Var3;
                                        h38Var = h38Var3;
                                        z = true;
                                        num4 = num7;
                                        i6 = i25;
                                        xe5Var = xe5Var2;
                                        i7 = length4;
                                        if (i40 != i26) {
                                            break;
                                        }
                                    } else {
                                        c38Var = c38Var3;
                                        xe5Var = xe5Var2;
                                        num3 = num6;
                                        arrayList3 = arrayList7;
                                        arrayList4 = arrayList6;
                                        te4Var = te4Var3;
                                        h38Var = h38Var3;
                                        z = true;
                                        num4 = num7;
                                        i6 = i25;
                                        i7 = length4;
                                    }
                                    if (i29 == i7) {
                                        break;
                                    }
                                    i25 = i6;
                                    xe5Var2 = xe5Var;
                                    te4Var3 = te4Var;
                                    arrayList7 = arrayList3;
                                    num6 = num3;
                                    i26 = 8;
                                    i28 = i29 + 1;
                                    length4 = i7;
                                    num7 = num4;
                                    h38Var2 = h38Var;
                                    arrayList6 = arrayList4;
                                    c38Var3 = c38Var;
                                }
                            } else {
                                c38Var = c38Var3;
                                num3 = num6;
                                arrayList3 = arrayList7;
                                arrayList4 = arrayList6;
                                i3 = i23;
                                h38Var = h38Var2;
                                z = true;
                                num4 = num7;
                                i6 = i25;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = c38Var.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!h38Var.m4372k().f3627i.m12112c((n38) ((Map.Entry) it.next()).getKey())) {
                                            z3 = z;
                                            break;
                                        }
                                    } else {
                                        z3 = false;
                                        break;
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                i5 = 8;
                                m9842z(this, m9864v(i6), 2048, num4, 8);
                            } else {
                                i5 = 8;
                            }
                        } else {
                            i2 = i24;
                            num3 = num6;
                            arrayList3 = arrayList7;
                            arrayList4 = arrayList6;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i3 = i23;
                            i4 = i19;
                            num4 = num7;
                            i5 = i22;
                        }
                    } else {
                        i2 = i24;
                        num3 = num6;
                        arrayList3 = arrayList7;
                        arrayList4 = arrayList6;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i3 = i23;
                        i4 = i19;
                        num4 = num7;
                        i5 = i22;
                    }
                    j3 >>= i5;
                    i24 = i2 + 1;
                    n04Var2 = n04Var;
                    num7 = num4;
                    i22 = i5;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i19 = i4;
                    i23 = i3;
                    arrayList7 = arrayList3;
                    num6 = num3;
                    arrayList6 = arrayList4;
                }
                num = num6;
                arrayList = arrayList7;
                arrayList2 = arrayList6;
                iArr = iArr3;
                jArr = jArr3;
                int i41 = i19;
                num2 = num7;
                if (i23 != i22) {
                    return;
                } else {
                    i = i41;
                }
            } else {
                num = num6;
                arrayList = arrayList7;
                arrayList2 = arrayList6;
                iArr = iArr3;
                jArr = jArr3;
                num2 = num7;
                i = i19;
            }
            if (i == i21) {
                return;
            }
            i19 = i + 1;
            n04Var2 = n04Var;
            length3 = i21;
            num7 = num2;
            i17 = i20;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList7 = arrayList;
            num6 = num;
            i18 = 0;
            arrayList6 = arrayList2;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m9846D(te4 te4Var, de5 de5Var) {
        c38 c38VarM10254w;
        if (!te4Var.m10213K() || this.f32407l.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(te4Var)) {
            return;
        }
        te4 te4Var2 = null;
        if (!te4Var.f33828N.m4646g(8)) {
            te4Var = te4Var.m10252u();
            while (true) {
                if (te4Var == null) {
                    te4Var = null;
                    break;
                } else if (te4Var.f33828N.m4646g(8)) {
                    break;
                } else {
                    te4Var = te4Var.m10252u();
                }
            }
        }
        if (te4Var == null || (c38VarM10254w = te4Var.m10254w()) == null) {
            return;
        }
        if (!c38VarM10254w.f3629k) {
            for (te4 te4VarM10252u = te4Var.m10252u(); te4VarM10252u != null; te4VarM10252u = te4VarM10252u.m10252u()) {
                c38 c38VarM10254w2 = te4VarM10252u.m10254w();
                if (c38VarM10254w2 != null && c38VarM10254w2.f3629k) {
                    te4Var2 = te4VarM10252u;
                    break;
                }
            }
            if (te4Var2 != null) {
                te4Var = te4Var2;
            }
        }
        int i = te4Var.f33841j;
        if (de5Var.m2345a(i)) {
            m9842z(this, m9864v(i), 2048, 1, 8);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m9847E(te4 te4Var) {
        if (!te4Var.m10213K() || this.f32407l.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(te4Var)) {
            return;
        }
        int i = te4Var.f33841j;
        ux7 ux7Var = (ux7) this.f32419x.m7396b(i);
        ux7 ux7Var2 = (ux7) this.f32420y.m7396b(i);
        if (ux7Var == null && ux7Var2 == null) {
            return;
        }
        AccessibilityEvent accessibilityEventM9856j = m9856j(i, 4096);
        if (ux7Var != null) {
            accessibilityEventM9856j.setScrollX((int) ((Number) ux7Var.f36261a.mo240b()).floatValue());
            accessibilityEventM9856j.setMaxScrollX((int) ((Number) ux7Var.f36262b.mo240b()).floatValue());
        }
        if (ux7Var2 != null) {
            accessibilityEventM9856j.setScrollY((int) ((Number) ux7Var2.f36261a.mo240b()).floatValue());
            accessibilityEventM9856j.setMaxScrollY((int) ((Number) ux7Var2.f36262b.mo240b()).floatValue());
        }
        m9866x(accessibilityEventM9856j);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m9848F(h38 h38Var, int i, int i2, boolean z) {
        String strM9838o;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        c38 c38Var = h38Var.f12124d;
        int i3 = h38Var.f12126f;
        n38 n38Var = b38.f2024j;
        if (c38Var.f3627i.m12112c(n38Var) && kg3.m6297t(h38Var)) {
            n83 n83Var = (n83) ((C0191f2) h38Var.f12124d.m1517f(n38Var)).f8732b;
            if (n83Var != null) {
                return ((Boolean) n83Var.mo25g(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.f32387B) && (strM9838o = m9838o(h38Var)) != null) {
            if (i < 0 || i != i2 || i2 > strM9838o.length()) {
                i = -1;
            }
            this.f32387B = i;
            boolean z2 = strM9838o.length() > 0;
            int iM9864v = m9864v(i3);
            if (z2) {
                numValueOf = Integer.valueOf(this.f32387B);
                numValueOf2 = Integer.valueOf(this.f32387B);
                numValueOf3 = Integer.valueOf(strM9838o.length());
            } else {
                numValueOf = null;
                numValueOf2 = null;
                numValueOf3 = null;
            }
            m9866x(m9857k(iM9864v, numValueOf, numValueOf2, numValueOf3, strM9838o));
            m9844B(i3);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final Rect m9849H(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f32407l;
        long jM6857u = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6857u(jFloatToRawIntBits);
        long jM6857u2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6857u((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        int i = (int) (jM6857u >> 32);
        int i2 = (int) (jM6857u2 >> 32);
        int i3 = (int) (jM6857u & 4294967295L);
        int i4 = (int) (jM6857u2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ec A[EDGE_INSN: B:102:0x01ec->B:84:0x01ec BREAK  A[LOOP:6: B:67:0x0189->B:83:0x01e9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9 A[LOOP:6: B:67:0x0189->B:83:0x01e9, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final void m9850L() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        i38 i38Var;
        de5 de5Var = new de5();
        de5 de5Var2 = this.f32394I;
        int[] iArr = de5Var2.f5946b;
        long[] jArr3 = de5Var2.f5945a;
        int length = jArr3.length - 2;
        ce5 ce5Var = this.f32400O;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            j38 j38Var = (j38) m9860n().m7396b(i6);
                            Object obj = null;
                            h38 h38Var = j38Var != null ? j38Var.f15647a : null;
                            if (h38Var != null) {
                                if (!h38Var.f12124d.f3627i.m12112c(l38.f19074d)) {
                                    de5Var.m2345a(i6);
                                    i38Var = (i38) ce5Var.m7396b(i6);
                                    if (i38Var != null) {
                                        Object objM12116g = i38Var.f13697a.f3627i.m12116g(l38.f19074d);
                                        obj = (String) (objM12116g != null ? objM12116g : null);
                                    }
                                    m9843A(i6, obj, 32);
                                }
                            } else {
                                de5Var.m2345a(i6);
                                i38Var = (i38) ce5Var.m7396b(i6);
                                if (i38Var != null) {
                                    Object objM12116g2 = i38Var.f13697a.f3627i.m12116g(l38.f19074d);
                                    obj = (String) (objM12116g2 != null ? objM12116g2 : null);
                                }
                                m9843A(i6, obj, 32);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = de5Var.f5946b;
        long[] jArr4 = de5Var.f5945a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & 127;
                            int i13 = de5Var2.f5947c;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = de5Var2.f5945a;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                for (long j9 = (j8 - 72340172838076673L) & (~j8) & j3; j9 != 0; j9 &= j9 - 1) {
                                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i14) & i18;
                                    if (de5Var2.f5946b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                }
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i18;
                                i13 = i18;
                                jArr4 = jArr2;
                                j6 = j4;
                            }
                            if (iNumberOfTrailingZeros >= 0) {
                                de5Var2.m2351g(iNumberOfTrailingZeros);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        ce5Var.m1679c();
        n04 n04VarM9860n = m9860n();
        int[] iArr3 = n04VarM9860n.f23082b;
        Object[] objArr = n04VarM9860n.f23083c;
        long[] jArr6 = n04VarM9860n.f23081a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i19 = 0;
            while (true) {
                long j10 = jArr6[i19];
                if ((((~j10) << c) & j10 & j3) == j3) {
                    if (i19 != length3) {
                        break;
                        break;
                    }
                    i19++;
                } else {
                    int i20 = 8 - ((~(i19 - length3)) >>> 31);
                    for (int i21 = 0; i21 < i20; i21++) {
                        if ((j10 & j2) < j) {
                            int i22 = (i19 << 3) + i21;
                            int i23 = iArr3[i22];
                            h38 h38Var2 = ((j38) objArr[i22]).f15647a;
                            c38 c38Var = h38Var2.f12124d;
                            n38 n38Var = l38.f19074d;
                            if (c38Var.f3627i.m12112c(n38Var) && de5Var2.m2345a(i23)) {
                                m9843A(i23, (String) h38Var2.f12124d.m1517f(n38Var), 16);
                            }
                            ce5Var.m1685i(i23, new i38(h38Var2, m9860n()));
                        }
                        j10 >>= 8;
                    }
                    if (i20 != 8) {
                        break;
                    } else if (i19 != length3) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
        }
        this.f32401P = new i38(this.f32407l.getSemanticsOwner().m6008a(), m9860n());
    }

    @Override // p000.C0302i2
    /* JADX INFO: renamed from: a */
    public final ct7 mo4860a(View view) {
        return this.f32413r;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0153  */
    /* JADX WARN: Code duplicated, block: B:49:0x0167  */
    /* JADX INFO: renamed from: e */
    public final void m9851e(int i, C0931z2 c0931z2, String str, Bundle bundle) {
        h38 h38Var;
        RectF[] rectFArr;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfo = c0931z2.f42726a;
        j38 j38Var = (j38) m9860n().m7396b(i);
        if (j38Var == null || (h38Var = j38Var.f15647a) == null) {
            return;
        }
        te4 te4Var = h38Var.f12123c;
        c38 c38Var = h38Var.f12124d;
        xe5 xe5Var = c38Var.f3627i;
        String strM9838o = m9838o(h38Var);
        if (z14.m12812k(str, this.f32397L)) {
            int iM262d = this.f32395J.m262d(i);
            if (iM262d != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iM262d);
                return;
            }
            return;
        }
        if (z14.m12812k(str, this.f32398M)) {
            int iM262d2 = this.f32396K.m262d(i);
            if (iM262d2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iM262d2);
                return;
            }
            return;
        }
        boolean zM12112c = xe5Var.m12112c(b38.f2015a);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f32407l;
        int i3 = 0;
        if (zM12112c && bundle != null && z14.m12812k(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i5 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i5 > 0 && i4 >= 0) {
                if (i4 < (strM9838o != null ? strM9838o.length() : Integer.MAX_VALUE)) {
                    sw8 sw8VarM1354v = bv4.m1354v(c38Var);
                    if (sw8VarM1354v != null) {
                        yy3 yy3Var = (yy3) te4Var.f33828N.f13141d;
                        if (!yy3Var.f42525k0.f23514v) {
                            yy3Var = null;
                        }
                        if (yy3Var != null) {
                            long jMo636P = yy3Var.mo636P(0L);
                            uj7 uj7VarM4369g = h38Var.m4369g();
                            RectF[] rectFArr2 = new RectF[i5];
                            while (i3 < i5) {
                                int i6 = i4 + i3;
                                if (i6 < sw8VarM1354v.f32982a.f31251a.f32825j.length()) {
                                    uj7 uj7VarM10739m = sw8VarM1354v.m9949b(i6).m10739m(jMo636P);
                                    uj7 uj7VarM10735i = uj7VarM10739m.m10737k(uj7VarM4369g) ? uj7VarM10739m.m10735i(uj7VarM4369g) : null;
                                    if (uj7VarM10735i != null) {
                                        i2 = i3;
                                        long jM6857u = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6857u((((long) Float.floatToRawIntBits(uj7VarM10735i.f35799a)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM10735i.f35800b)) & 4294967295L));
                                        long jM6857u2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6857u((((long) Float.floatToRawIntBits(uj7VarM10735i.f35801c)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM10735i.f35802d)) & 4294967295L));
                                        int i7 = (int) (jM6857u >> 32);
                                        int i8 = (int) (jM6857u2 >> 32);
                                        int i9 = (int) (jM6857u & 4294967295L);
                                        int i10 = (int) (jM6857u2 & 4294967295L);
                                        rectFArr2[i2] = new RectF(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)));
                                    } else {
                                        i2 = i3;
                                    }
                                } else {
                                    i2 = i3;
                                }
                                i3 = i2 + 1;
                                sw8VarM1354v = sw8VarM1354v;
                                i5 = i5;
                                uj7VarM4369g = uj7VarM4369g;
                                i4 = i4;
                            }
                            rectFArr = rectFArr2;
                        } else {
                            rectFArr = null;
                        }
                    } else {
                        rectFArr = null;
                    }
                    if (rectFArr != null) {
                        accessibilityNodeInfo.getExtras().putParcelableArray(str, rectFArr);
                        return;
                    }
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        n38 n38Var = l38.f19052A;
        if (xe5Var.m12112c(n38Var) && bundle != null && z14.m12812k(str, "androidx.compose.ui.semantics.testTag")) {
            Object objM12116g = xe5Var.m12116g(n38Var);
            String str2 = (String) (objM12116g == null ? null : objM12116g);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (z14.m12812k(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, h38Var.f12126f);
            return;
        }
        if (z14.m12812k(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objM12116g2 = xe5Var.m12116g(l38.f19070S);
            k78 k78Var = (k78) (objM12116g2 == null ? null : objM12116g2);
            if (k78Var != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                uj7 uj7VarM9861p = m9861p(h38Var, rect, k78Var);
                float f = uj7VarM9861p.f35800b;
                float f2 = uj7VarM9861p.f35799a;
                cr4 cr4VarMo6028a = k78Var.mo6028a(uj7VarM9861p.m10733g(), te4Var.f33822H, viewTreeObserverOnGlobalLayoutListenerC0429lj.getDensity());
                if (cr4VarMo6028a instanceof iv5) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", m9834G(cr4VarMo6028a, f2, f));
                    return;
                } else if (cr4VarMo6028a instanceof jv5) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", m9834G(cr4VarMo6028a, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", m9835I(cr4VarMo6028a));
                    return;
                } else if (!(cr4VarMo6028a instanceof hv5)) {
                    fr2.m3615n();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", m9836J(cr4VarMo6028a, f2, f));
                    return;
                }
            }
            return;
        }
        if (z14.m12812k(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objM12116g3 = xe5Var.m12116g(l38.f19070S);
            k78 k78Var2 = (k78) (objM12116g3 == null ? null : objM12116g3);
            if (k78Var2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                uj7 uj7VarM9861p2 = m9861p(h38Var, rect2, k78Var2);
                Rect rectM9834G = m9834G(k78Var2.mo6028a(uj7VarM9861p2.m10733g(), te4Var.f33822H, viewTreeObserverOnGlobalLayoutListenerC0429lj.getDensity()), uj7VarM9861p2.f35799a, uj7VarM9861p2.f35800b);
                if (rectM9834G != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectM9834G);
                    return;
                }
                return;
            }
            return;
        }
        if (z14.m12812k(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objM12116g4 = xe5Var.m12116g(l38.f19070S);
            k78 k78Var3 = (k78) (objM12116g4 == null ? null : objM12116g4);
            if (k78Var3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrM9835I = m9835I(k78Var3.mo6028a(m9861p(h38Var, rect3, k78Var3).m10733g(), te4Var.f33822H, viewTreeObserverOnGlobalLayoutListenerC0429lj.getDensity()));
                if (fArrM9835I != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrM9835I);
                    return;
                }
                return;
            }
            return;
        }
        if (z14.m12812k(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objM12116g5 = xe5Var.m12116g(l38.f19070S);
            k78 k78Var4 = (k78) (objM12116g5 == null ? null : objM12116g5);
            if (k78Var4 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                uj7 uj7VarM9861p3 = m9861p(h38Var, rect4, k78Var4);
                Region regionM9836J = m9836J(k78Var4.mo6028a(uj7VarM9861p3.m10733g(), te4Var.f33822H, viewTreeObserverOnGlobalLayoutListenerC0429lj.getDensity()), uj7VarM9861p3.f35799a, uj7VarM9861p3.f35800b);
                if (regionM9836J != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionM9836J);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final Rect m9852f(j38 j38Var) {
        t04 t04Var = j38Var.f15648b;
        return m9849H(t04Var.f33180a, t04Var.f33181b, t04Var.f33182c, t04Var.f33183d);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:13:0x002c, B:22:0x0052, B:25:0x0062, B:27:0x006a, B:29:0x0073, B:34:0x008f, B:37:0x009e, B:39:0x00a7, B:40:0x00aa, B:41:0x00ab, B:18:0x003c, B:21:0x0043, B:30:0x0078, B:32:0x007d, B:33:0x008c), top: B:50:0x0022, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:13:0x002c, B:22:0x0052, B:25:0x0062, B:27:0x006a, B:29:0x0073, B:34:0x008f, B:37:0x009e, B:39:0x00a7, B:40:0x00aa, B:41:0x00ab, B:18:0x003c, B:21:0x0043, B:30:0x0078, B:32:0x007d, B:33:0x008c), top: B:50:0x0022, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[Catch: all -> 0x00a6, LOOP:0: B:31:0x007b->B:32:0x007d, LOOP_END, TryCatch #1 {all -> 0x00a6, blocks: (B:30:0x0078, B:32:0x007d, B:33:0x008c), top: B:52:0x0078, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c4, code lost:
    
        if (p000.C0860x5.m11865s(r7, r0) == r5) goto L43;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c4 -> B:44:0x00c7). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9853g(p000.pn1 r11) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC0689sj.m9853g(pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    /* JADX INFO: renamed from: h */
    public final boolean m9854h(int i, long j, boolean z) {
        n38 n38Var;
        int i2;
        if (!z14.m12812k(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        n04 n04VarM9860n = m9860n();
        if (nq5.m7691c(j, 9205357640488583168L) || (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z) {
            n38Var = l38.f19093w;
        } else {
            if (z) {
                fr2.m3615n();
                return false;
            }
            n38Var = l38.f19092v;
        }
        Object[] objArr = n04VarM9860n.f23083c;
        long[] jArr = n04VarM9860n.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            long j2 = jArr[i3];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((255 & j2) < 128) {
                        j38 j38Var = (j38) objArr[(i3 << 3) + i6];
                        t04 t04Var = j38Var.f15648b;
                        float f = t04Var.f33180a;
                        i2 = i4;
                        float f2 = t04Var.f33181b;
                        float f3 = t04Var.f33182c;
                        float f4 = t04Var.f33183d;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                        if ((fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2) & (fIntBitsToFloat2 < f4)) {
                            Object objM12116g = j38Var.f15647a.f12124d.f3627i.m12116g(n38Var);
                            if (objM12116g == null) {
                                objM12116g = null;
                            }
                            ux7 ux7Var = (ux7) objM12116g;
                            if (ux7Var != null) {
                                w73 w73Var = ux7Var.f36261a;
                                if (i < 0) {
                                    if (((Number) w73Var.mo240b()).floatValue() > 0.0f) {
                                        z2 = true;
                                    }
                                } else if (((Number) w73Var.mo240b()).floatValue() < ((Number) ux7Var.f36262b.mo240b()).floatValue()) {
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        i2 = i4;
                    }
                    j2 >>= i2;
                    i6++;
                    i4 = i2;
                }
                if (i5 != i4) {
                    return z2;
                }
            }
            if (i3 == length) {
                return z2;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9855i() {
        Trace.beginSection("Compose:semantics:sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m9862q()) {
                m9865w(this.f32407l.getSemanticsOwner().m6008a(), this.f32401P);
            }
            Trace.endSection();
            Trace.beginSection("Compose:semantics:sendSemanticsPropertyChangeEvents");
            try {
                m9845C(m9860n());
                Trace.endSection();
                Trace.beginSection("Compose:semantics:updateSemanticsNodesCopyAndPanes");
                try {
                    m9850L();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final AccessibilityEvent m9856j(int i, int i2) {
        j38 j38Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f32407l;
        accessibilityEventObtain.setPackageName(viewTreeObserverOnGlobalLayoutListenerC0429lj.getContext().getPackageName());
        accessibilityEventObtain.setSource(viewTreeObserverOnGlobalLayoutListenerC0429lj, i);
        if (m9862q() && (j38Var = (j38) m9860n().m7396b(i)) != null) {
            h38 h38Var = j38Var.f15647a;
            accessibilityEventObtain.setPassword(h38Var.f12124d.f3627i.m12112c(l38.f19065N));
            Object objM12116g = h38Var.f12124d.f3627i.m12116g(l38.f19085o);
            if (objM12116g == null) {
                objM12116g = null;
            }
            boolean zM12812k = z14.m12812k(objM12116g, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                AbstractC0337j2.m5485l(accessibilityEventObtain, zM12812k);
            }
        }
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: k */
    public final AccessibilityEvent m9857k(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventM9856j = m9856j(i, 8192);
        if (num != null) {
            accessibilityEventM9856j.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventM9856j.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventM9856j.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventM9856j.getText().add(charSequence);
        }
        return accessibilityEventM9856j;
    }

    /* JADX INFO: renamed from: l */
    public final int m9858l(h38 h38Var) {
        c38 c38Var = h38Var.f12124d;
        if (!c38Var.f3627i.m12112c(l38.f19071a)) {
            n38 n38Var = l38.f19059H;
            if (c38Var.f3627i.m12112c(n38Var)) {
                return (int) (((dx8) c38Var.m1517f(n38Var)).f6870a & 4294967295L);
            }
        }
        return this.f32387B;
    }

    /* JADX INFO: renamed from: m */
    public final int m9859m(h38 h38Var) {
        c38 c38Var = h38Var.f12124d;
        if (!c38Var.f3627i.m12112c(l38.f19071a)) {
            n38 n38Var = l38.f19059H;
            if (c38Var.f3627i.m12112c(n38Var)) {
                return (int) (((dx8) c38Var.m1517f(n38Var)).f6870a >> 32);
            }
        }
        return this.f32387B;
    }

    /* JADX INFO: renamed from: n */
    public final n04 m9860n() {
        if (this.f32391F) {
            this.f32391F = false;
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f32407l;
            this.f32393H = C0860x5.m11867u(viewTreeObserverOnGlobalLayoutListenerC0429lj.getSemanticsOwner(), new C0856x1((byte) 25));
            if (m9862q()) {
                ce5 ce5Var = this.f32393H;
                Resources resources = viewTreeObserverOnGlobalLayoutListenerC0429lj.getContext().getResources();
                ae5 ae5Var = this.f32395J;
                ae5Var.m259a();
                ae5 ae5Var2 = this.f32396K;
                ae5Var2.m259a();
                j38 j38Var = (j38) ce5Var.m7396b(-1);
                h38 h38Var = j38Var != null ? j38Var.f15647a : null;
                h38Var.getClass();
                ArrayList arrayListM8309b = p38.m8309b(h38Var, new m41(ce5Var, (byte) 10), new m41(resources, (byte) 11), zl5.m13004D(h38Var));
                int i = 1;
                int size = arrayListM8309b.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((h38) arrayListM8309b.get(i - 1)).f12126f;
                        int i3 = ((h38) arrayListM8309b.get(i)).f12126f;
                        ae5Var.m264f(i2, i3);
                        ae5Var2.m264f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.f32393H;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.f32412q = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.f32412q = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.f32410o;
        if (accessibilityManager.isEnabled()) {
            this.f32412q = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.f32407l.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.f32404S);
        AccessibilityManager accessibilityManager = this.f32410o;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[LOOP:0: B:4:0x0016->B:35:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0077 A[EDGE_INSN: B:46:0x0077->B:36:0x0077 BREAK  A[LOOP:0: B:4:0x0016->B:35:0x0074], SYNTHETIC] */
    /* JADX INFO: renamed from: p */
    public final uj7 m9861p(h38 h38Var, Rect rect, k78 k78Var) {
        C0652rj c0652rj = new C0652rj(k78Var);
        te4 te4Var = h38Var.f12123c;
        nb5 nb5Var = (nb5) te4Var.f33828N.f13144g;
        j32 j32Var = null;
        if ((nb5Var.f23504l & 8) != 0) {
            loop0: while (nb5Var != null) {
                if ((nb5Var.f23503k & 8) == 0) {
                    if ((nb5Var.f23504l & 8) != 0) {
                        break;
                        break;
                    }
                    nb5Var = nb5Var.f23506n;
                } else {
                    nb5 nb5VarM11348K = nb5Var;
                    kf5 kf5Var = null;
                    while (nb5VarM11348K != null) {
                        if (nb5VarM11348K instanceof f38) {
                            ((f38) nb5VarM11348K).mo519T0(c0652rj);
                            if (c0652rj.f30625i) {
                                j32Var = nb5VarM11348K;
                                break loop0;
                            }
                        } else if ((nb5VarM11348K.f23503k & 8) != 0 && (nb5VarM11348K instanceof k32)) {
                            int i = 0;
                            for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                if ((nb5Var2.f23503k & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nb5VarM11348K = nb5Var2;
                                    } else {
                                        if (kf5Var == null) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (nb5VarM11348K != null) {
                                            kf5Var.m6248b(nb5VarM11348K);
                                            nb5VarM11348K = null;
                                        }
                                        kf5Var.m6248b(nb5Var2);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        nb5VarM11348K = C0823w5.m11348K(kf5Var);
                    }
                    if ((nb5Var.f23504l & 8) != 0) {
                        break;
                    }
                    nb5Var = nb5Var.f23506n;
                }
            }
        }
        j32 j32Var2 = (f38) j32Var;
        if (j32Var2 == null || !((nb5) j32Var2).f23501i.f23514v) {
            return C0863x8.m11972s((im5) te4Var.f33828N.f13142e, false);
        }
        im5 im5VarM11354Q = C0823w5.m11354Q(j32Var2);
        uj7 uj7VarMo635N = C0863x8.m11930E(im5VarM11354Q).mo635N(im5VarM11354Q, false);
        Rect rectM9849H = m9849H(uj7VarMo635N.f35799a, uj7VarMo635N.f35800b, uj7VarMo635N.f35801c, uj7VarMo635N.f35802d);
        float f = rectM9849H.left - rect.left;
        float f2 = rectM9849H.top - rect.top;
        return new uj7(f, f2, rectM9849H.width() + f, rectM9849H.height() + f2);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m9862q() {
        AccessibilityManager accessibilityManager = this.f32410o;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.f32412q;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.f32412q = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX INFO: renamed from: r */
    public final void m9863r(te4 te4Var) {
        if (this.f32389D.add(te4Var)) {
            this.f32390E.mo3253d(dc9.f5870a);
        }
    }

    /* JADX INFO: renamed from: v */
    public final int m9864v(int i) {
        if (i == this.f32407l.getSemanticsOwner().m6008a().f12126f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public final void m9865w(h38 h38Var, i38 i38Var) {
        int[] iArr = w04.f37897a;
        de5 de5Var = new de5();
        List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
        te4 te4Var = h38Var.f12123c;
        int size = listM4371i.size();
        for (int i = 0; i < size; i++) {
            h38 h38Var2 = (h38) listM4371i.get(i);
            n04 n04VarM9860n = m9860n();
            int i2 = h38Var2.f12126f;
            if (n04VarM9860n.m7395a(i2)) {
                if (!i38Var.f13698b.m2347c(i2)) {
                    m9863r(te4Var);
                    return;
                }
                de5Var.m2345a(i2);
            }
        }
        de5 de5Var2 = i38Var.f13698b;
        int[] iArr2 = de5Var2.f5946b;
        long[] jArr = de5Var2.f5945a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !de5Var.m2347c(iArr2[(i3 << 3) + i5])) {
                            m9863r(te4Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listM4371i2 = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
        int size2 = listM4371i2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            h38 h38Var3 = (h38) listM4371i2.get(i6);
            i38 i38Var2 = (i38) this.f32400O.m7396b(h38Var3.f12126f);
            if (i38Var2 != null && m9860n().m7395a(h38Var3.f12126f)) {
                m9865w(h38Var3, i38Var2);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m9866x(AccessibilityEvent accessibilityEvent) {
        if (!m9862q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f32418w = true;
        }
        try {
            return ((Boolean) this.f32409n.mo37c(accessibilityEvent)).booleanValue();
        } finally {
            this.f32418w = false;
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m9867y(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !m9862q()) {
            return false;
        }
        AccessibilityEvent accessibilityEventM9856j = m9856j(i, i2);
        if (num != null) {
            accessibilityEventM9856j.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventM9856j.setContentDescription(rp4.m9372a(list, ",", null, 62));
        }
        return m9866x(accessibilityEventM9856j);
    }
}
