package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ms6 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final id0 f22709b;

    /* JADX INFO: renamed from: c */
    public final fr6 f22710c;

    /* JADX INFO: renamed from: d */
    public final vm6 f22711d;

    /* JADX INFO: renamed from: e */
    public final se7 f22712e;

    /* JADX INFO: renamed from: f */
    public final ei6 f22713f;

    /* JADX INFO: renamed from: g */
    public final se7 f22714g;

    /* JADX INFO: renamed from: h */
    public boolean f22715h;

    /* JADX INFO: renamed from: i */
    public final se7 f22716i;

    /* JADX INFO: renamed from: j */
    public final v71 f22717j;

    public ms6(wo6 wo6Var, id0 id0Var, sh6 sh6Var, rm6 rm6Var) {
        this.f22709b = id0Var;
        fr6 fr6Var = new fr6(r00.m9066R(this), new ks6(wo6Var, null), new ls6(wo6Var, null), new zh6(2, wo6Var, wo6.class, "isSaved", "isSaved(Lcom/skiy/lane/data/model/LibraryCollectionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 10), new C0056bf(3, wo6Var, wo6.class, "setSaved", "setSaved(Lcom/skiy/lane/data/model/LibraryCollectionItem;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 17), new zh6(2, wo6Var, wo6.class, "delete", "delete(Lcom/skiy/lane/data/model/LibraryCollectionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 11), new gs6(this, (byte) 0), new gs6(this, (byte) 1), new zh6(2, wo6Var, wo6.class, "verifyTrackReordering", "verifyTrackReordering(Lcom/skiy/lane/data/model/LibraryCollectionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 12), new C0056bf(3, wo6Var, wo6.class, "setVisibility", "setVisibility(Lcom/skiy/lane/data/model/LibraryCollectionItem;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 18), new js6(wo6Var, null));
        this.f22710c = fr6Var;
        vm6 vm6Var = new vm6(r00.m9066R(this), rm6Var, new C0389kg(wo6Var, null, (byte) 7), new uh6(0, fr6Var, fr6.class, "syncTracks", "syncTracks()V", 0, (byte) 16));
        this.f22711d = vm6Var;
        this.f22712e = vm6Var.f37291f;
        ei6 ei6Var = new ei6(r00.m9066R(this), new zh6(2, sh6Var, sh6.class, "collaborators", "collaborators(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 8), new zh6(2, wo6Var, wo6.class, "refreshCollectionMetadata", "refreshCollectionMetadata(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 9), new bt5(1, fr6Var, fr6.class, "onCollaborationMetadataUpdated", "onCollaborationMetadataUpdated(Lcom/skiy/lane/data/model/LibraryCollectionItem;)V", 0, (byte) 26), new gs6(this, (byte) 2), new gs6(this, (byte) 3));
        this.f22713f = ei6Var;
        this.f22714g = ei6Var.f7772h;
        this.f22715h = true;
        e65.m2776G(r00.m9066R(this), null, null, new is6(this, null, (byte) 0), 3);
        e65.m2776G(r00.m9066R(this), null, null, new is6(this, null, (byte) 1), 3);
        e65.m2776G(r00.m9066R(this), null, null, new h86(sh6Var, this, (nn1) null, (byte) 9), 3);
        this.f22716i = fr6Var.f9882m;
        this.f22717j = fr6Var.f9884o;
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        this.f22713f.m2936c();
    }

    /* JADX INFO: renamed from: t */
    public final void m7325t(boolean z) {
        fr6 fr6Var = this.f22710c;
        fs6 fs6Var = (fs6) fr6Var.f9881l.getValue();
        boolean z2 = fs6Var.f9947y;
        List list = fs6Var.f9924b;
        cs6 cs6Var = fs6Var.f9925c;
        jk4 jk4Var = fs6Var.f9923a;
        if (!z2 || cs6Var.m2102b()) {
            if (cs6Var.m2102b()) {
                list = cs6Var.f5041b;
            }
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (fs6Var.m3652c((j39) it.next())) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                fr6.m3621j(fr6Var, i, z, null, 4);
                return;
            }
            return;
        }
        String str = fr6Var.f9885p;
        if (str == null || jk4Var == null || fs6Var.f9931i || fs6Var.f9927e || fs6Var.f9942t || fs6Var.f9943u) {
            return;
        }
        List list2 = fs6Var.f9921A;
        if (!list2.isEmpty()) {
            list = list2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (fs6Var.m3652c((j39) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        fr6Var.m3626a();
        f11 f11Var = fr6Var.f9883n;
        List list3 = arrayList;
        if (z) {
            List listM12043W0 = xb1.m12043W0(arrayList);
            Collections.shuffle(listM12043W0);
            list3 = listM12043W0;
        }
        String strM10869A = fr6Var.f9886q;
        if (strM10869A == null) {
            strM10869A = v15.m10869A(jk4Var.f16358h);
        }
        f11Var.mo3253d(new zj6(str, list3, 0, 1, 0, z, strM10869A, true, fs6Var.f9926d, null));
    }

    /* JADX INFO: renamed from: u */
    public final void m7326u(String str, boolean z) {
        str.getClass();
        ei6 ei6Var = this.f22713f;
        ei6Var.getClass();
        ei6Var.m2937e();
        String str2 = ei6Var.f7775k;
        if (!z) {
            if (z14.m12812k(str2, str)) {
                ei6Var.f7775k = null;
                ei6Var.m2935b();
                ei6Var.f7779o = null;
                return;
            }
            return;
        }
        if (z14.m12812k(str2, str)) {
            return;
        }
        ei6Var.m2935b();
        ei6Var.f7775k = str;
        ei6Var.f7778n = !ei6Var.f7776l.add(str) || ei6Var.f7778n;
        ei6Var.f7779o = null;
        ei6Var.m2938f();
    }

    /* JADX INFO: renamed from: v */
    public final void m7327v() {
        this.f22710c.m3639s();
    }

    /* JADX INFO: renamed from: w */
    public final void m7328w(fs6 fs6Var) {
        String str;
        jk4 jk4Var = fs6Var.f9923a;
        if (jk4Var == null || (str = jk4Var.f16351a) == null || nl8.m7654p0(str)) {
            str = null;
        }
        id0 id0Var = this.f22709b;
        String strM5004m = id0Var.m5004m();
        vm6 vm6Var = this.f22711d;
        if (jk4Var != null && str != null && strM5004m != null && jk4Var.f16365o == lk4.f19989j && !fs6Var.f9943u) {
            pu4 pu4Var = wm6.f38965a;
            long j = pu4Var.f27888i;
            long j2 = pu4Var.f27889j;
            long j3 = fs6Var.f9929g;
            if (j <= j3 && j3 <= j2) {
                List list = fs6Var.f9924b;
                Set setM12044X0 = xb1.m12044X0(jk4Var.f16355e);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    setM12044X0.add(((j39) it.next()).f15651a);
                }
                vm6Var.m11084g(new sm6(id0Var.m5005n(), str, strM5004m), setM12044X0, (this.f22715h || fs6Var.f9947y || fs6Var.f9931i || fs6Var.f9942t || fs6Var.f9932j || fs6Var.f9927e || fs6Var.f9935m || fs6Var.f9925c.m2102b() || fs6Var.f9937o != null) ? false : true);
                return;
            }
        }
        vm6Var.m11084g(null, co2.f4694i, true);
    }
}
