package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class st3 implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f32843a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte f32844b;

    /* JADX WARN: Multi-variable type inference failed */
    public st3(long j, int i) {
        this.f32843a = j;
        this.f32844b = i;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, final long j) {
        list.getClass();
        final ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((o15) it.next()).mo30s(nl1.m7596a(j, 0, 0, 0, 0, 11)));
        }
        int iMo862z0 = u15Var.mo862z0(this.f32843a);
        int iMo3179W = ((l36) xb1.m12058i0(arrayList)).mo3179W(AbstractC0796vf.f36988a);
        int i = ((l36) xb1.m12058i0(arrayList)).f19044j;
        if (iMo3179W == Integer.MIN_VALUE) {
            iMo3179W = i;
        }
        final int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        int iMax = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                zl5.m13018R();
                throw null;
            }
            l36 l36Var = (l36) obj;
            int iMo3179W2 = l36Var.mo3179W(AbstractC0796vf.f36988a);
            int i5 = l36Var.f19044j;
            if (iMo3179W2 == Integer.MIN_VALUE) {
                iMo3179W2 = i5;
            }
            int iMo3179W3 = l36Var.mo3179W(AbstractC0796vf.f36989b);
            if (iMo3179W3 == Integer.MIN_VALUE) {
                iMo3179W3 = iMo3179W2;
            }
            int i6 = iMo3179W - iMo3179W2;
            iArr[i2] = i6;
            iMax = Math.max(iMax, i6 + l36Var.f19044j);
            int i7 = iMo3179W3 - iMo3179W2;
            if (i7 < 0) {
                i7 = 0;
            }
            iMo3179W += i7 + iMo862z0;
            i2 = i4;
        }
        int iM7603h = nl1.m7603h(j);
        int iM8076f = ol1.m8076f(iMax, j);
        final byte b = this.f32844b;
        return u15Var.mo7507T(iM7603h, iM8076f, xn2.f40641i, new y73() { // from class: rt3
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj2) {
                k36 k36Var = (k36) obj2;
                k36Var.getClass();
                ArrayList arrayList2 = arrayList;
                int size2 = arrayList2.size();
                int i8 = 0;
                int i9 = 0;
                while (i9 < size2) {
                    Object obj3 = arrayList2.get(i9);
                    i9++;
                    int i10 = i8 + 1;
                    if (i8 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    l36 l36Var2 = (l36) obj3;
                    k36.m5998j(k36Var, l36Var2, b == 3 ? (nl1.m7603h(j) - l36Var2.f19043i) / 2 : 0, iArr[i8]);
                    i8 = i10;
                }
                return dc9.f5870a;
            }
        });
    }
}
