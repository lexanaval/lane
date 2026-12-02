package p000;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class is3 {

    /* JADX INFO: renamed from: a */
    public boolean f15108a;

    /* JADX INFO: renamed from: b */
    public int f15109b;

    /* JADX INFO: renamed from: c */
    public Object f15110c;

    public is3() {
        j15.m5454j(4, "initialCapacity");
        this.f15110c = new Object[4];
        this.f15109b = 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m5258e(int i, int i2) {
        if (i2 < 0) {
            fr2.m3618q("cannot store more than MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: a */
    public final void m5259a(Object obj) {
        obj.getClass();
        m5262d(1);
        Object[] objArr = (Object[]) this.f15110c;
        int i = this.f15109b;
        this.f15109b = i + 1;
        objArr[i] = obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m5260b(AbstractCollection abstractCollection) {
        if (abstractCollection != null) {
            m5262d(abstractCollection.size());
            if (abstractCollection instanceof gs3) {
                this.f15109b = ((gs3) abstractCollection).mo2871b(this.f15109b, (Object[]) this.f15110c);
                return;
            }
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            m5259a(it.next());
        }
    }

    /* JADX INFO: renamed from: c */
    public final fl7 m5261c() {
        this.f15108a = true;
        return ms3.m7320j(this.f15109b, (Object[]) this.f15110c);
    }

    /* JADX INFO: renamed from: d */
    public final void m5262d(int i) {
        Object[] objArr = (Object[]) this.f15110c;
        int iM5258e = m5258e(objArr.length, this.f15109b + i);
        if (iM5258e > objArr.length || this.f15108a) {
            this.f15110c = Arrays.copyOf((Object[]) this.f15110c, iM5258e);
            this.f15108a = false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final b54 m5263f() {
        b54 u54Var;
        Object obj;
        AbstractC0855x0 abstractC0855x0 = (AbstractC0855x0) this.f15110c;
        byte bM11747x = abstractC0855x0.m11747x();
        if (bM11747x == 1) {
            return m5266i(true);
        }
        if (bM11747x == 0) {
            return m5266i(false);
        }
        if (bM11747x != 6) {
            if (bM11747x == 8) {
                return m5264g();
            }
            AbstractC0855x0.m11731s(abstractC0855x0, "Cannot read Json element because of unexpected ".concat(C0860x5.m11845N(bM11747x)), 0, null, 6);
            throw null;
        }
        int i = this.f15109b + 1;
        this.f15109b = i;
        if (i == 200) {
            j64 j64Var = new j64(this, null);
            uz1 uz1Var = new uz1();
            uz1Var.f36302i = j64Var;
            uz1Var.f36303j = uz1Var;
            ap1 ap1Var = e65.f7202o;
            uz1Var.f36304k = ap1Var;
            while (true) {
                obj = uz1Var.f36304k;
                nn1 nn1Var = uz1Var.f36303j;
                if (nn1Var == null) {
                    break;
                }
                if (z14.m12812k(ap1Var, obj)) {
                    try {
                        j64 j64Var2 = uz1Var.f36302i;
                        o99.m7877w(3, j64Var2);
                        j64 j64Var3 = new j64(j64Var2.f15780m, nn1Var);
                        j64Var3.f15779l = uz1Var;
                        Object objMo7w = j64Var3.mo7w(dc9.f5870a);
                        if (objMo7w != ap1.f1423i) {
                            nn1Var.mo913k(objMo7w);
                        }
                    } catch (Throwable th) {
                        nn1Var.mo913k(new oq7(th));
                    }
                } else {
                    uz1Var.f36304k = ap1Var;
                    nn1Var.mo913k(obj);
                }
            }
            yy4.m12769w(obj);
            u54Var = (b54) obj;
        } else {
            byte bM11738i = abstractC0855x0.m11738i((byte) 6);
            if (abstractC0855x0.m11747x() == 4) {
                AbstractC0855x0.m11731s(abstractC0855x0, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (abstractC0855x0.mo380e()) {
                String strM11742n = this.f15108a ? abstractC0855x0.m11742n() : abstractC0855x0.m11740l();
                abstractC0855x0.m11738i((byte) 5);
                linkedHashMap.put(strM11742n, m5263f());
                bM11738i = abstractC0855x0.mo382h();
                if (bM11738i != 4) {
                    if (bM11738i == 7) {
                        break;
                    }
                    AbstractC0855x0.m11731s(abstractC0855x0, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bM11738i == 6) {
                abstractC0855x0.m11738i((byte) 7);
            } else if (bM11738i == 4) {
                z14.m12794H(abstractC0855x0, "object");
                throw null;
            }
            u54Var = new u54(linkedHashMap);
        }
        this.f15109b--;
        return u54Var;
    }

    /* JADX INFO: renamed from: g */
    public final g44 m5264g() {
        AbstractC0855x0 abstractC0855x0 = (AbstractC0855x0) this.f15110c;
        byte bMo382h = abstractC0855x0.mo382h();
        if (abstractC0855x0.m11747x() == 4) {
            AbstractC0855x0.m11731s(abstractC0855x0, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC0855x0.mo380e()) {
            arrayList.add(m5263f());
            bMo382h = abstractC0855x0.mo382h();
            if (bMo382h != 4) {
                boolean z = bMo382h == 9;
                int i = abstractC0855x0.f39487j;
                if (!z) {
                    AbstractC0855x0.m11731s(abstractC0855x0, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bMo382h == 8) {
            abstractC0855x0.m11738i((byte) 9);
        } else if (bMo382h == 4) {
            z14.m12794H(abstractC0855x0, "array");
            throw null;
        }
        return new g44(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: h */
    public final Object m5265h(uz1 uz1Var, ev0 ev0Var) {
        k64 k64Var;
        byte bM11738i;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        is3 is3Var;
        byte bMo382h;
        AbstractC0855x0 abstractC0855x0;
        AbstractC0855x0 abstractC0855x1 = (AbstractC0855x0) this.f15110c;
        if (ev0Var instanceof k64) {
            k64Var = (k64) ev0Var;
            int i = k64Var.f17361r;
            if ((i & Integer.MIN_VALUE) != 0) {
                k64Var.f17361r = i - Integer.MIN_VALUE;
            } else {
                k64Var = new k64(this, ev0Var);
            }
        } else {
            k64Var = new k64(this, ev0Var);
        }
        Object obj = k64Var.f17359p;
        int i2 = k64Var.f17361r;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = k64Var.f17358o;
            linkedHashMap2 = k64Var.f17357n;
            is3Var = k64Var.f17356m;
            uz1 uz1Var2 = k64Var.f17355l;
            yy4.m12769w(obj);
            linkedHashMap2.put(str, (b54) obj);
            bMo382h = ((AbstractC0855x0) is3Var.f15110c).mo382h();
            if (bMo382h == 4) {
                bM11738i = bMo382h;
                this = is3Var;
                linkedHashMap = linkedHashMap2;
                uz1Var = uz1Var2;
            } else if (bMo382h != 7) {
                AbstractC0855x0.m11731s((AbstractC0855x0) is3Var.f15110c, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            abstractC0855x0 = (AbstractC0855x0) is3Var.f15110c;
            if (bMo382h == 6) {
                abstractC0855x0.m11738i((byte) 7);
            } else if (bMo382h == 4) {
                z14.m12794H(abstractC0855x0, "object");
                throw null;
            }
            return new u54(linkedHashMap2);
        }
        yy4.m12769w(obj);
        bM11738i = abstractC0855x1.m11738i((byte) 6);
        if (abstractC0855x1.m11747x() == 4) {
            AbstractC0855x0.m11731s(abstractC0855x1, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        AbstractC0855x0 abstractC0855x2 = (AbstractC0855x0) this.f15110c;
        if (abstractC0855x2.mo380e()) {
            String strM11742n = this.f15108a ? abstractC0855x2.m11742n() : abstractC0855x2.m11740l();
            abstractC0855x2.m11738i((byte) 5);
            k64Var.f17355l = uz1Var;
            k64Var.f17356m = this;
            k64Var.f17357n = linkedHashMap;
            k64Var.f17358o = strM11742n;
            k64Var.f17361r = 1;
            uz1Var.getClass();
            uz1Var.f36303j = k64Var;
            return ap1.f1423i;
        }
        linkedHashMap2 = linkedHashMap;
        is3Var = this;
        bMo382h = bM11738i;
        abstractC0855x0 = (AbstractC0855x0) is3Var.f15110c;
        if (bMo382h == 6) {
            abstractC0855x0.m11738i((byte) 7);
        } else if (bMo382h == 4) {
            z14.m12794H(abstractC0855x0, "object");
            throw null;
        }
        return new u54(linkedHashMap2);
    }

    /* JADX INFO: renamed from: i */
    public final y54 m5266i(boolean z) {
        AbstractC0855x0 abstractC0855x0 = (AbstractC0855x0) this.f15110c;
        String strM11742n = (this.f15108a || !z) ? abstractC0855x0.m11742n() : abstractC0855x0.m11740l();
        return (z || !z14.m12812k(strM11742n, "null")) ? new o54(strM11742n, z, null) : r54.INSTANCE;
    }
}
