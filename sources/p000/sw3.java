package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sw3 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32968i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ vw3 f32969j;

    public /* synthetic */ sw3(vw3 vw3Var, byte b) {
        this.f32968i = b;
        this.f32969j = vw3Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f32968i;
        dc9 dc9Var = dc9.f5870a;
        vw3 vw3Var = this.f32969j;
        switch (b) {
            case 0:
                qw3 qw3Var = vw3Var.f37702b;
                if (!qw3Var.f29443d) {
                    qw3Var.m8992u();
                }
                break;
            default:
                qw3 qw3Var2 = vw3Var.f37702b;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if (obj2 instanceof ll5) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(((ll5) obj3).f20014a);
                }
                LinkedHashSet linkedHashSet = (LinkedHashSet) qw3Var2.f29463x;
                g00 g00Var = (g00) qw3Var2.f29462w;
                if (!qw3Var2.f29443d) {
                    qw3Var2.m8992u();
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        AbstractC0704sy abstractC0704sy = (AbstractC0704sy) obj4;
                        if (!nl8.m7654p0(abstractC0704sy.mo4145a())) {
                            boolean zAdd = linkedHashSet.add(abstractC0704sy.mo4145a());
                            while (linkedHashSet.size() > 128) {
                                linkedHashSet.remove(xb1.m12057h0(linkedHashSet));
                            }
                            if (zAdd) {
                                AbstractC0704sy abstractC0704sy2 = (AbstractC0704sy) qw3Var2.f29461v;
                                if (!z14.m12812k(abstractC0704sy2 != null ? abstractC0704sy2.mo4145a() : null, abstractC0704sy.mo4145a())) {
                                    if (g00Var == null || !g00Var.isEmpty()) {
                                        Iterator it = g00Var.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (z14.m12812k(((AbstractC0704sy) it.next()).mo4145a(), abstractC0704sy.mo4145a())) {
                                                }
                                            }
                                        }
                                    }
                                    if (qw3Var2.f29442c && ((nw3) qw3Var2.f29460u).f24481a != null && !abstractC0704sy.mo4146b()) {
                                        if (((AbstractC0704sy) qw3Var2.f29461v) == null && qw3Var2.f29448i == null) {
                                            qw3Var2.m8989r(abstractC0704sy);
                                        } else {
                                            if (g00Var.f10289k == 5) {
                                                g00Var.removeFirst();
                                            }
                                            g00Var.addLast(abstractC0704sy);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
        }
        return dc9Var;
    }
}
