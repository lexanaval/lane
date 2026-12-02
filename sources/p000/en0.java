package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class en0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8009i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f8010j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f8011k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f8012l;

    public /* synthetic */ en0(yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2, byte b) {
        this.f8009i = b;
        this.f8010j = yi4Var;
        this.f8011k = ef5Var;
        this.f8012l = ef5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0110  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        int iNextIndex;
        List listM12033M0;
        String strM7661w0;
        byte b = this.f8009i;
        int i = 0;
        ef5 ef5Var = this.f8012l;
        ef5 ef5Var2 = this.f8011k;
        yi4 yi4Var = this.f8010j;
        switch (b) {
            case 0:
                List list = yi4Var.m12646j().f30566l;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object obj = ((si4) it.next()).f32354k;
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        strM7661w0 = null;
                    } else {
                        if (!ul8.m10761Y(str, "collection:", false)) {
                            str = null;
                        }
                        if (str != null) {
                            strM7661w0 = nl8.m7661w0(str, "collection:");
                        } else {
                            strM7661w0 = null;
                        }
                    }
                    if (strM7661w0 != null) {
                        arrayList.add(strM7661w0);
                    }
                }
                oo4 oo4Var = gn0.f11502c;
                List list2 = (List) ef5Var2.getValue();
                ListIterator listIterator = list2.listIterator(list2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                    } else if (z14.m12812k(((kl0) listIterator.previous()).f18227a, xb1.m12068s0(arrayList))) {
                        iNextIndex = listIterator.nextIndex();
                    }
                }
                wn2 wn2Var = wn2.f38991i;
                if (iNextIndex >= 0) {
                    listM12033M0 = xb1.m12033M0(xb1.m12053d0((List) ef5Var2.getValue(), iNextIndex + 1), 2);
                } else if (list.isEmpty()) {
                    listM12033M0 = wn2Var;
                } else {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            si4 si4Var = (si4) it2.next();
                            if (si4Var.f32354k.equals("badge-guide") || si4Var.f32354k.equals("catalog-top")) {
                                listM12033M0 = xb1.m12033M0((List) ef5Var2.getValue(), 2);
                            }
                        } else {
                            listM12033M0 = wn2Var;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listM12033M0) {
                    String str2 = ((kl0) obj2).f18229c.f24016c;
                    if (str2 == null || nl8.m7654p0(str2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    List list3 = (List) ((Map) ef5Var.getValue()).get(((kl0) obj3).f18227a);
                    if (list3 == null) {
                        list3 = wn2Var;
                    }
                    List list4 = gl0.f11440b;
                    List listM12033M1 = xb1.m12033M0(list3, 3);
                    if (listM12033M1.size() == 2) {
                        listM12033M1 = xb1.m12074y0(listM12033M1, listM12033M1.get(1));
                    }
                    arrayList3.add(listM12033M1);
                }
                List list5 = (List) ef5Var2.getValue();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list5) {
                    if (arrayList.contains(((kl0) obj4).f18227a)) {
                        arrayList4.add(obj4);
                    }
                }
                return new ox5(xb1.m12073x0(arrayList4, listM12033M0), arrayList3);
            case 1:
                List list6 = yi4Var.m12646j().f30566l;
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = list6.iterator();
                while (it3.hasNext()) {
                    Integer num = (Integer) ((Map) ef5Var2.getValue()).get(((si4) it3.next()).f32354k);
                    if (num != null) {
                        arrayList5.add(num);
                    }
                }
                return new eg3((List) ef5Var.getValue(), xb1.m12046Y0(arrayList5), !list6.isEmpty());
            default:
                o98 o98Var = ar4.f1534c;
                fr4 fr4Var = (fr4) ef5Var2.getValue();
                List list7 = yi4Var.m12646j().f30566l;
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = list7.iterator();
                while (it4.hasNext()) {
                    Integer num2 = (Integer) ((Map) ef5Var.getValue()).get(((si4) it4.next()).f32354k);
                    if (num2 != null) {
                        arrayList6.add(num2);
                    }
                }
                Integer num3 = (Integer) xb1.m12069t0(arrayList6);
                int iM12644h = yi4Var.m12644h();
                int iM12645i = yi4Var.m12645i();
                boolean zMo2590a = yi4Var.f41921j.mo2590a();
                Integer numValueOf = num3 != null ? Integer.valueOf(zl5.m13046y(fr4Var.f9846a) - num3.intValue()) : null;
                String str3 = fr4Var.f9851f;
                boolean z = fr4Var.f9848c;
                boolean z2 = fr4Var.f9847b;
                return new yf3(iM12644h, iM12645i, zMo2590a, numValueOf, str3, fr4Var.f9850e && !z2 && !z && !fr4Var.f9849d && fr4Var.f9852g == null && fr4Var.f9853h == null, z2 || z);
        }
    }
}
