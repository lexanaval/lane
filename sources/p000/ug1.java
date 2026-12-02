package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ug1 {

    /* JADX INFO: renamed from: a */
    public final List f35629a;

    /* JADX INFO: renamed from: b */
    public final List f35630b;

    /* JADX INFO: renamed from: c */
    public final List f35631c;

    /* JADX INFO: renamed from: d */
    public List f35632d;

    /* JADX INFO: renamed from: e */
    public List f35633e;

    /* JADX INFO: renamed from: f */
    public final rp8 f35634f;

    /* JADX INFO: renamed from: g */
    public final rp8 f35635g;

    public ug1(List list, List list2, List list3, List list4, List list5) {
        this.f35629a = list;
        this.f35630b = list2;
        this.f35631c = list3;
        this.f35632d = list4;
        this.f35633e = list5;
        final byte b = 0;
        this.f35634f = new rp8(new w73(this) { // from class: sg1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ug1 f32237j;

            {
                this.f32237j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                wn2 wn2Var = wn2.f38991i;
                int i = 0;
                ug1 ug1Var = this.f32237j;
                switch (b2) {
                    case 0:
                        List list6 = ug1Var.f35632d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            xb1.m12045Y(arrayList, (List) ((w73) list6.get(i)).mo240b());
                            i++;
                        }
                        ug1Var.f35632d = wn2Var;
                        return arrayList;
                    default:
                        List list7 = ug1Var.f35633e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            xb1.m12045Y(arrayList2, (List) ((w73) list7.get(i)).mo240b());
                            i++;
                        }
                        ug1Var.f35633e = wn2Var;
                        return arrayList2;
                }
            }
        });
        final byte b2 = 1;
        this.f35635g = new rp8(new w73(this) { // from class: sg1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ug1 f32237j;

            {
                this.f32237j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                wn2 wn2Var = wn2.f38991i;
                int i = 0;
                ug1 ug1Var = this.f32237j;
                switch (b3) {
                    case 0:
                        List list6 = ug1Var.f35632d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            xb1.m12045Y(arrayList, (List) ((w73) list6.get(i)).mo240b());
                            i++;
                        }
                        ug1Var.f35632d = wn2Var;
                        return arrayList;
                    default:
                        List list7 = ug1Var.f35633e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            xb1.m12045Y(arrayList2, (List) ((w73) list7.get(i)).mo240b());
                            i++;
                        }
                        ug1Var.f35633e = wn2Var;
                        return arrayList2;
                }
            }
        });
    }
}
