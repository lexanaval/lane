package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ps3 extends gs3 implements Set {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f27771k = 0;

    /* JADX INFO: renamed from: j */
    public transient ms3 f27772j;

    /* JADX INFO: renamed from: j */
    public static int m8490j(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            du4.m2554n("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: k */
    public static ps3 m8491k(int i, Object... objArr) {
        if (i == 0) {
            return ll7.f20022r;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new eb8(obj);
        }
        int iM8490j = m8490j(i);
        Object[] objArr2 = new Object[iM8490j];
        int i2 = iM8490j - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                fr2.m3614m(ov6.m8185m(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iM11112C = vv6.m11112C(iHashCode);
            while (true) {
                int i6 = iM11112C & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM11112C++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new eb8(obj4);
        }
        if (m8490j(i4) < iM8490j / 2) {
            return m8491k(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new ll7(i3, i2, i4, objArr, objArr2);
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: a */
    public ms3 mo2870a() {
        ms3 ms3Var = this.f27772j;
        if (ms3Var != null) {
            return ms3Var;
        }
        ms3 ms3VarMo4611l = mo4611l();
        this.f27772j = ms3VarMo4611l;
        return ms3VarMo4611l;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ps3) && (this instanceof ll7) && (((ps3) obj) instanceof ll7) && hashCode() != obj.hashCode()) {
            return false;
        }
        if (this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                try {
                    if (size() != set.size() || !containsAll(set)) {
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* JADX INFO: renamed from: l */
    public ms3 mo4611l() {
        Object[] array = toArray(gs3.f11749i);
        js3 js3Var = ms3.f22705j;
        return ms3.m7320j(array.length, array);
    }
}
