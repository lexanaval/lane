package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ff7 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f9311e = 0;

    /* JADX INFO: renamed from: a */
    public final df7 f9312a;

    /* JADX INFO: renamed from: b */
    public final d65 f9313b;

    /* JADX INFO: renamed from: c */
    public final ug1 f9314c;

    /* JADX INFO: renamed from: d */
    public volatile /* synthetic */ int f9315d;

    static {
        AtomicIntegerFieldUpdater.newUpdater(ff7.class, "d");
    }

    public ff7(df7 df7Var) {
        this.f9312a = df7Var;
        iz1.m5358e(x11.m11770E(ka5.m6133c(), new ep1(ko3.f18360p, (byte) 2)));
        C0917yp c0917yp = new C0917yp();
        c0917yp.f42171b = new WeakReference(this);
        c0917yp.f42172c = new C0880xp(c0917yp, this);
        c0917yp.f42173d = new ComponentCallbacks2C0654rl(c0917yp, (byte) 1);
        d65 d65Var = new d65(this);
        this.f9313b = d65Var;
        ug1 ug1Var = df7Var.f6062f;
        ug1Var.getClass();
        dc1 dc1Var = new dc1();
        dc1Var.f5827m = xb1.m12042V0(ug1Var.f35629a);
        dc1Var.f5823i = xb1.m12042V0(ug1Var.f35630b);
        dc1Var.f5824j = xb1.m12042V0(ug1Var.f35631c);
        List list = (List) ug1Var.f35634f.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0083c6((ox5) it.next(), (byte) 20));
        }
        dc1Var.f5825k = arrayList;
        List list2 = (List) ug1Var.f35635g.getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new tg1((qz1) it2.next(), (byte) 0));
        }
        dc1Var.f5826l = arrayList2;
        ArrayList arrayList3 = (ArrayList) dc1Var.f5827m;
        ArrayList arrayList4 = (ArrayList) dc1Var.f5825k;
        ArrayList arrayList5 = (ArrayList) dc1Var.f5824j;
        ArrayList arrayList6 = (ArrayList) dc1Var.f5826l;
        zq3 zq3Var = df7Var.f6058b;
        Object obj = zq3Var.f43759e.f39193a.get(fy5.f10224i);
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            arrayList4.add(new gf7((byte) 0));
            arrayList6.add(new gf7((byte) 1));
        }
        dc1Var.m2310g(new C0807vq((byte) 0), fk7.m3566a(Uri.class));
        dc1Var.m2310g(new C0807vq((byte) 3), fk7.m3566a(Integer.class));
        arrayList5.add(new ox5(new C0324ip((byte) 0), fk7.m3566a(rd9.class)));
        dc1Var.m2311h(new s70((byte) 0), fk7.m3566a(rd9.class));
        dc1Var.m2311h(new s70((byte) 4), fk7.m3566a(rd9.class));
        dc1Var.m2311h(new s70((byte) 9), fk7.m3566a(rd9.class));
        dc1Var.m2311h(new s70((byte) 6), fk7.m3566a(Drawable.class));
        C0826w8 c0826w8 = wq3.f39138a;
        Object obj2 = zq3Var.f43759e.f39193a.get(wq3.f39138a);
        int iIntValue = ((Number) (obj2 == null ? 4 : obj2)).intValue();
        int i = u38.f35058a;
        t38 t38Var = new t38(iIntValue);
        int i2 = Build.VERSION.SDK_INT;
        Object obj3 = is2.f15107a;
        if (i2 >= 29) {
            Object obj4 = zq3Var.f43759e.f39193a.get(wq3.f39140c);
            if (((Boolean) (obj4 == null ? Boolean.TRUE : obj4)).booleanValue()) {
                Object obj5 = zq3Var.f43759e.f39193a.get(wq3.f39139b);
                if (((is2) (obj5 == null ? obj3 : obj5)).equals(obj3)) {
                    arrayList6.add(new tg1(new vx0(t38Var), (byte) 1));
                }
            }
        }
        Object obj6 = zq3Var.f43759e.f39193a.get(wq3.f39139b);
        arrayList6.add(new tg1(new ox0(t38Var, (is2) (obj6 != null ? obj6 : obj3)), (byte) 1));
        dc1Var.m2310g(new C0807vq((byte) 1), fk7.m3566a(File.class));
        dc1Var.m2311h(new s70((byte) 8), fk7.m3566a(rd9.class));
        dc1Var.m2311h(new s70((byte) 3), fk7.m3566a(ByteBuffer.class));
        dc1Var.m2310g(new C0807vq((byte) 4), fk7.m3566a(String.class));
        dc1Var.m2310g(new C0807vq((byte) 2), fk7.m3566a(hz5.class));
        arrayList5.add(new ox5(new C0324ip((byte) 1), fk7.m3566a(rd9.class)));
        arrayList5.add(new ox5(new C0324ip((byte) 2), fk7.m3566a(rd9.class)));
        dc1Var.m2311h(new s70((byte) 7), fk7.m3566a(rd9.class));
        dc1Var.m2311h(new s70((byte) 2), fk7.m3566a(byte[].class));
        dc1Var.m2311h(new s70((byte) 5), fk7.m3566a(rd9.class));
        dc1Var.m2311h(new s70((byte) 1), fk7.m3566a(Bitmap.class));
        arrayList3.add(new to2(this, c0917yp, d65Var));
        this.f9314c = new ug1(fy5.m3806P(arrayList3), fy5.m3806P((ArrayList) dc1Var.f5823i), fy5.m3806P(arrayList5), fy5.m3806P(arrayList4), fy5.m3806P(arrayList6));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01ce A[Catch: all -> 0x01e2, TRY_LEAVE, TryCatch #1 {all -> 0x01e2, blocks: (B:106:0x01ca, B:108:0x01ce, B:111:0x01db, B:112:0x01e1), top: B:117:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01db A[Catch: all -> 0x01e2, TRY_ENTER, TryCatch #1 {all -> 0x01e2, blocks: (B:106:0x01ca, B:108:0x01ce, B:111:0x01db, B:112:0x01e1), top: B:117:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:72:0x011c A[Catch: all -> 0x01b9, TryCatch #5 {all -> 0x01b9, blocks: (B:27:0x0065, B:70:0x0115, B:72:0x011c, B:74:0x0137, B:77:0x013e, B:78:0x0146), top: B:123:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x013d  */
    /* JADX WARN: Code duplicated, block: B:80:0x015d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0186  */
    /* JADX WARN: Code duplicated, block: B:87:0x0190 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:15:0x0038, B:85:0x018a, B:87:0x0190, B:88:0x019b, B:90:0x019f, B:93:0x01ab, B:94:0x01b0), top: B:116:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x019b A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:15:0x0038, B:85:0x018a, B:87:0x0190, B:88:0x019b, B:90:0x019f, B:93:0x01ab, B:94:0x01b0), top: B:116:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x019f A[Catch: all -> 0x01b1, TRY_LEAVE, TryCatch #0 {all -> 0x01b1, blocks: (B:15:0x0038, B:85:0x018a, B:87:0x0190, B:88:0x019b, B:90:0x019f, B:93:0x01ab, B:94:0x01b0), top: B:116:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ab A[Catch: all -> 0x01b1, TRY_ENTER, TryCatch #0 {all -> 0x01b1, blocks: (B:15:0x0038, B:85:0x018a, B:87:0x0190, B:88:0x019b, B:90:0x019f, B:93:0x01ab, B:94:0x01b0), top: B:116:0x0038 }] */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010f, code lost:
    
        if (r4.mo9353a(r8) != r11) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3493a(p000.br3 r16, int r17, p000.pn1 r18) {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ff7.m3493a(br3, int, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final Object m3494b(br3 br3Var, pn1 pn1Var) {
        d65 d65Var = br3Var.f3159c;
        return ((br3Var.f3170n instanceof pf7) || ((qn4) C0863x8.m11932G(br3Var, er3.f8262e)) != null) ? iz1.m5370t(new j27(this, br3Var, (nn1) null, (byte) 5), pn1Var) : m3493a(br3Var, 1, pn1Var);
    }

    /* JADX INFO: renamed from: c */
    public final jf7 m3495c() {
        return (jf7) this.f9312a.f6060d.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m3496d(cr2 cr2Var, d65 d65Var, hf3 hf3Var) {
        br3 br3Var = cr2Var.f4991b;
        hf3Var.getClass();
        br3Var.getClass();
    }
}
