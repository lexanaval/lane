package p000;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.skiy.lane.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w23 {

    /* JADX INFO: renamed from: A */
    public final q23 f37987A;

    /* JADX INFO: renamed from: B */
    public final C0769up f37988B;

    /* JADX INFO: renamed from: C */
    public C0086c9 f37989C;

    /* JADX INFO: renamed from: D */
    public C0086c9 f37990D;

    /* JADX INFO: renamed from: E */
    public C0086c9 f37991E;

    /* JADX INFO: renamed from: F */
    public ArrayDeque f37992F;

    /* JADX INFO: renamed from: G */
    public boolean f37993G;

    /* JADX INFO: renamed from: H */
    public boolean f37994H;

    /* JADX INFO: renamed from: I */
    public boolean f37995I;

    /* JADX INFO: renamed from: J */
    public boolean f37996J;

    /* JADX INFO: renamed from: K */
    public boolean f37997K;

    /* JADX INFO: renamed from: L */
    public ArrayList f37998L;

    /* JADX INFO: renamed from: M */
    public ArrayList f37999M;

    /* JADX INFO: renamed from: N */
    public ArrayList f38000N;

    /* JADX INFO: renamed from: O */
    public z23 f38001O;

    /* JADX INFO: renamed from: P */
    public final RunnableC0318ij f38002P;

    /* JADX INFO: renamed from: b */
    public boolean f38004b;

    /* JADX INFO: renamed from: e */
    public ArrayList f38007e;

    /* JADX INFO: renamed from: g */
    public ur5 f38009g;

    /* JADX INFO: renamed from: n */
    public final ArrayList f38016n;

    /* JADX INFO: renamed from: o */
    public final ep3 f38017o;

    /* JADX INFO: renamed from: p */
    public final CopyOnWriteArrayList f38018p;

    /* JADX INFO: renamed from: q */
    public final o23 f38019q;

    /* JADX INFO: renamed from: r */
    public final o23 f38020r;

    /* JADX INFO: renamed from: s */
    public final o23 f38021s;

    /* JADX INFO: renamed from: t */
    public final o23 f38022t;

    /* JADX INFO: renamed from: u */
    public final p23 f38023u;

    /* JADX INFO: renamed from: v */
    public int f38024v;

    /* JADX INFO: renamed from: w */
    public l23 f38025w;

    /* JADX INFO: renamed from: x */
    public e65 f38026x;

    /* JADX INFO: renamed from: y */
    public j23 f38027y;

    /* JADX INFO: renamed from: z */
    public j23 f38028z;

    /* JADX INFO: renamed from: a */
    public final ArrayList f38003a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final s58 f38005c = new s58((byte) 12);

    /* JADX INFO: renamed from: d */
    public ArrayList f38006d = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final n23 f38008f = new n23(this);

    /* JADX INFO: renamed from: h */
    public ei0 f38010h = null;

    /* JADX INFO: renamed from: i */
    public boolean f38011i = false;

    /* JADX INFO: renamed from: j */
    public final wh0 f38012j = new wh0(this, (byte) 1);

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f38013k = new AtomicInteger();

    /* JADX INFO: renamed from: l */
    public final Map f38014l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m */
    public final Map f38015m = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [o23] */
    /* JADX WARN: Type inference failed for: r0v17, types: [o23] */
    /* JADX WARN: Type inference failed for: r0v18, types: [o23] */
    /* JADX WARN: Type inference failed for: r0v19, types: [o23] */
    public w23() {
        Collections.synchronizedMap(new HashMap());
        this.f38016n = new ArrayList();
        this.f38017o = new ep3(this);
        this.f38018p = new CopyOnWriteArrayList();
        final byte b = 0;
        this.f38019q = new ul1(this) { // from class: o23

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ w23 f24727b;

            {
                this.f24727b = this;
            }

            @Override // p000.ul1
            public final void accept(Object obj) {
                byte b2 = b;
                w23 w23Var = this.f24727b;
                switch (b2) {
                    case 0:
                        if (w23Var.m11273L()) {
                            w23Var.m11298i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (w23Var.m11273L() && num.intValue() == 80) {
                            w23Var.m11302m(false);
                            break;
                        }
                        break;
                    case 2:
                        rd5 rd5Var = (rd5) obj;
                        if (w23Var.m11273L()) {
                            boolean z = rd5Var.f30329a;
                            w23Var.m11303n(false);
                        }
                        break;
                    default:
                        y26 y26Var = (y26) obj;
                        if (w23Var.m11273L()) {
                            boolean z2 = y26Var.f41217a;
                            w23Var.m11308s(false);
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.f38020r = new ul1(this) { // from class: o23

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ w23 f24727b;

            {
                this.f24727b = this;
            }

            @Override // p000.ul1
            public final void accept(Object obj) {
                byte b3 = b2;
                w23 w23Var = this.f24727b;
                switch (b3) {
                    case 0:
                        if (w23Var.m11273L()) {
                            w23Var.m11298i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (w23Var.m11273L() && num.intValue() == 80) {
                            w23Var.m11302m(false);
                            break;
                        }
                        break;
                    case 2:
                        rd5 rd5Var = (rd5) obj;
                        if (w23Var.m11273L()) {
                            boolean z = rd5Var.f30329a;
                            w23Var.m11303n(false);
                        }
                        break;
                    default:
                        y26 y26Var = (y26) obj;
                        if (w23Var.m11273L()) {
                            boolean z2 = y26Var.f41217a;
                            w23Var.m11308s(false);
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.f38021s = new ul1(this) { // from class: o23

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ w23 f24727b;

            {
                this.f24727b = this;
            }

            @Override // p000.ul1
            public final void accept(Object obj) {
                byte b4 = b3;
                w23 w23Var = this.f24727b;
                switch (b4) {
                    case 0:
                        if (w23Var.m11273L()) {
                            w23Var.m11298i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (w23Var.m11273L() && num.intValue() == 80) {
                            w23Var.m11302m(false);
                            break;
                        }
                        break;
                    case 2:
                        rd5 rd5Var = (rd5) obj;
                        if (w23Var.m11273L()) {
                            boolean z = rd5Var.f30329a;
                            w23Var.m11303n(false);
                        }
                        break;
                    default:
                        y26 y26Var = (y26) obj;
                        if (w23Var.m11273L()) {
                            boolean z2 = y26Var.f41217a;
                            w23Var.m11308s(false);
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.f38022t = new ul1(this) { // from class: o23

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ w23 f24727b;

            {
                this.f24727b = this;
            }

            @Override // p000.ul1
            public final void accept(Object obj) {
                byte b5 = b4;
                w23 w23Var = this.f24727b;
                switch (b5) {
                    case 0:
                        if (w23Var.m11273L()) {
                            w23Var.m11298i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (w23Var.m11273L() && num.intValue() == 80) {
                            w23Var.m11302m(false);
                            break;
                        }
                        break;
                    case 2:
                        rd5 rd5Var = (rd5) obj;
                        if (w23Var.m11273L()) {
                            boolean z = rd5Var.f30329a;
                            w23Var.m11303n(false);
                        }
                        break;
                    default:
                        y26 y26Var = (y26) obj;
                        if (w23Var.m11273L()) {
                            boolean z2 = y26Var.f41217a;
                            w23Var.m11308s(false);
                        }
                        break;
                }
            }
        };
        this.f38023u = new p23(this);
        this.f38024v = -1;
        this.f37987A = new q23(this);
        this.f37988B = new C0769up((byte) 16);
        this.f37992F = new ArrayDeque();
        this.f38002P = new RunnableC0318ij(this, (byte) 5);
    }

    /* JADX INFO: renamed from: E */
    public static HashSet m11259E(ei0 ei0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < ei0Var.f7707a.size(); i++) {
            j23 j23Var = ((g33) ei0Var.f7707a.get(i)).f10434b;
            if (j23Var != null && ei0Var.f7713g) {
                hashSet.add(j23Var);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m11260J(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m11261K(j23 j23Var) {
        ArrayList arrayListM9602J = j23Var.f15566D.f38005c.m9602J();
        int size = arrayListM9602J.size();
        boolean zM11261K = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListM9602J.get(i);
            i++;
            j23 j23Var2 = (j23) obj;
            if (j23Var2 != null) {
                zM11261K = m11261K(j23Var2);
            }
            if (zM11261K) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m11262M(j23 j23Var) {
        if (j23Var == null) {
            return true;
        }
        if (j23Var.f15574L) {
            return j23Var.f15564B == null || m11262M(j23Var.f15567E);
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m11263N(j23 j23Var) {
        if (j23Var == null) {
            return true;
        }
        w23 w23Var = j23Var.f15564B;
        return j23Var == w23Var.f38028z && m11263N(w23Var.f38027y);
    }

    /* JADX INFO: renamed from: b0 */
    public static void m11264b0(j23 j23Var) {
        if (m11260J(2)) {
            Log.v("FragmentManager", "show: " + j23Var);
        }
        if (j23Var.f15571I) {
            j23Var.f15571I = false;
            j23Var.f15580R = !j23Var.f15580R;
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m11265A(boolean z) {
        boolean zMo2907a;
        ei0 ei0Var;
        m11315z(z);
        if (!this.f38011i && (ei0Var = this.f38010h) != null) {
            ei0Var.f7724r = false;
            ei0Var.m2910d();
            if (m11260J(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f38010h + " as part of execPendingActions for actions " + this.f38003a);
            }
            this.f38010h.m2911e(false, false);
            this.f38003a.add(0, this.f38010h);
            ArrayList arrayList = this.f38010h.f7707a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j23 j23Var = ((g33) obj).f10434b;
                if (j23Var != null) {
                    j23Var.f15601u = false;
                }
            }
            this.f38010h = null;
        }
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.f37998L;
            ArrayList arrayList3 = this.f37999M;
            synchronized (this.f38003a) {
                if (this.f38003a.isEmpty()) {
                    zMo2907a = false;
                } else {
                    try {
                        int size2 = this.f38003a.size();
                        zMo2907a = false;
                        for (int i2 = 0; i2 < size2; i2++) {
                            zMo2907a |= ((t23) this.f38003a.get(i2)).mo2907a(arrayList2, arrayList3);
                        }
                        this.f38003a.clear();
                        this.f38025w.f18991x.removeCallbacks(this.f38002P);
                    } catch (Throwable th) {
                        this.f38003a.clear();
                        this.f38025w.f18991x.removeCallbacks(this.f38002P);
                        throw th;
                    }
                }
            }
            if (!zMo2907a) {
                m11294e0();
                m11311v();
                ((HashMap) this.f38005c.f31636k).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.f38004b = true;
            try {
                m11279T(this.f37998L, this.f37999M);
                m11291d();
            } catch (Throwable th2) {
                m11291d();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0215 A[PHI: r15
  0x0215: PHI (r15v22 char) = (r15v21 char), (r15v24 char) binds: [B:100:0x0202, B:104:0x020c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0162  */
    /* JADX WARN: Code duplicated, block: B:64:0x0168  */
    /* JADX INFO: renamed from: B */
    public final void m11266B(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        s58 s58Var = this.f38005c;
        ArrayList arrayList3 = this.f38016n;
        boolean z4 = ((ei0) arrayList.get(i)).f7721o;
        ArrayList arrayList4 = this.f38000N;
        if (arrayList4 == null) {
            this.f38000N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.f38000N.addAll(s58Var.m9603K());
        j23 j23Var = this.f38028z;
        int i5 = i;
        boolean z5 = false;
        while (i5 < i2) {
            ei0 ei0Var = (ei0) arrayList.get(i5);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i5)).booleanValue();
            ArrayList arrayList5 = this.f38000N;
            if (zBooleanValue) {
                z = z4;
                i3 = i5;
                z2 = z5;
                int i6 = 1;
                ArrayList arrayList6 = ei0Var.f7707a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    g33 g33Var = (g33) arrayList6.get(size);
                    int i7 = g33Var.f10433a;
                    if (i7 == i6) {
                        arrayList5.remove(g33Var.f10434b);
                    } else if (i7 != 3) {
                        switch (i7) {
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                arrayList5.add(g33Var.f10434b);
                                break;
                            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                arrayList5.remove(g33Var.f10434b);
                                break;
                            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                                j23Var = null;
                                break;
                            case 9:
                                j23Var = g33Var.f10434b;
                                break;
                            case 10:
                                g33Var.f10441i = g33Var.f10440h;
                                break;
                        }
                    } else {
                        arrayList5.add(g33Var.f10434b);
                    }
                    size--;
                    i6 = 1;
                }
            } else {
                ArrayList arrayList7 = ei0Var.f7707a;
                int i8 = 0;
                while (i8 < arrayList7.size()) {
                    g33 g33Var2 = (g33) arrayList7.get(i8);
                    boolean z6 = z4;
                    int i9 = g33Var2.f10433a;
                    int i10 = i5;
                    int i11 = 1;
                    if (i9 == 1) {
                        z3 = z5;
                        arrayList5.add(g33Var2.f10434b);
                    } else if (i9 != 2) {
                        if (i9 == 3 || i9 == 6) {
                            z3 = z5;
                            arrayList5.remove(g33Var2.f10434b);
                            j23 j23Var2 = g33Var2.f10434b;
                            if (j23Var2 == j23Var) {
                                arrayList7.add(i8, new g33(9, j23Var2));
                                i8++;
                                j23Var = null;
                            }
                        } else if (i9 == 7) {
                            i11 = 1;
                            z3 = z5;
                            arrayList5.add(g33Var2.f10434b);
                        } else if (i9 != 8) {
                            z3 = z5;
                        } else {
                            z3 = z5;
                            arrayList7.add(i8, new g33(9, j23Var, 0));
                            g33Var2.f10435c = true;
                            i8++;
                            j23Var = g33Var2.f10434b;
                        }
                        i11 = 1;
                    } else {
                        z3 = z5;
                        j23 j23Var3 = g33Var2.f10434b;
                        int i12 = j23Var3.f15569G;
                        int size2 = arrayList5.size() - 1;
                        boolean z7 = false;
                        while (size2 >= 0) {
                            int i13 = size2;
                            j23 j23Var4 = (j23) arrayList5.get(size2);
                            if (j23Var4.f15569G != i12) {
                                i12 = i12;
                            } else if (j23Var4 == j23Var3) {
                                i12 = i12;
                                z7 = true;
                            } else {
                                if (j23Var4 == j23Var) {
                                    arrayList7.add(i8, new g33(9, j23Var4, 0));
                                    i8++;
                                    i4 = 0;
                                    j23Var = null;
                                } else {
                                    i4 = 0;
                                }
                                g33 g33Var3 = new g33(3, j23Var4, i4);
                                g33Var3.f10436d = g33Var2.f10436d;
                                g33Var3.f10438f = g33Var2.f10438f;
                                g33Var3.f10437e = g33Var2.f10437e;
                                g33Var3.f10439g = g33Var2.f10439g;
                                arrayList7.add(i8, g33Var3);
                                arrayList5.remove(j23Var4);
                                i8++;
                                j23Var = j23Var;
                            }
                            size2 = i13 - 1;
                            i12 = i12;
                        }
                        i11 = 1;
                        if (z7) {
                            arrayList7.remove(i8);
                            i8--;
                        } else {
                            g33Var2.f10433a = 1;
                            g33Var2.f10435c = true;
                            arrayList5.add(j23Var3);
                        }
                    }
                    i8 += i11;
                    z4 = z6;
                    i5 = i10;
                    z5 = z3;
                }
                z = z4;
                i3 = i5;
                z2 = z5;
            }
            z5 = z2 || ei0Var.f7713g;
            i5 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.f38000N.clear();
        if (!z8 && this.f38024v >= 1) {
            for (int i14 = i; i14 < i2; i14++) {
                ArrayList arrayList8 = ((ei0) arrayList.get(i14)).f7707a;
                int size3 = arrayList8.size();
                int i15 = 0;
                while (i15 < size3) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    j23 j23Var5 = ((g33) obj).f10434b;
                    if (j23Var5 != null && j23Var5.f15564B != null) {
                        s58Var.m9608Q(m11296g(j23Var5));
                    }
                }
            }
        }
        String str = "Unknown cmd: ";
        int i16 = i;
        while (i16 < i2) {
            ei0 ei0Var2 = (ei0) arrayList.get(i16);
            if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                ei0Var2.m2909c(-1);
                w23 w23Var = ei0Var2.f7723q;
                ArrayList arrayList9 = ei0Var2.f7707a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    g33 g33Var4 = (g33) arrayList9.get(size4);
                    j23 j23Var6 = g33Var4.f10434b;
                    if (j23Var6 != null) {
                        if (j23Var6.f15579Q != null) {
                            j23Var6.m5488d().f13645a = z10;
                        }
                        int i17 = ei0Var2.f7712f;
                        char c = 8194;
                        char c2 = 4097;
                        if (i17 != 4097) {
                            if (i17 != 8194) {
                                c = 4100;
                                if (i17 != 8197) {
                                    c2 = 4099;
                                    if (i17 != 4099) {
                                        c = i17 != 4100 ? (char) 0 : (char) 8197;
                                    } else {
                                        c = c2;
                                    }
                                }
                            } else {
                                c = c2;
                            }
                        }
                        if (j23Var6.f15579Q != null || c != 0) {
                            j23Var6.m5488d();
                            j23Var6.f15579Q.getClass();
                        }
                        j23Var6.m5488d();
                        j23Var6.f15579Q.getClass();
                    }
                    switch (g33Var4.f10433a) {
                        case 1:
                            j23Var6.m5498z(g33Var4.f10436d, g33Var4.f10437e, g33Var4.f10438f, g33Var4.f10439g);
                            z10 = true;
                            w23Var.m11283X(j23Var6, true);
                            w23Var.m11278S(j23Var6);
                            break;
                        case 2:
                        default:
                            throw new IllegalArgumentException(str + g33Var4.f10433a);
                        case 3:
                            j23Var6.m5498z(g33Var4.f10436d, g33Var4.f10437e, g33Var4.f10438f, g33Var4.f10439g);
                            w23Var.m11286a(j23Var6);
                            z10 = true;
                            break;
                        case 4:
                            j23Var6.m5498z(g33Var4.f10436d, g33Var4.f10437e, g33Var4.f10438f, g33Var4.f10439g);
                            m11264b0(j23Var6);
                            z10 = true;
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            j23Var6.m5498z(g33Var4.f10436d, g33Var4.f10437e, g33Var4.f10438f, g33Var4.f10439g);
                            w23Var.m11283X(j23Var6, true);
                            w23Var.m11272I(j23Var6);
                            z10 = true;
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            j23Var6.m5498z(g33Var4.f10436d, g33Var4.f10437e, g33Var4.f10438f, g33Var4.f10439g);
                            w23Var.m11289c(j23Var6);
                            z10 = true;
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            j23Var6.m5498z(g33Var4.f10436d, g33Var4.f10437e, g33Var4.f10438f, g33Var4.f10439g);
                            w23Var.m11283X(j23Var6, true);
                            w23Var.m11297h(j23Var6);
                            z10 = true;
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            w23Var.m11285Z(null);
                            z10 = true;
                            break;
                        case 9:
                            w23Var.m11285Z(j23Var6);
                            z10 = true;
                            break;
                        case 10:
                            g33Var4.f10441i = j23Var6.f15583U;
                            w23Var.m11284Y(j23Var6, g33Var4.f10440h);
                            z10 = true;
                            break;
                    }
                }
            } else {
                ei0Var2.m2909c(1);
                w23 w23Var2 = ei0Var2.f7723q;
                ArrayList arrayList10 = ei0Var2.f7707a;
                int size5 = arrayList10.size();
                int i18 = 0;
                while (i18 < size5) {
                    g33 g33Var5 = (g33) arrayList10.get(i18);
                    j23 j23Var7 = g33Var5.f10434b;
                    if (j23Var7 != null) {
                        if (j23Var7.f15579Q != null) {
                            j23Var7.m5488d().f13645a = false;
                        }
                        int i19 = ei0Var2.f7712f;
                        if (j23Var7.f15579Q != null || i19 != 0) {
                            j23Var7.m5488d();
                            j23Var7.f15579Q.getClass();
                        }
                        j23Var7.m5488d();
                        j23Var7.f15579Q.getClass();
                    }
                    switch (g33Var5.f10433a) {
                        case 1:
                            j23Var7.m5498z(g33Var5.f10436d, g33Var5.f10437e, g33Var5.f10438f, g33Var5.f10439g);
                            w23Var2.m11283X(j23Var7, false);
                            w23Var2.m11286a(j23Var7);
                            i18++;
                            str = str;
                            break;
                        case 2:
                        default:
                            throw new IllegalArgumentException(str + g33Var5.f10433a);
                        case 3:
                            j23Var7.m5498z(g33Var5.f10436d, g33Var5.f10437e, g33Var5.f10438f, g33Var5.f10439g);
                            w23Var2.m11278S(j23Var7);
                            i18++;
                            str = str;
                            break;
                        case 4:
                            j23Var7.m5498z(g33Var5.f10436d, g33Var5.f10437e, g33Var5.f10438f, g33Var5.f10439g);
                            w23Var2.m11272I(j23Var7);
                            i18++;
                            str = str;
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            j23Var7.m5498z(g33Var5.f10436d, g33Var5.f10437e, g33Var5.f10438f, g33Var5.f10439g);
                            w23Var2.m11283X(j23Var7, false);
                            m11264b0(j23Var7);
                            i18++;
                            str = str;
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            j23Var7.m5498z(g33Var5.f10436d, g33Var5.f10437e, g33Var5.f10438f, g33Var5.f10439g);
                            w23Var2.m11297h(j23Var7);
                            i18++;
                            str = str;
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            j23Var7.m5498z(g33Var5.f10436d, g33Var5.f10437e, g33Var5.f10438f, g33Var5.f10439g);
                            w23Var2.m11283X(j23Var7, false);
                            w23Var2.m11289c(j23Var7);
                            i18++;
                            str = str;
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            w23Var2.m11285Z(j23Var7);
                            i18++;
                            str = str;
                            break;
                        case 9:
                            w23Var2.m11285Z(null);
                            i18++;
                            str = str;
                            break;
                        case 10:
                            g33Var5.f10440h = j23Var7.f15583U;
                            w23Var2.m11284Y(j23Var7, g33Var5.f10441i);
                            i18++;
                            str = str;
                            break;
                    }
                }
            }
            i16++;
            str = str;
        }
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        if (z9 && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size6 = arrayList.size();
            int i20 = 0;
            while (i20 < size6) {
                Object obj2 = arrayList.get(i20);
                i20++;
                linkedHashSet.addAll(m11259E((ei0) obj2));
            }
            if (this.f38010h == null) {
                int size7 = arrayList3.size();
                int i21 = 0;
                while (i21 < size7) {
                    Object obj3 = arrayList3.get(i21);
                    i21++;
                    if (obj3 != null) {
                        px7.m8567c();
                        return;
                    }
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw null;
                    }
                }
                int size8 = arrayList3.size();
                int i22 = 0;
                while (i22 < size8) {
                    Object obj4 = arrayList3.get(i22);
                    i22++;
                    if (obj4 != null) {
                        px7.m8567c();
                        return;
                    }
                    Iterator it2 = linkedHashSet.iterator();
                    if (it2.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i23 = i; i23 < i2; i23++) {
            ei0 ei0Var3 = (ei0) arrayList.get(i23);
            if (zBooleanValue2) {
                for (int size9 = ei0Var3.f7707a.size() - 1; size9 >= 0; size9--) {
                    j23 j23Var8 = ((g33) ei0Var3.f7707a.get(size9)).f10434b;
                    if (j23Var8 != null) {
                        m11296g(j23Var8).m2207j();
                    }
                }
            } else {
                ArrayList arrayList11 = ei0Var3.f7707a;
                int size10 = arrayList11.size();
                int i24 = 0;
                while (i24 < size10) {
                    Object obj5 = arrayList11.get(i24);
                    i24++;
                    j23 j23Var9 = ((g33) obj5).f10434b;
                    if (j23Var9 != null) {
                        m11296g(j23Var9).m2207j();
                    }
                }
            }
        }
        m11274O(this.f38024v, true);
        int i25 = i;
        for (l22 l22Var : m11295f(arrayList, i25, i2)) {
            l22Var.f18988e = zBooleanValue2;
            synchronized (l22Var.f18985b) {
                l22Var.m6503e();
                ArrayList arrayList12 = l22Var.f18985b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    throw null;
                }
            }
            if (l22Var.f18984a.isAttachedToWindow()) {
                synchronized (l22Var.f18985b) {
                    ArrayList arrayList13 = new ArrayList(l22Var.f18986c);
                    l22Var.f18986c.clear();
                    int size11 = arrayList13.size();
                    int i26 = 0;
                    while (i26 < size11) {
                        Object obj6 = arrayList13.get(i26);
                        i26++;
                        mf8 mf8Var = (mf8) obj6;
                        if (!l22Var.f18985b.isEmpty()) {
                            throw null;
                        }
                        mf8Var.getClass();
                    }
                    int size12 = arrayList13.size();
                    int i27 = 0;
                    while (i27 < size12) {
                        Object obj7 = arrayList13.get(i27);
                        i27++;
                        mf8 mf8Var2 = (mf8) obj7;
                        if (l22Var.f18987d) {
                            if (m11260J(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + mf8Var2);
                            }
                            mf8Var2.m7172b();
                            throw null;
                        }
                        if (m11260J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + mf8Var2);
                        }
                        mf8Var2.m7171a(l22Var.f18984a);
                        l22Var.f18987d = false;
                        l22Var.f18986c.add(mf8Var2);
                    }
                    if (!l22Var.f18985b.isEmpty()) {
                        l22Var.m6503e();
                        ArrayList arrayList14 = new ArrayList(l22Var.f18985b);
                        if (!arrayList14.isEmpty()) {
                            l22Var.f18985b.clear();
                            l22Var.f18986c.addAll(arrayList14);
                            if (m11260J(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                            }
                            l22Var.m6500a(arrayList14, l22Var.f18988e);
                            throw null;
                        }
                    }
                }
            } else {
                l22Var.m6501b();
                l22Var.f18988e = false;
            }
        }
        while (i25 < i2) {
            ei0 ei0Var4 = (ei0) arrayList.get(i25);
            if (((Boolean) arrayList2.get(i25)).booleanValue() && ei0Var4.f7725s >= 0) {
                ei0Var4.f7725s = -1;
            }
            if (ei0Var4.f7722p != null) {
                for (int i28 = 0; i28 < ei0Var4.f7722p.size(); i28++) {
                    ((Runnable) ei0Var4.f7722p.get(i28)).run();
                }
                ei0Var4.f7722p = null;
            }
            i25++;
        }
        if (!z9 || arrayList3.size() <= 0) {
            return;
        }
        arrayList3.get(0).getClass();
        px7.m8567c();
    }

    /* JADX INFO: renamed from: C */
    public final j23 m11267C(int i) {
        s58 s58Var = this.f38005c;
        ArrayList arrayList = (ArrayList) s58Var.f31635j;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j23 j23Var = (j23) arrayList.get(size);
            if (j23Var != null && j23Var.f15568F == i) {
                return j23Var;
            }
        }
        for (d33 d33Var : ((HashMap) s58Var.f31636k).values()) {
            if (d33Var != null) {
                j23 j23Var2 = d33Var.f5427c;
                if (j23Var2.f15568F == i) {
                    return j23Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final void m11268D() {
        Iterator it = m11293e().iterator();
        while (it.hasNext()) {
            ((l22) it.next()).getClass();
        }
    }

    /* JADX INFO: renamed from: F */
    public final ViewGroup m11269F(j23 j23Var) {
        ViewGroup viewGroup = j23Var.f15576N;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (j23Var.f15569G <= 0 || !this.f38026x.mo2803J()) {
            return null;
        }
        View viewMo2802I = this.f38026x.mo2802I(j23Var.f15569G);
        if (viewMo2802I instanceof ViewGroup) {
            return (ViewGroup) viewMo2802I;
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final q23 m11270G() {
        j23 j23Var = this.f38027y;
        return j23Var != null ? j23Var.f15564B.m11270G() : this.f37987A;
    }

    /* JADX INFO: renamed from: H */
    public final C0769up m11271H() {
        j23 j23Var = this.f38027y;
        return j23Var != null ? j23Var.f15564B.m11271H() : this.f37988B;
    }

    /* JADX INFO: renamed from: I */
    public final void m11272I(j23 j23Var) {
        if (m11260J(2)) {
            Log.v("FragmentManager", "hide: " + j23Var);
        }
        if (j23Var.f15571I) {
            return;
        }
        j23Var.f15571I = true;
        j23Var.f15580R = !j23Var.f15580R;
        m11287a0(j23Var);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m11273L() {
        j23 j23Var = this.f38027y;
        if (j23Var != null) {
            return j23Var.f15565C != null && j23Var.f15599s && j23Var.m5491j().m11273L();
        }
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final void m11274O(int i, boolean z) {
        l23 l23Var;
        if (this.f38025w == null && i != -1) {
            fr2.m3619r("No activity");
            return;
        }
        if (z || i != this.f38024v) {
            this.f38024v = i;
            s58 s58Var = this.f38005c;
            HashMap map = (HashMap) s58Var.f31636k;
            ArrayList arrayList = (ArrayList) s58Var.f31635j;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                d33 d33Var = (d33) map.get(((j23) obj).f15593m);
                if (d33Var != null) {
                    d33Var.m2207j();
                }
            }
            for (d33 d33Var2 : map.values()) {
                if (d33Var2 != null) {
                    d33Var2.m2207j();
                    j23 j23Var = d33Var2.f5427c;
                    if (j23Var.f15600t && !j23Var.m5495n()) {
                        s58Var.m9609R(d33Var2);
                    }
                }
            }
            m11290c0();
            if (this.f37993G && (l23Var = this.f38025w) != null && this.f38024v == 7) {
                l23Var.f18993z.invalidateOptionsMenu();
                this.f37993G = false;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m11275P() {
        if (this.f38025w != null) {
            this.f37994H = false;
            this.f37995I = false;
            this.f38001O.f42739g = false;
            for (j23 j23Var : this.f38005c.m9603K()) {
                if (j23Var != null) {
                    j23Var.f15566D.m11275P();
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m11276Q() {
        m11265A(false);
        m11315z(true);
        j23 j23Var = this.f38028z;
        if (j23Var != null && j23Var.m5489h().m11276Q()) {
            return true;
        }
        boolean zM11277R = m11277R(this.f37998L, this.f37999M, -1, 0);
        if (zM11277R) {
            this.f38004b = true;
            try {
                m11279T(this.f37998L, this.f37999M);
                m11291d();
            } catch (Throwable th) {
                m11291d();
                throw th;
            }
        }
        m11294e0();
        m11311v();
        ((HashMap) this.f38005c.f31636k).values().removeAll(Collections.singleton(null));
        return zM11277R;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m11277R(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.f38006d.isEmpty()) {
            if (i >= 0) {
                int size2 = this.f38006d.size() - 1;
                while (true) {
                    if (size2 < 0) {
                        size = size2;
                        break;
                    }
                    ei0 ei0Var = (ei0) this.f38006d.get(size2);
                    if (i >= 0 && i == ei0Var.f7725s) {
                        if (!z) {
                            if (size2 == this.f38006d.size() - 1) {
                                break;
                            }
                            size = size2 + 1;
                            break;
                        }
                        size = size2;
                        while (size > 0) {
                            ei0 ei0Var2 = (ei0) this.f38006d.get(size - 1);
                            if (i < 0 || i != ei0Var2.f7725s) {
                                break;
                            }
                            size--;
                        }
                        break;
                    }
                    size2--;
                }
            } else {
                size = z ? 0 : this.f38006d.size() - 1;
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f38006d.size() - 1; size3 >= size; size3--) {
            arrayList.add((ei0) this.f38006d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final void m11278S(j23 j23Var) {
        if (m11260J(2)) {
            Log.v("FragmentManager", "remove: " + j23Var + " nesting=" + j23Var.f15563A);
        }
        boolean zM5495n = j23Var.m5495n();
        if (j23Var.f15572J && zM5495n) {
            return;
        }
        s58 s58Var = this.f38005c;
        synchronized (((ArrayList) s58Var.f31635j)) {
            ((ArrayList) s58Var.f31635j).remove(j23Var);
        }
        j23Var.f15599s = false;
        if (m11261K(j23Var)) {
            this.f37993G = true;
        }
        j23Var.f15600t = true;
        m11287a0(j23Var);
    }

    /* JADX INFO: renamed from: T */
    public final void m11279T(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            fr2.m3619r("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((ei0) arrayList.get(i)).f7721o) {
                if (i2 != i) {
                    m11266B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ei0) arrayList.get(i2)).f7721o) {
                        i2++;
                    }
                }
                m11266B(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            m11266B(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m11280U(Bundle bundle) {
        ep3 ep3Var;
        int i;
        Bundle bundle2;
        d33 d33Var;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.f38025w.f18990w.getClassLoader());
                this.f38015m.put(str.substring(7), bundle4);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.f38025w.f18990w.getClassLoader());
                map.put(str2.substring(9), bundle3);
            }
        }
        s58 s58Var = this.f38005c;
        HashMap map2 = (HashMap) s58Var.f31637l;
        HashMap map3 = (HashMap) s58Var.f31636k;
        map2.clear();
        map2.putAll(map);
        x23 x23Var = (x23) bundle.getParcelable("state");
        if (x23Var == null) {
            return;
        }
        map3.clear();
        ArrayList arrayList = x23Var.f39607i;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            ep3Var = this.f38017o;
            int i3 = 2;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            Bundle bundleM9615Y = s58Var.m9615Y((String) obj, null);
            if (bundleM9615Y != null) {
                j23 j23Var = (j23) this.f38001O.f42734b.get(((c33) bundleM9615Y.getParcelable("state")).f3605j);
                if (j23Var != null) {
                    if (m11260J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + j23Var);
                    }
                    d33Var = new d33(ep3Var, s58Var, j23Var, bundleM9615Y);
                    bundle2 = bundleM9615Y;
                } else {
                    i3 = 2;
                    bundle2 = bundleM9615Y;
                    d33Var = new d33(this.f38017o, this.f38005c, this.f38025w.f18990w.getClassLoader(), m11270G(), bundleM9615Y);
                }
                j23 j23Var2 = d33Var.f5427c;
                j23Var2.f15590j = bundle2;
                j23Var2.f15564B = this;
                if (m11260J(i3)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + j23Var2.f15593m + "): " + j23Var2);
                }
                d33Var.m2209l(this.f38025w.f18990w.getClassLoader());
                s58Var.m9608Q(d33Var);
                d33Var.f5429e = this.f38024v;
            }
        }
        z23 z23Var = this.f38001O;
        z23Var.getClass();
        ArrayList arrayList2 = new ArrayList(z23Var.f42734b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j23 j23Var3 = (j23) obj2;
            if (map3.get(j23Var3.f15593m) == null) {
                if (m11260J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + j23Var3 + " that was not found in the set of active Fragments " + x23Var.f39607i);
                }
                this.f38001O.m12866w(j23Var3);
                j23Var3.f15564B = this;
                d33 d33Var2 = new d33(ep3Var, s58Var, j23Var3);
                d33Var2.f5429e = 1;
                d33Var2.m2207j();
                j23Var3.f15600t = true;
                d33Var2.m2207j();
            }
        }
        ArrayList arrayList3 = x23Var.f39608j;
        ((ArrayList) s58Var.f31635j).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                j23 j23VarM9595C = s58Var.m9595C(str3);
                if (j23VarM9595C == null) {
                    fr2.m3619r(ml1.m7224l("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (m11260J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + j23VarM9595C);
                }
                s58Var.m9620g(j23VarM9595C);
            }
        }
        if (x23Var.f39609k != null) {
            this.f38006d = new ArrayList(x23Var.f39609k.length);
            int i6 = 0;
            while (true) {
                fi0[] fi0VarArr = x23Var.f39609k;
                if (i6 >= fi0VarArr.length) {
                    break;
                }
                fi0 fi0Var = fi0VarArr[i6];
                ArrayList arrayList4 = fi0Var.f9460j;
                ei0 ei0Var = new ei0(this);
                int[] iArr = fi0Var.f9459i;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    g33 g33Var = new g33();
                    int i9 = i7 + 1;
                    g33Var.f10433a = iArr[i7];
                    if (m11260J(2)) {
                        Log.v("FragmentManager", "Instantiate " + ei0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    g33Var.f10440h = en4.values()[fi0Var.f9461k[i8]];
                    g33Var.f10441i = en4.values()[fi0Var.f9462l[i8]];
                    int i10 = i7 + 2;
                    g33Var.f10435c = iArr[i9] != 0;
                    int i11 = iArr[i10];
                    g33Var.f10436d = i11;
                    int i12 = iArr[i7 + 3];
                    g33Var.f10437e = i12;
                    int i13 = i7 + 5;
                    int i14 = iArr[i7 + 4];
                    g33Var.f10438f = i14;
                    i7 += 6;
                    int[] iArr2 = iArr;
                    int i15 = iArr2[i13];
                    g33Var.f10439g = i15;
                    ei0Var.f7708b = i11;
                    ei0Var.f7709c = i12;
                    ei0Var.f7710d = i14;
                    ei0Var.f7711e = i15;
                    ei0Var.m2908b(g33Var);
                    i8++;
                    iArr = iArr2;
                }
                ei0Var.f7712f = fi0Var.f9463m;
                ei0Var.f7714h = fi0Var.f9464n;
                ei0Var.f7713g = true;
                ei0Var.f7715i = fi0Var.f9466p;
                ei0Var.f7716j = fi0Var.f9467q;
                ei0Var.f7717k = fi0Var.f9468r;
                ei0Var.f7718l = fi0Var.f9469s;
                ei0Var.f7719m = fi0Var.f9470t;
                ei0Var.f7720n = fi0Var.f9471u;
                ei0Var.f7721o = fi0Var.f9472v;
                ei0Var.f7725s = fi0Var.f9465o;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((g33) ei0Var.f7707a.get(i16)).f10434b = s58Var.m9595C(str4);
                    }
                }
                ei0Var.m2909c(1);
                if (m11260J(2)) {
                    StringBuilder sbM10175r = tc5.m10175r(i6, "restoreAllState: back stack #", " (index ");
                    sbM10175r.append(ei0Var.f7725s);
                    sbM10175r.append("): ");
                    sbM10175r.append(ei0Var);
                    Log.v("FragmentManager", sbM10175r.toString());
                    PrintWriter printWriter = new PrintWriter(new pt4());
                    ei0Var.m2913g("  ", printWriter, false);
                    printWriter.close();
                }
                this.f38006d.add(ei0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.f38006d = new ArrayList();
        }
        this.f38013k.set(x23Var.f39610l);
        String str5 = x23Var.f39611m;
        if (str5 != null) {
            j23 j23VarM9595C2 = s58Var.m9595C(str5);
            this.f38028z = j23VarM9595C2;
            m11307r(j23VarM9595C2);
        }
        ArrayList arrayList5 = x23Var.f39612n;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.f38014l.put((String) arrayList5.get(i17), (gi0) x23Var.f39613o.get(i17));
            }
        }
        this.f37992F = new ArrayDeque(x23Var.f39614p);
    }

    /* JADX INFO: renamed from: V */
    public final Bundle m11281V() {
        int i;
        ArrayList arrayList;
        fi0[] fi0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        m11268D();
        m11313x();
        m11265A(true);
        this.f37994H = true;
        this.f38001O.f42739g = true;
        s58 s58Var = this.f38005c;
        s58Var.getClass();
        HashMap map = (HashMap) s58Var.f31636k;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            d33 d33Var = (d33) it.next();
            if (d33Var != null) {
                j23 j23Var = d33Var.f5427c;
                String str = j23Var.f15593m;
                Bundle bundle3 = new Bundle();
                j23 j23Var2 = d33Var.f5427c;
                if (j23Var2.f15589i == -1 && (bundle = j23Var2.f15590j) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new c33(j23Var2));
                if (j23Var2.f15589i > 0) {
                    Bundle bundle4 = new Bundle();
                    j23Var2.mo4448u(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    d33Var.f5425a.m3093G(j23Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    j23Var2.f15586X.m2711y(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle bundleM11281V = j23Var2.f15566D.m11281V();
                    if (!bundleM11281V.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", bundleM11281V);
                    }
                    SparseArray<? extends Parcelable> sparseArray = j23Var2.f15591k;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = j23Var2.f15592l;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = j23Var2.f15594n;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                s58Var.m9615Y(str, bundle3);
                arrayList2.add(j23Var.f15593m);
                if (m11260J(2)) {
                    Log.v("FragmentManager", "Saved state of " + j23Var + ": " + j23Var.f15590j);
                }
            }
        }
        HashMap map2 = (HashMap) this.f38005c.f31637l;
        if (!map2.isEmpty()) {
            s58 s58Var2 = this.f38005c;
            synchronized (((ArrayList) s58Var2.f31635j)) {
                if (((ArrayList) s58Var2.f31635j).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) s58Var2.f31635j).size());
                    ArrayList arrayList3 = (ArrayList) s58Var2.f31635j;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        j23 j23Var3 = (j23) obj;
                        arrayList.add(j23Var3.f15593m);
                        if (m11260J(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + j23Var3.f15593m + "): " + j23Var3);
                        }
                    }
                }
            }
            int size2 = this.f38006d.size();
            if (size2 > 0) {
                fi0VarArr = new fi0[size2];
                for (i = 0; i < size2; i++) {
                    fi0VarArr[i] = new fi0((ei0) this.f38006d.get(i));
                    if (m11260J(2)) {
                        StringBuilder sbM10175r = tc5.m10175r(i, "saveAllState: adding back stack #", ": ");
                        sbM10175r.append(this.f38006d.get(i));
                        Log.v("FragmentManager", sbM10175r.toString());
                    }
                }
            } else {
                fi0VarArr = null;
            }
            x23 x23Var = new x23();
            x23Var.f39611m = null;
            ArrayList arrayList4 = new ArrayList();
            x23Var.f39612n = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            x23Var.f39613o = arrayList5;
            x23Var.f39607i = arrayList2;
            x23Var.f39608j = arrayList;
            x23Var.f39609k = fi0VarArr;
            x23Var.f39610l = this.f38013k.get();
            j23 j23Var4 = this.f38028z;
            if (j23Var4 != null) {
                x23Var.f39611m = j23Var4.f15593m;
            }
            arrayList4.addAll(this.f38014l.keySet());
            arrayList5.addAll(this.f38014l.values());
            x23Var.f39614p = new ArrayList(this.f37992F);
            bundle2.putParcelable("state", x23Var);
            for (String str2 : this.f38015m.keySet()) {
                bundle2.putBundle(wv8.m11686e("result_", str2), (Bundle) this.f38015m.get(str2));
            }
            for (String str3 : map2.keySet()) {
                bundle2.putBundle(wv8.m11686e("fragment_", str3), (Bundle) map2.get(str3));
            }
        } else if (m11260J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle2;
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: W */
    public final void m11282W() {
        synchronized (this.f38003a) {
            if (this.f38003a.size() == 1) {
                this.f38025w.f18991x.removeCallbacks(this.f38002P);
                this.f38025w.f18991x.post(this.f38002P);
                m11294e0();
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m11283X(j23 j23Var, boolean z) {
        ViewGroup viewGroupM11269F = m11269F(j23Var);
        if (viewGroupM11269F == null || !(viewGroupM11269F instanceof m23)) {
            return;
        }
        ((m23) viewGroupM11269F).setDrawDisappearingViewsLast(!z);
    }

    /* JADX INFO: renamed from: Y */
    public final void m11284Y(j23 j23Var, en4 en4Var) {
        if (j23Var == this.f38005c.m9595C(j23Var.f15593m) && (j23Var.f15565C == null || j23Var.f15564B == this)) {
            j23Var.f15583U = en4Var;
            return;
        }
        throw new IllegalArgumentException("Fragment " + j23Var + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: Z */
    public final void m11285Z(j23 j23Var) {
        if (j23Var != null) {
            if (j23Var != this.f38005c.m9595C(j23Var.f15593m) || (j23Var.f15565C != null && j23Var.f15564B != this)) {
                throw new IllegalArgumentException("Fragment " + j23Var + " is not an active fragment of FragmentManager " + this);
            }
        }
        j23 j23Var2 = this.f38028z;
        this.f38028z = j23Var;
        m11307r(j23Var2);
        m11307r(this.f38028z);
    }

    /* JADX INFO: renamed from: a */
    public final d33 m11286a(j23 j23Var) {
        String str = j23Var.f15582T;
        if (str != null) {
            f33.m3299c(j23Var, str);
        }
        if (m11260J(2)) {
            Log.v("FragmentManager", "add: " + j23Var);
        }
        d33 d33VarM11296g = m11296g(j23Var);
        j23Var.f15564B = this;
        s58 s58Var = this.f38005c;
        s58Var.m9608Q(d33VarM11296g);
        if (!j23Var.f15572J) {
            s58Var.m9620g(j23Var);
            j23Var.f15600t = false;
            j23Var.f15580R = false;
            if (m11261K(j23Var)) {
                this.f37993G = true;
            }
        }
        return d33VarM11296g;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m11287a0(j23 j23Var) {
        ViewGroup viewGroupM11269F = m11269F(j23Var);
        if (viewGroupM11269F != null) {
            i23 i23Var = j23Var.f15579Q;
            if ((i23Var == null ? 0 : i23Var.f13649e) + (i23Var == null ? 0 : i23Var.f13648d) + (i23Var == null ? 0 : i23Var.f13647c) + (i23Var == null ? 0 : i23Var.f13646b) > 0) {
                if (viewGroupM11269F.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupM11269F.setTag(R.id.visible_removing_fragment_view_tag, j23Var);
                }
                j23 j23Var2 = (j23) viewGroupM11269F.getTag(R.id.visible_removing_fragment_view_tag);
                i23 i23Var2 = j23Var.f15579Q;
                boolean z = i23Var2 != null ? i23Var2.f13645a : false;
                if (j23Var2.f15579Q != null) {
                    j23Var2.m5488d().f13645a = z;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11288b(l23 l23Var, e65 e65Var, j23 j23Var) {
        z23 z23Var;
        if (this.f38025w != null) {
            fr2.m3619r("Already attached");
            return;
        }
        this.f38025w = l23Var;
        this.f38026x = e65Var;
        this.f38027y = j23Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f38018p;
        if (j23Var != null) {
            copyOnWriteArrayList.add(new r23(j23Var));
        } else if (l23Var != null) {
            copyOnWriteArrayList.add(l23Var);
        }
        if (this.f38027y != null) {
            m11294e0();
        }
        if (l23Var != null) {
            ur5 ur5VarMo6262b = l23Var.f18993z.mo6262b();
            this.f38009g = ur5VarMo6262b;
            ur5VarMo6262b.m10790a(this.f38012j, j23Var != null ? j23Var : l23Var);
        }
        if (j23Var != null) {
            z23 z23Var2 = j23Var.f15564B.f38001O;
            HashMap map = z23Var2.f42735c;
            z23Var = (z23) map.get(j23Var.f15593m);
            if (z23Var == null) {
                z23Var = new z23(z23Var2.f42737e);
                map.put(j23Var.f15593m, z23Var);
            }
            this.f38001O = z23Var;
        } else if (l23Var != null) {
            ok9 ok9VarMo1183e = l23Var.f18993z.mo1183e();
            ir1 ir1Var = ir1.f15048b;
            ir1Var.getClass();
            s58 s58Var = new s58(ok9VarMo1183e, z23.f42733h, ir1Var);
            p91 p91VarM3566a = fk7.m3566a(z23.class);
            String strM8337c = p91VarM3566a.m8337c();
            if (strM8337c == null) {
                fr2.m3618q("Local and anonymous classes can not be ViewModels");
                return;
            } else {
                z23Var = (z23) s58Var.m9604M(p91VarM3566a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM8337c));
                this.f38001O = z23Var;
            }
        } else {
            z23Var = new z23(false);
            this.f38001O = z23Var;
        }
        z23 z23Var3 = z23Var;
        z23Var.f42739g = this.f37994H || this.f37995I;
        this.f38005c.f31638m = z23Var3;
        l23 l23Var2 = this.f38025w;
        if (l23Var2 != null && j23Var == null) {
            ep3 ep3VarMo1184f = l23Var2.mo1184f();
            ep3VarMo1184f.m3109W("android:support:fragments", new dg1(this, (byte) 3));
            Bundle bundleM3130w = ep3VarMo1184f.m3130w("android:support:fragments");
            if (bundleM3130w != null) {
                m11280U(bundleM3130w);
            }
        }
        l23 l23Var3 = this.f38025w;
        if (l23Var3 != null) {
            ig1 ig1Var = l23Var3.f18993z.f17809q;
            String strConcat = "FragmentManager:".concat(j23Var != null ? ov6.m8187o(new StringBuilder(), j23Var.f15593m, ":") : "");
            this.f37989C = ig1Var.m5058c(strConcat.concat("StartActivityForResult"), new C0863x8((byte) 3), new vk1(this));
            this.f37990D = ig1Var.m5058c(strConcat.concat("StartIntentSenderForResult"), new C0863x8((byte) 4), new rg2(this, (byte) 9));
            this.f37991E = ig1Var.m5058c(strConcat.concat("RequestPermissions"), new C0863x8((byte) 1), new ct7(this, (byte) 10));
        }
        l23 l23Var4 = this.f38025w;
        if (l23Var4 != null) {
            SignInHubActivity signInHubActivity = l23Var4.f18993z;
            o23 o23Var = this.f38019q;
            o23Var.getClass();
            signInHubActivity.f17810r.add(o23Var);
        }
        l23 l23Var5 = this.f38025w;
        if (l23Var5 != null) {
            SignInHubActivity signInHubActivity2 = l23Var5.f18993z;
            o23 o23Var2 = this.f38020r;
            o23Var2.getClass();
            signInHubActivity2.f17811s.add(o23Var2);
        }
        l23 l23Var6 = this.f38025w;
        if (l23Var6 != null) {
            SignInHubActivity signInHubActivity3 = l23Var6.f18993z;
            o23 o23Var3 = this.f38021s;
            o23Var3.getClass();
            signInHubActivity3.f17813u.add(o23Var3);
        }
        l23 l23Var7 = this.f38025w;
        if (l23Var7 != null) {
            SignInHubActivity signInHubActivity4 = l23Var7.f18993z;
            o23 o23Var4 = this.f38022t;
            o23Var4.getClass();
            signInHubActivity4.f17814v.add(o23Var4);
        }
        l23 l23Var8 = this.f38025w;
        if (l23Var8 == null || j23Var != null) {
            return;
        }
        SignInHubActivity signInHubActivity5 = l23Var8.f18993z;
        p23 p23Var = this.f38023u;
        p23Var.getClass();
        j05 j05Var = signInHubActivity5.f17803k;
        ((CopyOnWriteArrayList) j05Var.f15463k).add(p23Var);
        ((Runnable) j05Var.f15462j).run();
    }

    /* JADX INFO: renamed from: c */
    public final void m11289c(j23 j23Var) {
        if (m11260J(2)) {
            Log.v("FragmentManager", "attach: " + j23Var);
        }
        if (j23Var.f15572J) {
            j23Var.f15572J = false;
            if (j23Var.f15599s) {
                return;
            }
            this.f38005c.m9620g(j23Var);
            if (m11260J(2)) {
                Log.v("FragmentManager", "add from attach: " + j23Var);
            }
            if (m11261K(j23Var)) {
                this.f37993G = true;
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m11290c0() {
        ArrayList arrayListM9601I = this.f38005c.m9601I();
        int size = arrayListM9601I.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM9601I.get(i);
            i++;
            d33 d33Var = (d33) obj;
            j23 j23Var = d33Var.f5427c;
            if (j23Var.f15577O) {
                if (this.f38004b) {
                    this.f37997K = true;
                } else {
                    j23Var.f15577O = false;
                    d33Var.m2207j();
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11291d() {
        this.f38004b = false;
        this.f37999M.clear();
        this.f37998L.clear();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m11292d0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new pt4());
        l23 l23Var = this.f38025w;
        if (l23Var == null) {
            try {
                m11312w("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            l23Var.f18993z.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    /* JADX INFO: renamed from: e */
    public final HashSet m11293e() {
        l22 l22Var;
        HashSet hashSet = new HashSet();
        ArrayList arrayListM9601I = this.f38005c.m9601I();
        int size = arrayListM9601I.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM9601I.get(i);
            i++;
            ViewGroup viewGroup = ((d33) obj).f5427c.f15576N;
            if (viewGroup != null) {
                m11271H().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof l22) {
                    l22Var = (l22) tag;
                } else {
                    l22Var = new l22(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, l22Var);
                }
                hashSet.add(l22Var);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m11294e0() {
        synchronized (this.f38003a) {
            if (!this.f38003a.isEmpty()) {
                this.f38012j.m11515e(true);
                if (m11260J(3)) {
                    Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                }
                return;
            }
            boolean z = this.f38006d.size() + (this.f38010h != null ? 1 : 0) > 0 && m11263N(this.f38027y);
            if (m11260J(3)) {
                Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
            }
            this.f38012j.m11515e(z);
        }
    }

    /* JADX INFO: renamed from: f */
    public final HashSet m11295f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((ei0) arrayList.get(i)).f7707a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                j23 j23Var = ((g33) obj).f10434b;
                if (j23Var != null && (viewGroup = j23Var.f15576N) != null) {
                    hashSet.add(l22.m6499c(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: g */
    public final d33 m11296g(j23 j23Var) {
        String str = j23Var.f15593m;
        s58 s58Var = this.f38005c;
        d33 d33Var = (d33) ((HashMap) s58Var.f31636k).get(str);
        if (d33Var != null) {
            return d33Var;
        }
        d33 d33Var2 = new d33(this.f38017o, s58Var, j23Var);
        d33Var2.m2209l(this.f38025w.f18990w.getClassLoader());
        d33Var2.f5429e = this.f38024v;
        return d33Var2;
    }

    /* JADX INFO: renamed from: h */
    public final void m11297h(j23 j23Var) {
        if (m11260J(2)) {
            Log.v("FragmentManager", "detach: " + j23Var);
        }
        if (j23Var.f15572J) {
            return;
        }
        j23Var.f15572J = true;
        if (j23Var.f15599s) {
            if (m11260J(2)) {
                Log.v("FragmentManager", "remove from detach: " + j23Var);
            }
            s58 s58Var = this.f38005c;
            synchronized (((ArrayList) s58Var.f31635j)) {
                ((ArrayList) s58Var.f31635j).remove(j23Var);
            }
            j23Var.f15599s = false;
            if (m11261K(j23Var)) {
                this.f37993G = true;
            }
            m11287a0(j23Var);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11298i(boolean z) {
        if (z && this.f38025w != null) {
            m11292d0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (j23 j23Var : this.f38005c.m9603K()) {
            if (j23Var != null) {
                j23Var.f15575M = true;
                if (z) {
                    j23Var.f15566D.m11298i(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11299j() {
        if (this.f38024v >= 1) {
            for (j23 j23Var : this.f38005c.m9603K()) {
                if (j23Var != null) {
                    if (!j23Var.f15571I ? j23Var.f15566D.m11299j() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m11300k() {
        if (this.f38024v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (j23 j23Var : this.f38005c.m9603K()) {
            if (j23Var != null && m11262M(j23Var)) {
                if (!j23Var.f15571I ? j23Var.f15566D.m11300k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(j23Var);
                    z = true;
                }
            }
        }
        if (this.f38007e != null) {
            for (int i = 0; i < this.f38007e.size(); i++) {
                j23 j23Var2 = (j23) this.f38007e.get(i);
                if (arrayList == null || !arrayList.contains(j23Var2)) {
                    j23Var2.getClass();
                }
            }
        }
        this.f38007e = arrayList;
        return z;
    }

    /* JADX INFO: renamed from: l */
    public final void m11301l() {
        this.f37996J = true;
        m11265A(true);
        m11313x();
        l23 l23Var = this.f38025w;
        s58 s58Var = this.f38005c;
        if (l23Var != null ? ((z23) s58Var.f31638m).f42738f : true ^ l23Var.f18990w.isChangingConfigurations()) {
            Iterator it = this.f38014l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((gi0) it.next()).f11130i;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((z23) s58Var.f31638m).m12864u((String) obj, false);
                }
            }
        }
        m11310u(-1);
        l23 l23Var2 = this.f38025w;
        if (l23Var2 != null) {
            SignInHubActivity signInHubActivity = l23Var2.f18993z;
            o23 o23Var = this.f38020r;
            o23Var.getClass();
            signInHubActivity.f17811s.remove(o23Var);
        }
        l23 l23Var3 = this.f38025w;
        if (l23Var3 != null) {
            SignInHubActivity signInHubActivity2 = l23Var3.f18993z;
            o23 o23Var2 = this.f38019q;
            o23Var2.getClass();
            signInHubActivity2.f17810r.remove(o23Var2);
        }
        l23 l23Var4 = this.f38025w;
        if (l23Var4 != null) {
            SignInHubActivity signInHubActivity3 = l23Var4.f18993z;
            o23 o23Var3 = this.f38021s;
            o23Var3.getClass();
            signInHubActivity3.f17813u.remove(o23Var3);
        }
        l23 l23Var5 = this.f38025w;
        if (l23Var5 != null) {
            SignInHubActivity signInHubActivity4 = l23Var5.f18993z;
            o23 o23Var4 = this.f38022t;
            o23Var4.getClass();
            signInHubActivity4.f17814v.remove(o23Var4);
        }
        l23 l23Var6 = this.f38025w;
        if (l23Var6 != null && this.f38027y == null) {
            SignInHubActivity signInHubActivity5 = l23Var6.f18993z;
            p23 p23Var = this.f38023u;
            p23Var.getClass();
            j05 j05Var = signInHubActivity5.f17803k;
            ((CopyOnWriteArrayList) j05Var.f15463k).remove(p23Var);
            if (((HashMap) j05Var.f15464l).remove(p23Var) == null) {
                ((Runnable) j05Var.f15462j).run();
            } else {
                px7.m8567c();
            }
        }
        this.f38025w = null;
        this.f38026x = null;
        this.f38027y = null;
        if (this.f38009g != null) {
            this.f38012j.m11514d();
            this.f38009g = null;
        }
        C0086c9 c0086c9 = this.f37989C;
        if (c0086c9 != null) {
            c0086c9.m1629R();
            this.f37990D.m1629R();
            this.f37991E.m1629R();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m11302m(boolean z) {
        if (z && this.f38025w != null) {
            m11292d0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (j23 j23Var : this.f38005c.m9603K()) {
            if (j23Var != null) {
                j23Var.f15575M = true;
                if (z) {
                    j23Var.f15566D.m11302m(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11303n(boolean z) {
        if (z && this.f38025w != null) {
            m11292d0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (j23 j23Var : this.f38005c.m9603K()) {
            if (j23Var != null && z) {
                j23Var.f15566D.m11303n(true);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11304o() {
        ArrayList arrayListM9602J = this.f38005c.m9602J();
        int size = arrayListM9602J.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM9602J.get(i);
            i++;
            j23 j23Var = (j23) obj;
            if (j23Var != null) {
                j23Var.m5494m();
                j23Var.f15566D.m11304o();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m11305p() {
        if (this.f38024v >= 1) {
            for (j23 j23Var : this.f38005c.m9603K()) {
                if (j23Var != null) {
                    if (!j23Var.f15571I ? j23Var.f15566D.m11305p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m11306q() {
        if (this.f38024v >= 1) {
            for (j23 j23Var : this.f38005c.m9603K()) {
                if (j23Var != null && !j23Var.f15571I) {
                    j23Var.f15566D.m11306q();
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m11307r(j23 j23Var) {
        if (j23Var != null) {
            if (j23Var == this.f38005c.m9595C(j23Var.f15593m)) {
                j23Var.f15564B.getClass();
                boolean zM11263N = m11263N(j23Var);
                Boolean bool = j23Var.f15598r;
                if (bool == null || bool.booleanValue() != zM11263N) {
                    j23Var.f15598r = Boolean.valueOf(zM11263N);
                    w23 w23Var = j23Var.f15566D;
                    w23Var.m11294e0();
                    w23Var.m11307r(w23Var.f38028z);
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m11308s(boolean z) {
        if (z && this.f38025w != null) {
            m11292d0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (j23 j23Var : this.f38005c.m9603K()) {
            if (j23Var != null && z) {
                j23Var.f15566D.m11308s(true);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m11309t() {
        if (this.f38024v < 1) {
            return false;
        }
        boolean z = false;
        for (j23 j23Var : this.f38005c.m9603K()) {
            if (j23Var != null && m11262M(j23Var)) {
                if (!j23Var.f15571I ? j23Var.f15566D.m11309t() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        j23 j23Var = this.f38027y;
        if (j23Var != null) {
            sb.append(j23Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f38027y)));
            sb.append("}");
        } else {
            l23 l23Var = this.f38025w;
            if (l23Var != null) {
                sb.append(l23Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f38025w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m11310u(int i) {
        try {
            this.f38004b = true;
            for (d33 d33Var : ((HashMap) this.f38005c.f31636k).values()) {
                if (d33Var != null) {
                    d33Var.f5429e = i;
                }
            }
            m11274O(i, false);
            Iterator it = m11293e().iterator();
            while (it.hasNext()) {
                ((l22) it.next()).m6501b();
            }
            this.f38004b = false;
            m11265A(true);
        } catch (Throwable th) {
            this.f38004b = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m11311v() {
        if (this.f37997K) {
            this.f37997K = false;
            m11290c0();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m11312w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2;
        String str3 = str + "    ";
        s58 s58Var = this.f38005c;
        ArrayList arrayList = (ArrayList) s58Var.f31635j;
        String str4 = str + "    ";
        HashMap map = (HashMap) s58Var.f31636k;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (d33 d33Var : map.values()) {
                printWriter.print(str);
                if (d33Var != null) {
                    j23 j23Var = d33Var.f5427c;
                    printWriter.println(j23Var);
                    printWriter.print(str4);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(j23Var.f15568F));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(j23Var.f15569G));
                    printWriter.print(" mTag=");
                    printWriter.println(j23Var.f15570H);
                    printWriter.print(str4);
                    printWriter.print("mState=");
                    printWriter.print(j23Var.f15589i);
                    printWriter.print(" mWho=");
                    printWriter.print(j23Var.f15593m);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(j23Var.f15563A);
                    printWriter.print(str4);
                    printWriter.print("mAdded=");
                    printWriter.print(j23Var.f15599s);
                    printWriter.print(" mRemoving=");
                    printWriter.print(j23Var.f15600t);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(j23Var.f15602v);
                    printWriter.print(" mInLayout=");
                    printWriter.println(j23Var.f15603w);
                    printWriter.print(str4);
                    printWriter.print("mHidden=");
                    printWriter.print(j23Var.f15571I);
                    printWriter.print(" mDetached=");
                    printWriter.print(j23Var.f15572J);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(j23Var.f15574L);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str4);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(j23Var.f15573K);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(j23Var.f15578P);
                    if (j23Var.f15564B != null) {
                        printWriter.print(str4);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(j23Var.f15564B);
                    }
                    if (j23Var.f15565C != null) {
                        printWriter.print(str4);
                        printWriter.print("mHost=");
                        printWriter.println(j23Var.f15565C);
                    }
                    if (j23Var.f15567E != null) {
                        printWriter.print(str4);
                        printWriter.print("mParentFragment=");
                        printWriter.println(j23Var.f15567E);
                    }
                    if (j23Var.f15594n != null) {
                        printWriter.print(str4);
                        printWriter.print("mArguments=");
                        printWriter.println(j23Var.f15594n);
                    }
                    if (j23Var.f15590j != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(j23Var.f15590j);
                    }
                    if (j23Var.f15591k != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(j23Var.f15591k);
                    }
                    if (j23Var.f15592l != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(j23Var.f15592l);
                    }
                    Object objM9595C = j23Var.f15595o;
                    if (objM9595C == null) {
                        w23 w23Var = j23Var.f15564B;
                        objM9595C = (w23Var == null || (str2 = j23Var.f15596p) == null) ? null : w23Var.f38005c.m9595C(str2);
                    }
                    if (objM9595C != null) {
                        printWriter.print(str4);
                        printWriter.print("mTarget=");
                        printWriter.print(objM9595C);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(j23Var.f15597q);
                    }
                    printWriter.print(str4);
                    printWriter.print("mPopDirection=");
                    i23 i23Var = j23Var.f15579Q;
                    printWriter.println(i23Var == null ? false : i23Var.f13645a);
                    i23 i23Var2 = j23Var.f15579Q;
                    if ((i23Var2 == null ? 0 : i23Var2.f13646b) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getEnterAnim=");
                        i23 i23Var3 = j23Var.f15579Q;
                        printWriter.println(i23Var3 == null ? 0 : i23Var3.f13646b);
                    }
                    i23 i23Var4 = j23Var.f15579Q;
                    if ((i23Var4 == null ? 0 : i23Var4.f13647c) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getExitAnim=");
                        i23 i23Var5 = j23Var.f15579Q;
                        printWriter.println(i23Var5 == null ? 0 : i23Var5.f13647c);
                    }
                    i23 i23Var6 = j23Var.f15579Q;
                    if ((i23Var6 == null ? 0 : i23Var6.f13648d) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopEnterAnim=");
                        i23 i23Var7 = j23Var.f15579Q;
                        printWriter.println(i23Var7 == null ? 0 : i23Var7.f13648d);
                    }
                    i23 i23Var8 = j23Var.f15579Q;
                    if ((i23Var8 == null ? 0 : i23Var8.f13649e) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopExitAnim=");
                        i23 i23Var9 = j23Var.f15579Q;
                        printWriter.println(i23Var9 == null ? 0 : i23Var9.f13649e);
                    }
                    if (j23Var.f15576N != null) {
                        printWriter.print(str4);
                        printWriter.print("mContainer=");
                        printWriter.println(j23Var.f15576N);
                    }
                    l23 l23Var = j23Var.f15565C;
                    if ((l23Var != null ? l23Var.f18990w : null) != null) {
                        d65.m2245l(j23Var).m2255j(str4, printWriter);
                    }
                    printWriter.print(str4);
                    printWriter.println("Child " + j23Var.f15566D + ":");
                    j23Var.f15566D.m11312w(str4.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                j23 j23Var2 = (j23) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(j23Var2.toString());
            }
        }
        ArrayList arrayList2 = this.f38007e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                j23 j23Var3 = (j23) this.f38007e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(j23Var3.toString());
            }
        }
        int size3 = this.f38006d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ei0 ei0Var = (ei0) this.f38006d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ei0Var.toString());
                ei0Var.m2913g(str3, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f38013k.get());
        synchronized (this.f38003a) {
            int size4 = this.f38003a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    Object obj = (t23) this.f38003a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f38025w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f38026x);
        if (this.f38027y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f38027y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f38024v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f37994H);
        printWriter.print(" mStopped=");
        printWriter.print(this.f37995I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f37996J);
        if (this.f37993G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f37993G);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m11313x() {
        Iterator it = m11293e().iterator();
        while (it.hasNext()) {
            ((l22) it.next()).m6501b();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m11314y(t23 t23Var, boolean z) {
        if (!z) {
            if (this.f38025w == null) {
                if (this.f37996J) {
                    fr2.m3619r("FragmentManager has been destroyed");
                    return;
                } else {
                    fr2.m3619r("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (this.f37994H || this.f37995I) {
                fr2.m3619r("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.f38003a) {
            if (this.f38025w == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f38003a.add(t23Var);
                m11282W();
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m11315z(boolean z) {
        if (this.f38004b) {
            fr2.m3619r("FragmentManager is already executing transactions");
            return;
        }
        if (this.f38025w == null) {
            if (this.f37996J) {
                fr2.m3619r("FragmentManager has been destroyed");
                return;
            } else {
                fr2.m3619r("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.f38025w.f18991x.getLooper()) {
            fr2.m3619r("Must be called from main thread of fragment host");
            return;
        }
        if (!z && (this.f37994H || this.f37995I)) {
            fr2.m3619r("Can not perform this action after onSaveInstanceState");
        } else if (this.f37998L == null) {
            this.f37998L = new ArrayList();
            this.f37999M = new ArrayList();
        }
    }
}
