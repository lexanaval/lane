package p000;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: hk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0283hk implements e12, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f12925i;

    /* JADX INFO: renamed from: j */
    public final C0673s3 f12926j;

    /* JADX INFO: renamed from: k */
    public dz3 f12927k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f12928l = new ArrayList();

    /* JADX INFO: renamed from: m */
    public EnumC0136dk f12929m = EnumC0136dk.f6265i;

    /* JADX INFO: renamed from: n */
    public boolean f12930n = true;

    /* JADX INFO: renamed from: o */
    public final f11 f12931o = fy5.m3814c(1, 6, null);

    /* JADX INFO: renamed from: p */
    public ce5 f12932p;

    /* JADX INFO: renamed from: q */
    public long f12933q;

    /* JADX INFO: renamed from: r */
    public final ce5 f12934r;

    /* JADX INFO: renamed from: s */
    public i38 f12935s;

    /* JADX INFO: renamed from: t */
    public boolean f12936t;

    /* JADX INFO: renamed from: u */
    public final RunnableC0001a0 f12937u;

    public ViewOnAttachStateChangeListenerC0283hk(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, C0673s3 c0673s3) {
        this.f12925i = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f12926j = c0673s3;
        new Handler(Looper.getMainLooper());
        ce5 ce5Var = o04.f24623a;
        ce5Var.getClass();
        this.f12932p = ce5Var;
        this.f12934r = new ce5();
        this.f12935s = new i38(viewTreeObserverOnGlobalLayoutListenerC0429lj.getSemanticsOwner().m6008a(), ce5Var);
        this.f12937u = new RunnableC0001a0(this, (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (p000.C0860x5.m11865s(100, r0) == r4) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0082 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m4579a(p000.pn1 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p000.C0246gk
            if (r0 == 0) goto L13
            r0 = r9
            gk r0 = (p000.C0246gk) r0
            int r1 = r0.f11315o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11315o = r1
            goto L18
        L13:
            gk r0 = new gk
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f11313m
            int r1 = r0.f11315o
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2d
            w01 r1 = r0.f11312l
            p000.yy4.m12769w(r9)
        L2b:
            r9 = r1
            goto L44
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r8)
            r8 = 0
            return r8
        L34:
            w01 r1 = r0.f11312l
            p000.yy4.m12769w(r9)
            goto L51
        L3a:
            p000.yy4.m12769w(r9)
            w01 r9 = new w01
            f11 r1 = r8.f12931o
            r9.<init>(r1)
        L44:
            r0.f11312l = r9
            r0.f11315o = r3
            java.lang.Object r1 = r9.m11229a(r0)
            if (r1 == r4) goto L84
            r7 = r1
            r1 = r9
            r9 = r7
        L51:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L85
            r1.m11230c()
            boolean r9 = r8.m4582d()
            if (r9 == 0) goto L65
            r8.m4583e()
        L65:
            lj r9 = r8.f12925i
            android.os.Handler r9 = r9.getHandler()
            boolean r5 = r8.f12936t
            if (r5 != 0) goto L78
            if (r9 == 0) goto L78
            r8.f12936t = r3
            a0 r5 = r8.f12937u
            r9.post(r5)
        L78:
            r0.f11312l = r1
            r0.f11315o = r2
            r5 = 100
            java.lang.Object r9 = p000.C0860x5.m11865s(r5, r0)
            if (r9 != r4) goto L2b
        L84:
            return r4
        L85:
            dc9 r8 = p000.dc9.f5870a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC0283hk.m4579a(pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0173 A[EDGE_INSN: B:105:0x0173->B:80:0x0173 BREAK  A[LOOP:4: B:47:0x00e8->B:78:0x016b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb A[LOOP:2: B:21:0x006f->B:42:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x016b A[LOOP:4: B:47:0x00e8->B:78:0x016b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0172 A[EDGE_INSN: B:99:0x0172->B:79:0x0172 BREAK  A[LOOP:2: B:21:0x006f->B:42:0x00cb], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m4580b(n04 n04Var) {
        int[] iArr;
        int[] iArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        n04 n04Var2 = n04Var;
        int[] iArr3 = n04Var2.f23082b;
        long[] jArr = n04Var2.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j5 = jArr[i3];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j5 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        i38 i38Var = (i38) this.f12934r.m7396b(i7);
                        j38 j38Var = (j38) n04Var2.m7396b(i7);
                        h38 h38Var = j38Var != null ? j38Var.f15647a : null;
                        if (h38Var == null) {
                            throw ov6.m8177e("no value for specified key");
                        }
                        j2 = j6;
                        int i8 = h38Var.f12126f;
                        xe5 xe5Var = h38Var.f12124d.f3627i;
                        if (i38Var == null) {
                            Object[] objArr = xe5Var.f40201b;
                            long[] jArr2 = xe5Var.f40200a;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i9 = i4;
                                int i10 = 0;
                                while (true) {
                                    long j7 = jArr2[i10];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                n38 n38Var = (n38) objArr[(i10 << 3) + i12];
                                                n38 n38Var2 = l38.f19054C;
                                                if (z14.m12812k(n38Var, n38Var2)) {
                                                    Object objM12116g = xe5Var.m12116g(n38Var2);
                                                    if (objM12116g == null) {
                                                        objM12116g = null;
                                                    }
                                                    List list = (List) objM12116g;
                                                    m4585k(i8, String.valueOf(list != null ? (C0699st) xb1.m12060k0(list) : null));
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> i9;
                                        }
                                        if (i11 != i9) {
                                            break;
                                        }
                                        if (i10 != length2) {
                                            break;
                                        }
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    } else if (i10 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    }
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            Object[] objArr2 = xe5Var.f40201b;
                            long[] jArr3 = xe5Var.f40200a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i13 = 0;
                                while (true) {
                                    long j8 = jArr4[i13];
                                    long[] jArr5 = jArr4;
                                    i = i6;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j8 & 255) < 128) {
                                                j3 = j8;
                                                n38 n38Var3 = (n38) objArr2[(i13 << 3) + i15];
                                                n38 n38Var4 = l38.f19054C;
                                                if (z14.m12812k(n38Var3, n38Var4)) {
                                                    Object objM12116g2 = i38Var.f13697a.f3627i.m12116g(n38Var4);
                                                    if (objM12116g2 == null) {
                                                        objM12116g2 = null;
                                                    }
                                                    List list2 = (List) objM12116g2;
                                                    C0699st c0699st = list2 != null ? (C0699st) xb1.m12060k0(list2) : null;
                                                    Object objM12116g3 = xe5Var.m12116g(n38Var4);
                                                    if (objM12116g3 == null) {
                                                        objM12116g3 = null;
                                                    }
                                                    List list3 = (List) objM12116g3;
                                                    C0699st c0699st2 = list3 != null ? (C0699st) xb1.m12060k0(list3) : null;
                                                    if (!z14.m12812k(c0699st, c0699st2)) {
                                                        m4585k(i8, String.valueOf(c0699st2));
                                                    }
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                            i15++;
                                            j8 = j3 >> 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 != length3) {
                                            break;
                                        }
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    } else if (i13 != length3) {
                                        break;
                                        break;
                                    } else {
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    }
                                }
                            }
                            i2 = 8;
                        }
                        i = i6;
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        j = j5;
                        c = c2;
                        j2 = j6;
                        i = i6;
                        i2 = i4;
                    }
                    j5 = j >> i2;
                    i6 = i + 1;
                    i4 = i2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    n04Var2 = n04Var;
                }
                iArr = iArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            n04Var2 = n04Var;
            iArr3 = iArr;
        }
    }

    /* JADX INFO: renamed from: c */
    public final n04 m4581c() {
        if (this.f12930n) {
            this.f12930n = false;
            this.f12932p = C0860x5.m11867u(this.f12925i.getSemanticsOwner(), new C0856x1((byte) 28));
            this.f12933q = System.currentTimeMillis();
        }
        return this.f12932p;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4582d() {
        return this.f12927k != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m4583e() {
        dz3 dz3Var = this.f12927k;
        if (dz3Var != null) {
            Object obj = dz3Var.f6938k;
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.f12928l;
                if (arrayList.isEmpty()) {
                    return;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    vl1 vl1Var = (vl1) arrayList.get(i);
                    int iOrdinal = vl1Var.f37240c.ordinal();
                    if (iOrdinal == 0) {
                        jl9 jl9Var = vl1Var.f37241d;
                        if (jl9Var != null) {
                            ViewStructure viewStructure = (ViewStructure) jl9Var.f16407j;
                            if (Build.VERSION.SDK_INT >= 29) {
                                AbstractC0109cu.m2137e(y61.m12465g(obj), viewStructure);
                            }
                        }
                    } else {
                        if (iOrdinal != 1) {
                            fr2.m3615n();
                            return;
                        }
                        AutofillId autofillIdM2707u = dz3Var.m2707u(vl1Var.f37238a);
                        if (autofillIdM2707u != null && Build.VERSION.SDK_INT >= 29) {
                            AbstractC0109cu.m2138f(y61.m12465g(obj), autofillIdM2707u);
                        }
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC0109cu.m2140h(y61.m12465g(obj), ((View) dz3Var.f6937j).getAutofillId(), new long[]{Long.MIN_VALUE});
                }
                arrayList.clear();
            }
        }
    }

    @Override // p000.e12
    /* JADX INFO: renamed from: f */
    public final void mo2725f(mn4 mn4Var) {
        m4587n(this.f12925i.getSemanticsOwner().m6008a());
        m4583e();
        this.f12927k = null;
    }

    @Override // p000.e12
    /* JADX INFO: renamed from: g */
    public final void mo2726g(mn4 mn4Var) {
        this.f12927k = (dz3) this.f12926j.mo240b();
        m4586m(-1, this.f12925i.getSemanticsOwner().m6008a());
        m4583e();
    }

    /* JADX INFO: renamed from: h */
    public final void m4584h(h38 h38Var, i38 i38Var) {
        C0090cd c0090cd = new C0090cd(i38Var, this, (byte) 2);
        h38Var.getClass();
        List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
        int size = listM4371i.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listM4371i.get(i2);
            if (m4581c().m7395a(((h38) obj).f12126f)) {
                c0090cd.mo5o(Integer.valueOf(i), obj);
                i++;
            }
        }
        List listM4371i2 = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
        int size2 = listM4371i2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            h38 h38Var2 = (h38) listM4371i2.get(i3);
            n04 n04VarM4581c = m4581c();
            int i4 = h38Var2.f12126f;
            if (n04VarM4581c.m7395a(i4)) {
                ce5 ce5Var = this.f12934r;
                if (ce5Var.m7395a(i4)) {
                    Object objM7396b = ce5Var.m7396b(i4);
                    if (objM7396b == null) {
                        throw ov6.m8177e("node not present in pruned tree before this change");
                    }
                    m4584h(h38Var2, (i38) objM7396b);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4585k(int i, String str) {
        dz3 dz3Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || (dz3Var = this.f12927k) == null) {
            return;
        }
        AutofillId autofillIdM2707u = dz3Var.m2707u(i);
        if (autofillIdM2707u == null) {
            throw ov6.m8177e("Invalid content capture ID");
        }
        if (i2 >= 29) {
            AbstractC0109cu.m2139g(y61.m12465g(dz3Var.f6938k), autofillIdM2707u, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    /* JADX INFO: renamed from: m */
    public final void m4586m(int i, h38 h38Var) {
        y73 y73Var;
        jl9 jl9Var;
        int i2;
        uj7 uj7VarM4363a;
        String strM1331E;
        y73 y73Var2;
        if (m4582d()) {
            xe5 xe5Var = h38Var.f12124d.f3627i;
            Object objM12116g = xe5Var.m12116g(l38.f19056E);
            if (objM12116g == null) {
                objM12116g = null;
            }
            Boolean bool = (Boolean) objM12116g;
            if (this.f12929m == EnumC0136dk.f6265i && z14.m12812k(bool, Boolean.TRUE)) {
                Object objM12116g2 = xe5Var.m12116g(b38.f2027m);
                if (objM12116g2 == null) {
                    objM12116g2 = null;
                }
                C0191f2 c0191f2 = (C0191f2) objM12116g2;
                if (c0191f2 != null && (y73Var2 = (y73) c0191f2.f8732b) != null) {
                }
            } else if (this.f12929m == EnumC0136dk.f6266j && z14.m12812k(bool, Boolean.FALSE)) {
                Object objM12116g3 = xe5Var.m12116g(b38.f2027m);
                if (objM12116g3 == null) {
                    objM12116g3 = null;
                }
                C0191f2 c0191f3 = (C0191f2) objM12116g3;
                if (c0191f3 != null && (y73Var = (y73) c0191f3.f8732b) != null) {
                }
            }
            int i3 = h38Var.f12126f;
            dz3 dz3Var = this.f12927k;
            if (dz3Var == null || (i2 = Build.VERSION.SDK_INT) < 29) {
                jl9Var = null;
            } else {
                AutofillId autofillId = this.f12925i.getAutofillId();
                h38 h38VarM4373l = h38Var.m4373l();
                int i4 = h38Var.f12126f;
                if (h38VarM4373l == null || (autofillId = dz3Var.m2707u(h38VarM4373l.f12126f)) != null) {
                    jl9 jl9Var2 = i2 >= 29 ? new jl9(AbstractC0109cu.m2136d(y61.m12465g(dz3Var.f6938k), autofillId, i4), (byte) 26) : null;
                    if (jl9Var2 != null) {
                        ViewStructure viewStructure = (ViewStructure) jl9Var2.f16407j;
                        c38 c38Var = h38Var.f12124d;
                        n38 n38Var = l38.f19065N;
                        xe5 xe5Var2 = c38Var.f3627i;
                        if (xe5Var2.m12112c(n38Var)) {
                            jl9Var = null;
                        } else {
                            Bundle extras = viewStructure.getExtras();
                            if (extras != null) {
                                extras.putLong("android.view.contentcapture.EventTimestamp", this.f12933q);
                                extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                            }
                            Object objM12116g4 = xe5Var2.m12116g(l38.f19052A);
                            if (objM12116g4 == null) {
                                objM12116g4 = null;
                            }
                            String str = (String) objM12116g4;
                            if (str != null) {
                                viewStructure.setId(i4, null, null, str);
                            }
                            Object objM12116g5 = xe5Var2.m12116g(l38.f19084n);
                            if (objM12116g5 == null) {
                                objM12116g5 = null;
                            }
                            if (((Boolean) objM12116g5) != null) {
                                viewStructure.setClassName("android.widget.ViewGroup");
                            }
                            Object objM12116g6 = xe5Var2.m12116g(l38.f19054C);
                            if (objM12116g6 == null) {
                                objM12116g6 = null;
                            }
                            List list = (List) objM12116g6;
                            if (list != null) {
                                viewStructure.setClassName("android.widget.TextView");
                                viewStructure.setText(rp4.m9372a(list, "\n", null, 62));
                            }
                            Object objM12116g7 = xe5Var2.m12116g(l38.f19058G);
                            if (objM12116g7 == null) {
                                objM12116g7 = null;
                            }
                            C0699st c0699st = (C0699st) objM12116g7;
                            if (c0699st != null) {
                                viewStructure.setClassName("android.widget.EditText");
                                viewStructure.setText(c0699st);
                            }
                            Object objM12116g8 = xe5Var2.m12116g(l38.f19071a);
                            if (objM12116g8 == null) {
                                objM12116g8 = null;
                            }
                            List list2 = (List) objM12116g8;
                            if (list2 != null) {
                                viewStructure.setContentDescription(rp4.m9372a(list2, "\n", null, 62));
                            }
                            Object objM12116g9 = xe5Var2.m12116g(l38.f19096z);
                            if (objM12116g9 == null) {
                                objM12116g9 = null;
                            }
                            tr7 tr7Var = (tr7) objM12116g9;
                            if (tr7Var != null && (strM1331E = bv4.m1331E(tr7Var.f34579a)) != null) {
                                viewStructure.setClassName(strM1331E);
                            }
                            sw8 sw8VarM1354v = bv4.m1354v(c38Var);
                            if (sw8VarM1354v != null) {
                                rw8 rw8Var = sw8VarM1354v.f32982a;
                                lx8 lx8Var = rw8Var.f31252b;
                                e42 e42Var = rw8Var.f31257g;
                                viewStructure.setTextStyle(e42Var.mo188k0() * e42Var.mo184b() * rx8.m9446c(lx8Var.f20533a.f9317b), 0, 0, 0);
                            }
                            im5 im5VarM4366d = h38Var.m4366d();
                            if (im5VarM4366d == null) {
                                uj7VarM4363a = uj7.f35798e;
                            } else {
                                im5 im5Var = im5VarM4366d.mo5175j1().f23514v ? im5VarM4366d : null;
                                if (im5Var != null) {
                                    uj7VarM4363a = h38Var.m4363a(im5Var);
                                } else {
                                    uj7VarM4363a = uj7.f35798e;
                                }
                            }
                            float f = uj7VarM4363a.f35799a;
                            float f2 = uj7VarM4363a.f35800b;
                            viewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (uj7VarM4363a.f35801c - f), (int) (uj7VarM4363a.f35802d - f2));
                            jl9Var = jl9Var2;
                        }
                    } else {
                        jl9Var = null;
                    }
                } else {
                    jl9Var = null;
                }
            }
            if (jl9Var != null) {
                this.f12928l.add(new vl1(i3, this.f12933q, wl1.f38902i, jl9Var));
            }
            List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
            int size = listM4371i.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = listM4371i.get(i6);
                if (m4581c().m7395a(((h38) obj).f12126f)) {
                    m4586m(i5, (h38) obj);
                    i5++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4587n(h38 h38Var) {
        if (m4582d()) {
            this.f12928l.add(new vl1(h38Var.f12126f, this.f12933q, wl1.f38903j, null));
            List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
            int size = listM4371i.size();
            for (int i = 0; i < size; i++) {
                m4587n((h38) listM4371i.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    public final void m4588o() {
        ce5 ce5Var = this.f12934r;
        ce5Var.m1679c();
        n04 n04VarM4581c = m4581c();
        int[] iArr = n04VarM4581c.f23082b;
        Object[] objArr = n04VarM4581c.f23083c;
        long[] jArr = n04VarM4581c.f23081a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            ce5Var.m1685i(iArr[i4], new i38(((j38) objArr[i4]).f15647a, m4581c()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.f12935s = new i38(this.f12925i.getSemanticsOwner().m6008a(), m4581c());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.f12925i.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.f12937u);
        this.f12927k = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
